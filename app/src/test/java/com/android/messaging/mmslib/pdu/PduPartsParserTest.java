package com.android.messaging.mmslib.pdu;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;

@RunWith(RobolectricTestRunner.class)
public class PduPartsParserTest {

    @Test
    public void parseParts_partLengthExceedingRemainingData_isRejected() {
        final byte[] body = new byte[] {
                0x01, 0x01, (byte) 0x8F, (byte) 0xFF, (byte) 0xFF, 0x7F, (byte) 0x83, 0x41, 0x42 };

        assertNull(new PduParser(new byte[0], false).parseParts(new ByteArrayInputStream(body)));
    }

    @Test
    public void parseParts_base64HighBitBytesAndMalformedPadding_doesNotCrash() {
        final byte[] headerPrefix = new byte[] {
                0x01, 35, 0x06, (byte) 0x83,
                ' ', 'C', 'o', 'n', 't', 'e', 'n', 't', '-', 'T', 'r', 'a', 'n', 's', 'f', 'e',
                'r', '-', 'E', 'n', 'c', 'o', 'd', 'i', 'n', 'g', 0x00,
                'b', 'a', 's', 'e', '6', '4', 0x00 };

        final ByteArrayOutputStream highBitStream = new ByteArrayOutputStream();
        highBitStream.write(headerPrefix, 0, headerPrefix.length);
        highBitStream.write(new byte[] { (byte) 0x80, (byte) 0xFF, 'S', 'G', 'V', 's' }, 0, 6);
        final PduBody highBitBody = new PduParser(new byte[0], true)
                .parseParts(new ByteArrayInputStream(highBitStream.toByteArray()));
        assertNotNull(highBitBody);
        assertArrayEquals("Hel".getBytes(StandardCharsets.UTF_8), highBitBody.getPart(0).getData());

        final ByteArrayOutputStream badPadStream = new ByteArrayOutputStream();
        badPadStream.write(new byte[] {
                0x01, 35, 0x08, (byte) 0x83,
                ' ', 'C', 'o', 'n', 't', 'e', 'n', 't', '-', 'T', 'r', 'a', 'n', 's', 'f', 'e',
                'r', '-', 'E', 'n', 'c', 'o', 'd', 'i', 'n', 'g', 0x00,
                'b', 'a', 's', 'e', '6', '4', 0x00 }, 0, 38);
        badPadStream.write(new byte[] { 'A', '=', '=', '=', '=', '=', '=', '=' }, 0, 8);
        assertNull(new PduParser(new byte[0], true)
                .parseParts(new ByteArrayInputStream(badPadStream.toByteArray())));
    }
}

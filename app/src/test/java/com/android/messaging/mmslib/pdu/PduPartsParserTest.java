package com.android.messaging.mmslib.pdu;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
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
    public void parseParts_contentDispositionEnabledWithEmptyStringsOrZeroLength_doesNotCrash() {
        final byte[] emptyTokenText = new byte[] {
                0x01, 0x04, 0x01, (byte) 0x83, (byte) 0xC5, 0x01, 0x00, 'A' };
        assertNotNull(new PduParser(new byte[0], true)
                .parseParts(new ByteArrayInputStream(emptyTokenText)));

        final byte[] emptyFilename = new byte[] {
                0x01, 0x06, 0x01, (byte) 0x83, (byte) 0xC5, 0x03, (byte) 0x81, (byte) 0x98, 0x00,
                'A' };
        assertNotNull(new PduParser(new byte[0], true)
                .parseParts(new ByteArrayInputStream(emptyFilename)));

        final byte[] zeroLen = new byte[] {
                0x01, 0x03, 0x01, (byte) 0x83, (byte) 0xC5, 0x00, 'A' };
        assertNotNull(new PduParser(new byte[0], true)
                .parseParts(new ByteArrayInputStream(zeroLen)));

        final byte[] filenameOverrunsLen = new byte[] {
                0x01, 0x07, 0x01, (byte) 0x83,
                (byte) 0xC5, 0x02, (byte) 0x81, (byte) 0x98, 'a', 0x00,
                'A' };
        assertNull(new PduParser(new byte[0], true)
                .parseParts(new ByteArrayInputStream(filenameOverrunsLen)));
    }

    @Test
    public void parseParts_customPartHeaderWithEmptyWapStrings_doesNotCrash() {
        final byte[] emptyHeader = new byte[] {
                0x01, 0x04, 0x01, (byte) 0x83, 'X', 0x00, 0x00, 'A' };
        assertNotNull(new PduParser(new byte[0], true)
                .parseParts(new ByteArrayInputStream(emptyHeader)));

        final byte[] emptyCteValue = new byte[] {
                0x01, 29, 0x01, (byte) 0x83,
                ' ', 'C', 'o', 'n', 't', 'e', 'n', 't', '-', 'T', 'r', 'a', 'n', 's', 'f', 'e',
                'r', '-', 'E', 'n', 'c', 'o', 'd', 'i', 'n', 'g', 0x00, 0x00,
                'A' };
        assertNotNull(new PduParser(new byte[0], true)
                .parseParts(new ByteArrayInputStream(emptyCteValue)));
    }

    @Test
    public void parseParts_multipartAlternativeEmptyOrNullChildBody_returnsNull() {
        final byte[] emptyChild = new byte[] {
                0x01, 0x01, 0x01, (byte) 0xA6, 0x00 };
        assertNull(new PduParser(new byte[0], true)
                .parseParts(new ByteArrayInputStream(emptyChild)));

        final byte[] corruptChild = new byte[] {
                0x01, 0x01, 0x03, (byte) 0xA6, 0x01, 0x01, 0x05 };
        assertNull(new PduParser(new byte[0], true)
                .parseParts(new ByteArrayInputStream(corruptChild)));
    }

    @Test
    public void parseParts_multipartAlternativeValidChild_returnsFirstChildPart() {
        final byte[] validChild = new byte[] {
                0x01, 0x01, 0x02, (byte) 0x83, 'h', 'i' };
        final byte[] outer = new byte[] {
                0x01, 0x01, (byte) validChild.length, (byte) 0xA6,
                0x01, 0x01, 0x02, (byte) 0x83, 'h', 'i' };

        final PduBody parsed = new PduParser(new byte[0], true)
                .parseParts(new ByteArrayInputStream(outer));
        assertNotNull(parsed);
        assertEquals(1, parsed.getPartsNum());
        assertArrayEquals("hi".getBytes(StandardCharsets.UTF_8), parsed.getPart(0).getData());
    }

    @Test
    public void parseParts_deeplyNestedMultipartAlternative_returnsNullWithoutStackOverflow() {
        byte[] current = new byte[] { 0x01, 0x01, 0x01, (byte) 0x83, 'a' };
        for (int depth = 0; depth < 24; depth++) {
            final ByteArrayOutputStream next = new ByteArrayOutputStream();
            next.write(0x01); // count = 1
            next.write(0x01); // headerLength = 1
            writeUintvar(next, current.length);
            next.write(0xA6); // application/vnd.wap.multipart.alternative
            next.write(current, 0, current.length);
            current = next.toByteArray();
        }

        assertNull(new PduParser(new byte[0], true).parseParts(new ByteArrayInputStream(current)));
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

    @Test
    public void parseParts_overflowingHeaderLengthAndTruncatedCount_returnNull() {
        assertNull(new PduParser(new byte[0], true).parseParts(new ByteArrayInputStream(new byte[0])));

        final byte[] overflowHeaderLen = new byte[] {
                0x01,
                (byte) 0x88, (byte) 0x80, (byte) 0x80, (byte) 0x80, 0x00,
                0x01,
                (byte) 0x83,
                'A' };
        assertNull(new PduParser(new byte[0], true)
                .parseParts(new ByteArrayInputStream(overflowHeaderLen)));
    }

    private static void writeUintvar(ByteArrayOutputStream out, int value) {
        final byte[] buf = new byte[5];
        int pos = 4;
        buf[pos] = (byte) (value & 0x7F);
        value >>>= 7;
        while (value > 0) {
            pos--;
            buf[pos] = (byte) ((value & 0x7F) | 0x80);
            value >>>= 7;
        }
        out.write(buf, pos, 5 - pos);
    }
}

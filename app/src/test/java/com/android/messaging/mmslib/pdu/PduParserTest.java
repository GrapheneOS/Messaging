package com.android.messaging.mmslib.pdu;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import android.util.SparseArray;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;

@RunWith(RobolectricTestRunner.class)
public class PduParserTest {
    @Test
    public void parseContentType_constrainedMediaWithLastKnownType_returnsKnownType() {
        final byte[] contentType = PduParser.parseContentType(
                new ByteArrayInputStream(new byte[] { (byte) 0xD2 }), null);

        assertArrayEquals("application/mikey".getBytes(StandardCharsets.UTF_8), contentType);
    }

    @Test
    public void parseContentType_constrainedMediaWithFirstUnknownType_returnsWildcard() {
        final byte[] contentType = PduParser.parseContentType(
                new ByteArrayInputStream(new byte[] { (byte) 0xD3 }), null);

        assertArrayEquals("*/*".getBytes(StandardCharsets.UTF_8), contentType);
    }

    @Test
    public void parseContentType_constrainedMediaWithHighestUnknownType_returnsWildcard() {
        final byte[] contentType = PduParser.parseContentType(
                new ByteArrayInputStream(new byte[] { (byte) 0xFF }), null);

        assertArrayEquals("*/*".getBytes(StandardCharsets.UTF_8), contentType);
    }

    @Test
    public void parse_malformedPushWithUnknownConstrainedMediaContentType_doesNotCrash() {
        final byte[] pdu = new byte[] { (byte) 0x8C, (byte) 0x82, (byte) 0x84, (byte) 0xD3 };

        assertNull(new PduParser(pdu, true).parse());
    }

    @Test
    public void parse_contentTypeParameterWithOversizedValueLength_doesNotCrash() {
        final byte[] pdu = new byte[] {
                (byte) 0x8C, (byte) 0x82, (byte) 0x84, (byte) 0x1F,
                (byte) 0x87, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0x7F,
                (byte) 0x83, (byte) 0x00 };

        assertNull(new PduParser(pdu, true).parse());
    }

    @Test
    public void parse_malformedNotificationIndWithInvalidFromValueLength_doesNotCrash() {
        final byte[] pdu = new byte[] { (byte) 0x8C, (byte) 0x82, (byte) 0x89, (byte) 0x40 };

        assertNull(new PduParser(pdu, true).parse());
    }

    @Test
    public void parse_nullPduBytes_returnsNull() {
        assertNull(new PduParser(null, true).parse());
    }

    @Test
    public void parse_elementDescriptorWithWellKnownTypeAndCharsets_doesNotCrash() {
        final byte[] pdu = new byte[] {
                (byte) 0x8C, (byte) 0x81,
                (byte) 0x98, 't', '1', 0x00,
                (byte) 0x8D, (byte) 0x92,
                (byte) 0xB2, 0x0A, (byte) 0x83, (byte) 0x83, (byte) 0x83,
                (byte) 0x81, 'u', 't', 'f', '-', '8', 0x00,
                (byte) 0xB2, 0x08, (byte) 0x83,
                (byte) 0x81, 'b', 'o', 'g', 'u', 's', 0x00,
                (byte) 0x92, (byte) 0x80 };

        final GenericPdu parsed = new PduParser(pdu, true).parse();
        assertNotNull(parsed);
        assertEquals(PduHeaders.MESSAGE_TYPE_SEND_CONF, parsed.getMessageType());
    }

    @Test
    public void parseContentType_charsetWithEmptyWapString_fallsBackToAnyCharset() {
        final SparseArray<Object> map = new SparseArray<>();
        final byte[] contentType = PduParser.parseContentType(
                new ByteArrayInputStream(new byte[] {
                        0x03, (byte) 0x83, (byte) 0x81, 0x00 }),
                map);

        assertArrayEquals("text/plain".getBytes(StandardCharsets.UTF_8), contentType);
        assertEquals(CharacterSets.ANY_CHARSET, map.get(PduPart.P_CHARSET));
    }

    @Test
    public void parse_charsetWithInvalidLongIntegerOctetCount_returnsNull() {
        final byte[] pdu = new byte[] {
                (byte) 0x8C, (byte) 0x82, (byte) 0x84, 0x04,
                (byte) 0x83, (byte) 0x81, 0x20, 0x00 };

        assertNull(new PduParser(pdu, true).parse());
    }

    @Test
    public void parse_uintvarOverflowAndTruncatedHeaders_returnNullWithoutCrash() {
        final byte[][] malformedPdus = new byte[][] {
                new byte[] { (byte) 0x8C },
                new byte[] { (byte) 0x8C, (byte) 0x82, (byte) 0x8D },
                new byte[] { (byte) 0x8C, (byte) 0x82, (byte) 0x85, 0x04, 0x01 },
                new byte[] { (byte) 0x8C, (byte) 0x82, (byte) 0x89, 0x01 },
                new byte[] { (byte) 0x8C, (byte) 0x82, (byte) 0x84, 0x00 },
                new byte[] { (byte) 0x8C, (byte) 0x82, (byte) 0x84, 0x1F },
                new byte[] {
                        (byte) 0x8C, (byte) 0x82, (byte) 0x84, 0x1F,
                        (byte) 0x88, (byte) 0x80, (byte) 0x80, (byte) 0x80, 0x00,
                        (byte) 0x83 },
                new byte[] {
                        (byte) 0x8C, (byte) 0x82, (byte) 0x84, 0x1F,
                        (byte) 0x80, (byte) 0x80, (byte) 0x80, (byte) 0x80, (byte) 0x80, 0x01,
                        (byte) 0x83 },
                new byte[] { (byte) 0x8C, (byte) 0x82, 0x41 },
                new byte[] { (byte) 0x8C, (byte) 0x82, (byte) 0x98 },
                new byte[] { (byte) 0x8C, (byte) 0x82, (byte) 0x96 },
        };

        for (final byte[] pdu : malformedPdus) {
            assertNull(new PduParser(pdu, true).parse());
        }
    }

    @Test
    public void parse_interleavedParsersPreservePerInstanceStartAndTypeParams() {
        final byte[] headersWithStart = new byte[] {
                (byte) 0x8C, (byte) 0x84,
                (byte) 0x8D, (byte) 0x92,
                (byte) 0x85, 0x01, 0x01,
                (byte) 0x84, 0x09, (byte) 0xB3,
                (byte) 0x8A, '<', 's', '2', '>', 0x00,
                (byte) 0x89, (byte) 0x83 };
        final byte[] bodyWithStart = new byte[] {
                0x02,
                0x08, 0x01, (byte) 0x83, (byte) 0xC0, '"', '<', 's', '1', '>', 0x00, 'A',
                0x08, 0x01, (byte) 0x83, (byte) 0xC0, '"', '<', 's', '2', '>', 0x00, 'B' };

        final byte[] interferingPdu = new byte[] {
                (byte) 0x8C, (byte) 0x84,
                (byte) 0x8D, (byte) 0x92,
                (byte) 0x85, 0x01, 0x01,
                (byte) 0x84, 0x09, (byte) 0xB3,
                (byte) 0x8A, '<', 'x', 'x', '>', 0x00,
                (byte) 0x89, (byte) 0x9E,
                0x01,
                0x08, 0x01, (byte) 0x9E, (byte) 0xC0, '"', '<', 'x', 'x', '>', 0x00, 'C' };

        final PduParser parserA = new PduParser(new byte[0], true);
        assertNotNull(parserA.parseHeaders(new ByteArrayInputStream(headersWithStart)));
        assertNotNull(new PduParser(interferingPdu, true).parse());

        final PduBody bodyA = parserA.parseParts(new ByteArrayInputStream(bodyWithStart));
        assertNotNull(bodyA);
        assertEquals(2, bodyA.getPartsNum());
        assertArrayEquals("<s2>".getBytes(StandardCharsets.UTF_8), bodyA.getPart(0).getContentId());

        final byte[] headersWithType = new byte[] {
                (byte) 0x8C, (byte) 0x84,
                (byte) 0x8D, (byte) 0x92,
                (byte) 0x85, 0x01, 0x01,
                (byte) 0x84, 0x03, (byte) 0xB3, (byte) 0x89, (byte) 0x9E };
        final byte[] bodyWithType = new byte[] {
                0x02,
                0x01, 0x01, (byte) 0x83, 'A',
                0x01, 0x01, (byte) 0x9E, 'B' };

        final PduParser parserC = new PduParser(new byte[0], true);
        assertNotNull(parserC.parseHeaders(new ByteArrayInputStream(headersWithType)));
        assertNotNull(new PduParser(interferingPdu, true).parse());

        final PduBody bodyC = parserC.parseParts(new ByteArrayInputStream(bodyWithType));
        assertNotNull(bodyC);
        assertEquals(2, bodyC.getPartsNum());
        assertArrayEquals("image/jpeg".getBytes(StandardCharsets.UTF_8),
                bodyC.getPart(0).getContentType());
    }
}

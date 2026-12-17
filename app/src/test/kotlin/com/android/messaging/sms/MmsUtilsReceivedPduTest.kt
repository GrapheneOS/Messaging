package com.android.messaging.sms

import android.content.ContentResolver
import android.content.Context
import android.net.Uri
import com.android.messaging.FactoryTestAccess
import com.android.messaging.mmslib.MmsException
import com.android.messaging.mmslib.pdu.PduHeaders
import com.android.messaging.mmslib.pdu.PduPersister
import com.android.messaging.mmslib.pdu.RetrieveConf
import com.android.messaging.testutil.installTestFactory
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class MmsUtilsReceivedPduTest {

    private val contentResolver = mockk<ContentResolver>(relaxed = true)
    private val context = mockk<Context>(relaxed = true)
    private val mmsConfig = mockk<MmsConfig>(relaxed = true)
    private val persister = mockk<PduPersister>(relaxed = true)

    @Before
    fun setUp() {
        every { context.contentResolver } returns contentResolver
        installTestFactory(context = context)
        mockkStatic(MmsConfig::class, PduPersister::class)
        every { MmsConfig.get(SUB_ID) } returns mmsConfig
        every { PduPersister.getPduPersister(context) } returns persister
    }

    @After
    fun tearDown() {
        unmockkStatic(MmsConfig::class, PduPersister::class)
        FactoryTestAccess.reset()
    }

    @Test
    fun processReceivedPdu_nullPushData_returnsNullWithoutCrash() {
        every { mmsConfig.supportMmsContentDisposition } returns true

        assertNull(MmsUtils.processReceivedPdu(context, null, SUB_ID, SELF_NUMBER))
    }

    @Test
    fun processReceivedPdu_notificationWithEmptyContentLocation_returnsNullWithoutCrash() {
        every { mmsConfig.supportMmsContentDisposition } returns true
        every { mmsConfig.transIdEnabled } returns true
        val pushData = byteArrayOf(
            0x8C.toByte(), 0x82.toByte(),
            0x8D.toByte(), 0x92.toByte(),
            0x98.toByte(), 't'.code.toByte(), 'x'.code.toByte(), 0x00,
            0x8A.toByte(), 0x80.toByte(),
            0x8E.toByte(), 0x01, 0x0A,
            0x88.toByte(), 0x03, 0x81.toByte(), 0x01, 0x3C,
            0x83.toByte(), 0x00,
        )

        assertNull(MmsUtils.processReceivedPdu(context, pushData, SUB_ID, SELF_NUMBER))
    }

    @Test
    fun insertDownloadedMessageAndSendResponse_nullInboxUri_returnsNoRetryWithoutNpe() {
        val retrieveConf = RetrieveConf().apply {
            retrieveStatus = PduHeaders.RETRIEVE_STATUS_OK
            transactionId = "tx-2".toByteArray()
        }
        every { persister.persist(any(), any(), any(), any(), any()) } throws MmsException("fail")

        val result = MmsUtils.insertDownloadedMessageAndSendResponse(
            context,
            Uri.parse("content://mms/1"),
            SUB_ID,
            SELF_NUMBER,
            "tx-2",
            null,
            false,
            1_700_000_000L,
            1_700_100_000L,
            retrieveConf,
        )

        assertEquals(MmsUtils.MMS_REQUEST_NO_RETRY, result.status)
        assertEquals(PduHeaders.RETRIEVE_STATUS_OK, result.rawStatus)
        assertNull(result.uri)
    }

    private companion object {
        private const val SUB_ID = 1
        private const val SELF_NUMBER = "+15555550101"
    }
}

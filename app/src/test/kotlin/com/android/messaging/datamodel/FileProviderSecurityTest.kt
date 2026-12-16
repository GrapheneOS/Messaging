package com.android.messaging.datamodel

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import com.android.messaging.FactoryTestAccess
import com.android.messaging.testutil.installTestFactory
import io.mockk.unmockkAll
import java.io.File
import java.io.FileNotFoundException
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment

@RunWith(RobolectricTestRunner::class)
class FileProviderSecurityTest {

    private lateinit var context: Context

    @Before
    fun setUp() {
        context = RuntimeEnvironment.getApplication().applicationContext
        installTestFactory(context = context)
    }

    @After
    fun tearDown() {
        unmockkAll()
        FactoryTestAccess.reset()
    }

    @Test
    fun isValidFileId_acceptsNonEmptyAsciiDigitsOnly() {
        assertTrue(FileProvider.isValidFileId("0"))
        assertTrue(FileProvider.isValidFileId("12345"))
        assertTrue(FileProvider.isValidFileId("/12345"))

        assertFalse(FileProvider.isValidFileId(null))
        assertFalse(FileProvider.isValidFileId(""))
        assertFalse(FileProvider.isValidFileId("/"))
        assertFalse(FileProvider.isValidFileId("12a"))
        assertFalse(FileProvider.isValidFileId("/../123"))
        assertFalse(FileProvider.isValidFileId("\u0661\u0662\u0663"))
    }

    @Test
    fun isValidFileExtension_rejectsPathSeparatorsAndDots() {
        assertTrue(FileProvider.isValidFileExtension("jpg"))
        assertTrue(FileProvider.isValidFileExtension("3gp"))
        assertTrue(FileProvider.isValidFileExtension("tar_gz"))
        assertTrue(FileProvider.isValidFileExtension("audio-1"))
        assertTrue(FileProvider.isValidFileExtension("c++"))

        assertFalse(FileProvider.isValidFileExtension(null))
        assertFalse(FileProvider.isValidFileExtension(""))
        assertFalse(FileProvider.isValidFileExtension("."))
        assertFalse(FileProvider.isValidFileExtension(".."))
        assertFalse(FileProvider.isValidFileExtension("jpg.bak"))
        assertFalse(FileProvider.isValidFileExtension("/../../../databases/bugle_db"))
        assertFalse(FileProvider.isValidFileExtension("a\\b"))
    }

    @Test
    fun hasValidFileExtension_validatesQueryParameter() {
        assertTrue(
            FileProvider.hasValidFileExtension(
                Uri.parse("content://${MediaScratchFileProvider.AUTHORITY}/12345"),
            ),
        )
        assertTrue(
            FileProvider.hasValidFileExtension(
                Uri.parse("content://${MediaScratchFileProvider.AUTHORITY}/12345?ext=jpg"),
            ),
        )

        assertFalse(FileProvider.hasValidFileExtension(null))
        assertFalse(FileProvider.hasValidFileExtension(Uri.fromParts("content", "12345", null)))
        assertFalse(
            FileProvider.hasValidFileExtension(
                Uri.parse("content://${MediaScratchFileProvider.AUTHORITY}/12345?ext="),
            ),
        )
        assertFalse(
            FileProvider.hasValidFileExtension(
                Uri.parse("content://${MediaScratchFileProvider.AUTHORITY}/12345?ext=jpg&ext=png"),
            ),
        )
        assertFalse(
            FileProvider.hasValidFileExtension(
                Uri.parse(
                    "content://${MediaScratchFileProvider.AUTHORITY}/12345" +
                        "?ext=/../../../databases/bugle_db",
                ),
            ),
        )
    }

    @Test
    fun mediaScratchFileProvider_rejectsTraversalAndHandlesOpenAndDelete() {
        val provider = Robolectric.setupContentProvider(
            MediaScratchFileProvider::class.java,
            MediaScratchFileProvider.AUTHORITY,
        )

        val validUri = MediaScratchFileProvider.buildMediaScratchSpaceUri("jpg")
        val validFile = MediaScratchFileProvider.getFileFromUri(validUri)
        assertNotNull(validFile)
        assertTrue(MediaScratchFileProvider.isMediaScratchSpaceUri(validUri))

        provider.openFile(validUri, "w")?.close()
        provider.openFile(validUri, "r")?.close()

        MediaScratchFileProvider.addUriToDisplayNameEntry(validUri, "photo.jpg")
        provider.query(validUri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
            ?.use { cursor ->
                assertTrue(cursor.moveToFirst())
                assertEquals("photo.jpg", cursor.getString(0))
            } ?: error("Expected cursor for valid scratch URI")

        val noExtUri = MediaScratchFileProvider.buildMediaScratchSpaceUri(null)
        assertTrue(MediaScratchFileProvider.isMediaScratchSpaceUri(noExtUri))
        assertNotNull(MediaScratchFileProvider.getFileFromUri(noExtUri))
        assertEquals(1, provider.delete(validUri, null, null))
        assertEquals(1, provider.delete(noExtUri, null, null))

        val traversalUri = Uri.parse(
            "content://${MediaScratchFileProvider.AUTHORITY}/12345" +
                "?ext=/../../../databases/bugle_db",
        )
        val dotExtUri = Uri.parse("content://${MediaScratchFileProvider.AUTHORITY}/12345?ext=..")
        val opaqueUri = Uri.fromParts(
            "content",
            "${MediaScratchFileProvider.AUTHORITY}/12345",
            null,
        )

        assertFalse(MediaScratchFileProvider.isMediaScratchSpaceUri(traversalUri))
        assertFalse(MediaScratchFileProvider.isMediaScratchSpaceUri(dotExtUri))
        assertFalse(MediaScratchFileProvider.isMediaScratchSpaceUri(opaqueUri))
        assertNull(MediaScratchFileProvider.getFileFromUri(traversalUri))
        assertNull(MediaScratchFileProvider.getFileFromUri(dotExtUri))
        assertNull(
            provider.query(
                traversalUri,
                arrayOf(OpenableColumns.DISPLAY_NAME),
                null,
                null,
                null,
            ),
        )
        assertThrows(FileNotFoundException::class.java) {
            provider.openFile(traversalUri, "r")
        }
        assertThrows(FileNotFoundException::class.java) {
            provider.openFile(opaqueUri, "r")
        }
        assertEquals(0, provider.delete(traversalUri, null, null))
        assertEquals(0, provider.delete(opaqueUri, null, null))
    }

    @Test
    fun mmsFileProvider_validatesPathsWithoutNpe() {
        val provider = Robolectric.setupContentProvider(
            MmsFileProvider::class.java,
            MmsFileProvider.AUTHORITY,
        )

        val validUri = MmsFileProvider.buildRawMmsUri()
        assertNotNull(MmsFileProvider.getFile(validUri))
        provider.openFile(validUri, "r")?.close()
        assertEquals(1, provider.delete(validUri, null, null))

        val invalidUri = Uri.parse("content://${MmsFileProvider.AUTHORITY}/../databases/bugle_db")
        assertNull(MmsFileProvider.getFile(null))
        assertNull(MmsFileProvider.getFile(invalidUri))
        assertThrows(FileNotFoundException::class.java) {
            provider.openFile(invalidUri, "r")
        }
        assertEquals(0, provider.delete(invalidUri, null, null))
    }

    @Test
    fun notificationImageProvider_rejectsExtensionTraversalAndInvalidIds() {
        val provider = Robolectric.setupContentProvider(
            NotificationImageProvider::class.java,
            "${context.packageName}.datamodel.NotificationImageProvider",
        )

        val validUri = NotificationImageProvider.buildNotificationImageUri("7")
        assertNotNull(validUri)
        assertTrue(NotificationImageProvider.isNotificationImageUri(validUri))
        val file = NotificationImageProvider.getFileFromUri(validUri)!!
        file.writeBytes(byteArrayOf(1, 2, 3))
        provider.openFile(validUri!!, "r")?.close()
        assertEquals(1, provider.delete(validUri, null, null))

        val authority = "${context.packageName}.datamodel.NotificationImageProvider"
        val traversalUri = Uri.parse(
            "content://$authority/7?ext=/../../../databases/bugle_db",
        )
        val dotExtUri = Uri.parse("content://$authority/7?ext=..")

        assertFalse(NotificationImageProvider.isNotificationImageUri(traversalUri))
        assertFalse(NotificationImageProvider.isNotificationImageUri(dotExtUri))
        assertNull(NotificationImageProvider.getFileFromUri(traversalUri))
        assertNull(NotificationImageProvider.getFileFromUri(dotExtUri))
        assertNull(NotificationImageProvider.getFileFromUri(null))
        assertThrows(FileNotFoundException::class.java) {
            provider.openFile(traversalUri, "r")
        }
        assertEquals(0, provider.delete(traversalUri, null, null))
    }

    @Test
    fun fileProvider_whenGetFileReturnsNull_throwsFileNotFoundAndReturnsZeroOnDelete() {
        val nullFileProvider = object : FileProvider() {
            override fun getFile(path: String?, extension: String?): File? = null
        }
        val uri = Uri.parse("content://${MediaScratchFileProvider.AUTHORITY}/12345?ext=jpg")

        val opaqueUri = Uri.fromParts("content", "12345", null)

        assertThrows(FileNotFoundException::class.java) {
            nullFileProvider.openFile(uri, "r")
        }
        assertEquals(0, nullFileProvider.delete(uri, null, null))
        assertEquals(0, nullFileProvider.delete(opaqueUri, null, null))
        assertThrows(FileNotFoundException::class.java) {
            nullFileProvider.openFile(opaqueUri, "r")
        }
    }
}

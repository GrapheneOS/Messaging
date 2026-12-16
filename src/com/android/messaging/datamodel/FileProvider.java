/*
 * Copyright (C) 2015 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.messaging.datamodel;

import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Random;

/**
 * A very simple content provider that can serve files.
 */
public abstract class FileProvider extends ContentProvider {
    // Object to generate random id for temp images.
    private static final Random RANDOM_ID = new Random();

    abstract File getFile(final String path, final String extension);

    private static final String FILE_EXTENSION_PARAM_KEY = "ext";

    /**
     * Check if filename conforms to requirement for our provider
     * @param fileId filename (optionally starting with path character
     * @return true if filename consists only of non-empty ASCII digits
     */
    protected static boolean isValidFileId(final String fileId) {
        if (TextUtils.isEmpty(fileId)) {
            return false;
        }
        // Ignore initial "/"
        final int start = fileId.startsWith("/") ? 1 : 0;
        if (start == fileId.length()) {
            return false;
        }
        for (int index = start; index < fileId.length(); index++) {
            final char c = fileId.charAt(index);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    protected static boolean isValidFileExtension(final String extension) {
        if (TextUtils.isEmpty(extension)) {
            return false;
        }
        for (int index = 0; index < extension.length(); index++) {
            final char c = extension.charAt(index);
            final boolean isAlphaNumeric =
                    (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
            if (!isAlphaNumeric && c != '_' && c != '-' && c != '+') {
                return false;
            }
        }
        return true;
    }

    protected static boolean hasValidFileExtension(final Uri uri) {
        if (uri == null || !uri.isHierarchical()) {
            return false;
        }
        final List<String> extensions = uri.getQueryParameters(FILE_EXTENSION_PARAM_KEY);
        if (extensions.isEmpty()) {
            return true;
        }
        return extensions.size() == 1 && isValidFileExtension(extensions.get(0));
    }

    /**
     * Create a temp file (to allow writing to that one particular file)
     * @param file the file to create
     * @return true if file successfully created
     */
    protected static boolean ensureFileExists(final File file) {
        try {
            final File parentDir = file.getParentFile();
            if (parentDir.exists() || parentDir.mkdirs()) {
                return file.createNewFile();
            }
        } catch (final IOException e) {
            // fail on exceptions creating the file
        }
        return false;
    }

    /**
     * Build uri for a new temporary file (creating file)
     * @param authority authority with which to populate uri
     * @param extension optional file extension
     * @return unique uri that can be used to write temporary files
     */
    protected static Uri buildFileUri(final String authority, final String extension) {
        return buildFileUri(authority, extension,
                String.valueOf(Math.abs(RANDOM_ID.nextLong())));
    }

    /**
     * Build uri for a file with a caller-chosen id, so that the same logical content maps to the
     * same file on every call. The id must satisfy {@link #isValidFileId}.
     * @param authority authority with which to populate uri
     * @param extension optional file extension
     * @param fileId the file id to use
     * @return uri naming that file
     */
    protected static Uri buildFileUri(final String authority, final String extension,
            final String fileId) {
        final Uri.Builder builder = (new Uri.Builder()).authority(authority).scheme(
                ContentResolver.SCHEME_CONTENT);
        builder.appendPath(fileId);
        if (!TextUtils.isEmpty(extension)) {
            builder.appendQueryParameter(FILE_EXTENSION_PARAM_KEY, extension);
        }
        return builder.build();
    }

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public int delete(final Uri uri, final String selection, final String[] selectionArgs) {
        final String fileId = uri != null ? uri.getPath() : null;
        if (isValidFileId(fileId) && hasValidFileExtension(uri)) {
            final File file = getFile(fileId, getExtensionFromUri(uri));
            return file != null && file.delete() ? 1 : 0;
        }
        return 0;
    }

    @Override
    public ParcelFileDescriptor openFile(final Uri uri, final String fileMode)
            throws FileNotFoundException {
        final String fileId = uri != null ? uri.getPath() : null;
        if (isValidFileId(fileId) && hasValidFileExtension(uri)) {
            final File file = getFile(fileId, getExtensionFromUri(uri));
            if (file == null) {
                throw new FileNotFoundException("Invalid file path: " + uri);
            }
            final int mode =
                    (TextUtils.equals(fileMode, "r") ? ParcelFileDescriptor.MODE_READ_ONLY :
                        ParcelFileDescriptor.MODE_WRITE_ONLY | ParcelFileDescriptor.MODE_TRUNCATE);
            return ParcelFileDescriptor.open(file, mode);
        }
        throw new FileNotFoundException("Invalid file URI: " + uri);
    }

    protected static String getExtensionFromUri(final Uri uri) {
        if (uri == null || !uri.isHierarchical()) {
            return null;
        }
        return uri.getQueryParameter(FILE_EXTENSION_PARAM_KEY);
    }

    @Override
    public Cursor query(final Uri uri, final String[] projection, final String selection,
            final String[] selectionArgs, final String sortOrder) {
        // Don't support queries.
        return null;
    }

    @Override
    public Uri insert(final Uri uri, final ContentValues values) {
        // Don't support inserts.
        return null;
    }

    @Override
    public int update(final Uri uri, final ContentValues values, final String selection,
            final String[] selectionArgs) {
        // Don't support updates.
        return 0;
    }

    @Override
    public String getType(final Uri uri) {
        // No need for mime types.
        return null;
    }
}

package com.app.innochat.utils;


import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Utility class for image processing
 */
public class ImageUtils {

    private static final String TAG = "ImageUtils";

    /**
     * Resizes a bitmap to a specified max width or height while maintaining aspect ratio
     * @param bitmap The bitmap to resize
     * @param maxSize The maximum size (width or height) for the resulting bitmap
     * @return A resized bitmap
     */
    public static Bitmap getResizedBitmap(Bitmap bitmap, int maxSize) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();

        float bitmapRatio = (float) width / (float) height;

        if (bitmapRatio > 1) {
            // Width is greater than height
            width = maxSize;
            height = (int) (width / bitmapRatio);
        } else {
            // Height is greater than width
            height = maxSize;
            width = (int) (height * bitmapRatio);
        }

        return Bitmap.createScaledBitmap(bitmap, width, height, true);
    }

    /**
     * Compresses a bitmap and saves it to a file
     * @param bitmap The bitmap to compress
     * @param file The file to save to
     * @param quality The JPEG quality (0-100)
     * @return true if successful, false otherwise
     */
    public static boolean compressAndSaveBitmap(Bitmap bitmap, File file, int quality) {
        try (FileOutputStream out = new FileOutputStream(file)) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, quality, out);
            return true;
        } catch (IOException e) {
            Log.e(TAG, "Error saving bitmap", e);
            return false;
        }
    }

    /**
     * Rotates an image if needed based on EXIF orientation
     * @param imageFilePath Path to the image file
     * @return Rotated bitmap or null if failed
     */
    public static Bitmap rotateBitmapIfNeeded(String imageFilePath) {
        try {
            BitmapFactory.Options bounds = new BitmapFactory.Options();
            bounds.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(imageFilePath, bounds);

            BitmapFactory.Options opts = new BitmapFactory.Options();
            Bitmap bitmap = BitmapFactory.decodeFile(imageFilePath, opts);

            ExifInterface exif = new ExifInterface(imageFilePath);
            int orientation = exif.getAttributeInt(
                    ExifInterface.TAG_ORIENTATION,
                    ExifInterface.ORIENTATION_NORMAL);

            int rotationAngle = 0;
            switch (orientation) {
                case ExifInterface.ORIENTATION_ROTATE_90:
                    rotationAngle = 90;
                    break;
                case ExifInterface.ORIENTATION_ROTATE_180:
                    rotationAngle = 180;
                    break;
                case ExifInterface.ORIENTATION_ROTATE_270:
                    rotationAngle = 270;
                    break;
            }

            if (rotationAngle != 0) {
                Matrix matrix = new Matrix();
                matrix.postRotate(rotationAngle);
                bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            }

            return bitmap;
        } catch (IOException e) {
            Log.e(TAG, "Error rotating bitmap", e);
            return null;
        }
    }
}


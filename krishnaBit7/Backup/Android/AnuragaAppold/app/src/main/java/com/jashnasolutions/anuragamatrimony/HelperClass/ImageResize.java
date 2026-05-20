package com.jashnasolutions.anuragamatrimony.HelperClass;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.util.Log;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;

public class ImageResize {
    static Bitmap bmpPic;

    public static String resizeAndCompressImageBeforeSend(Context context, String filePath, String fileName){
        final int MAX_IMAGE_SIZE = 700 * 1024;
        final BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
//        options.inSampleSize = 1;
        BitmapFactory.decodeFile(filePath,options);

        options.inSampleSize = calculateInSampleSize(options, 450, 700);
        options.inJustDecodeBounds = false;
        options.inPreferredConfig= Bitmap.Config.ARGB_8888;

        Bitmap bmpPic = BitmapFactory.decodeFile(filePath,options);

//        Bitmap bmpPic = getResizedBitmap(bmpPic1,650 , 500);


        int compressQuality = 100; // quality decreasing by 5 every loop.
        int streamLength;
//        do{
//            ByteArrayOutputStream bmpStream = new ByteArrayOutputStream();
//            Log.d("compressBitmap", "Quality: " + compressQuality);
//            bmpPic.compress(Bitmap.CompressFormat.JPEG, compressQuality, bmpStream);
//            byte[] bmpPicByteArray = bmpStream.toByteArray();
//            streamLength = bmpPicByteArray.length;
//            compressQuality -= 2;
//            Log.d("compressBitmap", "Size: " + streamLength/1024+" kb");
//        }while (streamLength >= MAX_IMAGE_SIZE);

        try {
            //save the resized and compressed file to disk cache
            Log.d("compressBitmap","cacheDir: "+context.getCacheDir());
            FileOutputStream bmpFile = new FileOutputStream(context.getCacheDir()+fileName);
            BufferedOutputStream bos = new BufferedOutputStream(bmpFile);
            bmpPic.compress(Bitmap.CompressFormat.JPEG, 95, bos);
            bmpFile.flush();
            bmpFile.close();
        } catch (Exception e) {
            Log.e("compressBitmap", "Error on saving file");
        }
        //return the path of resized and compressed file
        return  context.getCacheDir()+fileName;
    }

    public static String resizeAndCompressImageBeforeSend1(Context context, String filePath, String fileName, int h , int w){
        final int MAX_IMAGE_SIZE = 500 * 724;
        final BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        BitmapFactory.decodeFile(filePath,options);

//        options.inSampleSize = calculateInSampleSize(options, w, h);
        options.inJustDecodeBounds = false;
        options.inPreferredConfig= Bitmap.Config.ARGB_8888;

        Bitmap bmpPic1 = BitmapFactory.decodeFile(filePath,options);
        if(w >= 450){
             bmpPic = getResizedBitmap(bmpPic1,620 , 490);
        }else{
             bmpPic = getResizedBitmap(bmpPic1,h , w);
        }


        int compressQuality = 100; // quality decreasing by 5 every loop.
        int streamLength;
//        do{
//            ByteArrayOutputStream bmpStream = new ByteArrayOutputStream();
//            Log.d("compressBitmap", "Quality: " + compressQuality);
//            bmpPic.compress(Bitmap.CompressFormat.JPEG, compressQuality, bmpStream);
//            byte[] bmpPicByteArray = bmpStream.toByteArray();
//            streamLength = bmpPicByteArray.length;
//            compressQuality -= 2;
//            Log.d("compressBitmap", "Size: " + streamLength/1024+" kb");
//        }while (streamLength >= MAX_IMAGE_SIZE);

        try {
            //save the resized and compressed file to disk cache
            Log.d("compressBitmap","cacheDir: "+context.getCacheDir());
            FileOutputStream bmpFile = new FileOutputStream(context.getCacheDir()+fileName);
            BufferedOutputStream bos = new BufferedOutputStream(bmpFile);
            bmpPic.compress(Bitmap.CompressFormat.JPEG, 100, bos);
            bmpFile.flush();
            bmpFile.close();
        } catch (Exception e) {
            Log.e("compressBitmap", "Error on saving file");
        }
        //return the path of resized and compressed file
        return  context.getCacheDir()+fileName;
    }
    public static int calculateInSampleSize(BitmapFactory.Options options, int maxWidth, int maxHeight) {
        int height = options.outHeight;
        int width = options.outWidth;
        int inSampleSize = 1;
        while (height > maxHeight || width > maxWidth) {
            height /= 2;
            width /= 2;
            inSampleSize *= 2;
        }
        return inSampleSize;
    }

    public static Bitmap getResizedBitmap(Bitmap bm, int newHeight, int newWidth)
    {
        int width = bm.getWidth();
        int height = bm.getHeight();
        float scaleWidth = ((float) newWidth) / width;
        float scaleHeight = ((float) newHeight) / height;
        // create a matrix for the manipulation
        Matrix matrix = new Matrix();
        // resize the bit map
        matrix.postScale(scaleWidth, scaleHeight);
        // recreate the new Bitmap
        Bitmap resizedBitmap = Bitmap.createBitmap(bm, 0, 0, width, height, matrix, false);
        return resizedBitmap;
    }
    public static int calculateInSampleSize1(BitmapFactory.Options options, int maxWidth, int maxHeight) {
        int height = options.outHeight;
        int width = options.outWidth;
        int inSampleSize = 1;
        while (height > maxHeight || width > maxWidth) {
            height /= 3;
            width /= 3;
            inSampleSize *= 2;
        }
        return inSampleSize;
    }

//    public static int calculateInSampleSize(BitmapFactory.Options options, int reqWidth, int reqHeight) {
//        String debugTag = "MemoryInformation";
//        // Image nin islenmeden onceki genislik ve yuksekligi
//        final int height = options.outHeight;
//        final int width = options.outWidth;
//        Log.d(debugTag,"image height: "+height+ "---image width: "+ width);
//        int inSampleSize = 1;
//
//        if (height > reqHeight || width > reqWidth) {
//
//            final int halfHeight = height / 2;
//            final int halfWidth = width / 2;
//
//            // Calculate the largest inSampleSize value that is a power of 2 and keeps both
//            // height and width larger than the requested height and width.
//            while ((halfHeight / inSampleSize) > reqHeight && (halfWidth / inSampleSize) > reqWidth) {
//                inSampleSize *= 2;
//            }
//        }
//        Log.d(debugTag,"inSampleSize: "+inSampleSize);
//        return inSampleSize;
//    }
}

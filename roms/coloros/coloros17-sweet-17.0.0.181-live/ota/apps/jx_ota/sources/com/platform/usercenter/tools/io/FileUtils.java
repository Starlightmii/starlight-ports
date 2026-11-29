package com.platform.usercenter.tools.io;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import android.text.TextUtils;
import androidx.view.e;
import com.platform.usercenter.tools.log.UCLogUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
public class FileUtils {
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final String TAG = "FileUtils";

    private FileUtils() {
        throw new IllegalArgumentException();
    }

    public static String basename(String str) {
        int i9;
        if (str == null) {
            return str;
        }
        int iLastIndexOf = str.lastIndexOf(47);
        return (iLastIndexOf == -1 || (i9 = iLastIndexOf + 1) >= str.length()) ? str : str.substring(i9);
    }

    public static byte[] bmpToByteArray(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            try {
                byteArrayOutputStream.close();
            } catch (Exception e3) {
                UCLogUtil.e(TAG, e3);
            }
            return byteArray;
        } finally {
            bitmap.recycle();
        }
    }

    public static void cleanFilesInDir(File file, String str) {
        if (file == null || !file.exists() || file.isFile() || TextUtils.isEmpty(str)) {
            return;
        }
        for (File file2 : file.listFiles()) {
            if (file2.isFile()) {
                String name = file2.getName();
                if (!TextUtils.isEmpty(name) && !str.equals(name)) {
                    file2.delete();
                }
            }
        }
    }

    public static String convertStreamToString(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line + "\n");
                } catch (IOException e3) {
                    UCLogUtil.e(TAG, e3);
                }
            } catch (Throwable th) {
                Closeables.close(inputStream, false);
                throw th;
            }
        }
        Closeables.close(inputStream, false);
        return sb2.toString();
    }

    public static boolean copy(String str, String str2, boolean z10) {
        File file = new File(str);
        if (!file.isFile()) {
            return false;
        }
        File file2 = new File(str2);
        if (file2.exists()) {
            if (!z10) {
                return true;
            }
            file2.delete();
        }
        if (!makeSureFileExist(file2)) {
            return false;
        }
        try {
            copyFile(file, file2);
            return true;
        } catch (IOException e3) {
            UCLogUtil.e(TAG, e3);
            return false;
        }
    }

    public static void copyFile(File file, File file2) throws IOException {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i9 = bufferedInputStream.read(bArr);
                        if (i9 == -1) {
                            bufferedOutputStream.flush();
                            bufferedOutputStream.close();
                            bufferedInputStream.close();
                            return;
                        }
                        bufferedOutputStream.write(bArr, 0, i9);
                        try {
                            bufferedInputStream.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                bufferedInputStream.close();
                throw th4;
            }
        } catch (Exception e3) {
            UCLogUtil.e(TAG, e3);
        }
    }

    public static void copyStream(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream == null || outputStream == null) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (true) {
            int i9 = inputStream.read(bArr);
            if (i9 == -1) {
                outputStream.flush();
                return;
            }
            outputStream.write(bArr, 0, i9);
        }
    }

    public static void deleteDir(File file) {
        File[] fileArrListFiles;
        if (file.isFile()) {
            file.delete();
            return;
        }
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            deleteDir(file2);
        }
        file.delete();
    }

    public static boolean fileExists(String str) {
        return str != null && new File(str).isFile();
    }

    public static File getExternalCacheDir(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            return externalCacheDir;
        }
        return new File(Environment.getExternalStorageDirectory().getPath() + ("/Android/data/" + context.getPackageName() + "/cache"));
    }

    public static long getFileLength(File file) {
        if (file != null && file.exists() && file.isFile()) {
            return file.length();
        }
        return 0L;
    }

    public static String getFileMD5(File file) {
        FileInputStream fileInputStream;
        byte[] bArr = new byte[Segment.SHARE_MINIMUM];
        try {
            fileInputStream = new FileInputStream(file);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                while (true) {
                    int i9 = fileInputStream.read(bArr);
                    if (i9 <= 0) {
                        fileInputStream.close();
                        return toHexString(messageDigest.digest());
                    }
                    messageDigest.update(bArr, 0, i9);
                }
            } catch (Exception e3) {
                e = e3;
                UCLogUtil.e(TAG, e);
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e10) {
                        UCLogUtil.e(TAG, e10);
                    }
                }
                return null;
            } catch (OutOfMemoryError e11) {
                e = e11;
                UCLogUtil.e(TAG, e.getMessage());
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e12) {
                        UCLogUtil.e(TAG, e12);
                    }
                }
                return null;
            }
        } catch (Exception e13) {
            e = e13;
            fileInputStream = null;
        } catch (OutOfMemoryError e14) {
            e = e14;
            fileInputStream = null;
        }
    }

    public static String getLegalFileName(String str) {
        String strReplaceAll = str.replaceAll("[?*|<>:\\/\"]+", "_");
        return strReplaceAll != null ? strReplaceAll.replace("&", "_") : strReplaceAll;
    }

    public static final byte[] input2byte(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i9 = inputStream.read(bArr, 0, 4096);
            if (i9 <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i9);
        }
    }

    public static boolean isFileExists(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.isFile();
    }

    public static boolean makeSureDirectoryExists(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        if (!file.isDirectory() && !file.mkdirs()) {
            UCLogUtil.i(TAG, "Failed to make directory:" + file.getAbsolutePath());
        }
        return file.isDirectory();
    }

    public static boolean makeSureFileDelete(String str) {
        return str != null && makeSureFileDelete(new File(str));
    }

    public static boolean makeSureFileExist(String str) {
        return str != null && makeSureFileExist(new File(str));
    }

    public static Bitmap readCompressBitmapIfOversized(String str, int i9) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int i10 = options.outWidth * options.outHeight;
        if (i10 <= i9) {
            return null;
        }
        options.inSampleSize = (int) Math.ceil(Math.sqrt(((double) i10) / ((double) i9)));
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    public static String readStringFromAssert(Context context, String str) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open(str), StandardCharsets.UTF_8));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return sb2.toString();
            }
            sb2.append(line);
        }
    }

    public static String readStringFromFile(String str) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(new File(str));
        String strConvertStreamToString = convertStreamToString(fileInputStream);
        Closeables.close(fileInputStream, true);
        return strConvertStreamToString;
    }

    public static boolean saveFile(Bitmap bitmap, String str, int i9) throws IOException {
        boolean zCompress = false;
        if (bitmap != null && str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            File parentFile = file.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdir();
            }
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                if (i9 < 0 || i9 > 100) {
                    i9 = 80;
                }
                try {
                    zCompress = bitmap.compress(Bitmap.CompressFormat.PNG, i9, bufferedOutputStream);
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                } catch (Throwable th) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception e3) {
                UCLogUtil.e(TAG, e3);
            }
        }
        return zCompress;
    }

    public static void saveToFile(File file, InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4096];
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                while (true) {
                    try {
                        int i9 = bufferedInputStream.read(bArr);
                        if (i9 == -1) {
                            fileOutputStream.close();
                            bufferedInputStream.close();
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i9);
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                bufferedInputStream.close();
                throw th4;
            }
        } catch (Exception e3) {
            UCLogUtil.e(TAG, e3);
        }
    }

    public static String toHexString(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (int i9 = 0; i9 < bArr.length; i9++) {
            char[] cArr = HEX_DIGITS;
            sb2.append(cArr[(bArr[i9] & 240) >>> 4]);
            sb2.append(cArr[bArr[i9] & 15]);
        }
        return sb2.toString();
    }

    public static String urlToCacheLocalPath(Context context, String str) {
        String strUrlToNormalBaseName;
        if (str == null || (strUrlToNormalBaseName = urlToNormalBaseName(str)) == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getExternalCacheDir(context));
        return e.p(sb2, File.separator, strUrlToNormalBaseName);
    }

    public static String urlToNormalBaseName(String str) {
        return getLegalFileName(basename(str));
    }

    public static void writeFile(InputStream inputStream, File file) throws IOException {
        if (inputStream == null || file == null) {
            return;
        }
        saveToFile(file, inputStream);
    }

    public static boolean writeToFile(InputStream inputStream, String str) {
        boolean z10 = false;
        if (inputStream == null || str == null) {
            return z10;
        }
        z10 = true;
        try {
            writeFile(inputStream, str);
            return z10;
        } catch (IOException e3) {
            UCLogUtil.e(TAG, e3);
            return z10;
        } finally {
            try {
                Closeables.close(inputStream, z10);
            } catch (IOException e10) {
                UCLogUtil.e(TAG, e10);
            }
        }
    }

    public static boolean makeSureFileDelete(File file) {
        if (file == null) {
            return false;
        }
        if (file.isFile()) {
            file.delete();
        }
        return !file.isFile();
    }

    public static boolean makeSureFileExist(File file) {
        if (file == null) {
            return false;
        }
        if (!file.isFile()) {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.isDirectory()) {
                parentFile.mkdirs();
            }
            try {
                file.createNewFile();
            } catch (IOException e3) {
                UCLogUtil.e(TAG, e3);
            }
        }
        return file.isFile();
    }

    public static void writeFile(InputStream inputStream, String str) throws IOException {
        if (inputStream == null || str == null) {
            return;
        }
        writeFile(inputStream, new File(str));
    }

    public static boolean copy(String str, String str2) {
        File file = new File(str);
        if (!file.isFile()) {
            return false;
        }
        File file2 = new File(str2);
        if (file2.exists()) {
            return true;
        }
        if (!makeSureFileExist(file2)) {
            return false;
        }
        try {
            copyFile(file, file2);
            return true;
        } catch (IOException e3) {
            UCLogUtil.e(TAG, e3);
            return false;
        }
    }
}

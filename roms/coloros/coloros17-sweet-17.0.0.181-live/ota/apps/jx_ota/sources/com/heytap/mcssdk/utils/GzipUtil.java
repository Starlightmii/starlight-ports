package com.heytap.mcssdk.utils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class GzipUtil {
    private static final int IO_BUF_SIZE = 1024;

    /* JADX WARN: Code duplicated, block: B:35:0x0064 A[Catch: IOException -> 0x0068, TryCatch #1 {IOException -> 0x0068, blocks: (B:33:0x005f, B:35:0x0064, B:38:0x006a), top: B:45:0x005f }] */
    public static byte[] compress(String str) throws Throwable {
        Throwable th;
        GZIPOutputStream gZIPOutputStream;
        IOException e3;
        if (str == null || str.length() == 0) {
            return "".getBytes();
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        OutputStream outputStream = null;
        try {
            try {
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i9 = byteArrayInputStream.read(bArr);
                            if (i9 <= 0) {
                                break;
                            }
                            gZIPOutputStream.write(bArr, 0, i9);
                            gZIPOutputStream.flush();
                        }
                        byteArrayInputStream.close();
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                    } catch (IOException e10) {
                        e3 = e10;
                        LogUtil.e(e3);
                        byteArrayInputStream.close();
                        if (gZIPOutputStream != null) {
                            gZIPOutputStream.close();
                        }
                        byteArrayOutputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        byteArrayInputStream.close();
                        if (0 != 0) {
                            outputStream.close();
                        }
                        byteArrayOutputStream.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                    throw th;
                }
            } catch (IOException e12) {
                gZIPOutputStream = null;
                e3 = e12;
            } catch (Throwable th3) {
                th = th3;
                byteArrayInputStream.close();
                if (0 != 0) {
                    outputStream.close();
                }
                byteArrayOutputStream.close();
                throw th;
            }
        } catch (IOException e13) {
            e13.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static String uncompress(byte[] bArr) throws Throwable {
        GZIPInputStream gZIPInputStream;
        IOException e3;
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream2 = null;
        try {
            try {
                try {
                    gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                    try {
                        byte[] bArr2 = new byte[1024];
                        while (true) {
                            int i9 = gZIPInputStream.read(bArr2);
                            if (i9 <= 0) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, i9);
                            byteArrayOutputStream.flush();
                        }
                        gZIPInputStream.close();
                        byteArrayInputStream.close();
                        byteArrayOutputStream.close();
                    } catch (IOException e10) {
                        e3 = e10;
                        LogUtil.e(e3);
                        if (gZIPInputStream != null) {
                            gZIPInputStream.close();
                        }
                        byteArrayInputStream.close();
                        byteArrayOutputStream.close();
                    }
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            } catch (IOException e12) {
                gZIPInputStream = null;
                e3 = e12;
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    try {
                        gZIPInputStream2.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                        throw th;
                    }
                }
                byteArrayInputStream.close();
                byteArrayOutputStream.close();
                throw th;
            }
            return byteArrayOutputStream.toString();
        } catch (Throwable th2) {
            th = th2;
        }
    }
}

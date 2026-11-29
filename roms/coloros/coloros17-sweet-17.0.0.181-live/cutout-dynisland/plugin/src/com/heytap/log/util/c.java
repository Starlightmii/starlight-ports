package com.heytap.log.util;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.zip.GZIPInputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static SQLiteDatabase a = null;
    public static String b = null;
    public static final String[] c = {null, null, null, null, null, null, null, null, null, null, "9.0", "9.5", "10.0", "10.5", null};
    public static final String[] d = {"MemTotal:", "MemFree:", "Buffers:", "Cached:", "Active:", "Inactive:", "Dirty:"};
    public static String e = "";
    public static String f = null;
    public static int g = -1;

    public static String a(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes);
        CharBuffer charBufferAllocate = CharBuffer.allocate(bytes.length);
        while (byteBufferWrap.hasRemaining()) {
            try {
                charBufferAllocate.put((char) byteBufferWrap.get());
            } catch (Exception unused) {
                Charset charset = StandardCharsets.UTF_8;
                CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
                CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
                charsetDecoderNewDecoder.onMalformedInput(codingErrorAction);
                charsetDecoderNewDecoder.onUnmappableCharacter(codingErrorAction);
                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(str.getBytes(charset));
                CharBuffer charBufferAllocate2 = CharBuffer.allocate(str.length());
                charsetDecoderNewDecoder.decode(byteBufferWrap2, charBufferAllocate2, true);
                charsetDecoderNewDecoder.flush(charBufferAllocate2);
                return charBufferAllocate2.flip().toString();
            }
        }
        return str;
    }

    public static String b(int[] iArr, String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strM = m(iArr);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(strM.getBytes());
        SecretKeySpec secretKeySpec = new SecretKeySpec(Base64.decode(strM, 2), "AES");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, secretKeySpec, ivParameterSpec);
        byte[] bArrDoFinal = cipher.doFinal(str.getBytes());
        if (bArrDoFinal == null || bArrDoFinal.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(bArrDoFinal.length * 2);
        for (int i = 0; i < bArrDoFinal.length; i++) {
            sb.append("0123456789abcdef".charAt((bArrDoFinal[i] >> 4) & 15));
            sb.append("0123456789abcdef".charAt(bArrDoFinal[i] & 15));
        }
        return sb.toString();
    }

    public static File c(String str) {
        File file = new File(str);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.io.FileOutputStream] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0046 -> B:48:0x0065). Please report as a decompilation issue!!! */
    public static void d(byte[] bArr, String str) throws Throwable {
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                try {
                    File file = new File((String) str);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    str = new FileOutputStream(new File(((String) str) + "/usetrace.db"));
                    try {
                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(str);
                        try {
                            bufferedOutputStream2.write(bArr);
                            try {
                                bufferedOutputStream2.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                            str.close();
                        } catch (Exception e3) {
                            e = e3;
                            bufferedOutputStream = bufferedOutputStream2;
                            e.printStackTrace();
                            if (bufferedOutputStream != null) {
                                try {
                                    bufferedOutputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            if (str != 0) {
                                str.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            bufferedOutputStream = bufferedOutputStream2;
                            if (bufferedOutputStream != null) {
                                try {
                                    bufferedOutputStream.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                            }
                            if (str == 0) {
                                throw th;
                            }
                            try {
                                str.close();
                                throw th;
                            } catch (IOException e6) {
                                e6.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (Exception e7) {
                        e = e7;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e8) {
                e = e8;
                str = 0;
            } catch (Throwable th3) {
                th = th3;
                str = 0;
            }
        } catch (IOException e9) {
            e9.printStackTrace();
        }
    }

    public static SQLiteDatabase e(String str) {
        b = str;
        if (a == null) {
            synchronized (c.class) {
                a = SQLiteDatabase.openDatabase(b + "/usetrace.db", null, 1);
            }
        }
        return a;
    }

    public static Method f(Class cls, String str, Class[] clsArr) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                try {
                    return cls.getDeclaredMethod(str, clsArr);
                } catch (Exception unused) {
                    return cls.getMethod(str, clsArr);
                }
            } catch (Exception unused2) {
                if (cls.getSuperclass() != null) {
                    return f(cls.getSuperclass(), str, clsArr);
                }
            }
        }
        return null;
    }

    public static String g() {
        if (!d.b.equalsIgnoreCase(TextUtils.isEmpty(f) ? i() : f)) {
            if (!d.d.equalsIgnoreCase(TextUtils.isEmpty(f) ? i() : f)) {
                return d.e.equalsIgnoreCase(TextUtils.isEmpty(f) ? i() : f) ? j() : "UNKNOWN";
            }
        }
        if (TextUtils.isEmpty(e)) {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                Method method = cls.getMethod("get", String.class, String.class);
                String str = (String) method.invoke(cls, "ro.build.version.oplusrom", "0");
                e = str;
                if (str.isEmpty() || e.equals("0")) {
                    e = (String) method.invoke(cls, "ro.build.version." + d.c + "rom", "0");
                }
            } catch (Exception e2) {
                Log.e("DeviceUtil", "getMobileRomVersionOld : " + e2.toString());
            }
        }
        return e;
    }

    public static String h() {
        String string;
        StringBuilder sb = new StringBuilder();
        Context context = a.e;
        StringBuilder sb2 = new StringBuilder();
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || !activeNetworkInfo.isConnected()) {
                sb2.append("disconnected");
                string = sb2.toString();
            } else if (activeNetworkInfo.getType() == 1) {
                sb2.append("wifi");
                string = sb2.toString();
            } else {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                sb2.append(telephonyManager.getNetworkOperatorName());
                sb2.append("_");
                int networkType = telephonyManager.getNetworkType();
                switch (networkType) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        sb2.append("2G");
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                    case 14:
                    case 15:
                        sb2.append("3G");
                        break;
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        sb2.append("4G");
                        break;
                    default:
                        sb2.append("unknown:");
                        sb2.append(networkType);
                        break;
                }
                string = sb2.toString();
            }
        } catch (Throwable unused) {
        }
        sb.append(string);
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a4  */
    public static String i() {
        String str;
        if (!TextUtils.isEmpty(f)) {
            return f;
        }
        String str2 = Build.BRAND;
        if (d.b.equalsIgnoreCase(str2)) {
            str = "";
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                str = (String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.product.brand.sub", "");
            } catch (Exception e2) {
                Log.e("DeviceUtil", "getSubBrand : " + e2.toString());
            }
            if (!d.d.equalsIgnoreCase(str)) {
                str = str2;
            }
        } else if (d.d.equalsIgnoreCase(str2)) {
            str = str2;
        } else {
            str = d.e;
            if (str.equalsIgnoreCase(str2)) {
                str = str2;
            } else {
                try {
                    if (!a.e.getPackageManager().hasSystemFeature("com." + d.f + ".mobilephone")) {
                        str = null;
                    }
                } catch (Throwable th) {
                    Log.e("DeviceUtil", "getPhoneBrand : " + th.toString());
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            str2 = str;
        }
        f = str2;
        return str2;
    }

    public static String j() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.rom.version", "unknown");
        } catch (Exception unused) {
            return "unknown";
        }
    }

    public static boolean k() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) a.f.getSystemService("connectivity");
            if (connectivityManager != null) {
                if (NetworkInfo.State.CONNECTED == connectivityManager.getNetworkInfo(1).getState()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String l(String str) {
        int length = str.length();
        byte[] bytes = str.getBytes();
        int[] iArr = new int[length];
        String strI = "";
        for (int i = 0; i < length; i++) {
            iArr[i] = bytes[i] ^ 17;
            strI = com.heytap.log.a.i(com.heytap.log.a.m(strI), iArr[i], ",");
        }
        return strI;
    }

    public static String m(int[]... iArr) {
        int length = iArr.length;
        int length2 = 0;
        for (int[] iArr2 : iArr) {
            length2 += iArr2.length;
        }
        byte[] bArr = new byte[length2];
        int length3 = 0;
        for (int i = 0; i < length; i++) {
            int[] iArr3 = iArr[i];
            int length4 = iArr3.length;
            byte[] bArr2 = new byte[length4];
            for (int i2 = 0; i2 < length4; i2++) {
                bArr2[i2] = (byte) (iArr3[i2] ^ 17);
            }
            System.arraycopy(bArr2, 0, bArr, length3, iArr[i].length);
            length3 += iArr[i].length;
        }
        return new String(bArr);
    }

    public static byte[] n(byte[] bArr) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            try {
                byte[] bArr2 = new byte[1024];
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    int i = gZIPInputStream.read(bArr2, 0, 1024);
                    if (i == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.flush();
                        gZIPInputStream.close();
                        byteArrayInputStream.close();
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr2, 0, i);
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    gZIPInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            byteArrayInputStream.close();
            throw th4;
        }
    }
}

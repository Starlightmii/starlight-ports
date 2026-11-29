package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class yb implements vg {
    public static volatile ExecutorService a;
    public static final int[] b = new int[0];
    public static final Object[] c = new Object[0];

    public static int d(int i, int i2, int[] iArr) {
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static int e(long[] jArr, int i, long j) {
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    public static int f(Context context, String str) {
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                if (((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName) != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static void g(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static String h(String str, String str2, String str3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
        cipher.init(2, new SecretKeySpec(Base64.decode(str2, 2), "AES"), new IvParameterSpec(Base64.decode(str3, 2)));
        return new String(cipher.doFinal(Base64.decode(str, 2)));
    }

    public static String i(String str, String str2, String str3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
        cipher.init(1, new SecretKeySpec(Base64.decode(str2, 2), "AES"), new IvParameterSpec(Base64.decode(str3, 2)));
        return Base64.encodeToString(cipher.doFinal(str.getBytes()), 2);
    }

    public static String j() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return Base64.encodeToString(bArr, 2);
    }

    public static byte[] k(String str) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            k3.B(e, "UTF-8: ");
            return null;
        }
    }

    public static void l() {
        Iterator it = Collections.EMPTY_LIST.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public static void m(boolean z, String str, Object... objArr) {
        if (z) {
            return;
        }
        if (Array.getLength(objArr) != 0) {
            str = String.format(str, objArr);
        }
        throw new IllegalArgumentException(str);
    }

    public static String n(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            k3.B(e, "UTF-8: ");
            return null;
        }
    }

    public static long o(byte[] bArr, int i) {
        int i2 = i + 7;
        char c2 = bArr[i2];
        long j = c2 & 127;
        boolean z = (c2 & 128) != 0;
        for (int i3 = 6; i3 >= 0; i3--) {
            long j2 = j * 256;
            i2--;
            int i4 = bArr[i2];
            if (i4 < 0) {
                i4 += CpioConstants.C_IRUSR;
            }
            j = j2 + ((long) ((short) i4));
        }
        return z ? -j : j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    public static boolean p(String str, String str2, String str3) throws IOException {
        int i;
        FileInputStream fileInputStream = new FileInputStream(str);
        FileInputStream fileInputStream2 = new FileInputStream(str3);
        File file = new File(str2);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[CpioConstants.C_ISCHR];
        while (true) {
            int i2 = fileInputStream.read(bArr, 0, CpioConstants.C_ISCHR);
            if (i2 == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[CpioConstants.C_ISCHR];
        while (true) {
            int i3 = fileInputStream2.read(bArr2, 0, CpioConstants.C_ISCHR);
            if (i3 == -1) {
                break;
            }
            byteArrayOutputStream2.write(bArr2, 0, i3);
        }
        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
        int length = byteArray.length;
        int length2 = byteArray2.length;
        if (byteArray2.length < 32) {
            k3.y("Header.len < 32");
            return false;
        }
        if (byteArray2[0] != 66 || byteArray2[1] != 83 || byteArray2[2] != 68 || byteArray2[3] != 73 || byteArray2[4] != 70 || byteArray2[5] != 70 || byteArray2[6] != 52 || byteArray2[7] != 48) {
            k3.y("Invalid header signature");
            return false;
        }
        long jO = o(byteArray2, 8);
        long jO2 = o(byteArray2, 16);
        boolean z = false;
        long jO3 = o(byteArray2, 24);
        if (jO < 0 || jO2 < 0 || jO3 < 0) {
            k3.y("Invalid header lengths");
            return false;
        }
        BZip2CompressorInputStream bZip2CompressorInputStreamS = s(byteArray2, 32L, jO);
        long j = jO + 32;
        BZip2CompressorInputStream bZip2CompressorInputStreamS2 = s(byteArray2, j, jO2);
        BZip2CompressorInputStream bZip2CompressorInputStreamS3 = s(byteArray2, j + jO2, -1L);
        byte[] bArr3 = new byte[(int) jO3];
        int[] iArr = new int[3];
        byte[] bArr4 = new byte[8];
        int i4 = 0;
        int i5 = 0;
        while (i4 < jO3) {
            ?? r1 = z;
            while (r1 <= 2) {
                ?? r20 = r1;
                long j2 = 0;
                while (j2 < 8) {
                    byte[] bArr5 = byteArray;
                    long j3 = j2;
                    int i6 = bZip2CompressorInputStreamS.read(bArr4, (int) j2, (int) (8 - j3));
                    if (i6 == -1) {
                        k3.y("Bzip2 EOF");
                        return z;
                    }
                    j2 = j3 + ((long) i6);
                    byteArray = bArr5;
                }
                iArr[r20 == true ? 1 : 0] = (int) o(bArr4, z ? 1 : 0);
                r1 = (r20 == true ? 1 : 0) + 1;
                byteArray = byteArray;
            }
            byte[] bArr6 = byteArray;
            int i7 = iArr[z ? 1 : 0];
            long j4 = jO3;
            if (i4 + i7 > j4) {
                k3.y("Corrupt by wrong patch file.");
                return false;
            }
            int i8 = 0;
            while (i8 < i7) {
                int i9 = bZip2CompressorInputStreamS2.read(bArr3, i4 + i8, i7 - i8);
                if (i9 < 0) {
                    k3.y("Corrupt by wrong patch file.");
                    return false;
                }
                i8 += i9;
            }
            char c2 = 0;
            int i10 = 0;
            while (true) {
                i = iArr[c2];
                if (i10 >= i) {
                    break;
                }
                int i11 = i5 + i10;
                if (i11 >= 0 && i11 < length) {
                    int i12 = i4 + i10;
                    bArr3[i12] = (byte) (bArr3[i12] + bArr6[i11]);
                }
                i10++;
                c2 = 0;
            }
            int i13 = i4 + i;
            int i14 = i5 + i;
            int i15 = iArr[1];
            if (i13 + i15 > j4) {
                k3.y("Corrupt by wrong patch file.");
                return false;
            }
            int i16 = 0;
            while (i16 < i15) {
                int i17 = bZip2CompressorInputStreamS3.read(bArr3, i13 + i16, i15 - i16);
                if (i17 < 0) {
                    k3.y("Corrupt by wrong patch file.");
                    return false;
                }
                i16 += i17;
            }
            i4 = i13 + iArr[1];
            i5 = i14 + iArr[2];
            z = false;
            jO3 = j4;
            byteArray = bArr6;
        }
        bZip2CompressorInputStreamS.close();
        bZip2CompressorInputStreamS2.close();
        bZip2CompressorInputStreamS3.close();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr3);
            return true;
        } finally {
            fileOutputStream.close();
            fileInputStream.close();
            fileInputStream2.close();
        }
    }

    public static void q(String str) {
        int i = 0;
        if (!TextUtils.isEmpty(str)) {
            try {
                nb.a("PushUtils", "push feedback result:" + str);
                i = new JSONObject(str).getInt("result");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (1 == i) {
            nb.a("PushUtils", "push arrive upload success");
        } else {
            nb.a("PushUtils", "push arrive upload failed");
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    /* JADX WARN: Code duplicated, block: B:22:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:26:0x0105 A[Catch: all -> 0x010c, TryCatch #0 {all -> 0x010c, blocks: (B:24:0x0101, B:26:0x0105, B:29:0x010e), top: B:35:0x0101 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void r(Context context, String str, int i, long j) {
        String strA;
        int i2;
        String str2;
        if (context == null) {
            nb.a("PushUtils", "feedback error because context is null");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        s8 s8Var = new s8();
        u8 u8Var = new u8();
        u8Var.a = 4;
        s8Var.a.put("version", u8Var);
        s8Var.a("productName", g8.x());
        s8Var.a("colorOSVersion", g8.s(applicationContext));
        s8Var.a("androidVersion", g8.i());
        s8Var.a("msgCode", str);
        if (i != 0) {
            i2 = 0;
            if (i == 101) {
                strA = "some of conditions not match";
            } else if (i != 102) {
                strA = a9.a(i, "unknown match result: ");
            } else {
                strA = "push version matches local version";
            }
            if (i2 != 0) {
                str2 = "MATCH";
            } else {
                str2 = "NOT_MATCH";
            }
            s8Var.a("optCode", str2);
            Integer numValueOf = Integer.valueOf(1 ^ i2);
            u8 u8Var2 = new u8();
            u8Var2.a = numValueOf;
            s8Var.a.put("errorType", u8Var2);
            s8Var.a("errorMessage", strA);
            Long lValueOf = Long.valueOf(j);
            u8 u8Var3 = new u8();
            u8Var3.a = lValueOf;
            s8Var.a.put("time", u8Var3);
            nb.a("PushUtils", s8Var.toString());
            s8Var.a("operator", g8.g("ro.oplus.pipeline.carrier", ""));
            s8Var.a("otaVersion", g8.t());
            s8Var.a("imei", g8.l(applicationContext));
            s8Var.a("nvCarrier", g8.g("ro.build.oplus_nv_id", ""));
            s8Var.a("romVersion", g8.g("ro.build.display.id", ""));
            String string = s8Var.toString();
            String str3 = f3.c(applicationContext).d("com.oplus.romupdate.url") + "Push_Feedback";
            if (a == null) {
                synchronized (yb.class) {
                    try {
                        if (a == null) {
                            a = Executors.newSingleThreadExecutor();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            ExecutorService executorService = a;
            xb xbVar = new xb();
            xbVar.a = applicationContext;
            xbVar.b = str3;
            xbVar.c = string;
            VarHandle.storeStoreFence();
            executorService.execute(xbVar);
        }
        strA = "";
        i2 = 1;
        if (i2 != 0) {
            str2 = "MATCH";
        } else {
            str2 = "NOT_MATCH";
        }
        s8Var.a("optCode", str2);
        Integer numValueOf2 = Integer.valueOf(1 ^ i2);
        u8 u8Var4 = new u8();
        u8Var4.a = numValueOf2;
        s8Var.a.put("errorType", u8Var4);
        s8Var.a("errorMessage", strA);
        Long lValueOf2 = Long.valueOf(j);
        u8 u8Var5 = new u8();
        u8Var5.a = lValueOf2;
        s8Var.a.put("time", u8Var5);
        nb.a("PushUtils", s8Var.toString());
        s8Var.a("operator", g8.g("ro.oplus.pipeline.carrier", ""));
        s8Var.a("otaVersion", g8.t());
        s8Var.a("imei", g8.l(applicationContext));
        s8Var.a("nvCarrier", g8.g("ro.build.oplus_nv_id", ""));
        s8Var.a("romVersion", g8.g("ro.build.display.id", ""));
        String string2 = s8Var.toString();
        String str4 = f3.c(applicationContext).d("com.oplus.romupdate.url") + "Push_Feedback";
        if (a == null) {
            synchronized (yb.class) {
                if (a == null) {
                    a = Executors.newSingleThreadExecutor();
                }
            }
        }
        ExecutorService executorService2 = a;
        xb xbVar2 = new xb();
        xbVar2.a = applicationContext;
        xbVar2.b = str4;
        xbVar2.c = string2;
        VarHandle.storeStoreFence();
        executorService2.execute(xbVar2);
    }

    public static BZip2CompressorInputStream s(byte[] bArr, long j, long j2) {
        if (j2 == -1) {
            j2 = ((long) bArr.length) - j;
        }
        return new BZip2CompressorInputStream(new ByteArrayInputStream(bArr, (int) j, (int) j2));
    }

    public static Object t(Object obj, String str) {
        boolean z;
        Field declaredField;
        Objects.requireNonNull(obj, "target");
        Class<?> cls = obj.getClass();
        int i = he.a;
        int length = str == null ? 0 : str.length();
        if (length != 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = true;
                    break;
                }
                if (!Character.isWhitespace(str.charAt(i2))) {
                    z = false;
                    break;
                }
                i2++;
            }
        } else {
            z = true;
            break;
        }
        m(!z, "The field name must not be blank/empty", new Object[0]);
        Class<?> superclass = cls;
        while (true) {
            if (superclass == null) {
                HashMap map = a5.a;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                a5.a(cls, linkedHashSet);
                ArrayList arrayList = new ArrayList(linkedHashSet);
                int size = arrayList.size();
                Field field = null;
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    try {
                        Field field2 = ((Class) obj2).getField(str);
                        m(field == null, "Reference to field %s is ambiguous relative to %s; a matching field exists on two or more implemented interfaces.", str, cls);
                        field = field2;
                    } catch (NoSuchFieldException unused) {
                    }
                }
                declaredField = field;
                break;
            }
            try {
                declaredField = superclass.getDeclaredField(str);
                if (!(declaredField != null && Modifier.isPublic(declaredField.getModifiers()))) {
                    declaredField.setAccessible(true);
                    break;
                }
                break;
            } catch (NoSuchFieldException unused2) {
                superclass = superclass.getSuperclass();
            }
        }
        m(declaredField != null, "Cannot locate field %s on %s", str, cls);
        Objects.requireNonNull(declaredField, "field");
        if (!declaredField.isAccessible() && !declaredField.isAccessible() && Modifier.isPublic(declaredField.getModifiers()) && (declaredField.getDeclaringClass().getModifiers() & 7) == 0) {
            try {
                declaredField.setAccessible(true);
            } catch (SecurityException unused3) {
            }
        }
        return declaredField.get(obj);
    }

    public static String u(HashMap map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : map.keySet()) {
            w5 w5Var = (w5) map.get(str);
            if (w5Var == null) {
                k3.t(a9.d("scene(", str, ") not found in cryptoConfigs."));
                return null;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("protectedKey", w5Var.a);
            jSONObject2.put("version", w5Var.b);
            jSONObject2.put("negotiationVersion", w5Var.c);
            jSONObject.put(str, jSONObject2);
        }
        return jSONObject.toString();
    }

    @Override // defpackage.vg
    public void b() {
    }

    @Override // defpackage.vg
    public void c() {
    }
}

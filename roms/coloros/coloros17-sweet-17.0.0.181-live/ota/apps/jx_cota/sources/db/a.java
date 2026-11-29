package db;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadPoolExecutor f5509a = new ThreadPoolExecutor(0, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(2048), new ThreadPoolExecutor.DiscardPolicy());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f5510b = "phone";

    public static String a(Context context, String str) {
        Signature[] signatureArr;
        try {
            signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (PackageManager.NameNotFoundException e10) {
            com.bumptech.glide.d.t("1011", e10);
            signatureArr = null;
        } catch (Exception e11) {
            com.bumptech.glide.d.t("1082", e11);
            signatureArr = null;
        }
        if (signatureArr == null || signatureArr.length <= 0) {
            return null;
        }
        byte[] byteArray = signatureArr[0].toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            if (messageDigest == null) {
                return null;
            }
            byte[] bArrDigest = messageDigest.digest(byteArray);
            StringBuilder sb = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb.append(Integer.toHexString((b10 & 255) | CpioConstants.C_IRUSR).substring(1, 3));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e12) {
            com.bumptech.glide.d.t("1012", e12);
            return null;
        } catch (Exception e13) {
            com.bumptech.glide.d.t("1083", e13);
            return null;
        }
    }

    public static String b(String str) {
        try {
            return new String(Base64.decode(str, 0));
        } catch (Exception e10) {
            e10.toString();
            return null;
        }
    }

    public static void c(SharedPreferences.Editor editor, h hVar, String str, String str2, String str3) {
        Pair pair;
        String strB = b("U3RkSWRBcHBLZXk=");
        byte[] bytes = hVar.f5526a.getBytes();
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            SecretKey secretKeyT = com.bumptech.glide.c.t(strB);
            if (secretKeyT == null) {
                pair = null;
            } else {
                cipher.init(1, secretKeyT);
                pair = new Pair(Base64.encodeToString(cipher.doFinal(bytes), 2), Base64.encodeToString(cipher.getIV(), 2));
            }
        } catch (Exception e10) {
            com.bumptech.glide.d.t("1018", e10);
        } catch (InstantiationError unused) {
            Log.e("IDHelper", "1092");
        }
        if (pair != null) {
            editor.putString(str, (String) pair.first);
            editor.putLong(str2, hVar.f5527b);
            editor.putString(str3, (String) pair.second);
        }
    }

    public static void d(SharedPreferences sharedPreferences, ConcurrentHashMap concurrentHashMap, String str, String str2) {
        if (concurrentHashMap.containsKey(str)) {
            return;
        }
        String string = sharedPreferences.getString(str, null);
        long j = sharedPreferences.getLong(str2, 0L);
        if (string == null || j == 0) {
            return;
        }
        concurrentHashMap.put(str, new h(string, j));
    }

    public static void e(SharedPreferences sharedPreferences, ConcurrentHashMap concurrentHashMap, String str, String str2, String str3) {
        if (concurrentHashMap.containsKey(str)) {
            return;
        }
        String string = sharedPreferences.getString(str, null);
        long j = sharedPreferences.getLong(str2, 0L);
        String string2 = sharedPreferences.getString(str3, null);
        if (string == null || j == 0 || string2 == null) {
            return;
        }
        try {
            byte[] bArrS = com.bumptech.glide.c.s(b("U3RkSWRBcHBLZXk="), string, string2);
            if (bArrS != null) {
                concurrentHashMap.put(str, new h(new String(bArrS, "ISO-8859-1"), j));
            }
        } catch (UnsupportedEncodingException e10) {
            com.bumptech.glide.d.t("1065", e10);
        } catch (Exception e11) {
            com.bumptech.glide.d.t("1066", e11);
        }
    }

    public static long f(String str) {
        str.getClass();
        switch (str) {
            case "APID":
            case "GUID":
                return 259200000L;
            case "AUID":
                return 604800000L;
            case "DUID":
                return 86400000L;
            case "OUID":
            case "OUID_STATUS":
                return com.heytap.mcssdk.constant.a.f5011n;
            default:
                return 0L;
        }
    }

    public static ArrayList g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("GUID");
        return arrayList;
    }
}

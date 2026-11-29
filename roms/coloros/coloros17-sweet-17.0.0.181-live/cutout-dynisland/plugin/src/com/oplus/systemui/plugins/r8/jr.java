package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.oplus.utrace.lib.ConstValuesKt;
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

/* JADX INFO: loaded from: classes.dex */
public abstract class jr {
    public static final ThreadPoolExecutor a = new ThreadPoolExecutor(0, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(2048), new ThreadPoolExecutor.DiscardPolicy());

    public static String a(Context context, String str) {
        Signature[] signatureArr;
        try {
            signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (PackageManager.NameNotFoundException e) {
            StringBuilder sb = new StringBuilder("1011 ");
            sb.append(e.getMessage());
            Log.e("IDHelper", sb.toString() != null ? e.getMessage() : e.getLocalizedMessage());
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
            StringBuilder sb2 = new StringBuilder();
            for (byte b : bArrDigest) {
                sb2.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e2) {
            StringBuilder sb3 = new StringBuilder("1012 ");
            sb3.append(e2.getMessage());
            Log.e("IDHelper", sb3.toString() != null ? e2.getMessage() : e2.getLocalizedMessage());
            return null;
        }
    }

    public static String b(String str) {
        try {
            return new String(Base64.decode(str, 0));
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public static void c(SharedPreferences.Editor editor, vr vrVar, String str, String str2, String str3) {
        Pair pair;
        String strB = b("U3RkSWRBcHBLZXk=");
        byte[] bytes = vrVar.a.getBytes();
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            SecretKey secretKeyC = AbstractC0594uc.C(strB);
            if (secretKeyC == null) {
                pair = null;
            } else {
                cipher.init(1, secretKeyC);
                pair = new Pair(Base64.encodeToString(cipher.doFinal(bytes), 2), Base64.encodeToString(cipher.getIV(), 2));
            }
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("1018");
            sb.append(e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
            Log.e("IDHelper", sb.toString());
        }
        if (pair != null) {
            editor.putString(str, (String) pair.first);
            editor.putLong(str2, vrVar.b);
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
        concurrentHashMap.put(str, new vr(string, j));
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
            byte[] bArrB = AbstractC0594uc.B(b("U3RkSWRBcHBLZXk="), string, string2);
            if (bArrB != null) {
                concurrentHashMap.put(str, new vr(new String(bArrB, "ISO-8859-1"), j));
            }
        } catch (UnsupportedEncodingException e) {
            Log.e("IDHelper", e.getMessage() != null ? e.getMessage() : e.getLocalizedMessage());
        }
    }

    public static long f(String str) {
        str.getClass();
        switch (str) {
            case "APID":
            case "GUID":
                return 259200000L;
            case "AUID":
                return ConstValuesKt.WEEK;
            case "DUID":
                return ConstValuesKt.DAY;
            case "OUID":
            case "OUID_STATUS":
                return 7200000L;
            default:
                return 0L;
        }
    }

    public static ArrayList g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("OUID");
        arrayList.add("OUID_STATUS");
        arrayList.add("DUID");
        return arrayList;
    }
}

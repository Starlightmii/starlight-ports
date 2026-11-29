package gh;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.util.Base64;
import com.platform.usercenter.network.header.HeaderConstant;
import com.platform.usercenter.tools.device.OpenIDHelper;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadPoolExecutor f9339a = new ThreadPoolExecutor(0, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(2048), new ThreadPoolExecutor.DiscardPolicy());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f9340b = "phone";
    public static final String c = d("Y29tLmhleXRhcC5vcGVuaWQ=");

    public static PackageInfo a(Context context, int i9, String str) throws PackageManager.NameNotFoundException {
        try {
            return context.getPackageManager().getPackageInfo(str, i9);
        } catch (PackageManager.NameNotFoundException e3) {
            if (c.equals(str) || "com.oplus.stdid".equals(str)) {
                return null;
            }
            throw e3;
        }
    }

    public static PackageInfo b(Context context, String str) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfoA = a(context, 8, c);
        if (packageInfoA != null && packageInfoA.getLongVersionCode() >= 50100) {
            return a(context, 134217728, str);
        }
        PackageInfo packageInfoA2 = a(context, 8, "com.oplus.stdid");
        if (packageInfoA2 == null || packageInfoA2.getLongVersionCode() < 20200) {
            return null;
        }
        return a(context, 134217728, str);
    }

    public static String c(Signature signature) {
        byte[] byteArray = signature.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            if (messageDigest != null) {
                byte[] bArrDigest = messageDigest.digest(byteArray);
                StringBuilder sb2 = new StringBuilder();
                for (byte b4 : bArrDigest) {
                    sb2.append(Integer.toHexString((b4 & 255) | 256).substring(1, 3));
                }
                return sb2.toString();
            }
        } catch (NoSuchAlgorithmException e3) {
            s4.a.N("1012", e3);
        } catch (Exception e10) {
            s4.a.N("1083", e10);
        }
        return null;
    }

    public static String d(String str) {
        try {
            String str2 = new String(Base64.decode(str, 0));
            "4025: ".concat(str2);
            return str2;
        } catch (Exception e3) {
            e3.toString();
            return null;
        }
    }

    public static ArrayList e(int i9) {
        ArrayList arrayList = new ArrayList();
        if ((i9 & 8) == 8) {
            arrayList.add(OpenIDHelper.OUID);
            arrayList.add("OUID_STATUS");
        }
        if ((i9 & 32) == 32 && !arrayList.contains("OUID_STATUS")) {
            arrayList.add("OUID_STATUS");
        }
        if ((i9 & 2) == 2) {
            arrayList.add(OpenIDHelper.AUID);
        }
        if ((i9 & 16) == 16) {
            arrayList.add(OpenIDHelper.GUID);
        }
        if ((i9 & 1) == 1) {
            arrayList.add(OpenIDHelper.APID);
        }
        if ((i9 & 4) == 4) {
            arrayList.add(OpenIDHelper.DUID);
        }
        return arrayList;
    }

    public static void f(SharedPreferences sharedPreferences, ConcurrentHashMap concurrentHashMap, String str, String str2, String str3) {
        if (concurrentHashMap.containsKey(str)) {
            return;
        }
        String string = sharedPreferences.getString(str, null);
        long j2 = sharedPreferences.getLong(str2, 0L);
        String string2 = sharedPreferences.getString(str3, null);
        if (string == null || j2 == 0 || string2 == null) {
            return;
        }
        try {
            byte[] bArrF0 = re.c.f0(d("U3RkSWRBcHBLZXk="), string, string2);
            if (bArrF0 != null) {
                concurrentHashMap.put(str, new g(new String(bArrF0, HeaderConstant.DEFAULT_CONTENT_CHARSET), j2));
            }
        } catch (UnsupportedEncodingException e3) {
            s4.a.N("1065", e3);
        } catch (Exception e10) {
            s4.a.N("1066", e10);
        }
    }

    public static String g(Context context, String str) {
        try {
            PackageInfo packageInfoB = b(context, str);
            if (packageInfoB == null) {
                return c(context.getPackageManager().getPackageInfo(str, 64).signatures[0]);
            }
            SigningInfo signingInfo = packageInfoB.signingInfo;
            if (signingInfo.hasMultipleSigners()) {
                return c(signingInfo.getApkContentsSigners()[0]);
            }
            Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
            return c(signingCertificateHistory[signingCertificateHistory.length - 1]);
        } catch (PackageManager.NameNotFoundException e3) {
            s4.a.N("1011", e3);
            return null;
        } catch (Exception e10) {
            s4.a.N("1082", e10);
            return null;
        }
    }
}

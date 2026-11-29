package r8;

import android.app.AlarmManager;
import android.app.OplusActivityTaskManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.operator.OplusOperatorManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.security.keystore.KeyGenParameterSpec;
import android.telephony.SubscriptionInfo;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.ArrayMap;
import android.util.Log;
import android.util.LruCache;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.oplus.app.job.OplusJobInfo;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.cota.CotaApplication;
import com.oplus.cota.R;
import com.oplus.cota.main.activity.GuideActivity;
import com.oplus.cota.main.receiver.AlarmReceiver;
import com.oplus.cota.main.service.AppointmentDownloadJobService;
import com.oplus.cota.main.service.ConnectivityJobService;
import com.oplus.cota.main.service.CotaService;
import com.oplus.cota.main.service.FirstConnectNetOrWifiJobService;
import com.oplus.wrapper.app.StatusBarManager;
import com.oplus.wrapper.os.SystemProperties;
import com.oplus.wrapper.telephony.SubscriptionManager;
import com.oplus.wrapper.telephony.TelephonyManager;
import com.sdid.id.IdentifierManager;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile SecretKeySpec f8512a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f8513b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w6.e f8514c = new w6.e(24);
    public static boolean d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static w f8515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static HashMap f8516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f8517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static n0.a f8518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static n0.a f8519i;
    public static Handler j;

    public static int A(Context context) {
        try {
            return ((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4);
        } catch (Exception e10) {
            z2.i.a(e10, new StringBuilder("getBatteryLevel.Exception = "), "CommonUtil");
            return 0;
        }
    }

    public static boolean A0() {
        boolean zI = i(s.a());
        f8.b bVar = f8.b.TYPE_COMPANY;
        if (zI) {
            return t.b().c(bVar);
        }
        return s.a().f8621p == 1 || t.b().c(bVar);
    }

    public static void A1(boolean z10) {
        ((x) f8516f.get(f8.b.TYPE_PAC)).e(Boolean.valueOf(z10), "has_pending_pac");
    }

    public static String B(Context context) {
        return Formatter.formatFileSize(context, C());
    }

    public static boolean B0(Context context) {
        String string;
        try {
            string = Settings.Global.getString(context.getContentResolver(), "oplus_system_folding_mode");
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (g0.f8555a) {
                Log.e("CotaApplication", message);
            }
            string = null;
        }
        if (string == null) {
            string = "";
        }
        return "1".equals(string) && !OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.fold_remap_display_disabled");
    }

    public static void B1(Context context) {
        Intent intent = new Intent(context, (Class<?>) CotaService.class);
        intent.setAction("com.oplus.cota.START_SERVICE");
        intent.putExtra("restartAtNightAlarm", true);
        PendingIntent service = PendingIntent.getService(context, 0, intent, 201326592);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        alarmManager.cancel(service);
        Random random = new Random();
        int i7 = 2;
        int iNextInt = random.nextInt(3) + 2;
        int iNextInt2 = random.nextInt(60);
        if (Settings.Global.getInt(context.getContentResolver(), "cota_test_restart_at_night", 0) != 0) {
            iNextInt2 = 1;
        } else {
            i7 = iNextInt;
        }
        long j3 = ((long) ((i7 * 60) + iNextInt2)) * 60;
        g0.c("CommonUtil", "setReStartMorningAlarm randomHour = " + i7 + " randomMinute = " + iNextInt2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        int i10 = ((int) j3) / 3600;
        calendar.set(11, i10);
        int i11 = (int) (j3 - (((long) i10) * 3600));
        int i12 = i11 / 60;
        calendar.set(12, i12);
        calendar.set(13, i11 - (i12 * 60));
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        if (timeInMillis < jCurrentTimeMillis) {
            calendar.add(5, 1);
            timeInMillis = calendar.getTimeInMillis();
        }
        alarmManager.setExactAndAllowWhileIdle(0, timeInMillis, service);
    }

    public static long C() {
        r rVarC = s.c(t.b().f8645m.f5727a);
        if (i(rVarC)) {
            return 0L;
        }
        return Long.parseLong(rVarC.f8611e);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0204 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0212 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:48:0x0104 A[LOOP:1: B:46:0x00fe->B:48:0x0104, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x015e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0160  */
    /* JADX WARN: Code duplicated, block: B:59:0x0168  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:79:0x020a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x0104, please report this as an issue */
    public static boolean C0() {
        boolean z10;
        String str;
        String str2;
        boolean z11;
        String str3;
        String str4;
        String str5;
        String strN;
        List list;
        ArrayList arrayList;
        Iterator it;
        String str6;
        r rVarA = s.a();
        if (i(rVarA) || !rVarA.f8631z) {
            return false;
        }
        f8.h hVar = t.b().f8646n;
        ArrayList arrayList2 = rVarA.J;
        boolean z12 = false;
        if (hVar == null || arrayList2.isEmpty()) {
            z10 = false;
        } else {
            int size = arrayList2.size();
            boolean z13 = false;
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList2.get(i7);
                i7++;
                z zVar = (z) obj;
                if (n(hVar.f5755a).equals(zVar.f8693a) && n(hVar.f5756b).equals(zVar.f8694b)) {
                    if (TextUtils.isEmpty(zVar.f8695c)) {
                        str = zVar.f8696e;
                        if (TextUtils.isEmpty(hVar.d)) {
                            str2 = "NULL";
                        } else {
                            str2 = hVar.d;
                        }
                        z11 = zVar.f8698g;
                        if (TextUtils.isEmpty(str)) {
                            if ("NULL".equals(str)) {
                                list = (List) Arrays.stream(str.split(";")).map(new org.apache.commons.compress.archivers.sevenz.e(27)).collect(Collectors.toList());
                                if (z11) {
                                    arrayList = new ArrayList();
                                    if (list.size() == 1) {
                                        list = (List) Arrays.stream(str.split(";")).map(new org.apache.commons.compress.archivers.sevenz.e(28)).collect(Collectors.toList());
                                    } else {
                                        it = ((List) Arrays.stream(str.split(";")).collect(Collectors.toList())).iterator();
                                        str6 = "";
                                        while (it.hasNext()) {
                                            str6 = str6 + ((String) it.next()) + "|";
                                        }
                                        arrayList.add("(?i)^(?!(" + okio.a.h(str6, 1, 0) + ")(F)*$).*");
                                        list = arrayList;
                                    }
                                }
                                if (j(list, (List) Arrays.stream(str2.split(";")).collect(Collectors.toList()))) {
                                    str3 = zVar.f8697f;
                                    if (TextUtils.isEmpty(hVar.f5758e)) {
                                        str4 = "NULL";
                                    } else {
                                        str4 = hVar.f5758e;
                                    }
                                    if (TextUtils.isEmpty(str3)) {
                                        if ("NULL".equals(str3)) {
                                            if (!"NULL".equals(str4)) {
                                            }
                                        } else if (j((List) Arrays.stream(str3.split(";")).map(new org.apache.commons.compress.archivers.sevenz.e(25)).collect(Collectors.toList()), (List) Arrays.stream(str4.split(";")).collect(Collectors.toList()))) {
                                        }
                                    }
                                    str5 = zVar.d;
                                    strN = n(hVar.f5759f);
                                    if (TextUtils.isEmpty(strN)) {
                                        strN = n(hVar.f5760g);
                                    }
                                    if (!TextUtils.isEmpty(str5) || TextUtils.isEmpty(strN)) {
                                        if (!TextUtils.isEmpty(str5) || !TextUtils.isEmpty(strN)) {
                                            z13 = true;
                                        }
                                    } else if (!j((List) Arrays.stream(str5.split(";")).map(new org.apache.commons.compress.archivers.sevenz.e(26)).collect(Collectors.toList()), (List) Arrays.stream(strN.split(";")).collect(Collectors.toList()))) {
                                        z13 = true;
                                    }
                                }
                            } else if (!"NULL".equals(str2)) {
                            }
                        }
                        str3 = zVar.f8697f;
                        if (TextUtils.isEmpty(hVar.f5758e)) {
                            str4 = "NULL";
                        } else {
                            str4 = hVar.f5758e;
                        }
                        if (TextUtils.isEmpty(str3)) {
                            if ("NULL".equals(str3)) {
                                if (!"NULL".equals(str4)) {
                                }
                            } else if (j((List) Arrays.stream(str3.split(";")).map(new org.apache.commons.compress.archivers.sevenz.e(25)).collect(Collectors.toList()), (List) Arrays.stream(str4.split(";")).collect(Collectors.toList()))) {
                            }
                        }
                        str5 = zVar.d;
                        strN = n(hVar.f5759f);
                        if (TextUtils.isEmpty(strN)) {
                            strN = n(hVar.f5760g);
                        }
                        if (TextUtils.isEmpty(str5)) {
                        }
                        if (!TextUtils.isEmpty(str5)) {
                        }
                        z13 = true;
                    } else {
                        if ((TextUtils.isEmpty(hVar.f5757c) ? "NULL" : hVar.f5757c).equals(zVar.f8695c)) {
                            str = zVar.f8696e;
                            if (TextUtils.isEmpty(hVar.d)) {
                                str2 = "NULL";
                            } else {
                                str2 = hVar.d;
                            }
                            z11 = zVar.f8698g;
                            if (TextUtils.isEmpty(str)) {
                                if ("NULL".equals(str)) {
                                    list = (List) Arrays.stream(str.split(";")).map(new org.apache.commons.compress.archivers.sevenz.e(27)).collect(Collectors.toList());
                                    if (z11) {
                                        arrayList = new ArrayList();
                                        if (list.size() == 1) {
                                            list = (List) Arrays.stream(str.split(";")).map(new org.apache.commons.compress.archivers.sevenz.e(28)).collect(Collectors.toList());
                                        } else {
                                            it = ((List) Arrays.stream(str.split(";")).collect(Collectors.toList())).iterator();
                                            str6 = "";
                                            while (it.hasNext()) {
                                                str6 = str6 + ((String) it.next()) + "|";
                                            }
                                            arrayList.add("(?i)^(?!(" + okio.a.h(str6, 1, 0) + ")(F)*$).*");
                                            list = arrayList;
                                        }
                                    }
                                    if (j(list, (List) Arrays.stream(str2.split(";")).collect(Collectors.toList()))) {
                                        str3 = zVar.f8697f;
                                        if (TextUtils.isEmpty(hVar.f5758e)) {
                                            str4 = "NULL";
                                        } else {
                                            str4 = hVar.f5758e;
                                        }
                                        if (TextUtils.isEmpty(str3)) {
                                            if ("NULL".equals(str3)) {
                                                if (!"NULL".equals(str4)) {
                                                }
                                            } else if (j((List) Arrays.stream(str3.split(";")).map(new org.apache.commons.compress.archivers.sevenz.e(25)).collect(Collectors.toList()), (List) Arrays.stream(str4.split(";")).collect(Collectors.toList()))) {
                                            }
                                        }
                                        str5 = zVar.d;
                                        strN = n(hVar.f5759f);
                                        if (TextUtils.isEmpty(strN)) {
                                            strN = n(hVar.f5760g);
                                        }
                                        if (TextUtils.isEmpty(str5)) {
                                        }
                                        if (!TextUtils.isEmpty(str5)) {
                                        }
                                        z13 = true;
                                    }
                                } else if (!"NULL".equals(str2)) {
                                }
                            }
                            str3 = zVar.f8697f;
                            if (TextUtils.isEmpty(hVar.f5758e)) {
                                str4 = "NULL";
                            } else {
                                str4 = hVar.f5758e;
                            }
                            if (TextUtils.isEmpty(str3)) {
                                if ("NULL".equals(str3)) {
                                    if (!"NULL".equals(str4)) {
                                    }
                                } else if (j((List) Arrays.stream(str3.split(";")).map(new org.apache.commons.compress.archivers.sevenz.e(25)).collect(Collectors.toList()), (List) Arrays.stream(str4.split(";")).collect(Collectors.toList()))) {
                                }
                            }
                            str5 = zVar.d;
                            strN = n(hVar.f5759f);
                            if (TextUtils.isEmpty(strN)) {
                                strN = n(hVar.f5760g);
                            }
                            if (TextUtils.isEmpty(str5)) {
                            }
                            if (!TextUtils.isEmpty(str5)) {
                            }
                            z13 = true;
                        }
                    }
                }
            }
            z10 = false;
            z12 = z13;
        }
        if (z12) {
            return true;
        }
        return z10;
    }

    public static void C1(Context context, int i7, int i10, String str) {
        StringBuilder sbR = a0.c.r("setReportAgain(). retry = ", i7, i10, ", feedbackType = ", ", operationType = ");
        sbR.append(str);
        g0.b("CommonUtil", sbR.toString());
        int iIntValue = ((Integer) ((x) f8516f.get(t.b().f8645m)).a(0, "pref.report_result_again")).intValue();
        a0.c.w("setReportAgain(). current before = ", iIntValue, "CommonUtil");
        if (i7 == 1) {
            ((x) f8516f.get(t.b().f8645m)).e(Integer.valueOf(iIntValue | i10), "pref.report_result_again");
            n0(context, 20200505);
        } else if ((i10 & iIntValue) != 0) {
            ((x) f8516f.get(t.b().f8645m)).e(Integer.valueOf(iIntValue ^ i10), "pref.report_result_again");
        }
        g0.a("CommonUtil", "setReportAgain(). current = " + ((x) f8516f.get(t.b().f8645m)).a(0, "pref.report_result_again"));
        if (i10 == 1) {
            ((x) f8516f.get(t.b().f8645m)).e(str, "pref.operation_download_type");
        } else {
            ((x) f8516f.get(t.b().f8645m)).e(str, "pref.operation_update_type");
        }
    }

    public static long D(r rVar) {
        if (i(rVar)) {
            return 0L;
        }
        return Long.parseLong(rVar.f8611e);
    }

    public static boolean D0() {
        r rVarA = s.a();
        if (i(rVarA)) {
            return false;
        }
        return rVarA.f8631z;
    }

    public static boolean D1(Context context) {
        if (!context.isDeviceProtectedStorage() && o0()) {
            return (L0() || ((Boolean) ((x) f8516f.get(f8.b.TYPE_PAC)).a(Boolean.FALSE, "triggered_has_pac")).booleanValue()) ? false : true;
        }
        return false;
    }

    public static String E() {
        try {
            return SystemProperties.get("ro.build.cota.version_name");
        } catch (Exception e10) {
            g0.d("CommonUtil", e10.getMessage());
            return "";
        }
    }

    public static boolean E0(Context context) {
        return A(context) < 20;
    }

    public static void E1(Context context) {
        h0.k("3");
        int iE = h0.e("my_company");
        g0.b("CommonUtil", "mountStatus:" + iE);
        if (iE == 1 && "default".equals(h0.b())) {
            Intent intent = new Intent(context, (Class<?>) CotaService.class);
            intent.setAction("com.oplus.cota.COMPANY_CLEAR_DIALOG");
            context.startService(intent);
        }
    }

    public static String F() {
        try {
            String str = SystemProperties.get("ro.oplus.image.my_bigball.type");
            if (!str.contains("_")) {
                return "";
            }
            String[] strArrSplit = str.split("_");
            if (!"COTA".equalsIgnoreCase(strArrSplit[strArrSplit.length - 1]) && !"POM".equalsIgnoreCase(strArrSplit[strArrSplit.length - 1])) {
                return "";
            }
            return strArrSplit[strArrSplit.length - 1];
        } catch (Exception e10) {
            g0.d("CommonUtil", e10.getMessage());
            return "";
        }
    }

    public static boolean F0(Context context) {
        return O(context) == 2;
    }

    public static boolean F1(String str, String str2, String str3) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        try {
            ZipFile zipFile = new ZipFile(str);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (true) {
                BufferedInputStream bufferedInputStream2 = null;
                BufferedOutputStream bufferedOutputStream2 = null;
                while (true) {
                    if (!enumerationEntries.hasMoreElements()) {
                        zipFile.close();
                        return true;
                    }
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    String name = zipEntryNextElement.getName();
                    String str4 = str2 + "/" + name;
                    if (zipEntryNextElement.isDirectory()) {
                        g0.c("CommonUtil", "正在创建目录：" + str4);
                        File file = new File(str4);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                    } else if (name.endsWith(".img")) {
                        try {
                            try {
                                g0.c("CommonUtil", "正在创建解压文件：" + str4);
                                File file2 = new File(str4.substring(0, str4.lastIndexOf("/")));
                                if (!file2.exists()) {
                                    file2.mkdirs();
                                }
                                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str2 + "/" + str3));
                                try {
                                    bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntryNextElement));
                                    try {
                                        byte[] bArr = new byte[1024];
                                        for (int i7 = bufferedInputStream.read(bArr); i7 != -1; i7 = bufferedInputStream.read(bArr)) {
                                            bufferedOutputStream.write(bArr, 0, i7);
                                        }
                                    } catch (IOException e10) {
                                        e = e10;
                                        bufferedInputStream2 = bufferedInputStream;
                                        bufferedOutputStream2 = bufferedOutputStream;
                                        g0.b("CommonUtil", "unZipFile.IOException = " + e.getMessage());
                                        if (bufferedInputStream2 != null) {
                                            bufferedInputStream2.close();
                                            bufferedInputStream2 = null;
                                        }
                                        if (bufferedOutputStream2 != null) {
                                            bufferedOutputStream2.close();
                                            bufferedOutputStream2 = null;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        bufferedInputStream2 = bufferedInputStream;
                                        bufferedOutputStream2 = bufferedOutputStream;
                                        if (bufferedInputStream2 != null) {
                                            bufferedInputStream2.close();
                                        }
                                        if (bufferedOutputStream2 != null) {
                                            bufferedOutputStream2.close();
                                        }
                                        throw th;
                                    }
                                } catch (IOException e11) {
                                    e = e11;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (IOException e12) {
                                e = e12;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        g0.c("CommonUtil", "No need unzip:" + str4);
                    }
                }
                bufferedInputStream.close();
                bufferedOutputStream.close();
            }
        } catch (Exception e13) {
            z2.i.a(e13, new StringBuilder("unZipFile.Exception = "), "CommonUtil");
            return false;
        }
    }

    public static int G(Context context) {
        SubscriptionInfo defaultDataSubscriptionInfo;
        try {
            defaultDataSubscriptionInfo = new SubscriptionManager((android.telephony.SubscriptionManager) context.getSystemService("telephony_subscription_service")).getDefaultDataSubscriptionInfo();
        } catch (Exception e10) {
            g0.d("CommonUtil", "getDefaultDataCardSlotIndex " + e10.getMessage());
            defaultDataSubscriptionInfo = null;
        }
        if (defaultDataSubscriptionInfo == null) {
            return 0;
        }
        return defaultDataSubscriptionInfo.getSimSlotIndex();
    }

    public static boolean G0(AppCompatActivity appCompatActivity, Button button, Button button2) {
        TextPaint paint = button.getPaint();
        TextPaint paint2 = button2.getPaint();
        String string = button.getText().toString();
        String string2 = button2.getText().toString();
        float dimension = appCompatActivity.getResources().getDimension(R.dimen.export_wizard_button_layout_max_width);
        float fMeasureText = paint.measureText(string) + button.getPaddingLeft() + button.getPaddingRight();
        float fMeasureText2 = paint2.measureText(string2) + button2.getPaddingLeft() + button2.getPaddingRight();
        float dimension2 = appCompatActivity.getResources().getDimension(R.dimen.export_wizard_btn_exit_margin_right);
        boolean z10 = (fMeasureText + fMeasureText2) + dimension2 > dimension;
        if ((!N0() && !B0(appCompatActivity)) || !z10) {
            return z10;
        }
        float dimension3 = appCompatActivity.getResources().getDimension(R.dimen.export_wizard_button_max_width);
        float dimension4 = appCompatActivity.getResources().getDimension(R.dimen.export_wizard_button_min_width);
        if (fMeasureText > fMeasureText2) {
            float f2 = (dimension - dimension2) - fMeasureText2;
            if (f2 > dimension3) {
                button.setWidth((int) dimension4);
                button2.setWidth((int) dimension3);
                return false;
            }
            button.setWidth((int) f2);
            button2.setWidth((int) fMeasureText2);
            return false;
        }
        float f10 = dimension - dimension2;
        if (f10 - fMeasureText2 > dimension3) {
            button.setWidth((int) dimension4);
            button2.setWidth((int) dimension3);
            return false;
        }
        button.setWidth((int) fMeasureText);
        button2.setWidth((int) (f10 - fMeasureText));
        return false;
    }

    public static byte[] G1(String str, SecretKey secretKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String[] strArrSplit = str.split("%IV1%");
        if (strArrSplit.length < 2 || TextUtils.isEmpty(strArrSplit[0]) || TextUtils.isEmpty(strArrSplit[1])) {
            g0.b("AesEvolutionUtils", "unwrapDek: invalid wrapped_dek format");
            throw new IllegalArgumentException("invalid wrapped_dek format");
        }
        byte[] bArrDecodeBase64 = Base64.decodeBase64(strArrSplit[0].getBytes("utf-8"));
        byte[] bArrDecodeBase65 = Base64.decodeBase64(strArrSplit[1].getBytes("utf-8"));
        Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
        cipher.init(2, secretKey, new IvParameterSpec(bArrDecodeBase65));
        return cipher.doFinal(bArrDecodeBase64);
    }

    public static HashMap H() {
        HashMap map = f8516f;
        f8.b bVar = f8.b.TYPE_PAC;
        int iIntValue = ((Integer) ((x) map.get(bVar)).a(0, "count")).intValue();
        HashMap map2 = new HashMap();
        if (iIntValue != 0) {
            for (int i7 = 0; i7 < iIntValue; i7++) {
                String str = (String) ((x) f8516f.get(bVar)).b("item_" + i7);
                g0.a("CommonUtil", "from share pref: " + str);
                try {
                    if (!TextUtils.isEmpty(str)) {
                        String[] strArrSplit = str.split(",");
                        String str2 = strArrSplit[0];
                        map2.put(str2, new g8.a(strArrSplit[4], str2, Long.parseLong(strArrSplit[2]), Long.parseLong(strArrSplit[1]), i7, strArrSplit[3]));
                    }
                } catch (Exception e10) {
                    g0.a("CommonUtil", "Oops! something wrong happens:" + e10);
                }
            }
        }
        return map2;
    }

    public static boolean H0(Context context) {
        return O(context) != 0;
    }

    public static void H1(Context context, f8.h hVar) {
        int iA0 = a0(context);
        a0.c.w("updateSimCardInfo maxCount=", iA0, "CommonUtil");
        if (hVar != null) {
            w wVar = f8515e;
            wVar.getClass();
            String strR = hVar.f5755a;
            String strR2 = hVar.f5756b;
            String strR3 = hVar.f5760g;
            String strR4 = hVar.f5759f;
            String strR5 = hVar.f5762i;
            try {
                strR = r(strR);
                strR2 = r(strR2);
                strR3 = r(strR3);
                strR4 = r(strR4);
                strR5 = r(strR5);
            } catch (Exception e10) {
                z2.i.a(e10, new StringBuilder("saveToPref encrypt error:"), "DomainTypePrefUtil");
            }
            SharedPreferences.Editor editorEdit = wVar.f8665i.edit();
            String str = hVar.f5761h;
            boolean zEquals = "0".equals(str);
            HashMap map = wVar.f8658a;
            if (zEquals) {
                editorEdit.putString("pref.sim1_mcc", strR);
                editorEdit.putString("pref.sim1_mnc", strR2);
                editorEdit.putString("pref.sim1_spn", hVar.f5757c);
                editorEdit.putString("pref.sim1_gid1", hVar.d);
                editorEdit.putString("pref.sim1_gid2", hVar.f5758e);
                editorEdit.putString("pref.sim1_cdmaimsi", strR3);
                editorEdit.putString("pref.sim1_lteimsi", strR4);
                editorEdit.putString("pref.sim1_iccId", strR5);
                map.put("0", hVar);
            } else if ("1".equals(str)) {
                editorEdit.putString("pref.sim2_mcc", strR);
                editorEdit.putString("pref.sim2_mnc", strR2);
                editorEdit.putString("pref.sim2_spn", hVar.f5757c);
                editorEdit.putString("pref.sim2_gid1", hVar.d);
                editorEdit.putString("pref.sim2_gid2", hVar.f5758e);
                editorEdit.putString("pref.sim2_cdmaimsi", strR3);
                editorEdit.putString("pref.sim2_lteimsi", strR4);
                editorEdit.putString("pref.sim2_iccId", strR5);
                map.put("1", hVar);
            }
            editorEdit.apply();
        } else {
            g0.a("CommonUtil", "simCardInfos is null");
        }
        for (int i7 = 0; i7 < iA0; i7++) {
            List<SubscriptionInfo> activeSubscriptionInfoList = ((android.telephony.SubscriptionManager) context.getSystemService("telephony_subscription_service")).getActiveSubscriptionInfoList();
            if (activeSubscriptionInfoList == null) {
                f8515e.b(context, Integer.toString(i7));
                break;
                break;
            }
            Iterator<SubscriptionInfo> it = activeSubscriptionInfoList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    f8515e.b(context, Integer.toString(i7));
                    break;
                }
                SubscriptionInfo next = it.next();
                if (next != null && i7 == next.getSimSlotIndex()) {
                    String iccId = next.getIccId();
                    String string = Integer.toString(i7);
                    HashMap map2 = f8515e.f8658a;
                    string.getClass();
                    String strN = string.equals("0") ? ((f8.h) map2.get("0")).f5762i : !string.equals("1") ? "" : ((f8.h) map2.get("1")).f5762i;
                    try {
                        strN = n(strN);
                    } catch (Exception e11) {
                        g0.d("CommonUtil", e11.getMessage());
                    }
                    if (TextUtils.equals(iccId, strN)) {
                        break;
                    }
                }
            }
        }
    }

    public static String I(Context context) {
        String udid;
        boolean z10;
        boolean z11;
        boolean z12;
        int i7;
        HashMap mapK;
        n0 n0Var;
        String str = "";
        try {
            udid = IdentifierManager.getUDID(context);
        } catch (Exception e10) {
            e10.printStackTrace();
            udid = "";
        }
        if (udid == null || udid.equals("")) {
            if (g0.f8555a) {
                Log.e("CotaApplication", "try getGUID false");
            }
            if (context != null && context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            pa.d.f8302g = context;
            ThreadPoolExecutor threadPoolExecutor = db.a.f5509a;
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.hasSystemFeature("android.hardware.type.watch")) {
                db.a.f5510b = "watch";
            } else if (packageManager.hasSystemFeature("android.software.leanback")) {
                db.a.f5510b = "tv";
            }
            db.f fVar = q9.b.f8476a;
            Context context2 = pa.d.f8302g;
            fVar.f5522h = context2;
            int i10 = 0;
            try {
                PackageInfo packageInfo = context2.getPackageManager().getPackageInfo("com.oplus.stdid", 8);
                z10 = packageInfo != null && packageInfo.versionCode >= 1;
            } catch (PackageManager.NameNotFoundException e11) {
                com.bumptech.glide.d.t("1078", e11);
            } catch (Exception e12) {
                com.bumptech.glide.d.t("1079", e12);
            }
            pa.d.f8300e = z10;
            if (z10) {
                pa.d.f8301f = true;
            } else {
                pa.d.f8301f = false;
                androidx.appcompat.app.b.f286c = pa.d.f8302g;
                db.f fVar2 = db.e.f5515a;
                fVar2.f5522h = androidx.appcompat.app.b.f286c;
                try {
                    PackageInfo packageInfo2 = fVar2.f5522h.getPackageManager().getPackageInfo(db.a.b("Y29tLmhleXRhcC5vcGVuaWQ="), 8);
                    z11 = packageInfo2 != null && packageInfo2.versionCode >= 1;
                    if (z11) {
                        ProviderInfo[] providerInfoArr = packageInfo2.providers;
                        if (providerInfoArr == null || providerInfoArr.length == 0) {
                            Log.e("IDHelper", "1089");
                        } else {
                            for (ProviderInfo providerInfo : providerInfoArr) {
                                if (providerInfo.authority.equals("com.oplus.omes.oaid_status_provider")) {
                                    fVar2.f5523i = true;
                                    break;
                                }
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException e13) {
                    com.bumptech.glide.d.t("1068", e13);
                    z11 = false;
                } catch (Exception e14) {
                    com.bumptech.glide.d.t("1069", e14);
                    z11 = false;
                }
                androidx.appcompat.app.b.f285b = z11;
                if (z11) {
                    db.b.f5511a.f308b = "OP_APP";
                } else {
                    db.f fVar3 = db.i.f5528a;
                    fVar3.f5522h = androidx.appcompat.app.b.f286c;
                    try {
                        fVar3.f5522h.getPackageManager().getPackageInfo(db.a.b("Y29tLmNvbG9yb3MubWNz"), 0);
                    } catch (PackageManager.NameNotFoundException e15) {
                        com.bumptech.glide.d.t("1072", e15);
                    } catch (Exception e16) {
                        com.bumptech.glide.d.t("1073", e16);
                    }
                    db.b.f5511a.f308b = "MCS_APP";
                }
                androidx.appcompat.app.b.f284a = true;
            }
            pa.d.d = true;
            if (pa.d.f8301f) {
                z12 = pa.d.f8300e;
            } else {
                if (!androidx.appcompat.app.b.f284a) {
                    Log.e("IDHelper", "1001");
                }
                z12 = androidx.appcompat.app.b.f285b;
            }
            if (z12) {
                if (g0.f8555a) {
                    Log.e("CotaApplication", "StdIDSDK isSupported");
                }
                if (pa.d.d) {
                    if (pa.d.f8301f) {
                        if (!pa.d.f8300e) {
                            Log.e("IDHelper", "1002");
                        } else if (Looper.myLooper() == Looper.getMainLooper()) {
                            Log.e("IDHelper", "1003");
                        } else {
                            i7 = 16 <= db.g.f5525a ? 10000 : 10001;
                            if (i7 != 10000) {
                                throw new RuntimeException(i7 + "");
                            }
                            mapK = q9.a.f8475a.k(pa.d.f8302g, db.a.g());
                        }
                        n0Var = new n0(str);
                    } else {
                        i7 = 16 <= db.g.f5525a ? 10000 : 10001;
                        if (i7 != 10000) {
                            throw new RuntimeException(i7 + "");
                        }
                        ArrayList arrayListG = db.a.g();
                        if (!androidx.appcompat.app.b.f284a) {
                            Log.e("IDHelper", "1001");
                        } else if (!androidx.appcompat.app.b.f285b) {
                            Log.e("IDHelper", "1002");
                        } else if (Looper.myLooper() == Looper.getMainLooper()) {
                            Log.e("IDHelper", "1003");
                        } else {
                            mapK = db.b.f5511a.k(androidx.appcompat.app.b.f286c, arrayListG);
                        }
                        HashMap map = new HashMap();
                        int size = arrayListG.size();
                        while (i10 < size) {
                            Object obj = arrayListG.get(i10);
                            i10++;
                            String str2 = (String) obj;
                            map.put(str2, str2 == "OUID_STATUS" ? "FALSE" : "");
                        }
                        mapK = map;
                    }
                    String str3 = mapK.get("GUID") == null ? "" : (String) mapK.get("GUID");
                    if (mapK.get("OUID") != null) {
                    }
                    "TRUE".equalsIgnoreCase(mapK.get("OUID_STATUS") != null ? (String) mapK.get("OUID_STATUS") : "FALSE");
                    if (mapK.get("AUID") != null) {
                    }
                    if (mapK.get("APID") != null) {
                    }
                    if (mapK.get("DUID") != null) {
                    }
                    n0Var = new n0(str3);
                } else {
                    Log.e("IDHelper", "1001");
                    n0Var = new n0(str);
                }
                udid = (String) n0Var.f8585a;
            }
        }
        if (udid != null && !udid.equals("")) {
            return udid;
        }
        if (!g0.f8555a) {
            return "";
        }
        Log.e("CotaApplication", "try getStdIds false");
        return "";
    }

    public static boolean I0() {
        String[] strArrSplit;
        int length;
        r rVarA = s.a();
        if (i(rVarA)) {
            return false;
        }
        String str = rVarA.f8624s;
        if (TextUtils.isEmpty(str) || (length = (strArrSplit = str.split("_")).length) <= 5) {
            return false;
        }
        int i7 = length - 2;
        return strArrSplit[i7].equals("P") || strArrSplit[i7].equals("POM");
    }

    public static String J(Context context) {
        Exception e10;
        String strI;
        MessageDigest messageDigest;
        try {
            strI = I(context);
            try {
                if (!TextUtils.isEmpty(strI) && (messageDigest = MessageDigest.getInstance("SHA-256")) != null) {
                    messageDigest.update(strI.getBytes(StandardCharsets.UTF_8));
                    byte[] bArrDigest = messageDigest.digest();
                    String strN = "";
                    for (byte b10 : bArrDigest) {
                        String hexString = Integer.toHexString(b10 & 255);
                        if (hexString.length() == 1) {
                            strN = a0.c.n(strN, "0");
                        }
                        strN = a0.c.n(strN, hexString);
                    }
                    return strN;
                }
                return "";
            } catch (Exception e11) {
                e10 = e11;
                z2.i.a(e10, new StringBuilder("getGUID Exception:"), "CommonUtil");
                return strI;
            }
        } catch (Exception e12) {
            e10 = e12;
            strI = "";
        }
    }

    public static boolean J0() {
        return SystemProperties.get("ro.product.brand").equalsIgnoreCase("realme");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, w9.c] */
    public static i0 K() {
        return (i0) i0.f8561b.getValue();
    }

    public static boolean K0() {
        r rVarA = s.a();
        if (i(rVarA)) {
            return false;
        }
        return rVarA.A;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, w9.c] */
    public static k0 L() {
        return (k0) k0.f8569b.getValue();
    }

    public static boolean L0() {
        return ((Boolean) ((x) f8516f.get(f8.b.TYPE_PAC)).a(Boolean.FALSE, "pref.query_result_silent_download")).booleanValue();
    }

    public static int M() {
        t tVarB = t.b();
        f8.b bVar = f8.b.TYPE_CARRIER;
        if (tVarB.c(bVar)) {
            return ((Integer) ((x) f8516f.get(bVar)).a(3, "pref.query_result_max_cancel_times")).intValue();
        }
        return Integer.MAX_VALUE;
    }

    public static boolean M0(Context context) {
        if (x1.b0.v(context.getContentResolver(), "com.oplus.cota.query_cota")) {
            return true;
        }
        if ((i0() ? false : x1.b0.v(context.getContentResolver(), "com.oplus.cota.query_pac")) || x1.b0.v(context.getContentResolver(), "com.oplus.cota.query_enterprise") || t.b().f8638e || x1.b0.v(context.getContentResolver(), "com.oplus.rsa_support")) {
            return true;
        }
        g0.a("CommonUtil", "not support query");
        return false;
    }

    public static int N(Context context) {
        NetworkInfo.State state;
        NetworkInfo.State state2;
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return 0;
        }
        NetworkInfo.State state3 = NetworkInfo.State.UNKNOWN;
        if (activeNetworkInfo.getType() == 1) {
            state = state3;
            state3 = activeNetworkInfo.getState();
        } else {
            state = activeNetworkInfo.getType() == 0 ? activeNetworkInfo.getState() : state3;
        }
        NetworkInfo.State state4 = NetworkInfo.State.CONNECTED;
        if (state3 == state4 || state3 == (state2 = NetworkInfo.State.CONNECTING)) {
            return 2;
        }
        if (state == state4 || state == state2) {
            return 1;
        }
        if (activeNetworkInfo.getState() != state4 && activeNetworkInfo.getState() != state2) {
            return 0;
        }
        g0.a("CommonUtil", "other NetworkState Type() : " + activeNetworkInfo.getType());
        return 3;
    }

    public static final boolean N0() {
        return OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.tablet");
    }

    public static int O(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return 0;
        }
        int type = activeNetworkInfo.getType();
        switch (type) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
                String extraInfo = activeNetworkInfo.getExtraInfo();
                return ("uniwap".equals(extraInfo) || "3gwap".equals(extraInfo)) ? 3 : 2;
            case 1:
                return 1;
            case 6:
                return 4;
            default:
                a0.c.w("unknown NetworkType Type() : ", type, "CommonUtil");
                return 5;
        }
    }

    public static boolean O0(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), d0()) == 1;
        } catch (Settings.SettingNotFoundException unused) {
            g0.b("CommonUtil", "can not find user setup status.");
            return false;
        }
    }

    public static String P() {
        return i(s.a()) ? "" : s.a().f8614h;
    }

    public static boolean P0(Context context) {
        return O(context) == 1;
    }

    public static int Q() {
        try {
            return Integer.parseInt(s.a().f8612f);
        } catch (Exception unused) {
            g0.a("CommonUtil", "getOperatorVersion error");
            return 1;
        }
    }

    public static void Q0(boolean z10) {
        StringBuilder sb = new StringBuilder("isLockNavigation:");
        sb.append(!z10);
        g0.a("CommonUtil", sb.toString());
        if (z10) {
            if (O0(CotaApplication.f5245c)) {
                try {
                    OplusActivityTaskManager.getInstance().startLockDeviceMode("com.oplus.cota", new String[]{"com.oplus.cota", "com.oplus.wirelesssettings"});
                } catch (RemoteException e10) {
                    g0.a("CommonUtil", "isLockNavigation:" + e10.getMessage());
                }
            }
            p(CotaApplication.f5245c, 23134208);
            return;
        }
        if (O0(CotaApplication.f5245c)) {
            try {
                OplusActivityTaskManager.getInstance().stopLockDeviceMode();
            } catch (RemoteException e11) {
                g0.a("CommonUtil", "isLockNavigation:" + e11.getMessage());
            }
        }
        p(CotaApplication.f5245c, 0);
    }

    public static SecretKey R() {
        byte[] bArrG1;
        if (f8512a != null) {
            return f8512a;
        }
        synchronized (f8513b) {
            try {
                if (f8512a != null) {
                    return f8512a;
                }
                if (CotaApplication.f5245c == null) {
                    g0.b("AesEvolutionUtils", "getOrCreateDek: application context is null");
                    return null;
                }
                SecretKey secretKeyS = S();
                String str = (String) f8515e.a("", "wrapped_dek");
                if (TextUtils.isEmpty(str)) {
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
                    keyGenerator.init(CpioConstants.C_IRUSR, new SecureRandom());
                    bArrG1 = keyGenerator.generateKey().getEncoded();
                    Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
                    cipher.init(1, secretKeyS);
                    byte[] iv = cipher.getIV();
                    f8515e.d(q(cipher.doFinal(bArrG1)) + "%IV1%" + q(iv), "wrapped_dek");
                } else {
                    try {
                        bArrG1 = G1(str, secretKeyS);
                    } catch (Exception e10) {
                        g0.b("AesEvolutionUtils", "unwrapDek failed, V3 unavailable (encrypt falls back to V2): " + e10.getMessage());
                        return null;
                    }
                }
                f8512a = new SecretKeySpec(bArrG1, "AES");
                return f8512a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static JSONObject R0(Map map) {
        JSONObject jSONObject = new JSONObject();
        if (!map.isEmpty()) {
            try {
                for (String str : map.keySet()) {
                    jSONObject.put(str, map.get(str));
                }
            } catch (Exception e10) {
                g0.d("CommonUtil", e10.getMessage());
            }
        }
        return jSONObject;
    }

    public static SecretKey S() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.containsAlias("cotalocalstorage_v3_master")) {
            KeyStore.Entry entry = keyStore.getEntry("cotalocalstorage_v3_master", null);
            if (entry instanceof KeyStore.SecretKeyEntry) {
                return ((KeyStore.SecretKeyEntry) entry).getSecretKey();
            }
            g0.d("AesEvolutionUtils", "getOrCreateMasterKey: invalid entry for alias, deleting and recreating");
            keyStore.deleteEntry("cotalocalstorage_v3_master");
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("cotalocalstorage_v3_master", 3).setBlockModes("CTR").setEncryptionPaddings("NoPadding").setKeySize(CpioConstants.C_IRUSR).build());
        return keyGenerator.generateKey();
    }

    public static long S0(byte[] bArr, int i7) {
        int i10 = i7 + 7;
        char c5 = bArr[i10];
        long j3 = c5 & 127;
        boolean z10 = (c5 & 128) != 0;
        for (int i11 = 6; i11 >= 0; i11--) {
            long j4 = j3 * 256;
            i10--;
            int i12 = bArr[i10];
            if (i12 < 0) {
                i12 += CpioConstants.C_IRUSR;
            }
            j3 = j4 + ((long) ((short) i12));
        }
        return z10 ? -j3 : j3;
    }

    public static int T() {
        return !((Boolean) ((x) f8516f.get(f8.b.TYPE_PAC)).a(Boolean.FALSE, "pref.query_result_silent_download")).booleanValue() ? 1 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0242 A[Catch: IOException -> 0x0246, TryCatch #2 {IOException -> 0x0246, blocks: (B:128:0x0237, B:130:0x0242, B:134:0x024a, B:136:0x024f), top: B:142:0x0237 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x024a A[Catch: IOException -> 0x0246, TryCatch #2 {IOException -> 0x0246, blocks: (B:128:0x0237, B:130:0x0242, B:134:0x024a, B:136:0x024f), top: B:142:0x0237 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x024f A[Catch: IOException -> 0x0246, TRY_LEAVE, TryCatch #2 {IOException -> 0x0246, blocks: (B:128:0x0237, B:130:0x0242, B:134:0x024a, B:136:0x024f), top: B:142:0x0237 }] */
    /* JADX WARN: Code duplicated, block: B:167:? A[SYNTHETIC] */
    public static boolean T0(String str) throws Throwable {
        Throwable th;
        BZip2CompressorInputStream bZip2CompressorInputStream;
        BZip2CompressorInputStream bZip2CompressorInputStream2;
        BZip2CompressorInputStream bZip2CompressorInputStreamU0;
        String str2;
        BZip2CompressorInputStream bZip2CompressorInputStream3;
        int i7;
        int i10;
        byte[] bArr;
        String str3 = "BspatchUtils";
        int i11 = 0;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty("/data/cota/diffzip.img") || TextUtils.isEmpty("/data/cota/newcustom.img")) {
            return false;
        }
        FileInputStream fileInputStream = new FileInputStream("/data/cota/diffzip.img");
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        RandomAccessFile randomAccessFile2 = new RandomAccessFile("/data/cota/newcustom.img", "rw");
        try {
            try {
                try {
                    if (fileInputStream.available() < 32) {
                        throw new IOException("Header.len < 32");
                    }
                    byte[] bArr2 = new byte[32];
                    for (int i12 = 0; i12 < 32; i12 += fileInputStream.read(bArr2, i12, 32 - i12)) {
                        try {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    if (bArr2[0] != 66 || bArr2[1] != 83 || bArr2[2] != 68 || bArr2[3] != 73 || bArr2[4] != 70 || bArr2[5] != 70 || bArr2[6] != 52 || bArr2[7] != 48) {
                        throw new IOException("Invalid header signature");
                    }
                    long jS0 = S0(bArr2, 8);
                    fileInputStream = fileInputStream;
                    long jS1 = S0(bArr2, 16);
                    long jS2 = S0(bArr2, 24);
                    if (jS0 < 0 || jS1 < 0 || jS2 < 0) {
                        throw new IOException("Invalid header lengths");
                    }
                    BZip2CompressorInputStream bZip2CompressorInputStreamU1 = U0(new FileInputStream("/data/cota/diffzip.img"), 32L, jS0);
                    try {
                        long j3 = jS0 + 32;
                        BZip2CompressorInputStream bZip2CompressorInputStreamU2 = U0(new FileInputStream("/data/cota/diffzip.img"), j3, jS1);
                        try {
                            bZip2CompressorInputStreamU0 = U0(new FileInputStream("/data/cota/diffzip.img"), j3 + jS1, -1L);
                            try {
                                int[] iArr = new int[3];
                                byte[] bArr3 = new byte[8];
                                byte[] bArr4 = new byte[16384];
                                int i13 = 0;
                                int i14 = 0;
                                while (true) {
                                    long j4 = i13;
                                    if (j4 >= jS2) {
                                        String str4 = str3;
                                        BZip2CompressorInputStream bZip2CompressorInputStream4 = bZip2CompressorInputStreamU1;
                                        BZip2CompressorInputStream bZip2CompressorInputStream5 = bZip2CompressorInputStreamU2;
                                        try {
                                            randomAccessFile.close();
                                            randomAccessFile2.close();
                                            fileInputStream.close();
                                            bZip2CompressorInputStream4.close();
                                            bZip2CompressorInputStream5.close();
                                            bZip2CompressorInputStreamU0.close();
                                            return true;
                                        } catch (IOException e10) {
                                            g0.b(str4, "patchFile,IOException:" + e10.getMessage());
                                            return true;
                                        }
                                    }
                                    while (i11 <= 2) {
                                        str2 = str3;
                                        int i15 = i11;
                                        long j6 = 0;
                                        while (j6 < 8) {
                                            int[] iArr2 = iArr;
                                            long j7 = j6;
                                            try {
                                                int i16 = bZip2CompressorInputStreamU1.read(bArr3, (int) j6, (int) (8 - j7));
                                                if (i16 == -1) {
                                                    throw new IOException("Bzip2 EOF");
                                                }
                                                j6 = j7 + ((long) i16);
                                                iArr = iArr2;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                bZip2CompressorInputStream2 = bZip2CompressorInputStreamU1;
                                                bZip2CompressorInputStream = bZip2CompressorInputStreamU2;
                                            }
                                        }
                                        int[] iArr3 = iArr;
                                        iArr3[i15] = (int) S0(bArr3, 0);
                                        i11 = i15 + 1;
                                        str3 = str2;
                                        iArr = iArr3;
                                    }
                                    int[] iArr4 = iArr;
                                    str2 = str3;
                                    try {
                                        if (iArr4[0] + i13 > jS2) {
                                            throw new IOException("Corrupt by wrong patch file.");
                                        }
                                        randomAccessFile2.seek(j4);
                                        long j10 = i14;
                                        randomAccessFile.seek(j10);
                                        int i17 = i14 >= 0 ? 0 : -i14;
                                        int i18 = iArr4[0];
                                        if (i17 < i18) {
                                            V0(bZip2CompressorInputStreamU2, randomAccessFile2, i17, bArr4);
                                            i7 = i13;
                                            i10 = i14;
                                            long j11 = iArr4[0] + i14;
                                            if (j11 > randomAccessFile.length()) {
                                                long length = (randomAccessFile.length() - j10) - ((long) i17);
                                                bZip2CompressorInputStream3 = bZip2CompressorInputStreamU1;
                                                bZip2CompressorInputStream = bZip2CompressorInputStreamU2;
                                                bArr = bArr4;
                                                try {
                                                    m(bZip2CompressorInputStream, randomAccessFile, randomAccessFile2, length, bArr);
                                                    V0(bZip2CompressorInputStream, randomAccessFile2, (int) (j11 - randomAccessFile.length()), bArr);
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                }
                                            } else {
                                                bZip2CompressorInputStream3 = bZip2CompressorInputStreamU1;
                                                bZip2CompressorInputStream = bZip2CompressorInputStreamU2;
                                                bArr = bArr4;
                                                m(bZip2CompressorInputStream, randomAccessFile, randomAccessFile2, iArr4[0] - i17, bArr);
                                            }
                                        } else {
                                            bZip2CompressorInputStream3 = bZip2CompressorInputStreamU1;
                                            bZip2CompressorInputStream = bZip2CompressorInputStreamU2;
                                            i7 = i13;
                                            i10 = i14;
                                            bArr = bArr4;
                                            V0(bZip2CompressorInputStream, randomAccessFile2, i18, bArr);
                                        }
                                        int i19 = iArr4[0];
                                        int i20 = i7 + i19;
                                        int i21 = i10 + i19;
                                        if (iArr4[1] + i20 > jS2) {
                                            throw new IOException("Corrupt by wrong patch file.");
                                        }
                                        randomAccessFile2.seek(i20);
                                        V0(bZip2CompressorInputStreamU0, randomAccessFile2, iArr4[1], bArr);
                                        i13 = i20 + iArr4[1];
                                        i14 = i21 + iArr4[2];
                                        bArr4 = bArr;
                                        i11 = 0;
                                        str3 = str2;
                                        iArr = iArr4;
                                        bZip2CompressorInputStreamU2 = bZip2CompressorInputStream;
                                        bZip2CompressorInputStreamU1 = bZip2CompressorInputStream3;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        bZip2CompressorInputStream3 = bZip2CompressorInputStreamU1;
                                        bZip2CompressorInputStream = bZip2CompressorInputStreamU2;
                                    }
                                    th = th;
                                    bZip2CompressorInputStream2 = bZip2CompressorInputStream3;
                                    str3 = str2;
                                    randomAccessFile.close();
                                    randomAccessFile2.close();
                                    fileInputStream.close();
                                    if (bZip2CompressorInputStream2 != null) {
                                        bZip2CompressorInputStream2.close();
                                    }
                                    if (bZip2CompressorInputStream != null) {
                                        bZip2CompressorInputStream.close();
                                    }
                                    if (bZip2CompressorInputStreamU0 != null) {
                                        throw th;
                                    }
                                    bZip2CompressorInputStreamU0.close();
                                    throw th;
                                }
                            } catch (Throwable th6) {
                                bZip2CompressorInputStream = bZip2CompressorInputStreamU2;
                                th = th6;
                                bZip2CompressorInputStreamU0 = bZip2CompressorInputStreamU0;
                                bZip2CompressorInputStream2 = bZip2CompressorInputStreamU1;
                            }
                        } catch (Throwable th7) {
                            bZip2CompressorInputStream = bZip2CompressorInputStreamU2;
                            th = th7;
                            bZip2CompressorInputStream2 = bZip2CompressorInputStreamU1;
                            bZip2CompressorInputStreamU0 = null;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        bZip2CompressorInputStream2 = bZip2CompressorInputStreamU1;
                        bZip2CompressorInputStreamU0 = null;
                        bZip2CompressorInputStream = null;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    th = th;
                }
            } catch (Throwable th10) {
                th = th10;
            }
            randomAccessFile.close();
            randomAccessFile2.close();
            fileInputStream.close();
            if (bZip2CompressorInputStream2 != null) {
                bZip2CompressorInputStream2.close();
            }
            if (bZip2CompressorInputStream != null) {
                bZip2CompressorInputStream.close();
            }
            if (bZip2CompressorInputStreamU0 != null) {
                throw th;
            }
            bZip2CompressorInputStreamU0.close();
            throw th;
        } catch (IOException e11) {
            g0.b(str3, "patchFile,IOException:" + e11.getMessage());
            throw th;
        }
        th = th;
        bZip2CompressorInputStreamU0 = null;
        bZip2CompressorInputStream2 = null;
        bZip2CompressorInputStream = null;
    }

    public static PackageInfo U(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            g0.b("CommonUtil", "can not find package: " + str);
            return null;
        }
    }

    public static BZip2CompressorInputStream U0(FileInputStream fileInputStream, long j3, long j4) throws IOException {
        if (j4 == -1) {
            fileInputStream.available();
        }
        long jSkip = 0;
        while (jSkip < j3) {
            jSkip += fileInputStream.skip(j3 - jSkip);
        }
        return new BZip2CompressorInputStream(new BufferedInputStream(fileInputStream));
    }

    public static int V(String str) {
        return str.hashCode() % TarArchiveEntry.MILLIS_PER_SECOND;
    }

    public static void V0(BZip2CompressorInputStream bZip2CompressorInputStream, RandomAccessFile randomAccessFile, int i7, byte[] bArr) throws IOException {
        int i10 = 0;
        while (i10 < i7) {
            int i11 = bZip2CompressorInputStream.read(bArr, 0, Math.min(i7 - i10, bArr.length));
            if (i11 < 0) {
                throw new IOException("Corrupt by wrong patch file");
            }
            randomAccessFile.write(bArr, 0, i11);
            i10 += i11;
        }
    }

    public static String W(Context context) {
        if (context == null) {
            return "";
        }
        if (x1.b0.v(context.getContentResolver(), "com.oplus.rsa_support")) {
            return x1.b0.r(context.getContentResolver(), "com.oplus.rsa.rsa_host_url");
        }
        g0.a("CommonUtil", "no support rsa, don't query");
        return "";
    }

    public static void W0(Context context) {
        ((PowerManager) context.getSystemService("power")).reboot("cota update");
    }

    public static int X(int i7, int i10) {
        if (i7 <= i10) {
            i10 = i7;
            i7 = i10;
        }
        return (new Random().nextInt(Integer.MAX_VALUE) % ((i7 - i10) + 1)) + i10;
    }

    public static void X0(String str) {
        HashMap map = f8516f;
        f8.b bVar = f8.b.TYPE_PAC;
        x xVar = (x) map.get(bVar);
        xVar.e(Boolean.TRUE, "load_".concat(str));
        int iIntValue = ((Integer) xVar.a(0, "already_load_count")).intValue() + 1;
        xVar.e(Integer.valueOf(iIntValue), "already_load_count");
        if (iIntValue == ((Integer) xVar.a(0, "count")).intValue()) {
            ((x) f8516f.get(bVar)).c("pref.query_result_json_data");
        }
    }

    public static SecretKey Y(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("CTR").setEncryptionPaddings("NoPadding").setKeySize(CpioConstants.C_IRUSR).build());
        return keyGenerator.generateKey();
    }

    public static void Y0(Context context, String str, ArrayMap arrayMap) {
        if (x1.b0.v(context.getContentResolver(), "com.oplus.cota.query_cota")) {
            Z0(context, str, arrayMap);
        } else {
            g0.a("CommonUtil", "cota not support");
        }
    }

    public static String Z(Context context) {
        String strR;
        if (x1.b0.v(context.getContentResolver(), "com.oplus.cota.dont_query")) {
            g0.a("CommonUtil", "don't query");
            strR = "";
        } else {
            strR = x1.b0.r(context.getContentResolver(), "com.oplus.cota.cota_host_url");
        }
        return "".equals(strR) ? "" : strR;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x006b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Z0(android.content.Context r5, java.lang.String r6, android.util.ArrayMap r7) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r8.a.Z0(android.content.Context, java.lang.String, android.util.ArrayMap):void");
    }

    public static boolean a(ArrayMap arrayMap) {
        if (!A0()) {
            return false;
        }
        arrayMap.put("trigger_mode", ((x) f8516f.get(f8.b.TYPE_COMPANY)).a(2, "pref.trigger_mode") + "");
        arrayMap.put("package_type", "ENT");
        return true;
    }

    public static int a0(Context context) {
        try {
            return new TelephonyManager((android.telephony.TelephonyManager) context.getSystemService("phone")).getSimCount();
        } catch (Exception e10) {
            g0.d("CommonUtil", "getSimCount " + e10.getMessage());
            return 2;
        }
    }

    public static void a1(Context context, String str, Map map) {
        long j3;
        g0.a("CommonUtil", "report to dcs : logTag=cota_report    eventID=" + str + "    map=" + R0(map).toString());
        n9.d dVar = j9.c.f6466a;
        androidx.appcompat.widget.e0 e0Var = new androidx.appcompat.widget.e0(context);
        e0Var.f716e = "";
        e0Var.f718g = "";
        e0Var.f717f = "cota_report";
        e0Var.a("logTag", "cota_report");
        e0Var.f718g = str;
        e0Var.a("eventID", str);
        e0Var.g(map);
        String str2 = ((String) e0Var.d) + "_" + ((String) e0Var.f717f) + "_" + ((String) e0Var.f718g);
        n9.d dVar2 = j9.c.f6466a;
        LruCache lruCache = dVar2.f7357c;
        Queue linkedList = (Queue) lruCache.get(str2);
        if (linkedList == null) {
            linkedList = new LinkedList();
            lruCache.put(str2, linkedList);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        linkedList.add(Long.valueOf(jElapsedRealtime));
        Object objPeek = linkedList.peek();
        while (true) {
            Long l2 = (Long) objPeek;
            j3 = dVar2.f7356b;
            if (l2 == null || l2.longValue() >= jElapsedRealtime - j3) {
                break;
            }
            linkedList.poll();
            objPeek = linkedList.peek();
        }
        long size = linkedList.size();
        int i7 = dVar2.f7355a;
        boolean z10 = size <= ((long) i7);
        if (!z10 && size % ((long) 10) == 1) {
            Log.w("OplusTrack-FireWall", "Chatty!!! Allow " + i7 + "/" + j3 + "ms, but " + str2 + " request " + size + " in the recent period.");
        }
        if (z10) {
            try {
                n9.g.a(new androidx.activity.b(12, e0Var));
                return;
            } catch (Exception e10) {
                Log.e("OplusTrack-OplusTrack", e10.toString());
                return;
            }
        }
        m0 m0Var = n9.b.f7352a;
        m0Var.getClass();
        Context applicationContext = ((Context) e0Var.f714b).getApplicationContext();
        if (applicationContext == null) {
            Log.e("OplusTrack-ChattyEventTracker", "context is empty.");
        } else {
            n9.g.a(new androidx.emoji2.text.j(m0Var, applicationContext, e0Var, 5));
        }
    }

    public static void b(ArrayMap arrayMap) {
        r rVarC = s.c(t.b().f8645m.f5727a);
        if (i(rVarC)) {
            return;
        }
        arrayMap.put("package_name", rVarC.f8623r);
        arrayMap.put("package_version_name", rVarC.f8624s);
    }

    public static int b0(GuideActivity guideActivity) {
        int identifier = guideActivity.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier <= 0) {
            return 0;
        }
        try {
            return guideActivity.getResources().getDimensionPixelSize(identifier);
        } catch (Exception e10) {
            g0.d("CommonUtil", "Context.getStatusBarHeight, failed: " + e10.getMessage());
            return 0;
        }
    }

    public static void b1(Context context) {
        for (f8.b bVar : f8516f.keySet()) {
            String str = (String) ((x) f8516f.get(bVar)).a("", "pref.query_result_json_data");
            if (!TextUtils.isEmpty(str)) {
                try {
                    s.g(new JSONObject(str));
                    if (bVar != f8.b.TYPE_CARRIER) {
                        f8.b bVar2 = f8.b.TYPE_COMPANY;
                        if (bVar == bVar2) {
                            t.b().f8645m = bVar2;
                        } else if (bVar == f8.b.TYPE_PAC) {
                            c1(context);
                        }
                    } else if (D0()) {
                        t.b().f8646n = (f8.h) f8515e.f8658a.get(String.valueOf(G(context)));
                    }
                } catch (JSONException e10) {
                    g0.d("CommonUtil", e10.getMessage());
                }
            }
        }
    }

    public static void c(ArrayMap arrayMap) {
        arrayMap.put("timestamp", System.currentTimeMillis() + "");
        arrayMap.put("package_type", I0() ? "POM" : "COTA");
    }

    public static final int c0() {
        try {
            return SystemProperties.getInt("persist.sys.cota.total_timeout", 60000);
        } catch (Exception unused) {
            g0.b("CommonUtil", "getTotalTimeoutFromProperties exception");
            return 60000;
        }
    }

    public static void c1(Context context) {
        f8.b bVar = f8.b.TYPE_PAC;
        HashMap mapH = H();
        if (mapH.size() <= 0) {
            if (mapH.size() == 0 && !D1(context) && ((x) f8516f.get(bVar)).S.contains("pref.query_result_json_data")) {
                ((x) f8516f.get(bVar)).c("pref.query_result_json_data");
                return;
            }
            return;
        }
        Iterator it = mapH.values().iterator();
        while (it.hasNext()) {
            String str = ((g8.a) it.next()).f6075b;
            if (!((Boolean) ((x) f8516f.get(bVar)).a(Boolean.FALSE, okio.a.k("load_", str))).booleanValue()) {
                PersistableBundle persistableBundle = new PersistableBundle();
                persistableBundle.putString("packageName", str);
                d1(context, V(str), persistableBundle);
            }
        }
    }

    public static void d(ArrayMap arrayMap) {
        arrayMap.put("timestamp", System.currentTimeMillis() + "");
    }

    public static String d0() {
        try {
            return com.oplus.wrapper.provider.Settings.Secure.USER_SETUP_COMPLETE;
        } catch (Exception e10) {
            g0.d("CommonUtil", "getUserSetupComplete " + e10.getMessage());
            return "user_setup_complete";
        }
    }

    public static void d1(Context context, int i7, PersistableBundle persistableBundle) {
        try {
            g0.a("CommonUtil", "jobId = " + i7);
            JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
            if (jobScheduler != null) {
                JobInfo.Builder builder = new JobInfo.Builder(i7, new ComponentName(context.getPackageName(), AppointmentDownloadJobService.class.getName()));
                String string = "";
                if (persistableBundle != null) {
                    builder.setExtras(persistableBundle);
                    string = persistableBundle.getString("packageName", "");
                    g0.a("CommonUtil", "scheduleConnectivityJob: extra=" + persistableBundle);
                }
                if (i7 != 20200511 && i7 != 20230615 && (TextUtils.isEmpty(string) || i7 != V(string))) {
                    if (i7 == 20211019) {
                        JobInfo.Builder builder2 = new JobInfo.Builder(20211019, new ComponentName(context.getPackageName(), FirstConnectNetOrWifiJobService.class.getName()));
                        OplusJobInfo.Builder builder3 = new OplusJobInfo.Builder(builder2);
                        builder3.setExtraJob(true);
                        builder3.setRequiresProtectFore(true, OplusJobInfo.PROTECT_FORE_NET);
                        builder2.setRequiredNetworkType(1);
                        jobScheduler.schedule(builder2.build());
                        return;
                    }
                    if (i7 != 20200505) {
                        if (i7 == 20230629) {
                            f1(context, i7);
                            return;
                        }
                        return;
                    }
                    int iIntValue = ((Integer) ((x) f8516f.get(t.b().f8645m)).a(0, "pref.report_result_again")).intValue();
                    g0.a("CommonUtil", "isRetry = " + iIntValue);
                    if (iIntValue != 0) {
                        f1(context, 20200505);
                        return;
                    } else {
                        jobScheduler.cancel(20200505);
                        return;
                    }
                }
                OplusJobInfo.Builder builder4 = new OplusJobInfo.Builder(builder);
                builder4.setExtraJob(true);
                builder4.setRequiresProtectFore(true, OplusJobInfo.PROTECT_FORE_NET);
                builder.setRequiredNetworkType(2);
                g0.a("CommonUtil", "result = " + jobScheduler.schedule(builder.build()));
                if (i7 == 20200511) {
                    ((x) f8516f.get(t.b().f8645m)).e(1, "pref.wifi_appointment");
                }
            }
        } catch (Exception e10) {
            g0.a("CommonUtil", "scheduleConnectivityJob error: " + e10);
        }
    }

    public static final String e(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                sb.append("0".concat(hexString));
            } else {
                sb.append(hexString);
            }
        }
        return sb.toString().toLowerCase(Locale.getDefault());
    }

    public static int e0(Context context) {
        int iO = O(context);
        if (iO == 1) {
            return 0;
        }
        if (iO == 2) {
            return z7.e.k().i() ? 0 : 2;
        }
        return z7.e.k().i() ? 3 : 1;
    }

    public static void e1(Context context, String str) {
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("packageName", str);
        d1(context, V(str), persistableBundle);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003d A[PHI: r3
      0x003d: PHI (r3v3 java.io.FileInputStream) = (r3v2 java.io.FileInputStream), (r3v4 java.io.FileInputStream) binds: [B:20:0x003b, B:22:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    public static String f(File file) throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArr = new byte[1024];
        FileInputStream fileInputStream2 = null;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("md5");
            try {
                fileInputStream = new FileInputStream(file);
                while (true) {
                    try {
                        int i7 = fileInputStream.read(bArr);
                        if (i7 <= 0) {
                            break;
                        }
                        byte[] bArr2 = new byte[i7];
                        System.arraycopy(bArr, 0, bArr2, 0, i7);
                        messageDigest.update(bArr2);
                    } catch (FileNotFoundException unused) {
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    } catch (IOException unused2) {
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream2 = fileInputStream;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                }
                String strE = e(messageDigest.digest());
                try {
                    fileInputStream.close();
                } catch (IOException unused4) {
                }
                return strE;
            } catch (FileNotFoundException unused5) {
                fileInputStream = null;
            } catch (IOException unused6) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException | NoSuchAlgorithmException unused7) {
        }
    }

    public static boolean f0() {
        return ((Boolean) ((x) f8516f.get(f8.b.TYPE_COMPANY)).a(Boolean.FALSE, "has_pending_company")).booleanValue();
    }

    public static void f1(Context context, int i7) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        long jX = ((long) X(-900, 900)) * 1000;
        JobInfo.Builder builder = new JobInfo.Builder(i7, new ComponentName(context.getPackageName(), ConnectivityJobService.class.getName()));
        builder.setMinimumLatency((((long) 3600) * 1000) + jX);
        builder.setRequiredNetworkType(1);
        builder.setPersisted(true);
        jobScheduler.schedule(builder.build());
    }

    public static void g(int i7, Context context, String str) {
        Intent intent = new Intent("oplus.cota.action.ALARM_RECEIVER");
        intent.setClass(context, AlarmReceiver.class);
        intent.putExtra("from", str);
        ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, i7, intent, 201326592));
        g0.a("CommonUtil", "cancel alarm from:".concat(str));
    }

    public static boolean g0() {
        return ((Boolean) ((x) f8516f.get(f8.b.TYPE_CARRIER)).a(Boolean.FALSE, "has_pending_cota")).booleanValue();
    }

    public static void g1(Context context) {
        ArrayMap arrayMap = new ArrayMap();
        c(arrayMap);
        b(arrayMap);
        boolean zA = a(arrayMap);
        a0.c.u(arrayMap, new StringBuilder("report sendDiscardDownloadEvent : "), "StatisticsUtil");
        if (zA) {
            a1(context, "cota_status_discard_download", arrayMap);
        } else {
            Y0(context, "cota_status_discard_download", arrayMap);
        }
    }

    public static void h(Context context, int i7) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        g0.a("CommonUtil", "cancel job: " + i7);
        jobScheduler.cancel(i7);
    }

    public static boolean h0() {
        return ((Boolean) ((x) f8516f.get(f8.b.TYPE_PAC)).a(Boolean.FALSE, "has_pending_pac")).booleanValue();
    }

    public static void h1(GuideActivity guideActivity, int i7) {
        ArrayMap arrayMap = new ArrayMap();
        c(arrayMap);
        b(arrayMap);
        arrayMap.put("package_progress", i7 + "");
        a0.c.u(arrayMap, new StringBuilder("report sendDownloadAbort : "), "StatisticsUtil");
        Z0(guideActivity, "cota_download_abort", arrayMap);
    }

    public static boolean i(r rVar) {
        if (rVar != null && rVar.I != null) {
            return false;
        }
        boolean z10 = g0.f8555a;
        return true;
    }

    public static boolean i0() {
        return ((Boolean) f8515e.a(Boolean.FALSE, "pref.query_sucess")).booleanValue();
    }

    public static void i1(Context context, String str, String str2) {
        ArrayMap arrayMap = new ArrayMap();
        c(arrayMap);
        b(arrayMap);
        boolean zA = a(arrayMap);
        arrayMap.put("install_from", str);
        arrayMap.put("prompt_times", str2);
        a0.c.u(arrayMap, new StringBuilder("report sendInstallSuccessEvent : "), "StatisticsUtil");
        if (zA) {
            a1(context, "cota_status_install_success", arrayMap);
        } else {
            Y0(context, "cota_status_install_success", arrayMap);
        }
    }

    public static boolean j(List list, List list2) {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (str.matches((String) it2.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean j0(Context context) {
        if (context == null) {
            return false;
        }
        boolean z10 = ((Integer) ((x) f8516f.get(f8.b.TYPE_CARRIER)).a(0, "pref.cancel_update_times")).intValue() >= M();
        if (z10) {
            g0.a("CommonUtil", "cota has skip.");
            z1(false);
        }
        return z10;
    }

    public static void j1(Context context, int i7, int i10, String str, String str2, long j3, int i11) {
        ArrayMap arrayMap = new ArrayMap();
        d(arrayMap);
        arrayMap.put("install_type", String.valueOf(i7));
        arrayMap.put("result_code", String.valueOf(i10));
        arrayMap.put("app_name", str);
        arrayMap.put("app_ver_code", j3 == 0 ? "" : String.valueOf(j3));
        arrayMap.put("app_ver_name", str2);
        arrayMap.put("result_status", String.valueOf(i11));
        g0.a("StatisticsUtil", "report install_apk: " + arrayMap);
        Z0(context, "install_apk", arrayMap);
    }

    public static void k(Context context) {
        try {
            ArrayList arrayListA = z7.e.k().m(2).a(context);
            int size = arrayListA.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayListA.get(i7);
                i7++;
                o(new File("/data/cota//" + ((f8.d) obj).f5736f + ".png"));
            }
        } catch (Exception e10) {
            g0.b("CommonUtil", "clearAllPacPngFiles failed:" + e10);
        }
    }

    public static boolean k0(Context context) throws Throwable {
        int i7;
        if (context == null) {
            return false;
        }
        String strA = h9.a.a(context.getContentResolver(), "cota_has_skipped_pom");
        if (strA != null) {
            try {
                i7 = Integer.parseInt(strA);
            } catch (NumberFormatException unused) {
                i7 = 0;
            }
        } else {
            i7 = 0;
        }
        boolean z10 = i7 >= M();
        if (z10) {
            g0.a("CommonUtil", "pom has skip.");
            z1(false);
        }
        return z10;
    }

    public static void k1(Context context, String str) {
        g0.a("StatisticsUtil", "sendUserunselectedEvent");
        if (K0()) {
            g0.a("StatisticsUtil", "silentDownload no user motion, skip.");
        } else {
            j1(context, 1, 0, str, "", 0L, 5);
        }
    }

    public static void l(String str) {
        g0.a("CommonUtil", "delete downloaded file: ".concat(str));
        o(new File(a0.c.o("/data/cota//", str, ".zip")));
        o(new File(a0.c.o("/data/cota//", str, ".img")));
        o(new File(a0.c.o("/data/cota//", str, ".tmp")));
    }

    public static void l0(Window window) {
        View decorView;
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        int systemUiVisibility = decorView.getSystemUiVisibility() | 4866;
        decorView.setSystemUiVisibility(systemUiVisibility);
        window.getDecorView().setOnSystemUiVisibilityChangeListener(new b(window, systemUiVisibility, 0));
    }

    public static void l1(Context context, String str, String str2, String str3, String str4) {
        ArrayMap arrayMap = new ArrayMap();
        c(arrayMap);
        b(arrayMap);
        boolean zA = a(arrayMap);
        arrayMap.put("download_from", str);
        arrayMap.put("prompt_times", str4);
        arrayMap.put("downloadTime", str2);
        arrayMap.put("networkType", str3);
        a0.c.u(arrayMap, new StringBuilder("report sendPkgDownloadSuccessEvent : "), "StatisticsUtil");
        if (zA) {
            a1(context, "cota_status_download_success", arrayMap);
        } else {
            Y0(context, "cota_status_download_success", arrayMap);
        }
    }

    public static void m(BZip2CompressorInputStream bZip2CompressorInputStream, RandomAccessFile randomAccessFile, RandomAccessFile randomAccessFile2, long j3, byte[] bArr) throws IOException {
        byte[] bArr2 = new byte[bArr.length];
        int i7 = 0;
        while (true) {
            long j4 = i7;
            if (j4 >= j3) {
                return;
            }
            int iMin = (int) Math.min(j3 - j4, bArr.length);
            int i10 = 0;
            while (i10 < iMin) {
                i10 += bZip2CompressorInputStream.read(bArr, i10, iMin - i10);
                if (i10 < 0) {
                    throw new IOException("Corrupt by wrong patch file");
                }
            }
            int i11 = 0;
            while (i11 < iMin) {
                i11 += randomAccessFile.read(bArr2, i11, iMin - i11);
                if (i11 < 0) {
                    throw new IOException("Corrupt by wrong patch file");
                }
            }
            for (int i12 = 0; i12 < i11; i12++) {
                bArr[i12] = (byte) (bArr[i12] + bArr2[i12]);
            }
            randomAccessFile2.write(bArr, 0, i11);
            i7 += i11;
        }
    }

    public static void m0(Window window) {
        View decorView;
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        if (j == null) {
            j = new Handler();
        }
        int systemUiVisibility = decorView.getSystemUiVisibility() | 4610;
        int systemUiVisibility2 = decorView.getSystemUiVisibility() | 2562;
        window.setNavigationBarColor(0);
        decorView.setSystemUiVisibility(systemUiVisibility);
        j.postDelayed(new a8.c(systemUiVisibility2, 8, window), 200L);
        decorView.setOnSystemUiVisibilityChangeListener(new b(window, systemUiVisibility2, 1));
    }

    public static void m1(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        ArrayMap arrayMap = new ArrayMap();
        c(arrayMap);
        b(arrayMap);
        boolean zA = a(arrayMap);
        arrayMap.put("download_from", str);
        arrayMap.put("prompt_times", str4);
        arrayMap.put("downloadTime", str2);
        arrayMap.put("networkType", str3);
        arrayMap.put("download_domain", str5);
        arrayMap.put("download_ip", str6);
        a0.c.u(arrayMap, new StringBuilder("report sendPkgFreeDownloadSuccessEvent : "), "StatisticsUtil");
        if (zA) {
            a1(context, "cota_status_download_success", arrayMap);
        } else {
            Y0(context, "cota_status_download_success", arrayMap);
        }
    }

    public static String n(String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            if (!(TextUtils.isEmpty(str) ? false : str.endsWith("%AESK3%"))) {
                if (TextUtils.isEmpty(str) ? false : str.contains("%AESK2%")) {
                    String[] strArrSplit = str.split("%AESK2%");
                    str2 = strArrSplit[0];
                    String str3 = strArrSplit[1];
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                        try {
                            String[] strArrSplit2 = str2.split("%IV1%");
                            byte[] bArrDecodeBase64 = Base64.decodeBase64(strArrSplit2[0].getBytes("utf-8"));
                            byte[] bArrDecodeBase65 = Base64.decodeBase64(strArrSplit2[1].getBytes("utf-8"));
                            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                            keyStore.load(null);
                            KeyStore.SecretKeyEntry secretKeyEntry = (KeyStore.SecretKeyEntry) keyStore.getEntry("cotalocalstorage" + str3, null);
                            if (secretKeyEntry != null) {
                                SecretKey secretKey = secretKeyEntry.getSecretKey();
                                Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
                                cipher.init(2, secretKey, new IvParameterSpec(bArrDecodeBase65));
                                return new String(cipher.doFinal(bArrDecodeBase64), "utf-8");
                            }
                        } catch (Exception e10) {
                            z2.i.a(e10, new StringBuilder("decrypt data v2 error: "), "AesEvolutionUtils");
                        }
                    } else if (TextUtils.isEmpty(str2)) {
                        return "";
                    }
                } else {
                    if (!(TextUtils.isEmpty(str) ? false : str.contains("%AESK1%"))) {
                        return str;
                    }
                    String[] strArrSplit3 = str.split("%AESK1%");
                    str2 = strArrSplit3[0];
                    String str4 = strArrSplit3[1];
                    if (!str2.isEmpty() && !str4.isEmpty()) {
                        try {
                            String[] strArrSplit4 = str2.split("%IV1%");
                            byte[] bArrDecodeBase66 = Base64.decodeBase64(strArrSplit4[0].getBytes("utf-8"));
                            byte[] bArrDecodeBase67 = Base64.decodeBase64(strArrSplit4[1].getBytes("utf-8"));
                            SecretKeySpec secretKeySpec = new SecretKeySpec(Base64.decodeBase64(str4.getBytes("utf-8")), "AES");
                            Cipher cipher2 = Cipher.getInstance("AES/CTR/NoPadding");
                            cipher2.init(2, secretKeySpec, new IvParameterSpec(bArrDecodeBase67));
                            return new String(cipher2.doFinal(bArrDecodeBase66), "utf-8");
                        } catch (Exception e11) {
                            z2.i.a(e11, new StringBuilder("decrypt data with old way error: "), "AesEvolutionUtils");
                        }
                    }
                }
                return str2;
            }
            String strH = okio.a.h(str, 7, 0);
            if (!TextUtils.isEmpty(strH)) {
                try {
                    SecretKey secretKeyR = R();
                    if (secretKeyR != null) {
                        String[] strArrSplit5 = strH.split("%IV1%");
                        if (strArrSplit5.length < 2) {
                            return strH;
                        }
                        byte[] bArrDecodeBase68 = Base64.decodeBase64(strArrSplit5[0].getBytes("utf-8"));
                        byte[] bArrDecodeBase69 = Base64.decodeBase64(strArrSplit5[1].getBytes("utf-8"));
                        Cipher cipher3 = Cipher.getInstance("AES/CTR/NoPadding");
                        cipher3.init(2, secretKeyR, new IvParameterSpec(bArrDecodeBase69));
                        return new String(cipher3.doFinal(bArrDecodeBase68), "utf-8");
                    }
                } catch (Exception e12) {
                    z2.i.a(e12, new StringBuilder("decrypt data v3 error: "), "AesEvolutionUtils");
                }
                return strH;
            }
        }
        return "";
    }

    public static void n0(Context context, int i7) {
        ComponentName componentName;
        if (i7 == 20200505) {
            componentName = new ComponentName(context.getPackageName(), ConnectivityJobService.class.getName());
        } else if (i7 != 20200511) {
            componentName = i7 != 20211019 ? null : new ComponentName(context.getPackageName(), FirstConnectNetOrWifiJobService.class.getName());
        } else {
            componentName = new ComponentName(context.getPackageName(), AppointmentDownloadJobService.class.getName());
        }
        if (!s(context, i7, componentName)) {
            d1(context, i7, null);
            return;
        }
        g0.a("CommonUtil", "job " + i7 + " already exists");
    }

    public static void n1(Context context) {
        ArrayMap arrayMap = new ArrayMap();
        d(arrayMap);
        a0.c.u(arrayMap, new StringBuilder("report sendPkgQueryEvent : "), "StatisticsUtil");
        Y0(context, "cota_status_pkg_query", arrayMap);
    }

    public static void o(File file) {
        if (!file.exists()) {
            g0.b("CommonUtil", file.getName() + " not exist");
            return;
        }
        g0.a("CommonUtil", "deleting " + file.getName());
        if (file.isFile()) {
            if (file.delete()) {
                return;
            }
            g0.b("CommonUtil", file.getName() + " delete failed");
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                if (file.delete()) {
                    return;
                }
                g0.b("CommonUtil", file.getName() + " delete failed");
                return;
            }
            for (File file2 : fileArrListFiles) {
                o(file2);
            }
            if (file.delete()) {
                return;
            }
            g0.b("CommonUtil", file.getName() + " delete failed");
        }
    }

    public static boolean o0() {
        return ((Integer) ((x) f8516f.get(f8.b.TYPE_PAC)).a(0, "pref.query_result_domain_type")).intValue() == 2;
    }

    public static void o1(Context context, String str) {
        ArrayMap arrayMap = new ArrayMap();
        d(arrayMap);
        arrayMap.put("error_code", str);
        a0.c.u(arrayMap, new StringBuilder("report sendPkgQueryInvalidEvent : "), "StatisticsUtil");
        Y0(context, "cota_status_pkg_query_invalid", arrayMap);
    }

    public static void p(Context context, int i7) {
        if (context == null) {
            return;
        }
        try {
            new StatusBarManager((android.app.StatusBarManager) context.getSystemService("statusbar")).disable(i7);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static boolean p0(Context context) {
        List<SubscriptionInfo> activeSubscriptionInfoList = ((android.telephony.SubscriptionManager) context.getSystemService("telephony_subscription_service")).getActiveSubscriptionInfoList();
        return activeSubscriptionInfoList != null && activeSubscriptionInfoList.size() > 0;
    }

    public static void p1(Context context) {
        ArrayMap arrayMap = new ArrayMap();
        c(arrayMap);
        b(arrayMap);
        if (a(arrayMap)) {
            arrayMap.put("verify_fail_info", "code:" + h0.e("my_company"));
            a1(context, "cota_status_pkg_verify_fail", arrayMap);
        } else {
            arrayMap.put("verify_fail_info", "code:" + h0.e("my_carrier"));
            Y0(context, "cota_status_pkg_verify_fail", arrayMap);
        }
        a0.c.u(arrayMap, new StringBuilder("report sendPkgVerifyFailEvent : "), "StatisticsUtil");
    }

    public static String q(byte[] bArr) {
        return new String(Base64.encodeBase64(bArr), "utf-8");
    }

    public static boolean q0() {
        int iIntValue = ((Integer) ((x) f8516f.get(f8.b.TYPE_APP_ICON)).a(3, "status")).intValue();
        return iIntValue == 2 || iIntValue == 1;
    }

    public static void q1(Context context, String str, String str2) throws Throwable {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("timestamp", System.currentTimeMillis() + "");
        arrayMap.put("is_remove", str);
        arrayMap.put("pipeline_key", str2);
        String strA = h9.a.a(context.getContentResolver(), "pref.client_id");
        arrayMap.put("channel", strA != null ? strA : "");
        a0.c.u(arrayMap, new StringBuilder("report sendRemoveApkFromFwEvent : "), "StatisticsUtil");
        Y0(context, "remove_apk", arrayMap);
    }

    public static String r(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            SecretKey secretKeyR = R();
            if (secretKeyR != null) {
                Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
                cipher.init(1, secretKeyR);
                byte[] iv = cipher.getIV();
                str2 = iv == null ? "" : q(cipher.doFinal(str.getBytes("utf-8"))) + "%IV1%" + q(iv) + "%AESK3%";
            }
        } catch (Exception e10) {
            z2.i.a(e10, new StringBuilder("encrypt data v3 error: "), "AesEvolutionUtils");
        }
        if (!TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str2) ? false : str2.endsWith("%AESK3%")) {
                return str2;
            }
        }
        long jNanoTime = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        sb.append(Long.toString(jNanoTime));
        StringBuffer stringBuffer = new StringBuffer();
        for (int i7 = 0; i7 < 10; i7++) {
            int iRandom = (int) (Math.random() * ((double) 62));
            if (iRandom == 62) {
                iRandom--;
            }
            stringBuffer.append("ABCDEFGHIJKLMNOPQRDTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(iRandom));
        }
        sb.append(stringBuffer.toString());
        String string = sb.toString();
        String strK = okio.a.k("cotalocalstorage", string);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strK)) {
            try {
                SecretKey secretKeyY = Y(strK);
                Cipher cipher2 = Cipher.getInstance("AES/CTR/NoPadding");
                cipher2.init(1, secretKeyY);
                byte[] iv2 = cipher2.getIV();
                if (iv2 != null) {
                    str = q(cipher2.doFinal(str.getBytes("utf-8"))) + "%IV1%" + q(iv2);
                }
            } catch (Exception e11) {
                z2.i.a(e11, new StringBuilder("encrypt data v2 error: "), "AesEvolutionUtils");
            }
        } else if (TextUtils.isEmpty(str)) {
            str = "";
        }
        return str + "%AESK2%" + string;
    }

    public static boolean r0() {
        r rVarB = s.b();
        return !i(rVarB) && rVarB.f8617l == 1;
    }

    public static void r1(Context context) {
        SubscriptionInfo defaultDataSubscriptionInfo;
        ArrayMap arrayMap = new ArrayMap();
        d(arrayMap);
        SubscriptionManager subscriptionManager = new SubscriptionManager((android.telephony.SubscriptionManager) context.getSystemService("telephony_subscription_service"));
        arrayMap.put("sim_status", "false");
        arrayMap.put("sim_carrier_name", "");
        arrayMap.put("sim_carrier_id", "");
        try {
            defaultDataSubscriptionInfo = subscriptionManager.getDefaultDataSubscriptionInfo();
        } catch (Exception e10) {
            g0.d("StatisticsUtil", "getDefaultDataCardSlotIndex " + e10.getMessage());
            defaultDataSubscriptionInfo = null;
        }
        if (defaultDataSubscriptionInfo != null) {
            arrayMap.put("sim_status", "true");
            f8515e.d(Boolean.TRUE, "pref.sim_plugin");
            try {
                arrayMap.put("sim_carrier_name", r(defaultDataSubscriptionInfo.getCarrierName().toString()));
                arrayMap.put("sim_carrier_id", r(Integer.toString(defaultDataSubscriptionInfo.getCarrierId())));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else if (((Boolean) f8515e.a(Boolean.FALSE, "pref.sim_already_report_false")).booleanValue()) {
            return;
        } else {
            f8515e.d(Boolean.TRUE, "pref.sim_already_report_false");
        }
        a0.c.u(arrayMap, new StringBuilder("report sendSimCardStatus : "), "StatisticsUtil");
        Y0(context, "simcard_status", arrayMap);
    }

    public static boolean s(Context context, int i7, ComponentName componentName) {
        JobInfo pendingJob;
        ComponentName service;
        if (componentName == null || (pendingJob = ((JobScheduler) context.getSystemService("jobscheduler")).getPendingJob(i7)) == null || pendingJob.getId() != i7 || (service = pendingJob.getService()) == null || !service.getClassName().equals(componentName.getClassName())) {
            return false;
        }
        g0.a("CommonUtil", "job " + i7 + " already exists");
        return true;
    }

    public static boolean s0() {
        return 7 == ((Integer) ((x) f8516f.get(f8.b.TYPE_CARRIER)).a(0, "pref.cota_download_status")).intValue();
    }

    public static void s1(Context context, String str) {
        ArrayMap arrayMap = new ArrayMap();
        c(arrayMap);
        b(arrayMap);
        arrayMap.put("click_from", str);
        a0.c.u(arrayMap, new StringBuilder("report sendTimesClickNotNow : "), "StatisticsUtil");
        Y0(context, "times_click_notnow", arrayMap);
    }

    public static boolean t() {
        ArrayList<String> stringArrayList;
        ArrayMap arrayMap = h0.f8558a;
        HashMap map = new HashMap();
        try {
            Bundle cotaInfo = OplusOperatorManager.getInstance().getCotaInfo("getCotaModuleImagePaths");
            if (cotaInfo != null && (stringArrayList = cotaInfo.getStringArrayList("modules_image_path")) != null && !stringArrayList.isEmpty()) {
                int size = stringArrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    String str = stringArrayList.get(i7);
                    i7++;
                    String[] strArrSplit = str.split("=");
                    if (strArrSplit.length >= 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1])) {
                        map.put(strArrSplit[0], strArrSplit[1]);
                    }
                }
            }
        } catch (Exception e10) {
            g0.b("OplusOperatorInterface", e10.getMessage());
        }
        g0.a("OplusOperatorInterface", "getCustomBackupPath:" + map);
        String str2 = (String) map.get(map.containsKey("my_carrier") ? "my_carrier" : "my_company");
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return new File(str2).exists();
    }

    public static boolean t0(Context context) {
        r rVarC = s.c(t.b().f8645m.f5727a);
        if (i(rVarC) || context == null) {
            return false;
        }
        long j3 = Long.parseLong(rVarC.f8611e);
        long jLongValue = ((Long) ((x) f8516f.get(t.b().f8645m)).a(0L, "pref.downloaded_size")).longValue();
        String str = "DownloadHelper:" + j3 + "," + jLongValue;
        if (g0.f8555a) {
            Log.d("CotaApplication", str);
        }
        return j3 == 0 || jLongValue == 0 || j3 == jLongValue;
    }

    public static void t1(Context context, String str) {
        ArrayMap arrayMap = new ArrayMap();
        c(arrayMap);
        b(arrayMap);
        arrayMap.put("click_from", str);
        a0.c.u(arrayMap, new StringBuilder("report sendTimesClickReboot : "), "StatisticsUtil");
        Y0(context, "times_click_reboot", arrayMap);
    }

    public static void u(int i7, Context context, String str) {
        new Thread(new androidx.activity.f(i7, context, str)).start();
    }

    public static boolean u0() {
        r rVarA = s.a();
        return !i(rVarA) && rVarA.f8630y && rVarA.f8631z;
    }

    public static void u1(String str) {
        ArrayMap arrayMap = new ArrayMap();
        c(arrayMap);
        b(arrayMap);
        arrayMap.put("click_from", str);
        a0.c.u(arrayMap, new StringBuilder("report sendTimesClickSkip : "), "StatisticsUtil");
    }

    public static int v(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return 0;
        }
        int type = activeNetworkInfo.getType();
        if (type == 1) {
            return 1;
        }
        if (type != 0) {
            return 0;
        }
        int subtype = activeNetworkInfo.getSubtype();
        android.telephony.TelephonyManager telephonyManager = (android.telephony.TelephonyManager) context.getSystemService("phone");
        if (subtype == 13 && !telephonyManager.isNetworkRoaming()) {
            return 4;
        }
        int i7 = 3;
        if (subtype != 3 && subtype != 8 && (subtype != 5 || telephonyManager.isNetworkRoaming())) {
            i7 = 2;
            if (subtype != 1 && subtype != 2 && subtype == 4) {
                telephonyManager.isNetworkRoaming();
            }
        }
        return i7;
    }

    public static boolean v0(Context context) {
        return context != null && ((Integer) ((x) f8516f.get(t.b().f8645m)).a(0, "pref.cota_has_new_ver")).intValue() == 1;
    }

    public static void v1(Context context, String str) {
        ArrayMap arrayMap = new ArrayMap();
        c(arrayMap);
        b(arrayMap);
        boolean zA = a(arrayMap);
        arrayMap.put("click_from", str);
        a0.c.u(arrayMap, new StringBuilder("report sendTimesClickUpdate : "), "StatisticsUtil");
        if (zA) {
            a1(context, "times_click_update", arrayMap);
        } else {
            Y0(context, "times_click_update", arrayMap);
        }
    }

    public static Intent w(Context context, Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() != 1) {
            g0.d("CommonUtil", "getExplicitIntent, resolveInfo == null or more than one service have same intent action, return null");
            return null;
        }
        ActivityInfo activityInfo = listQueryIntentActivities.get(0).activityInfo;
        ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
        Intent intent2 = new Intent(intent);
        intent2.setComponent(componentName);
        return intent2;
    }

    public static boolean w0() {
        int iE = h0.e("my_carrier");
        return (iE == 1 || iE == 0) ? false : true;
    }

    public static void w1(Context context) throws Throwable {
        int i7;
        if (context != null) {
            if (!i(s.a()) && !s.a().f8628w) {
                g0.c("CommonUtil", "not refuse download,so cancelTimes is unchanged");
                return;
            }
            String strA = h9.a.a(context.getContentResolver(), "cota_has_skipped_pom");
            if (strA != null) {
                try {
                    i7 = Integer.parseInt(strA);
                } catch (NumberFormatException unused) {
                    i7 = 0;
                }
            } else {
                i7 = 0;
            }
            int i10 = i7 + 1;
            g0.c("CommonUtil", "POM cancelTimes=" + i10);
            h9.a.b(context.getContentResolver(), "cota_has_skipped_pom", i10);
        }
    }

    public static String x() {
        String str = SystemProperties.get("ro.build.version.known_codenames");
        if (TextUtils.isEmpty(str)) {
            return "V";
        }
        String[] strArrSplit = str.split(",");
        int length = strArrSplit.length;
        int i7 = Build.VERSION.SDK_INT;
        return length < i7 ? "V" : strArrSplit[i7 - 1].substring(0, 1);
    }

    public static boolean x0(Context context) {
        return (context == null || Settings.Global.getInt(context.getContentResolver(), "device_provisioned", 0) == 0) ? false : true;
    }

    public static void x1(Context context, int i7) {
        h9.a.b(context.getContentResolver(), "cota_has_update", i7);
    }

    public static String y(Context context, String str) {
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        try {
            applicationInfo = packageManager.getApplicationInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            g0.b("CommonUtil", "can not get application info.");
            applicationInfo = null;
        }
        return applicationInfo != null ? String.valueOf(packageManager.getApplicationLabel(applicationInfo)) : "";
    }

    public static boolean y0(r rVar) {
        if (rVar == null) {
            return false;
        }
        return "diff".equals(rVar.I.f8654h);
    }

    public static void y1(boolean z10) {
        ((x) f8516f.get(f8.b.TYPE_COMPANY)).e(Boolean.valueOf(z10), "has_pending_company");
    }

    public static long z() {
        return new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes();
    }

    public static boolean z0() {
        return "domestic".equals(SystemProperties.get("ro.oplus.image.system_ext.area"));
    }

    public static void z1(boolean z10) {
        ((x) f8516f.get(f8.b.TYPE_CARRIER)).e(Boolean.valueOf(z10), "has_pending_cota");
    }
}

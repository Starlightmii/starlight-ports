package kotlin.reflect;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.google.android.material.datepicker.g0;
import com.google.common.base.y;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.msp.okipc.Constants;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.drs.core.reconciliation.ValidationReason;
import com.platform.account.net.log.CloudLogLevel;
import feedbacke.feedbackb;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.MediaType;
import okhttp3.i0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static sc.c f10941a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile String f10942b = "";
    public static Toast c;

    public static boolean A(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.fold");
        } catch (Error | Exception e3) {
            Log.d("AppFeatureUtil", "Load feature_fold failed : " + e3.getMessage());
            return false;
        }
    }

    public static ValidationReason B(String str) {
        if (str == null || str.isEmpty()) {
            return ValidationReason.OTHER;
        }
        int iIndexOf = str.indexOf(124);
        if (iIndexOf > 0) {
            str = str.substring(0, iIndexOf);
        }
        if ("client_data_too_large".equals(str)) {
            return ValidationReason.CLIENT_DATA_TOO_LARGE;
        }
        if ("client_missing_required_field".equals(str)) {
            return ValidationReason.MISSING_REQUIRED_FIELD;
        }
        if ("client_db_write_failed".equals(str)) {
            return ValidationReason.CLIENT_DB_WRITE_FAILED;
        }
        if ("client_storage_full".equals(str)) {
            return ValidationReason.CLIENT_STORAGE_FULL;
        }
        if ("client_expired_clean".equals(str)) {
            return ValidationReason.CLIENT_EXPIRED_CLEAN;
        }
        if ("client_capacity_clean".equals(str)) {
            return ValidationReason.CLIENT_CAPACITY_CLEAN;
        }
        if ("client_ipc_retry_exhausted".equals(str)) {
            return ValidationReason.CLIENT_IPC_RETRY_EXHAUSTED;
        }
        if ("client_ipc_timeout".equals(str)) {
            return ValidationReason.CLIENT_IPC_TIMEOUT;
        }
        return "client_ipc_service_unavailable".equals(str) ? ValidationReason.CLIENT_IPC_SERVICE_UNAVAILABLE : ValidationReason.OTHER;
    }

    public static a9.b E(String str) {
        int i9;
        int i10;
        long j2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return null;
            }
            String queryParameter = uri.getQueryParameter("appId");
            String str2 = queryParameter == null ? "" : queryParameter;
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            String queryParameter2 = uri.getQueryParameter("area");
            String str3 = queryParameter2 == null ? "" : queryParameter2;
            String queryParameter3 = uri.getQueryParameter("uploadType");
            if (TextUtils.isEmpty(queryParameter3)) {
                i9 = 0;
            } else {
                try {
                    i9 = Integer.parseInt(queryParameter3);
                } catch (Throwable unused) {
                    i9 = 0;
                }
            }
            String queryParameter4 = uri.getQueryParameter("sample");
            if (TextUtils.isEmpty(queryParameter4)) {
                i10 = 0;
            } else {
                try {
                    i10 = Integer.parseInt(queryParameter4);
                } catch (Throwable unused2) {
                    i10 = 0;
                }
            }
            String queryParameter5 = uri.getQueryParameter("startAt");
            long j3 = 0;
            if (TextUtils.isEmpty(queryParameter5)) {
                j2 = 0;
            } else {
                try {
                    j2 = Long.parseLong(queryParameter5);
                } catch (Throwable unused3) {
                    j2 = 0;
                }
            }
            String queryParameter6 = uri.getQueryParameter("endAt");
            if (!TextUtils.isEmpty(queryParameter6)) {
                try {
                    j3 = Long.parseLong(queryParameter6);
                } catch (Throwable unused4) {
                }
            }
            long j4 = j3;
            String queryParameter7 = uri.getQueryParameter(CommandMessage.CODE);
            if (queryParameter7 == null) {
                queryParameter7 = "";
            }
            return new a9.b(str2, str3, i9, i10, j2, j4, queryParameter7);
        } catch (Throwable unused5) {
            return null;
        }
    }

    public static long F(long j2, long j3) {
        if (j3 < 0) {
            return e(j2, j3) < 0 ? j2 : j2 - j3;
        }
        if (j2 >= 0) {
            return j2 % j3;
        }
        long j4 = j2 - ((((j2 >>> 1) / j3) << 1) * j3);
        if (e(j4, j3) < 0) {
            j3 = 0;
        }
        return j4 - j3;
    }

    public static void G(Context context, long j2) {
        if (!n8.g.Q0(context) || context == null || new ic.h(context, 0).e(0, "key_disable_compability_dialog") != 0 || !hd.b.f9646y) {
            n8.l.c("CompatibilityUtil", "no need setCompatibilitySearchAlarm!");
            return;
        }
        n8.l.c("CompatibilityUtil", "setCompatibilitySearchAlarm---triggerTime: " + j2);
        Intent intent = new Intent("oplus.intent.action.OTA_COMPABILITY_SEARCH");
        intent.setPackage("com.oplus.ota");
        if (j2 <= 0) {
            context.startService(intent);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + j2;
        PendingIntent service = PendingIntent.getService(context, 0, intent, 335544320);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        alarmManager.cancel(service);
        alarmManager.setExact(1, jCurrentTimeMillis, service);
        ic.f.f9938f.s("compability_search_trigger_time", jCurrentTimeMillis);
    }

    public static String H(int i9, long j2) {
        y.e("radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", i9, i9 >= 2 && i9 <= 36);
        if (j2 == 0) {
            return "0";
        }
        if (j2 > 0) {
            return Long.toString(j2, i9);
        }
        int i10 = 64;
        char[] cArr = new char[64];
        int i11 = i9 - 1;
        if ((i9 & i11) == 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i9);
            do {
                i10--;
                cArr[i10] = Character.forDigit(((int) j2) & i11, i9);
                j2 >>>= iNumberOfTrailingZeros;
            } while (j2 != 0);
        } else {
            long j3 = (i9 & 1) == 0 ? (j2 >>> 1) / ((long) (i9 >>> 1)) : j(j2, i9);
            long j4 = i9;
            int i12 = 63;
            cArr[63] = Character.forDigit((int) (j2 - (j3 * j4)), i9);
            while (j3 > 0) {
                i12--;
                cArr[i12] = Character.forDigit((int) (j3 % j4), i9);
                j3 /= j4;
            }
            i10 = i12;
        }
        return new String(cArr, i10, 64 - i10);
    }

    public static StringBuilder a(String str) {
        return androidx.view.e.s(str);
    }

    public static void b(StringBuilder sb2, Object obj, sf.b bVar) {
        if (bVar != null) {
            sb2.append((CharSequence) bVar.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb2.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb2.append(((Character) obj).charValue());
        } else {
            sb2.append((CharSequence) String.valueOf(obj));
        }
    }

    public static nd.b c(Context context) {
        if (e9.a.f8710e == null) {
            synchronized (e9.a.class) {
                try {
                    if (e9.a.f8710e == null) {
                        e9.a.f8710e = new nd.b(v(context));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e9.a.f8710e;
    }

    public static void d(Context context) {
        long jG = ic.f.f9938f.g("compability_search_trigger_time", -1L);
        if (jG != 0) {
            G(context, Math.min(jG - System.currentTimeMillis(), n()));
        } else {
            n8.l.i("CompatibilityUtil", "triggerTime == 0 ,need reset");
            G(context, n());
        }
    }

    public static int e(long j2, long j3) {
        return Long.compare(j2 ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE);
    }

    public static com.oplus.drs.core.db.service.i f(Context context) {
        if (e9.a.f8708a == null) {
            synchronized (e9.a.class) {
                try {
                    if (e9.a.f8708a == null) {
                        com.oplus.nearx.track.internal.db.c cVarV = v(context);
                        e9.a.f8708a = new com.oplus.drs.core.db.service.i(new androidx.core.view.h(cVarV), new a0.d(cVarV), new w9.a(cVarV), new j8.c(cVarV));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e9.a.f8708a;
    }

    public static final void g(int i9, int i10) {
        if (i9 <= i10) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i9 + ") is greater than size (" + i10 + ").");
    }

    public static String[] h() {
        return new String[]{"CREATE INDEX IF NOT EXISTS idx_rt_event_time ON common_info_rt(event_time)", "CREATE INDEX IF NOT EXISTS idx_rt_state ON common_info_rt(cache_flag, event_time, _id)", "CREATE INDEX IF NOT EXISTS idx_rt_triplet ON common_info_rt(common_appid, common_logtag, common_eventid)", "CREATE INDEX IF NOT EXISTS idx_rt_sequence ON common_info_rt(sequence_id)", "CREATE INDEX IF NOT EXISTS idx_nr_event_time ON common_info_nr(event_time)", "CREATE INDEX IF NOT EXISTS idx_nr_state ON common_info_nr(cache_flag, event_time, _id)", "CREATE INDEX IF NOT EXISTS idx_nr_triplet ON common_info_nr(common_appid, common_logtag, common_eventid)", "CREATE INDEX IF NOT EXISTS idx_nr_sequence ON common_info_nr(sequence_id)", "CREATE INDEX IF NOT EXISTS idx_dyn_state ON dynamic_event_log(cache_flag, event_time)", "CREATE INDEX IF NOT EXISTS idx_sta_state ON static_event_log(cache_flag, event_time)", "CREATE UNIQUE INDEX IF NOT EXISTS uniq_header_index_json ON header_index(headerJson)", "CREATE INDEX IF NOT EXISTS idx_recon_app_time ON data_reconciliation(app_id, event_time)", "CREATE INDEX IF NOT EXISTS idx_recon_source ON data_reconciliation(source_process)", "CREATE INDEX IF NOT EXISTS idx_recon_seq ON data_reconciliation(sequence_id)", "CREATE INDEX IF NOT EXISTS idx_recon_create_time ON data_reconciliation(create_time)", "CREATE INDEX IF NOT EXISTS idx_rt_claim ON common_info_rt(cache_flag, upload_claim_id)", "CREATE INDEX IF NOT EXISTS idx_nr_claim ON common_info_nr(cache_flag, upload_claim_id)", "CREATE INDEX IF NOT EXISTS idx_upload_success_time ON upload_success_log(create_time)", "CREATE INDEX IF NOT EXISTS idx_app_secrets_appid ON app_secrets(appId)", "CREATE INDEX IF NOT EXISTS idx_biz_track_stats_day ON biz_track_daily_stats(day_start_ms)"};
    }

    public static i0 i(String str, MediaType mediaType) {
        try {
            return i0.create(mediaType, str);
        } catch (NoSuchMethodError unused) {
            v8.d.e("OkHttpCompat", "Fallback to OkHttp 4.x API for RequestBody.create (String)");
            try {
                return (i0) i0.class.getMethod("create", String.class, MediaType.class).invoke(null, str, mediaType);
            } catch (Exception e3) {
                v8.d.d(5, "OkHttpCompat", "Failed to create RequestBody with reflection", e3);
                throw new RuntimeException("Cannot create RequestBody with any known API", e3);
            }
        }
    }

    public static long j(long j2, long j3) {
        if (j3 < 0) {
            return e(j2, j3) < 0 ? 0L : 1L;
        }
        if (j2 >= 0) {
            return j2 / j3;
        }
        long j4 = ((j2 >>> 1) / j3) << 1;
        return j4 + ((long) (e(j2 - (j4 * j3), j3) < 0 ? 0 : 1));
    }

    public static String k(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        for (int i9 = 0; i9 < length; i9++) {
            bytes[i9] = (byte) (bytes[i9] ^ 8);
        }
        return new String(bytes);
    }

    public static boolean l(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static HashMap m(String ts, String body, String path) {
        kotlin.jvm.internal.j.g(ts, "ts");
        kotlin.jvm.internal.j.g(body, "body");
        kotlin.jvm.internal.j.g(path, "path");
        HashMap map = new HashMap();
        map.put("ts", ts);
        map.put("appId", hg.k.f9727f == 0 ? "fbpw2cv3aa8jpyym7y5afawnwanweg1p" : "fbtjppmuxp2bkohfiaztm0mv0naefwov");
        TreeMap treeMap = new TreeMap();
        StringBuilder sb2 = new StringBuilder();
        treeMap.put("appId", hg.k.f9727f == 0 ? "fbpw2cv3aa8jpyym7y5afawnwanweg1p" : "fbtjppmuxp2bkohfiaztm0mv0naefwov");
        treeMap.put(Constants.BODY, body);
        treeMap.put(com.heytap.backup.sdk.common.utils.Constants.MessagerConstants.PATH_KEY, path);
        treeMap.put("ts", ts);
        treeMap.put("urlParam", "");
        for (Map.Entry entry : treeMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            sb2.append(str);
            sb2.append("=");
            sb2.append(kotlin.text.o.w0(str2).toString());
            sb2.append("&");
        }
        sb2.append("secret=");
        sb2.append(kotlin.text.o.w0(hg.k.f9727f == 0 ? "0mrznnvl4wfpk0oph323crmv4aiega9r" : "epv8a2oae10h6gp4zdy9eliebn8siv6k").toString());
        String string = sb2.toString();
        kotlin.jvm.internal.j.f(string, "baseString.toString()");
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.j.f(locale, "getDefault()");
        String lowerCase = string.toLowerCase(locale);
        kotlin.jvm.internal.j.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = lowerCase.getBytes(kotlin.text.c.f10965a);
        kotlin.jvm.internal.j.f(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] hash = messageDigest.digest(bytes);
        kotlin.jvm.internal.j.f(hash, "hash");
        feedbackb feedbackbVar = feedbackb.feedbacka;
        StringBuilder sb3 = new StringBuilder();
        sb3.append((CharSequence) "");
        int i9 = 0;
        for (byte b4 : hash) {
            i9++;
            if (i9 > 1) {
                sb3.append((CharSequence) "");
            }
            if (feedbackbVar != null) {
                sb3.append((CharSequence) feedbackbVar.invoke(Byte.valueOf(b4)));
            } else {
                sb3.append((CharSequence) String.valueOf((int) b4));
            }
        }
        sb3.append((CharSequence) "");
        String string2 = sb3.toString();
        kotlin.jvm.internal.j.f(string2, "toString(...)");
        map.put("sign", string2);
        map.put("x-fb-encrypt-algo", "v1");
        return map;
    }

    public static long n() {
        long j2;
        int iE = ic.f.f9938f.e(24, "compability_search_cycle");
        int i9 = iE > 0 ? iE : 24;
        long j3 = (((long) i9) * 3600) / 2;
        long j4 = j3 * (-1);
        if (j4 > j3) {
            j3 = j4;
            j4 = j3;
        }
        long j10 = (j3 - j4) + 1;
        Random random = new Random();
        long jNextInt = (((long) random.nextInt(CborTagType.MAX_VALUE)) << 32) + ((long) random.nextInt());
        if (j10 <= 0) {
            long jNextInt2 = (((long) random.nextInt(CborTagType.MAX_VALUE)) << 32) + ((long) random.nextInt());
            long j11 = jNextInt % (j3 + 1);
            long j12 = (jNextInt2 % (j4 - 1)) * (-1);
            if (j3 != Long.MAX_VALUE) {
                jNextInt = j11;
            }
            if (j4 == Long.MIN_VALUE) {
                j12 = jNextInt2 | Long.MIN_VALUE;
            }
            j2 = j12 + jNextInt;
        } else {
            j2 = (jNextInt % j10) + j4;
        }
        long j13 = i9 * 3600;
        long jG = (ic.f.f9938f.g("compability_search_cycle_offset", j2) + j13 + 1) * 1000;
        return jG <= 0 ? j13 * 1000 : jG;
    }

    public static com.coui.animatekit.core.manager.c o() {
        return (com.coui.animatekit.core.manager.c) com.coui.animatekit.core.manager.c.f3173f.getValue();
    }

    public static String p(long j2) {
        Calendar calendarE = g0.e();
        Calendar calendarF = g0.f(null);
        calendarF.setTimeInMillis(j2);
        return calendarE.get(1) == calendarF.get(1) ? r(j2, Locale.getDefault()) : w(j2, Locale.getDefault());
    }

    public static String q(Context context, me.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (aVar != null) {
                jSONObject.put(Fields.IMEI_FIELD, aVar.getImei());
                jSONObject.put("imei1", aVar.getImei1());
                jSONObject.put("mac", aVar.getMac());
                jSONObject.put("serialNum", aVar.getSerialNum());
                jSONObject.put("serial", aVar.getSerial());
                jSONObject.put("wifissid", aVar.getWifiSsid());
                if (!TextUtils.isEmpty(aVar.getSlot0Iccid()) || !TextUtils.isEmpty(aVar.getSlot0Imsi()) || !TextUtils.isEmpty(aVar.getSlot0PhoneNum())) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("iccid", aVar.getSlot0Iccid());
                    jSONObject2.put("imsi", aVar.getSlot0Imsi());
                    jSONObject2.put("phoneNum", aVar.getSlot0PhoneNum());
                    jSONObject.put("slot0", jSONObject2.toString());
                }
                if (!TextUtils.isEmpty(aVar.getSlot1Iccid()) || !TextUtils.isEmpty(aVar.getSlot1Imsi()) || !TextUtils.isEmpty(aVar.getSlot1PhoneNum())) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("iccid", aVar.getSlot1Iccid());
                    jSONObject3.put("imsi", aVar.getSlot1Imsi());
                    jSONObject3.put("phoneNum", aVar.getSlot1PhoneNum());
                    jSONObject.put("slot1", jSONObject3.toString());
                }
            }
            boolean z10 = context.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            String str = "DeviceSecurityHeader state hasPermission = " + z10;
            CloudLogLevel cloudLogLevel = ne.a.f11913a;
            if (ne.a.d(CloudLogLevel.LEVEL_DEBUG)) {
                Log.d(ne.a.b("DeviceSecurityHeader"), str);
            }
            jSONObject.put("hasPermission", z10);
            jSONObject.put("deviceName", com.platform.account.net.utils.b.e(context));
            String str2 = com.platform.account.net.utils.e.f8420a;
            String strB = com.platform.account.net.utils.d.b(com.platform.account.net.utils.b.c("zg&~mflgz&gxd}{&eizcm|&fiem"), "");
            if (TextUtils.isEmpty(strB)) {
                strB = com.platform.account.net.utils.d.b(com.platform.account.net.utils.b.c("zg&gxxg&eizcm|&fiem"), "");
            }
            if (!TextUtils.isEmpty(strB) && strB.length() >= 100) {
                strB = TextUtils.substring(strB, 0, 99);
            }
            jSONObject.put("marketName", strB);
            return jSONObject.toString();
        } catch (Exception e3) {
            ne.a.a("DeviceSecurityHeader", "DeviceSecurityHeader" + e3);
            return "";
        }
    }

    public static String r(long j2, Locale locale) {
        AtomicReference atomicReference = g0.f5513a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMd", locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        return instanceForSkeleton.format(new Date(j2));
    }

    public static gc.g s(Context context, String str) {
        n8.l.c("CompatibilityUtil", "getPackageInfo--pckName = " + str + "---filterVersionCodeMajor = true");
        gc.g gVar = null;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            gc.g gVar2 = new gc.g();
            try {
                String str2 = packageInfo.versionName;
                gVar2.f9222a = String.valueOf(packageInfo.getLongVersionCode() & 4294967295L);
                n8.l.c("CompatibilityUtil", "getPackageInfo--versionName = " + packageInfo.versionName + "---versionCode = " + packageInfo.versionCode);
                return gVar2;
            } catch (Exception e3) {
                e = e3;
                gVar = gVar2;
                n8.l.c("CompatibilityUtil", "getPackageInfo" + e.getMessage());
                return gVar;
            }
        } catch (Exception e10) {
            e = e10;
        }
    }

    public static ArrayList t() {
        String str = (String) ic.f.f9938f.l("", "compability_search_result_incompatible_app");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("compabilityPackageList");
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i9);
                    StringBuilder sb2 = new StringBuilder();
                    Iterator it = gc.d.f9219a.iterator();
                    while (it.hasNext()) {
                        sb2.append(jSONObject.getString((String) it.next()));
                        sb2.append("%compabilitySharedprefSeparator%");
                    }
                    arrayList.add(sb2.toString());
                } catch (JSONException e3) {
                    n8.l.c("CompatibilityUtil", "json pkgListArray error" + e3.getMessage());
                    return arrayList;
                }
            }
        } catch (JSONException e10) {
            n8.l.c("CompatibilityUtil", "parseCompatibilitySearchResponse error " + e10.getMessage());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7 A[Catch: Exception -> 0x00d4, TryCatch #6 {Exception -> 0x00d4, blocks: (B:47:0x00a7, B:50:0x00b6, B:53:0x00bd, B:54:0x00c1, B:56:0x00c7, B:58:0x00d1), top: B:78:0x00a7 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[LOOP:0: B:54:0x00c1->B:84:?, LOOP_END, SYNTHETIC] */
    public static String u(Context context) throws Throwable {
        String str;
        String packageName;
        int iMyPid;
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (!f10942b.isEmpty()) {
            return f10942b;
        }
        String processName = Application.getProcessName();
        String strTrim = "";
        if (processName == null) {
            processName = "";
        }
        f10942b = processName;
        BufferedReader bufferedReader = null;
        if (f10942b.isEmpty()) {
            try {
                Object objInvoke = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null).invoke(null, null);
                str = objInvoke instanceof String ? (String) objInvoke : "";
            } catch (Exception e3) {
                com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_ProcessUtil", "Error getting process name by ActivityThread", e3, new Object[0]);
            }
            f10942b = str;
        }
        if (f10942b.isEmpty()) {
            try {
                try {
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/cmdline"));
                        try {
                            String line = bufferedReader2.readLine();
                            strTrim = line != null ? line.trim() : "";
                            bufferedReader2.close();
                        } catch (IOException e10) {
                            e = e10;
                            bufferedReader = bufferedReader2;
                            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_ProcessUtil", "Error getting process name by CMD", e, new Object[0]);
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            f10942b = strTrim;
                            if (f10942b.isEmpty()) {
                                packageName = context.getPackageName();
                                try {
                                    iMyPid = Process.myPid();
                                    activityManager = (ActivityManager) context.getSystemService("activity");
                                    if (activityManager != null) {
                                        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                                            if (runningAppProcessInfo.pid == iMyPid) {
                                                packageName = runningAppProcessInfo.processName;
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e11) {
                                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_ProcessUtil", "Error getting current process name", e11, new Object[0]);
                                }
                                f10942b = packageName;
                            }
                            return f10942b;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (IOException e12) {
                    e = e12;
                }
            } catch (IOException unused2) {
            }
            f10942b = strTrim;
        }
        if (f10942b.isEmpty()) {
            packageName = context.getPackageName();
            iMyPid = Process.myPid();
            activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                while (r8.hasNext()) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        packageName = runningAppProcessInfo.processName;
                        break;
                    }
                }
            }
            f10942b = packageName;
        }
        return f10942b;
    }

    public static com.oplus.nearx.track.internal.db.c v(Context context) {
        if (e9.a.f8712g == null) {
            synchronized (e9.a.class) {
                try {
                    if (e9.a.f8712g == null) {
                        e9.a.f8712g = j9.b.a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e9.a.f8712g;
    }

    public static String w(long j2, Locale locale) {
        AtomicReference atomicReference = g0.f5513a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMd", locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        return instanceForSkeleton.format(new Date(j2));
    }

    public static com.oplus.drs.core.db.service.t x(Context context) {
        sc.c cVar;
        sc.c cVar2;
        if (e9.a.f8709b == null) {
            synchronized (e9.a.class) {
                try {
                    if (e9.a.f8709b == null) {
                        com.oplus.nearx.track.internal.db.c cVarV = v(context);
                        Context context2 = q8.a.f12648b;
                        if (context2 == null) {
                            context2 = context;
                        }
                        if (u4.d.Q(context2, "ff_core_rt_independent_db", true)) {
                            cVar = new sc.c(j9.b.b(context));
                            cVar2 = new sc.c(cVarV);
                        } else {
                            cVar = new sc.c(cVarV);
                            cVar2 = null;
                        }
                        e9.a.f8709b = new com.oplus.drs.core.db.service.t(cVar, cVar2, new ra.a(cVarV), cVarV);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e9.a.f8709b;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0091  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0071 -> B:29:0x0072). Please report as a decompilation issue!!! */
    public static void y(byte[] bArr) {
        int i9;
        String str;
        String str2;
        if (bArr.length == 0) {
            v8.d.k("ExceptionDataIngester", "ingest: empty body");
            return;
        }
        String str3 = new String(bArr, StandardCharsets.UTF_8);
        t9.a aVarA = t9.a.a(str3);
        if (aVarA == null) {
            v8.d.i("ExceptionDataIngester", "ingest: parse ExceptionInfo failed, raw=".concat(str3));
            return;
        }
        fa.f fVarP = s4.a.p();
        if (fVarP == null) {
            return;
        }
        try {
            String str4 = aVarA.f13152a;
            long j2 = aVarA.d;
            String str5 = aVarA.f13154e;
            boolean z10 = true;
            boolean z11 = false;
            if (str5 == null || !str5.contains("|")) {
                i9 = 1;
                break;
            }
            try {
                String strTrim = str5.substring(str5.indexOf(124) + 1).trim();
                try {
                    i9 = Integer.parseInt(strTrim);
                } catch (NumberFormatException unused) {
                    String[] strArrSplit = strTrim.split(",");
                    int length = strArrSplit.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            i9 = 1;
                            break;
                        }
                        String str6 = strArrSplit[i10];
                        if (str6.startsWith("count=")) {
                            i9 = Integer.parseInt(str6.substring(6));
                            break;
                        }
                        i10++;
                    }
                }
            } catch (Throwable unused2) {
            }
            if (str5 != null) {
                if (!str5.startsWith("client_prefilter_status_drop") && !str5.startsWith("client_prefilter_sample_drop")) {
                    z10 = false;
                }
                z11 = z10;
            }
            if (z11) {
                fVarP.e(i9, j2, str4);
                if (str5 == null) {
                    str2 = "OTHER";
                } else if (str5.startsWith("client_prefilter_status_drop")) {
                    str2 = "SDK_PREFILTER_STATUS_DROP";
                } else if (str5.startsWith("client_prefilter_sample_drop")) {
                    str2 = "SDK_PREFILTER_SAMPLE_DROP";
                } else {
                    str2 = "OTHER";
                }
                fVarP.h(i9, j2, str4, str2);
                return;
            }
            if (str5 == null || (!str5.startsWith("client_expired_clean") && !str5.startsWith("client_capacity_clean") && !str5.startsWith("client_storage_full"))) {
                fVarP.e(i9, j2, str4);
                fVarP.q(i9, j2, str4, B(str5).name());
                return;
            }
            if (str5.startsWith("client_expired_clean")) {
                str = "SDK_EXPIRED_CLEAN";
            } else {
                str = (str5.startsWith("client_capacity_clean") || str5.startsWith("client_storage_full")) ? "SDK_CAPACITY_CLEAN" : "OTHER";
            }
            fVarP.i(i9, j2, str4, str);
        } catch (Exception e3) {
            v8.d.d(5, "ExceptionDataIngester", "recordToReconciliation failed", e3);
        }
    }

    public static boolean z() {
        try {
            Class.forName("android.app.Application", false, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public abstract void C(Throwable th);

    public abstract void D(cb.a aVar);
}

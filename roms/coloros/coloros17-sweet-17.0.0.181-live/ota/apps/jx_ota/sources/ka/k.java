package ka;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.customer.feedback.sdk.model.RequestData;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.drs.base.ChannelMode;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.rom.sdk.comm.strategy.IpcFailoverManager;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.reflect.w;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final SimpleDateFormat c = new SimpleDateFormat("yyyyMMdd", Locale.US);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f10788a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f10789b = null;

    public k() {
        new AtomicBoolean(false);
    }

    public static boolean a() {
        try {
            Context context = q8.a.f12647a;
            if (context == null) {
                return false;
            }
            AtomicInteger atomicInteger = IpcFailoverManager.f7721a;
            Method method = IpcFailoverManager.class.getMethod("isForceStandaloneActive", Context.class, TrackType.class);
            Boolean bool = (Boolean) method.invoke(null, context, TrackType.OBUS);
            if (bool != null && bool.booleanValue()) {
                return true;
            }
            Boolean bool2 = (Boolean) method.invoke(null, context, TrackType.DCS);
            return bool2 != null && bool2.booleanValue();
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (Exception e3) {
            v8.d.k("FirstEventTracker", "checkIpcFailoverActive error: " + e3.getMessage());
            return false;
        }
    }

    public static void b(OTrackEvent oTrackEvent, String str) {
        int i9;
        int i10;
        Context context;
        try {
            String str2 = oTrackEvent.app_id;
            String strB = v8.b.b();
            String str3 = v8.b.d;
            String strA = v8.b.a();
            String strC = c(oTrackEvent, str);
            String strE = e(oTrackEvent);
            String strD = d(oTrackEvent);
            try {
                i9 = (TextUtils.isEmpty(str2) || (context = q8.a.f12647a) == null) ? 0 : !w.f(context).g(str2) ? 1 : 0;
            } catch (Exception e3) {
                v8.d.d(5, "FirstEventTracker", "hasEventRuleConfig error for appId=" + str2, e3);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(RequestData.TYPE_BRAND, strB);
            jSONObject.put("model", str3);
            jSONObject.put(Fields.OS_VERSION_FIELD, strA);
            jSONObject.put("app_version", strC);
            jSONObject.put("upload_channel", strE);
            jSONObject.put("obus_sdk_version", strD);
            jSONObject.put(ClientDataEntity.COL_APP_ID, str2);
            jSONObject.put("has_config", String.valueOf(i9));
            try {
                JSONObject jSONObjectC = i.f10786a.c(str2);
                if (jSONObjectC != null) {
                    jSONObject.put("config_fetch_detail", jSONObjectC.toString());
                }
            } catch (Exception e10) {
                v8.d.k("FirstEventTracker", "Failed to build config_fetch_detail: " + e10.getMessage());
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object obj = com.oplus.drs.core.ntp.b.f7498a.b().first;
            if (obj != null) {
                jCurrentTimeMillis = ((Long) obj).longValue();
                i10 = 1;
            } else {
                i10 = 2;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(ClientDataEntity.COL_EVENT_TIME, jCurrentTimeMillis);
            jSONObject2.put("event_time_type", i10);
            jSONObject2.put("event_info", jSONObject);
            h9.c cVarH = hg.k.h("reconciliation_data_config", jSONObject2.toString(), UUID.randomUUID().toString(), jCurrentTimeMillis);
            cVarH.f9577b = 867214L;
            cVarH.f9591r = 0;
            cVarH.f9589p = 0;
            cVarH.f9587n = 1;
            ArrayList arrayList = new ArrayList();
            arrayList.add(cVarH);
            n9.b bVar = x8.b.f13587g;
            if (bVar == null) {
                v8.d.i("FirstEventTracker", "IngestPipeline not initialized, failed to submit tracking event");
                return;
            }
            bVar.e(arrayList);
            v8.d.j("FirstEventTracker", "Successfully submitted tracking event for appId=" + str2 + ", brand=" + strB + ", model=" + str3 + ", osVersion=" + strA + ", appVersion=" + strC + ", channel=" + strE + ", sdkVersion=" + strD + ", hasConfig=" + i9);
        } catch (Exception e11) {
            v8.d.d(5, "FirstEventTracker", "generateAndSubmitTrackingEvent error", e11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004e A[Catch: Exception -> 0x0035, TryCatch #1 {Exception -> 0x0035, blocks: (B:3:0x0004, B:6:0x000e, B:8:0x0012, B:10:0x0017, B:14:0x0037, B:15:0x0046, B:17:0x004e), top: B:25:0x0004, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0068 A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x004e, please report this as an issue */
    public static String c(OTrackEvent oTrackEvent, String str) {
        Context context;
        try {
            if (!TextUtils.isEmpty(str) && (context = q8.a.f12647a) != null) {
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
                    return packageInfo.versionName + "(" + packageInfo.versionCode + ")";
                } catch (PackageManager.NameNotFoundException unused) {
                    v8.d.k("FirstEventTracker", "Package not found: " + str);
                    if (!TextUtils.isEmpty(oTrackEvent.pkgVersionName)) {
                        return "unknown";
                    }
                    return oTrackEvent.pkgVersionName + "(" + oTrackEvent.pkgVersionCode + ")";
                }
            }
            if (!TextUtils.isEmpty(oTrackEvent.pkgVersionName)) {
                return "unknown";
            }
            return oTrackEvent.pkgVersionName + "(" + oTrackEvent.pkgVersionCode + ")";
        } catch (Exception e3) {
            v8.d.d(5, "FirstEventTracker", "getAppVersion error", e3);
            return "error";
        }
    }

    public static String d(OTrackEvent oTrackEvent) {
        Context context;
        try {
            int i9 = oTrackEvent.sdk_version;
            if (i9 > 0) {
                return String.valueOf(i9);
            }
            String strJ = ((q8.a.c != ChannelMode.STANDALONE || TextUtils.isEmpty(q8.a.d)) && (context = q8.a.f12647a) != null) ? v8.j.j(context) : q8.a.d;
            return !TextUtils.isEmpty(strJ) ? strJ : "unknown";
        } catch (Exception e3) {
            v8.d.d(5, "FirstEventTracker", "getObusSdkVersion error", e3);
            return "error";
        }
    }

    public static String e(OTrackEvent oTrackEvent) {
        try {
            ChannelMode channelMode = q8.a.c;
            if (channelMode == ChannelMode.DRS) {
                return a() ? "OBUS" : "DRS";
            }
            if (channelMode == ChannelMode.STANDALONE) {
                return oTrackEvent.getSourceSDK() == TrackType.DCS ? "DCS" : "OBUS";
            }
            return "UNKNOWN";
        } catch (Exception e3) {
            v8.d.d(5, "FirstEventTracker", "getUploadChannel error", e3);
            return "UNKNOWN";
        }
    }

    public final boolean f(String str) {
        try {
            i();
            ConcurrentHashMap concurrentHashMap = this.f10788a;
            if (concurrentHashMap.containsKey(str)) {
                return true;
            }
            Context context = q8.a.f12647a;
            boolean z10 = false;
            if (context == null) {
                return false;
            }
            w8.b bVarA = w8.b.a(context, "drs_sdk_storage");
            String str2 = "first_event_tracked_" + str + "_" + this.f10789b;
            SharedPreferences sharedPreferences = bVarA.f13530a.f13531a;
            if (sharedPreferences != null) {
                try {
                    z10 = sharedPreferences.getBoolean(str2, false);
                } catch (Throwable unused) {
                }
            }
            if (z10) {
                concurrentHashMap.putIfAbsent(str, Boolean.TRUE);
            }
            return z10;
        } catch (Exception e3) {
            v8.d.d(5, "FirstEventTracker", "hasTrackedToday error", e3);
            return true;
        }
    }

    public final void g(String str) {
        try {
            this.f10788a.put(str, Boolean.TRUE);
            Context context = q8.a.f12647a;
            if (context == null) {
                return;
            }
            w8.b bVarA = w8.b.a(context, "drs_sdk_storage");
            String str2 = "first_event_tracked_" + str + "_" + this.f10789b;
            SharedPreferences sharedPreferences = bVarA.f13530a.f13531a;
            if (sharedPreferences != null) {
                try {
                    sharedPreferences.edit().putBoolean(str2, true).apply();
                } catch (Throwable unused) {
                }
            }
            v8.d.e("FirstEventTracker", "Marked as tracked today: appId=" + str + ", key=" + str2);
        } catch (Exception e3) {
            v8.d.d(5, "FirstEventTracker", "markTrackedToday error", e3);
        }
    }

    public final void h(OTrackEvent oTrackEvent, String str) {
        if (oTrackEvent == null) {
            return;
        }
        try {
            String str2 = oTrackEvent.app_id;
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            if (f(str2)) {
                v8.d.e("FirstEventTracker", "Already tracked today for appId=" + str2);
                return;
            }
            com.oplus.drs.core.rt.c cVar = i.f10786a;
            f fVar = (f) ((ConcurrentHashMap) cVar.f7520b).get(str2);
            if (fVar == null || fVar.d != null || ((ConcurrentHashMap) cVar.c).containsKey(str2)) {
                b(oTrackEvent, str);
                g(str2);
                v8.d.j("FirstEventTracker", "Successfully generated first event tracking for appId=" + str2);
                return;
            }
            cVar.e(str2, c(oTrackEvent, str), e(oTrackEvent), d(oTrackEvent));
            v8.d.j("FirstEventTracker", "Config fetch in progress for appId=" + str2 + ", delegated to ConfigFetchTracker for combined event generation");
        } catch (Exception e3) {
            v8.d.d(5, "FirstEventTracker", "onEventReceived error", e3);
        }
    }

    public final void i() {
        String str = c.format(new Date());
        if (str.equals(this.f10789b)) {
            return;
        }
        this.f10789b = str;
        this.f10788a.clear();
        v8.d.j("FirstEventTracker", "Date changed, cleared cache. New date=" + this.f10789b);
    }
}

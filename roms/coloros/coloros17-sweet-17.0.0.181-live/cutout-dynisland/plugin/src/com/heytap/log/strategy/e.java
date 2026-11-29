package com.heytap.log.strategy;

import android.content.Context;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.log.Logger;
import com.heytap.log.kit.init.SalvageManager;
import com.heytap.log.util.BrandUtil;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static volatile e i;
    public CctrlStrategyEntity a;
    public com.heytap.log.brd.b b;
    public Context f;
    public boolean c = false;
    public boolean d = false;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final ConcurrentHashMap g = new ConcurrentHashMap();
    public final AtomicBoolean h = new AtomicBoolean(false);

    public static boolean b() {
        try {
            Class.forName("com.heytap.log.kit.init.SalvageManager");
            return true;
        } catch (ClassNotFoundException e) {
            d("Class not found: " + e.getMessage());
            return false;
        }
    }

    public static CctrlStrategyEntity c(String str) {
        CctrlStrategyEntity cctrlStrategyEntity;
        CctrlStrategyEntity cctrlStrategyEntity2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            cctrlStrategyEntity = new CctrlStrategyEntity();
            try {
                cctrlStrategyEntity.salvageModel = jSONObject.optInt("salvageModel");
                cctrlStrategyEntity.sdkSyncCfgIntervalSec = jSONObject.optLong("sdkSyncCfgIntervalSec");
                cctrlStrategyEntity.minkitVersion = jSONObject.optLong("minkitVersion");
                cctrlStrategyEntity.minSdkVersion = jSONObject.optLong("minSdkVersion");
            } catch (JSONException e) {
                e = e;
                cctrlStrategyEntity2 = cctrlStrategyEntity;
                Log.e("HLog_KitStrategyHelper", e.toString());
                cctrlStrategyEntity = cctrlStrategyEntity2;
            }
        } catch (JSONException e2) {
            e = e2;
        }
        d("convStrategyJsonToEntity : " + str);
        return cctrlStrategyEntity;
    }

    public static void d(String str) {
        if (com.heytap.log.util.a.l) {
            Log.d("HLog_KitStrategyHelper", str);
        }
    }

    public static void e(String str) {
        d("doSynKitTaskConfigs : " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ArrayList arrayListI = f.i(str);
            if (arrayListI == null || arrayListI.isEmpty()) {
                return;
            }
            f.V(arrayListI);
            com.heytap.log.util.f.a().a.edit().putInt("effort", 2).apply();
            h().g(str);
        } catch (Throwable unused) {
        }
    }

    public static e h() {
        if (i == null) {
            synchronized (e.class) {
                try {
                    if (i == null) {
                        i = new e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return i;
    }

    public static CctrlStrategyEntity q() {
        CctrlStrategyEntity cctrlStrategyEntityC;
        String strD = com.heytap.log.util.f.a().d("strategy_kit");
        d("loadStrategyEntity : " + strD);
        return (TextUtils.isEmpty(strD) || (cctrlStrategyEntityC = c(strD)) == null) ? new CctrlStrategyEntity() : cctrlStrategyEntityC;
    }

    public static boolean r(Context context) {
        return SalvageManager.mspCanSupportService(context);
    }

    public static long t(Context context, String str) {
        try {
            String string = Settings.System.getString(context.getContentResolver(), str);
            if (TextUtils.isEmpty(string)) {
                return -1L;
            }
            return Long.parseLong(string);
        } catch (Throwable th) {
            d("readSettingsLong error, key=" + str + " e=" + th);
            return -1L;
        }
    }

    public static void u(Context context) {
        SalvageManager.changeSdkModeWithMspCrash(context, new d());
    }

    public final boolean a(Context context) {
        try {
            if (!b()) {
                return false;
            }
            boolean zIsOwnBrand = BrandUtil.isOwnBrand();
            boolean zH = com.heytap.log.util.a.h();
            boolean zIsSupportHLogKit = SalvageManager.isSupportHLogKit(context);
            boolean z = !zH && zIsOwnBrand && zIsSupportHLogKit;
            d("canAccessKit : " + z + " isOversea : " + zH + " isHomeBrand : " + zIsOwnBrand + " isKitSupport : " + zIsSupportHLogKit);
            if (!z || this.e.get()) {
                return z;
            }
            f(com.heytap.log.util.a.f);
            return z;
        } catch (Exception e) {
            Log.e("HLog_KitStrategyHelper", "canAccessKit exception : " + e);
            return false;
        }
    }

    public final void f(Context context) {
        if (context == null) {
            Log.e("HLog_KitStrategyHelper", "注册广播失败");
            return;
        }
        if (b()) {
            AtomicBoolean atomicBoolean = this.e;
            if (atomicBoolean.get()) {
                return;
            }
            atomicBoolean.compareAndSet(false, true);
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.heytap.log.brd.action.HLOG_FLUSH");
                intentFilter.addAction("com.heytap.log.brd.action.HLOG_STRATEGY");
                intentFilter.addAction("com.heytap.log.brd.action.SYNC_HLOG_TASK");
                com.heytap.log.brd.b bVar = new com.heytap.log.brd.b(0);
                this.b = bVar;
                context.registerReceiver(bVar, intentFilter, 4);
            } catch (Exception e) {
                Log.e("HLog_KitStrategyHelper", "注册广播失败 e : " + e.toString());
            }
        }
    }

    public final void g(String str) {
        ConcurrentHashMap concurrentHashMap;
        try {
            if (TextUtils.isEmpty(str) || (concurrentHashMap = this.g) == null || concurrentHashMap.isEmpty()) {
                return;
            }
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                String str2 = (String) entry.getKey();
                d("flushConfigEffot business: " + str2);
                Logger logger = (Logger) entry.getValue();
                if (logger != null && logger.m != null && !TextUtils.isEmpty(str2) && str.contains(str2)) {
                    d("flushConfigEffot ready to flush business: " + str2);
                    logger.m.g();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final CctrlStrategyEntity i() {
        if (this.a == null) {
            this.a = q();
        }
        return this.a;
    }

    public final boolean j(Context context) {
        long j = i().minSdkVersion;
        long kitVersionCode = SalvageManager.getKitVersionCode(context);
        long j2 = i().minkitVersion;
        d("localSdkVer: 1140 localKitVer : " + kitVersionCode + " remoteKitVer: " + kitVersionCode + " minSdkVer: " + j + " minKitVerCode : " + j2 + " salvageModel : " + i().salvageModel);
        if (1140 >= j && kitVersionCode >= j2) {
            StringBuilder sb = new StringBuilder("++++getStrategyMode result : ");
            sb.append(i().salvageModel != 0);
            d(sb.toString());
            if (i().salvageModel != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean k(long j, String str) {
        com.heytap.log.config.b bVar;
        ConcurrentHashMap concurrentHashMap;
        if (j > 0) {
            try {
                Logger logger = (TextUtils.isEmpty(str) || (concurrentHashMap = this.g) == null || !concurrentHashMap.containsKey(str)) ? null : (Logger) concurrentHashMap.get(str);
                if (logger != null && (bVar = logger.m) != null && bVar.f(j) != null) {
                    d("hasLocalTaskByTraceId: found local task, traceId=" + j + ", business=" + str);
                    return true;
                }
            } catch (Throwable th) {
                d("hasLocalTaskByTraceId error: " + th);
                return false;
            }
        }
        return false;
    }

    public final void l(Context context) {
        if (context == null) {
            throw new IllegalStateException("kit initial failure : logger is null !");
        }
        AtomicBoolean atomicBoolean = this.h;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.compareAndSet(false, true);
        this.f = context;
        this.d = a(context);
        if (n()) {
            u(context);
            SalvageManager.init(context);
            boolean zJ = n() ? j(context) : false;
            d("useKitMode : " + zJ);
            if (zJ && !this.e.get()) {
                f(com.heytap.log.util.a.f);
            }
            this.c = zJ;
            d("KitStrategyHelper canUseKitMode : ".concat(zJ ? "当前KIT模式" : "当前SDK模式"));
        }
    }

    public final boolean m(String str) {
        long j = com.heytap.log.util.f.a().a.getLong("strategy_prev_time_kit", 0L);
        long j2 = i().sdkSyncCfgIntervalSec;
        d("isAllowedBySp[" + str + "]: prevTime=" + j + ", intervalSec=" + j2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j2 <= 0 || j <= 0) {
            com.heytap.log.util.f.a().e(jCurrentTimeMillis, "strategy_prev_time_kit");
            d("isAllowedBySp[" + str + "]: updated prevTime=" + jCurrentTimeMillis);
            return true;
        }
        long j3 = j2 * 1000;
        long j4 = jCurrentTimeMillis - j;
        d("isAllowedBySp[" + str + "]: duration=" + j4 + ", intervalMs=" + j3);
        boolean z = j4 >= j3;
        if (z) {
            com.heytap.log.util.f.a().e(jCurrentTimeMillis, "strategy_prev_time_kit");
            d("isAllowedBySp[" + str + "]: updated prevTime=" + jCurrentTimeMillis);
        }
        return z;
    }

    public final boolean n() {
        return this.d && SystemClock.elapsedRealtime() >= 600000;
    }

    public final boolean o() {
        return this.c && SystemClock.elapsedRealtime() >= 600000;
    }

    public final boolean p(Context context) {
        try {
            int kitVersionCode = SalvageManager.getKitVersionCode(context);
            if (kitVersionCode > 0 && kitVersionCode < 10140) {
                d("isKitIpcAllowed: old version kit (" + kitVersionCode + "), use SP rate limiting");
                return m("old logic");
            }
            d("isKitIpcAllowed: new version kit (" + kitVersionCode + "), use Settings rate limiting");
            long jT = t(context, "hlog_kit_last_start_ts");
            long jT2 = t(context, "hlog_kit_start_interval_ms");
            d("isKitIpcAllowed lastStartTs=" + jT + ", intervalMs=" + jT2);
            if (jT > 0 && jT2 > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - jT;
                d("isKitIpcAllowed duration=" + jCurrentTimeMillis);
                return jCurrentTimeMillis >= jT2;
            }
            d("isKitIpcAllowed: Settings not configured, fallback to SP");
            return m("fallback");
        } catch (Throwable th) {
            d("isKitIpcAllowed error: " + th);
            return true;
        }
    }

    public final void s(String str, String str2) {
        try {
            if (o()) {
                SalvageManager.raiseUploadTask(this.f, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public final void v(Context context) {
        if (context != null && b() && this.h.get() && this.e.get()) {
            try {
                if (o()) {
                    context.unregisterReceiver(this.b);
                }
            } catch (Exception e) {
                Log.e("HLog_KitStrategyHelper", "反注册广播失败 e : " + e.toString());
            }
        }
    }
}

package androidx.appcompat.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.BatteryManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.oplus.drs.core.monitor.IMonitor$RestrictionLevel;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class z extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f542b;

    public /* synthetic */ z(Object obj, int i9) {
        this.f541a = i9;
        this.f542b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        db.e eVar;
        ArrayList<String> stringArrayListExtra;
        int intProperty;
        va.c cVar;
        switch (this.f541a) {
            case 0:
                ((a0) this.f542b).g();
                break;
            case 1:
                cc.g gVar = (cc.g) this.f542b;
                try {
                    if (intent.getAction().equals("android.hardware.usb.action.USB_STATE") && (extras = intent.getExtras()) != null) {
                        gVar.f2927m = extras.getBoolean("connected");
                        boolean z10 = gVar.f2927m;
                        break;
                    }
                } catch (Exception e3) {
                    a.a.q(e3.toString());
                    return;
                }
                break;
            case 2:
                if (intent != null && "com.oplus.framework.network.drs.action.DEBUG_MODE_CHANGED".equals(intent.getAction())) {
                    db.h hVar = (db.h) this.f542b;
                    hVar.getClass();
                    String stringExtra = intent.getStringExtra("extra_debug_mode_app_id");
                    boolean booleanExtra = intent.getBooleanExtra("extra_debug_mode_active", false);
                    a.a.C("DRS_SDK_COMMON_SdkRuleManager", "debugMode broadcast received, targetAppId=" + stringExtra + ", active=" + booleanExtra);
                    if (TextUtils.isEmpty(stringExtra) || (eVar = (db.e) hVar.f8587a.get(stringExtra)) == null) {
                        for (db.e eVar2 : hVar.f8587a.values()) {
                            eVar2.f8563g = booleanExtra;
                            a.a.C("DRS_SDK_COMMON_SdkRuleManager", "debugMode updated (fallback), appId=" + eVar2.f8559a + ", active=" + booleanExtra);
                        }
                    } else {
                        eVar.f8563g = booleanExtra;
                        a.a.C("DRS_SDK_COMMON_SdkRuleManager", "debugMode updated immediately, appId=" + stringExtra + ", active=" + booleanExtra);
                    }
                }
                break;
            case 3:
                n8.l.c("ConfigUpdateUtil", "RUS Update Received");
                if (intent != null) {
                    try {
                        stringArrayListExtra = intent.getStringArrayListExtra("ROM_UPDATE_CONFIG_LIST");
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        stringArrayListExtra = null;
                    }
                    if (stringArrayListExtra != null) {
                        boolean zContains = stringArrayListExtra.contains("sys_ota_alarmtime_list");
                        hd.d dVar = (hd.d) this.f542b;
                        if (zContains) {
                            n8.l.c("ConfigUpdateUtil", "OTA delay time list changed!");
                            new Thread(new hd.c(dVar, 0)).start();
                        }
                        String[] strArrSplit = n8.g.p0(context).split("_");
                        int[] iArr = {4, 12, 3};
                        if (strArrSplit.length != iArr[0] || strArrSplit[3].length() != iArr[1] || (strArrSplit[2].length() != iArr[0] && strArrSplit[2].length() != iArr[2])) {
                            n8.l.c("ConfigUpdateUtil", "your phone can`t make a appointment, because of un-support!");
                        } else if (stringArrayListExtra.contains("sys_ota_upgrade_testing_notify")) {
                            n8.l.c("ConfigUpdateUtil", "OTA update testing notify!");
                            new Thread(new hd.c(dVar, 1)).start();
                        }
                        if (stringArrayListExtra.contains("sys_ota_upgrade_satisfaction_questionnaire_list")) {
                            n8.l.c("ConfigUpdateUtil", "OTA upgrade satisfaction questionnaire list changed!");
                            new Thread(new hd.c(dVar, 2)).start();
                        }
                        break;
                    }
                }
                break;
            case 4:
                if (intent != null) {
                    try {
                        int intExtra = intent.getIntExtra(ClientDataEntity.COL_STATUS, -1);
                        boolean z11 = 2 == intExtra || 5 == intExtra;
                        try {
                            BatteryManager batteryManager = ((u9.a) this.f542b).f13287a;
                            intProperty = batteryManager != null ? batteryManager.getIntProperty(4) : -1;
                            break;
                        } catch (Throwable unused) {
                        }
                        ((u9.a) this.f542b).getClass();
                        if (!u9.a.h(intProperty)) {
                            int intExtra2 = intent.getIntExtra("level", -1);
                            int intExtra3 = intent.getIntExtra("scale", -1);
                            if (intExtra2 >= 0 && intExtra3 > 0) {
                                intProperty = (intExtra2 * 100) / intExtra3;
                            }
                        }
                        ((u9.a) this.f542b).d = z11;
                        ((u9.a) this.f542b).f13289e = intProperty;
                        u9.a aVar = (u9.a) this.f542b;
                        aVar.d(u9.a.g(((u9.a) this.f542b).f13289e, aVar.d) ? IMonitor$RestrictionLevel.HIGH : IMonitor$RestrictionLevel.LOW);
                        v8.d.e("BatteryMonitor", "onReceive() isCharging=" + ((u9.a) this.f542b).d + " percent=" + ((u9.a) this.f542b).f13289e);
                    } catch (Throwable unused2) {
                        return;
                    }
                    break;
                }
                break;
            default:
                if (intent != null) {
                    String action = intent.getAction();
                    if ("com.oplus.framework.network.drs.action.EVENT_RULES_UPDATED".equals(action)) {
                        va.f fVar = (va.f) this.f542b;
                        fVar.getClass();
                        ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("extra_app_ids");
                        ArrayList<String> stringArrayListExtra3 = intent.getStringArrayListExtra("extra_force_full_app_ids");
                        Set setEmptySet = stringArrayListExtra3 == null ? Collections.emptySet() : new HashSet(stringArrayListExtra3);
                        ConcurrentHashMap concurrentHashMap = fVar.f13446a;
                        if (stringArrayListExtra2 == null || stringArrayListExtra2.isEmpty()) {
                            for (va.c cVar2 : concurrentHashMap.values()) {
                                boolean zContains2 = setEmptySet.contains(cVar2.f13420a);
                                fVar.j(cVar2, va.f.d(cVar2), zContains2, zContains2 ? "broadcast_all_force_full" : "broadcast_all");
                            }
                        } else {
                            for (String str : stringArrayListExtra2) {
                                va.c cVar3 = (va.c) concurrentHashMap.get(str);
                                if (cVar3 != null) {
                                    boolean zContains3 = setEmptySet.contains(str);
                                    fVar.j(cVar3, va.f.d(cVar3), zContains3, zContains3 ? "broadcast_force_full" : "broadcast");
                                }
                            }
                        }
                    } else if ("com.oplus.framework.network.drs.action.DEBUG_MODE_CHANGED".equals(action)) {
                        va.f fVar2 = (va.f) this.f542b;
                        fVar2.getClass();
                        String stringExtra2 = intent.getStringExtra("extra_debug_mode_app_id");
                        boolean booleanExtra2 = intent.getBooleanExtra("extra_debug_mode_active", false);
                        com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_SdkRuleManager", "debugMode broadcast received, targetAppId=%s, active=%s", stringExtra2, Boolean.valueOf(booleanExtra2));
                        if (TextUtils.isEmpty(stringExtra2) || (cVar = (va.c) fVar2.f13446a.get(stringExtra2)) == null) {
                            for (va.c cVar4 : fVar2.f13446a.values()) {
                                cVar4.f13424g = booleanExtra2;
                                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_SdkRuleManager", "debugMode updated (fallback), appId=%s, active=%s", cVar4.f13420a, Boolean.valueOf(booleanExtra2));
                            }
                        } else {
                            cVar.f13424g = booleanExtra2;
                            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_SdkRuleManager", "debugMode updated immediately, appId=%s, active=%s", stringExtra2, Boolean.valueOf(booleanExtra2));
                        }
                    }
                    break;
                }
                break;
        }
    }
}

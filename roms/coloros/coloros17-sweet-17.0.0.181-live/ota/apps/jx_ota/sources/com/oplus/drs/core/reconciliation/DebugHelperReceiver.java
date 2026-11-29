package com.oplus.drs.core.reconciliation;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.oplus.drs.core.upload.upload.l;
import fa.e;
import q8.a;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public class DebugHelperReceiver extends BroadcastReceiver {
    public static void a(Context context, Intent intent) {
        d.j("ReconciliationDebugReceiver", "==============================================");
        d.j("ReconciliationDebugReceiver", "Reconciliation Statistics Report");
        d.j("ReconciliationDebugReceiver", "==============================================");
        try {
            String stringExtra = intent.getStringExtra("appId");
            if (stringExtra == null || stringExtra.isEmpty()) {
                d.j("ReconciliationDebugReceiver", "Showing stats for all apps");
            } else {
                d.j("ReconciliationDebugReceiver", "AppID filter: ".concat(stringExtra));
            }
            for (String str : e.i(context).j(stringExtra).split("\n")) {
                d.j("ReconciliationDebugReceiver", str);
            }
            d.j("ReconciliationDebugReceiver", "==============================================");
            d.j("ReconciliationDebugReceiver", "Tip: Use '--es appId <id>' to filter by specific app");
        } catch (Exception e3) {
            d.d(5, "ReconciliationDebugReceiver", "Failed to get reconciliation statistics", e3);
        }
    }

    public static void b(Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra("include_today", false);
        d.j("ReconciliationDebugReceiver", "==============================================");
        d.j("ReconciliationDebugReceiver", "Triggering biz_track_daily_stats collection (debug)...");
        d.j("ReconciliationDebugReceiver", "  includeToday = " + booleanExtra);
        d.j("ReconciliationDebugReceiver", "  (includeToday=true will consume today's accumulator + delete today's row)");
        d.j("ReconciliationDebugReceiver", "==============================================");
        try {
            ka.e eVar = ka.e.f10762g;
            eVar.a();
            eVar.c.post(new p000if.d(eVar, 1, booleanExtra));
            d.j("ReconciliationDebugReceiver", "Daily-stats trigger posted successfully!");
            d.j("ReconciliationDebugReceiver", "Check logcat for execution result:");
            d.j("ReconciliationDebugReceiver", "  adb logcat -s BizTrackDailyStats-Sched");
        } catch (Exception e3) {
            d.d(5, "ReconciliationDebugReceiver", "Failed to trigger daily-stats", e3);
        }
    }

    public static void c(Context context) {
        d.j("ReconciliationDebugReceiver", "==============================================");
        d.j("ReconciliationDebugReceiver", "Triggering NR (Non-Realtime) event upload...");
        d.j("ReconciliationDebugReceiver", "NOTE: This forces upload via non-realtime channel.");
        d.j("ReconciliationDebugReceiver", "==============================================");
        try {
            Context context2 = a.f12648b;
            if (context2 != null) {
                context = context2;
            }
            l.e(context).a();
            d.j("ReconciliationDebugReceiver", "NR upload triggered successfully!");
            d.j("ReconciliationDebugReceiver", "Check logcat for detailed upload progress:");
            d.j("ReconciliationDebugReceiver", "  adb logcat | grep -i \"non-realtime\\|upload\"");
        } catch (Exception e3) {
            d.d(5, "ReconciliationDebugReceiver", "Failed to trigger NR upload", e3);
        }
    }

    public static void d(Context context) {
        d.j("ReconciliationDebugReceiver", "==============================================");
        d.j("ReconciliationDebugReceiver", "Triggering Reconciliation data upload...");
        d.j("ReconciliationDebugReceiver", "NOTE: This bypasses the normal daily schedule.");
        d.j("ReconciliationDebugReceiver", "==============================================");
        try {
            e eVarI = e.i(context);
            eVarI.getClass();
            d.j("DataReconciliationManager", "[Manual] Manually triggering reconciliation data upload (ignoring interval)");
            if (eVarI.f8898e != null) {
                eVarI.p(0L);
            } else {
                eVarI.h();
            }
            d.j("ReconciliationDebugReceiver", "Reconciliation upload triggered successfully!");
            d.j("ReconciliationDebugReceiver", "Check logcat for detailed upload progress:");
            d.j("ReconciliationDebugReceiver", "  adb logcat | grep -i \"reconciliation\"");
        } catch (Exception e3) {
            d.d(5, "ReconciliationDebugReceiver", "Failed to trigger reconciliation upload", e3);
        }
    }

    public static void e(Context context) {
        d.j("ReconciliationDebugReceiver", "==============================================");
        d.j("ReconciliationDebugReceiver", "Triggering RT (Realtime) event upload...");
        d.j("ReconciliationDebugReceiver", "NOTE: This forces upload via realtime channel.");
        d.j("ReconciliationDebugReceiver", "==============================================");
        try {
            Context context2 = a.f12648b;
            if (context2 != null) {
                context = context2;
            }
            l.e(context).b();
            d.j("ReconciliationDebugReceiver", "RT upload triggered successfully!");
            d.j("ReconciliationDebugReceiver", "Check logcat for detailed upload progress:");
            d.j("ReconciliationDebugReceiver", "  adb logcat | grep -i \"realtime\\|upload\"");
        } catch (Exception e3) {
            d.d(5, "ReconciliationDebugReceiver", "Failed to trigger RT upload", e3);
        }
    }

    public static void f(Context context) {
        d.j("ReconciliationDebugReceiver", "==============================================");
        d.j("ReconciliationDebugReceiver", "Triggering normal event upload (all channels)...");
        d.j("ReconciliationDebugReceiver", "==============================================");
        try {
            Context context2 = a.f12648b;
            if (context2 != null) {
                context = context2;
            }
            l lVarE = l.e(context);
            lVarE.i();
            lVarE.j();
            d.j("ReconciliationDebugReceiver", "Event upload triggered successfully!");
            d.j("ReconciliationDebugReceiver", "Check logcat for detailed upload progress:");
            d.j("ReconciliationDebugReceiver", "  adb logcat | grep -i upload");
        } catch (Exception e3) {
            d.d(5, "ReconciliationDebugReceiver", "Failed to trigger event upload", e3);
        }
    }

    public static void g(Context context) {
        if (context == null) {
            d.k("ReconciliationDebugReceiver", "Cannot register ReconciliationDebugReceiver: context is null");
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.oplus.drs.DEBUG_TRIGGER_RECONCILIATION");
            intentFilter.addAction("com.oplus.drs.DEBUG_RECONCILIATION_STATS");
            intentFilter.addAction("com.oplus.drs.DEBUG_TRIGGER_UPLOAD");
            intentFilter.addAction("com.oplus.drs.DEBUG_TRIGGER_RT_UPLOAD");
            intentFilter.addAction("com.oplus.drs.DEBUG_TRIGGER_NR_UPLOAD");
            intentFilter.addAction("com.oplus.drs.DEBUG_TRIGGER_DAILY_STATS");
            context.registerReceiver(new DebugHelperReceiver(), intentFilter, 2);
            d.j("ReconciliationDebugReceiver", "ReconciliationDebugReceiver registered successfully");
            d.j("ReconciliationDebugReceiver", "Available commands:");
            d.j("ReconciliationDebugReceiver", "  [Reconciliation]");
            d.j("ReconciliationDebugReceiver", "    - Trigger reconciliation: adb shell am broadcast -a com.oplus.drs.DEBUG_TRIGGER_RECONCILIATION");
            d.j("ReconciliationDebugReceiver", "    - Show stats: adb shell am broadcast -a com.oplus.drs.DEBUG_RECONCILIATION_STATS");
            d.j("ReconciliationDebugReceiver", "    - Show stats (filtered): adb shell am broadcast -a com.oplus.drs.DEBUG_RECONCILIATION_STATS --es appId <id>");
            d.j("ReconciliationDebugReceiver", "  [Event Upload]");
            d.j("ReconciliationDebugReceiver", "    - Trigger upload: adb shell am broadcast -a com.oplus.drs.DEBUG_TRIGGER_UPLOAD");
            d.j("ReconciliationDebugReceiver", "    - Trigger RT upload: adb shell am broadcast -a com.oplus.drs.DEBUG_TRIGGER_RT_UPLOAD");
            d.j("ReconciliationDebugReceiver", "    - Trigger NR upload: adb shell am broadcast -a com.oplus.drs.DEBUG_TRIGGER_NR_UPLOAD");
            d.j("ReconciliationDebugReceiver", "  [Biz Track Daily Stats]");
            d.j("ReconciliationDebugReceiver", "    - Trigger daily-stats (history only): adb shell am broadcast -a com.oplus.drs.DEBUG_TRIGGER_DAILY_STATS");
            d.j("ReconciliationDebugReceiver", "    - Trigger daily-stats (include today): adb shell am broadcast -a com.oplus.drs.DEBUG_TRIGGER_DAILY_STATS --ez include_today true");
        } catch (Exception e3) {
            d.d(5, "ReconciliationDebugReceiver", "Failed to register ReconciliationDebugReceiver", e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action;
        byte b4;
        if (context == null || intent == null || (action = intent.getAction()) == null) {
            return;
        }
        d.j("ReconciliationDebugReceiver", "Received broadcast: ".concat(action));
        try {
            switch (action.hashCode()) {
                case -404120341:
                    if (!action.equals("com.oplus.drs.DEBUG_TRIGGER_DAILY_STATS")) {
                        b4 = -1;
                    } else {
                        b4 = 5;
                    }
                    break;
                case -63622934:
                    if (!action.equals("com.oplus.drs.DEBUG_RECONCILIATION_STATS")) {
                        b4 = -1;
                    } else {
                        b4 = 1;
                    }
                    break;
                case 385923982:
                    if (!action.equals("com.oplus.drs.DEBUG_TRIGGER_NR_UPLOAD")) {
                        b4 = -1;
                    } else {
                        b4 = 4;
                    }
                    break;
                case 796396401:
                    if (!action.equals("com.oplus.drs.DEBUG_TRIGGER_RECONCILIATION")) {
                        b4 = -1;
                    } else {
                        b4 = 0;
                    }
                    break;
                case 936694096:
                    if (!action.equals("com.oplus.drs.DEBUG_TRIGGER_RT_UPLOAD")) {
                        b4 = -1;
                    } else {
                        b4 = 3;
                    }
                    break;
                case 1667810447:
                    if (!action.equals("com.oplus.drs.DEBUG_TRIGGER_UPLOAD")) {
                        b4 = -1;
                    } else {
                        b4 = 2;
                    }
                    break;
                default:
                    b4 = -1;
                    break;
            }
            if (b4 == 0) {
                d(context);
                return;
            }
            if (b4 == 1) {
                a(context, intent);
                return;
            }
            if (b4 == 2) {
                f(context);
                return;
            }
            if (b4 == 3) {
                e(context);
                return;
            }
            if (b4 == 4) {
                c(context);
            } else if (b4 != 5) {
                d.k("ReconciliationDebugReceiver", "Unknown action: ".concat(action));
            } else {
                b(intent);
            }
        } catch (Exception e3) {
            d.d(5, "ReconciliationDebugReceiver", "Error handling broadcast: ".concat(action), e3);
        }
    }
}

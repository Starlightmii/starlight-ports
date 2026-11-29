package com.oplus.drs.core.component;

import android.content.Context;
import com.heytap.msp.okipc.server.component.OkIPCService;
import com.oplus.drs.core.upload.upload.l;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import l9.a;
import u9.c;
import v8.d;
import x8.b;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class DrsChannelService extends OkIPCService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f7387a;

    public static void a(PrintWriter printWriter) {
        printWriter.println("BatteryMonitor Status:");
        printWriter.println("=====================================");
        try {
            c cVar = b.f13585e;
            if (cVar != null) {
                printWriter.println(cVar.c());
                printWriter.println();
                printWriter.println("Overall restriction detail:");
                printWriter.println(b.f13585e.d());
            } else {
                printWriter.println("Error: deviceMonitor is not initialized");
            }
        } catch (Exception e3) {
            printWriter.println("Failed to get BatteryMonitor status: " + e3.getMessage());
        }
    }

    public static void b(PrintWriter printWriter) {
        printWriter.println("Channel Status:");
        printWriter.println("=====================================");
        try {
            printWriter.println(l.e(q8.a.f12648b).c());
        } catch (Exception e3) {
            printWriter.println("Failed to get channel status: " + e3.getMessage());
        }
    }

    public static void c(PrintWriter printWriter) {
        printWriter.println();
        printWriter.println("Usage:");
        printWriter.println("  adb shell dumpsys activity service com.oplus.framework.network.drs/com.oplus.drs.core.component.DrsChannelService");
        printWriter.println("  adb shell dumpsys activity service com.oplus.framework.network.drs/com.oplus.drs.core.component.DrsChannelService --table <name>    - Dump specific table");
        printWriter.println("  adb shell dumpsys activity service com.oplus.framework.network.drs/com.oplus.drs.core.component.DrsChannelService --stats           - Dump database statistics");
        printWriter.println("  adb shell dumpsys activity service com.oplus.framework.network.drs/com.oplus.drs.core.component.DrsChannelService --schema          - Dump table schemas");
        printWriter.println("  adb shell dumpsys activity service com.oplus.framework.network.drs/com.oplus.drs.core.component.DrsChannelService --dbstats         - Dump PRAGMA/WAL stats (main + rt db)");
        printWriter.println("  adb shell dumpsys activity service com.oplus.framework.network.drs/com.oplus.drs.core.component.DrsChannelService --c_config        - Dump CommonConfig from SharedPreferences");
        printWriter.println("  adb shell dumpsys activity service com.oplus.framework.network.drs/com.oplus.drs.core.component.DrsChannelService --trigger-nr      - Force trigger NR upload (debug)");
        printWriter.println("  adb shell dumpsys activity service com.oplus.framework.network.drs/com.oplus.drs.core.component.DrsChannelService --trigger-rt      - Force trigger RT upload (debug)");
        printWriter.println("  adb shell dumpsys activity service com.oplus.framework.network.drs/com.oplus.drs.core.component.DrsChannelService --trigger         - Trigger normal upload");
        printWriter.println("  adb shell dumpsys activity service com.oplus.framework.network.drs/com.oplus.drs.core.component.DrsChannelService --channel-status  - Show channel pending/cursor status");
        printWriter.println("  adb shell dumpsys activity service com.oplus.framework.network.drs/com.oplus.drs.core.component.DrsChannelService --reset-pending   - Reset stuck pending states (DEBUG)");
        printWriter.println("  adb shell dumpsys activity service com.oplus.framework.network.drs/com.oplus.drs.core.component.DrsChannelService --battery-on      - Enable BatteryMonitor (DEBUG)");
        printWriter.println("  adb shell dumpsys activity service com.oplus.framework.network.drs/com.oplus.drs.core.component.DrsChannelService --battery-off     - Disable BatteryMonitor (DEBUG)");
        printWriter.println("  adb shell dumpsys activity service com.oplus.framework.network.drs/com.oplus.drs.core.component.DrsChannelService --battery-status  - Show BatteryMonitor status");
        printWriter.println("  adb shell dumpsys activity service com.oplus.framework.network.drs/com.oplus.drs.core.component.DrsChannelService --help            - Show this help");
        printWriter.println();
        printWriter.println("Note: trigger biz_track_daily_stats via broadcast (works even if Service is not bound):");
        printWriter.println("  adb shell am broadcast -a com.oplus.drs.DEBUG_TRIGGER_DAILY_STATS");
        printWriter.println("  adb shell am broadcast -a com.oplus.drs.DEBUG_TRIGGER_DAILY_STATS --ez include_today true");
        printWriter.println();
        printWriter.println("Available tables:");
        printWriter.println("  - common_info_rt");
        printWriter.println("  - common_info_rt_main");
        printWriter.println("  - common_info_rt_rtdb");
        printWriter.println("  - common_info_nr");
        printWriter.println("  - dynamic_event_log");
        printWriter.println("  - static_event_log");
        printWriter.println("  - event_rules");
        printWriter.println("  - host_config");
        printWriter.println("  - app_secrets");
        printWriter.println("  - header_index");
        printWriter.println("  - rate_limit_quota");
        printWriter.println("  - stats_aggregate");
        printWriter.println("  - data_reconciliation");
        printWriter.println("  - biz_track_daily_stats   (v6: 业务方一天内接收/上报埋点数量统计)");
        printWriter.println();
    }

    public static void d(PrintWriter printWriter) {
        printWriter.println("Resetting all channel pending states...");
        printWriter.println("WARNING: This is a debug operation!");
        try {
            l.e(q8.a.f12648b).d();
            printWriter.println("All pending states reset successfully.");
            printWriter.println();
            printWriter.println("New status:");
            b(printWriter);
        } catch (Exception e3) {
            printWriter.println("Failed to reset pending: " + e3.getMessage());
        }
    }

    public static void e(PrintWriter printWriter, boolean z10) {
        printWriter.println((z10 ? "Enabling" : "Disabling").concat(" BatteryMonitor..."));
        try {
            c cVar = b.f13585e;
            if (cVar != null) {
                cVar.f13298g = z10;
                cVar.f(cVar.e());
                StringBuilder sb2 = new StringBuilder("BatteryMonitor ");
                sb2.append(z10 ? "enabled" : "disabled");
                sb2.append(" successfully.");
                printWriter.println(sb2.toString());
                printWriter.println();
                a(printWriter);
            } else {
                printWriter.println("Error: deviceMonitor is not initialized");
            }
        } catch (Exception e3) {
            printWriter.println("Failed to set BatteryMonitor: " + e3.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00cf  */
    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) throws Throwable {
        try {
            printWriter.println("=====================================");
            printWriter.println("DRS Dump - Entry");
            printWriter.println("=====================================");
            printWriter.println();
            if (this.f7387a == null) {
                this.f7387a = new a(q8.a.f12648b);
            }
            if (strArr != null && strArr.length != 0) {
                String str = strArr[0];
                switch (str) {
                    case "--table":
                        if (strArr.length <= 1) {
                            printWriter.println("Error: --table requires table name parameter");
                            break;
                        } else {
                            this.f7387a.k(printWriter, strArr[1]);
                            break;
                        }
                        break;
                    case "--stats":
                        this.f7387a.i(printWriter);
                        break;
                    case "--schema":
                        this.f7387a.f(printWriter);
                        break;
                    case "--dbstats":
                        this.f7387a.c(printWriter);
                        break;
                    case "--c_config":
                        this.f7387a.b(printWriter);
                        break;
                    case "--trigger-nr":
                        printWriter.println("Triggering NR (Non-Realtime) upload...");
                        try {
                            l.e(q8.a.f12648b).a();
                            printWriter.println("NR upload triggered successfully");
                            break;
                        } catch (Exception e3) {
                            printWriter.println("Failed to trigger NR upload: " + e3.getMessage());
                            break;
                        }
                        break;
                    case "--trigger-rt":
                        printWriter.println("Triggering RT (Realtime) upload...");
                        try {
                            l.e(q8.a.f12648b).b();
                            printWriter.println("RT upload triggered successfully");
                            break;
                        } catch (Exception e10) {
                            printWriter.println("Failed to trigger RT upload: " + e10.getMessage());
                            break;
                        }
                        break;
                    case "--trigger":
                        printWriter.println("Triggering normal upload (all channels)...");
                        try {
                            l lVarE = l.e(q8.a.f12648b);
                            lVarE.i();
                            lVarE.j();
                            printWriter.println("Upload triggered successfully");
                            break;
                        } catch (Exception e11) {
                            printWriter.println("Failed to trigger upload: " + e11.getMessage());
                            break;
                        }
                        break;
                    case "--channel-status":
                        b(printWriter);
                        break;
                    case "--reset-pending":
                        d(printWriter);
                        break;
                    case "--battery-on":
                        e(printWriter, true);
                        break;
                    case "--battery-off":
                        e(printWriter, false);
                        break;
                    case "--battery-status":
                        a(printWriter);
                        break;
                    case "--help":
                        c(printWriter);
                        break;
                    default:
                        printWriter.println("Unknown command: ".concat(str));
                        c(printWriter);
                        break;
                }
            }
            this.f7387a.a(printWriter);
            printWriter.println();
            printWriter.println("=====================================");
            printWriter.println("Dump completed");
            printWriter.println("=====================================");
        } catch (Exception e12) {
            printWriter.println("Error during dump: " + e12.getMessage());
            e12.printStackTrace(printWriter);
            d.d(5, "DrsChannelService", "Error during dump", e12);
        }
    }

    @Override // com.heytap.msp.okipc.server.component.OkIPCService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        Context applicationContext = q8.a.f12648b;
        if (applicationContext == null) {
            applicationContext = getApplicationContext();
        }
        this.f7387a = new a(applicationContext);
        d.j("DrsChannelService", "DrsChannelService created.");
    }
}

package l9;

import aa.g;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Process;
import androidx.view.e;
import com.google.gson.b;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import java.io.File;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import r8.c;
import v8.d;
import z8.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final SimpleDateFormat d = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f11414b;
    public final b c = new b();

    public a(Context context) {
        Context context2 = q8.a.f12648b;
        this.f11413a = context2 != null ? context2 : context;
        ArrayList arrayList = new ArrayList();
        arrayList.add("common_info_rt");
        arrayList.add("common_info_nr");
        arrayList.add("dynamic_event_log");
        arrayList.add("static_event_log");
        arrayList.add("host_config");
        arrayList.add("app_secrets");
        arrayList.add("header_index");
        arrayList.add("rate_limit_quota");
        arrayList.add("stats_aggregate");
        arrayList.add("data_reconciliation");
        arrayList.add("biz_track_daily_stats");
        this.f11414b = arrayList;
    }

    public static void d(SQLiteDatabase sQLiteDatabase, PrintWriter printWriter, String str) {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA ".concat(str), null);
            if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                printWriter.println("  " + str + ": (null)");
            } else {
                printWriter.println("  " + str + ": " + cursorRawQuery.getString(0));
            }
        } catch (Exception e3) {
            printWriter.println("  " + str + ": (error: " + e3.getMessage() + ")");
        } finally {
            if (0 != 0) {
                cursorRawQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f A[Catch: all -> 0x009e, Exception -> 0x00a0, LOOP:0: B:26:0x006f->B:69:0x006f, LOOP_START, TryCatch #0 {Exception -> 0x00a0, blocks: (B:24:0x0063, B:26:0x006f, B:28:0x0075, B:30:0x0080, B:32:0x0086, B:37:0x00a2), top: B:58:0x0063, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0075 A[Catch: all -> 0x009e, Exception -> 0x00a0, TryCatch #0 {Exception -> 0x00a0, blocks: (B:24:0x0063, B:26:0x006f, B:28:0x0075, B:30:0x0080, B:32:0x0086, B:37:0x00a2), top: B:58:0x0063, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 A[Catch: all -> 0x009e, Exception -> 0x00a0, TryCatch #0 {Exception -> 0x00a0, blocks: (B:24:0x0063, B:26:0x006f, B:28:0x0075, B:30:0x0080, B:32:0x0086, B:37:0x00a2), top: B:58:0x0063, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b9 A[PHI: r3
      0x00b9: PHI (r3v6 android.database.Cursor) = (r3v5 android.database.Cursor), (r3v7 android.database.Cursor) binds: [B:42:0x00d1, B:39:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00da  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e9 A[LOOP:1: B:47:0x00e3->B:49:0x00e9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x010d  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x00e9, please report this as an issue */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0034: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:10:0x0034 */
    public static void g(PrintWriter printWriter, SQLiteDatabase sQLiteDatabase, String str, String str2) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        String string;
        ArrayList arrayList;
        Iterator it;
        String string2;
        String string3;
        printWriter.println(e.m("Table: ", str, " [", str2, "]"));
        printWriter.println("--------------------------------------------------");
        Cursor cursorRawQuery2 = null;
        try {
            try {
                try {
                    try {
                        cursorRawQuery = sQLiteDatabase.rawQuery("SELECT sql FROM sqlite_master WHERE type='table' AND name=?", new String[]{str});
                        if (cursorRawQuery != null) {
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    string = cursorRawQuery.getString(0);
                                    cursorRawQuery.close();
                                }
                            } catch (Exception e3) {
                                e = e3;
                                d.d(5, "DumpExecutor", "Error getting schema for " + str, e);
                                if (cursorRawQuery != null) {
                                }
                                string = "(schema not found)";
                                printWriter.println(string);
                                printWriter.println();
                                arrayList = new ArrayList();
                                cursorRawQuery2 = sQLiteDatabase.rawQuery("SELECT name, sql FROM sqlite_master WHERE type='index' AND tbl_name=?", new String[]{str});
                                if (cursorRawQuery2 != null) {
                                    while (cursorRawQuery2.moveToNext()) {
                                        string2 = cursorRawQuery2.getString(0);
                                        string3 = cursorRawQuery2.getString(1);
                                        if (string3 != null) {
                                        }
                                        arrayList.add(string2 + " (auto-created)");
                                    }
                                }
                                if (cursorRawQuery2 != null) {
                                    cursorRawQuery2.close();
                                }
                                if (arrayList.isEmpty()) {
                                    return;
                                }
                                printWriter.println("Indexes:");
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    printWriter.println("  " + ((String) it.next()));
                                }
                                printWriter.println();
                                return;
                            }
                            printWriter.println(string);
                            printWriter.println();
                            arrayList = new ArrayList();
                            cursorRawQuery2 = sQLiteDatabase.rawQuery("SELECT name, sql FROM sqlite_master WHERE type='index' AND tbl_name=?", new String[]{str});
                            if (cursorRawQuery2 != null) {
                                while (cursorRawQuery2.moveToNext()) {
                                    string2 = cursorRawQuery2.getString(0);
                                    string3 = cursorRawQuery2.getString(1);
                                    if (string3 != null || string3.isEmpty()) {
                                        arrayList.add(string2 + " (auto-created)");
                                    } else {
                                        arrayList.add(string2 + ": " + string3);
                                    }
                                }
                            }
                            if (cursorRawQuery2 != null) {
                                cursorRawQuery2.close();
                            }
                            if (arrayList.isEmpty()) {
                                printWriter.println("Indexes:");
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    printWriter.println("  " + ((String) it.next()));
                                }
                                printWriter.println();
                                return;
                            }
                            return;
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursorRawQuery2 = cursor;
                        if (cursorRawQuery2 != null) {
                            cursorRawQuery2.close();
                        }
                        throw th;
                    }
                } catch (Exception e10) {
                    e = e10;
                    cursorRawQuery = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (cursorRawQuery2 != null) {
                        cursorRawQuery2.close();
                    }
                    throw th;
                }
                cursorRawQuery2 = sQLiteDatabase.rawQuery("SELECT name, sql FROM sqlite_master WHERE type='index' AND tbl_name=?", new String[]{str});
                if (cursorRawQuery2 != null) {
                    while (cursorRawQuery2.moveToNext()) {
                        string2 = cursorRawQuery2.getString(0);
                        string3 = cursorRawQuery2.getString(1);
                        if (string3 != null) {
                        }
                        arrayList.add(string2 + " (auto-created)");
                    }
                }
                if (cursorRawQuery2 != null) {
                    cursorRawQuery2.close();
                }
            } catch (Exception e11) {
                d.d(5, "DumpExecutor", "Error getting indexes for " + str, e11);
                if (cursorRawQuery2 != null) {
                }
            }
            if (arrayList.isEmpty()) {
                printWriter.println("Indexes:");
                it = arrayList.iterator();
                while (it.hasNext()) {
                    printWriter.println("  " + ((String) it.next()));
                }
                printWriter.println();
                return;
            }
            return;
        } catch (Throwable th3) {
            if (cursorRawQuery2 != null) {
                cursorRawQuery2.close();
            }
            throw th3;
        }
        string = "(schema not found)";
        printWriter.println(string);
        printWriter.println();
        arrayList = new ArrayList();
    }

    public static void h(SQLiteDatabase sQLiteDatabase, PrintWriter printWriter, String str) {
        StringBuilder sbV = e.v("Database: ", str, ", path=");
        sbV.append(sQLiteDatabase.getPath());
        printWriter.println(sbV.toString());
        printWriter.println("PRAGMA Configuration:");
        printWriter.println("--------------------------------------------------------");
        d(sQLiteDatabase, printWriter, "cache_size");
        d(sQLiteDatabase, printWriter, "mmap_size");
        d(sQLiteDatabase, printWriter, "journal_size_limit");
        d(sQLiteDatabase, printWriter, "wal_autocheckpoint");
        d(sQLiteDatabase, printWriter, "synchronous");
        d(sQLiteDatabase, printWriter, "auto_vacuum");
        d(sQLiteDatabase, printWriter, "busy_timeout");
        d(sQLiteDatabase, printWriter, "temp_store");
        printWriter.println();
        printWriter.println("Page Statistics:");
        printWriter.println("--------------------------------------------------------");
        d(sQLiteDatabase, printWriter, "page_size");
        d(sQLiteDatabase, printWriter, "page_count");
        d(sQLiteDatabase, printWriter, "freelist_count");
        int iQ = q(sQLiteDatabase, "page_count");
        int iQ2 = q(sQLiteDatabase, "freelist_count");
        long pageSize = (int) sQLiteDatabase.getPageSize();
        long j2 = ((long) iQ) * pageSize;
        long j3 = ((long) (iQ - iQ2)) * pageSize;
        long j4 = ((long) iQ2) * pageSize;
        printWriter.println(String.format("  total_size: %d bytes (%.2f MB)", Long.valueOf(j2), Double.valueOf((j2 / 1024.0d) / 1024.0d)));
        printWriter.println(String.format("  used_size: %d bytes (%.2f MB)", Long.valueOf(j3), Double.valueOf((j3 / 1024.0d) / 1024.0d)));
        printWriter.println(String.format("  free_size: %d bytes (%.2f MB)", Long.valueOf(j4), Double.valueOf((j4 / 1024.0d) / 1024.0d)));
        printWriter.println();
        printWriter.println("WAL Status:");
        printWriter.println("--------------------------------------------------------");
        d(sQLiteDatabase, printWriter, "journal_mode");
        String path = sQLiteDatabase.getPath();
        if (path != null) {
            File file = new File(path.concat("-wal"));
            File file2 = new File(path.concat("-shm"));
            if (file.exists()) {
                printWriter.println(String.format("  wal_file_size: %d bytes (%.2f MB)", Long.valueOf(file.length()), Double.valueOf((file.length() / 1024.0d) / 1024.0d)));
            }
            if (file2.exists()) {
                printWriter.println(String.format("  shm_file_size: %d bytes", Long.valueOf(file2.length())));
            }
        }
        printWriter.println();
    }

    public static void j(PrintWriter printWriter) {
        printWriter.println("--------------------------------------------------");
        printWriter.println("TODOConfig (Runtime Configuration):");
        printWriter.println("--------------------------------------------------");
        try {
            if (x8.b.d == null) {
                printWriter.println("TODOService is null (not initialized yet).");
                return;
            }
            z8.e eVar = f.f13809a;
            printWriter.println("Storage & Capacity:");
            printWriter.println("  maxStorageMB: " + eVar.d() + " MB");
            printWriter.println("  cleanupTargetRatio: 80.0%");
            printWriter.println();
            printWriter.println("Rate Limit (Quota):");
            printWriter.println("  quotaPerAppMB: " + eVar.h() + " MB/day");
            printWriter.println("  quotaGlobalMB: " + eVar.g() + " MB/day");
            printWriter.println("  quotaPerAppBytes: " + (((long) eVar.h()) * 1048576) + " bytes/day");
            printWriter.println("  quotaGlobalBytes: " + (((long) eVar.g()) * 1048576) + " bytes/day");
            printWriter.println();
            printWriter.println("Upload Period (from ConfigService/CommonConfig):");
            b9.e eVar2 = x8.b.c;
            if (eVar2 != null) {
                MinCommonConfig minCommonConfig = eVar2.f2627g;
                int iIntValue = minCommonConfig.getDrsUploadPeriodMinutes().intValue();
                int iIntValue2 = minCommonConfig.getDefaultObusUploadPeriodMinutes().intValue();
                int iIntValue3 = minCommonConfig.getPseudoPeriodMinutes().intValue();
                StringBuilder sb2 = new StringBuilder("  drsUploadPeriodMinutes: ");
                sb2.append(iIntValue > 0 ? iIntValue : 120);
                sb2.append(" min (raw=");
                sb2.append(iIntValue);
                sb2.append(")");
                printWriter.println(sb2.toString());
                StringBuilder sb3 = new StringBuilder("  obusUploadPeriodMinutes: ");
                sb3.append(iIntValue2 > 0 ? iIntValue2 : 15);
                sb3.append(" min (raw=");
                sb3.append(iIntValue2);
                sb3.append(")");
                printWriter.println(sb3.toString());
                StringBuilder sb4 = new StringBuilder("  pseudoPeriodMinutes: ");
                sb4.append(iIntValue3 > 0 ? iIntValue3 : 5);
                sb4.append(" min (raw=");
                sb4.append(iIntValue3);
                sb4.append(")");
                printWriter.println(sb4.toString());
            } else {
                printWriter.println("  ConfigService is null.");
            }
            printWriter.println();
            printWriter.println("Guard (Environment Check):");
            printWriter.println("  lowBatteryBlockPercent: " + eVar.c() + "%");
            StringBuilder sb5 = new StringBuilder("  osenseCpuBlockLevel: ");
            sb5.append(eVar.e());
            printWriter.println(sb5.toString());
            printWriter.println("  osenseThermalBlockLevel: " + eVar.f());
            printWriter.println();
            printWriter.println("Time Window (Legacy, deprecated):");
            printWriter.println("  hashFromMinutes: " + eVar.a() + " min (from 00:00)");
            printWriter.println("  hashUntilMinutes: " + eVar.b() + " min (from 00:00)");
            printWriter.println();
            printWriter.println("Schedule (V3.1 Unified Periodic Scheduler):");
            printWriter.println("  Constants:");
            printWriter.println("    SCHEDULER_THRESHOLD: " + u4.d.u(3600000L));
            printWriter.println("    MAX_FIRST_DELAY_RATIO: 50.0%");
            printWriter.println("    MAX_JITTER: " + u4.d.u(600000L));
            printWriter.println("  Pseudo Period:");
            printWriter.println("    base: " + u4.d.u(300000L));
            printWriter.println("    scheduler: Thread (< 60min threshold)");
            printWriter.println("  NR Period (DRS):");
            printWriter.println("    base: " + u4.d.u(7200000L));
            printWriter.println("    scheduler: JobScheduler (>= 60min threshold)");
            printWriter.println("  NR Period (Standalone):");
            printWriter.println("    base: " + u4.d.u(900000L));
            printWriter.println("    scheduler: Thread (< 60min threshold)");
            printWriter.println("  Time Window Scale (China):");
            printWriter.println("    MIDNIGHT_AVOID (00:00-00:30): 1.2");
            printWriter.println("    MORNING_PEAK (10:00-12:30): 1.2");
            printWriter.println("    AFTERNOON (14:00-16:00): 0.95");
            printWriter.println("    EVENING_PEAK (17:00-21:00): 1.3");
            printWriter.println("    NIGHT_VALLEY (22:00-24:00): 0.75");
            printWriter.println();
            printWriter.println("UploadJobScheduler Status:");
            printWriter.print(com.oplus.drs.core.schduler.d.c());
        } catch (Exception e3) {
            printWriter.println("Error dumping TODOConfig: " + e3.getMessage());
            e3.printStackTrace(printWriter);
            d.d(5, "DumpExecutor", "Error dumping TODOConfig", e3);
        }
    }

    public static void l(PrintWriter printWriter, SQLiteDatabase sQLiteDatabase, String str, String str2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                long jS = s(sQLiteDatabase, str);
                boolean zEquals = "event_rules".equals(str);
                printWriter.println("--------------------------------------------------");
                StringBuilder sb2 = new StringBuilder("Table: ");
                sb2.append(str);
                sb2.append((str2 == null || str2.isEmpty()) ? "" : " [" + str2 + "]");
                printWriter.println(sb2.toString());
                printWriter.println("Total rows: " + jS);
                if (!zEquals && jS > 1000) {
                    printWriter.println("Warning: Only showing first 1000 rows");
                }
                printWriter.println("--------------------------------------------------");
                if (jS == 0) {
                    printWriter.println("(empty table)");
                    return;
                }
                cursorRawQuery = sQLiteDatabase.rawQuery(zEquals ? "SELECT * FROM " + str : "SELECT * FROM " + str + " LIMIT 1000", null);
                if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                    String[] columnNames = cursorRawQuery.getColumnNames();
                    StringBuilder sb3 = new StringBuilder();
                    for (int i9 = 0; i9 < columnNames.length; i9++) {
                        if (i9 > 0) {
                            sb3.append(" | ");
                        }
                        sb3.append(columnNames[i9]);
                    }
                    printWriter.println(sb3.toString());
                    int length = sb3.length();
                    StringBuilder sb4 = new StringBuilder();
                    for (int i10 = 0; i10 < length; i10++) {
                        sb4.append("-");
                    }
                    printWriter.println(sb4.toString());
                    int i11 = 0;
                    do {
                        StringBuilder sb5 = new StringBuilder();
                        for (int i12 = 0; i12 < columnNames.length; i12++) {
                            if (i12 > 0) {
                                sb5.append(" | ");
                            }
                            sb5.append(o(cursorRawQuery, str, i12, columnNames[i12]));
                        }
                        printWriter.println(sb5.toString());
                        i11++;
                    } while (cursorRawQuery.moveToNext());
                    printWriter.println();
                    printWriter.println("Rows displayed: " + i11);
                }
                if (cursorRawQuery == null) {
                    return;
                }
                cursorRawQuery.close();
            } catch (Exception e3) {
                printWriter.println("Error reading table '" + str + "': " + e3.getMessage());
                e3.printStackTrace(printWriter);
                StringBuilder sb6 = new StringBuilder();
                sb6.append("Error reading table ");
                sb6.append(str);
                d.d(5, "DumpExecutor", sb6.toString(), e3);
                if (0 == 0) {
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public static String m(String str, String str2, String str3) {
        if ("data_reconciliation".equals(str) && "record_date".equals(str2) && str3 != null && !str3.isEmpty() && !"(null)".equals(str3)) {
            try {
                long j2 = Long.parseLong(str3);
                if (j2 < 20000101 || j2 > 29991231) {
                    long j3 = j2 * 300000;
                    long j4 = 300000 + j3;
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
                    return dc.a.e(simpleDateFormat.format(new Date(j3)), "~", simpleDateFormat.format(new Date(j4)));
                }
                if (str3.length() != 8) {
                    return str3;
                }
                return str3.substring(0, 4) + "-" + str3.substring(4, 6) + "-" + str3.substring(6, 8);
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public static String n(String str, String str2, String str3) {
        if ("data_reconciliation".equals(str) && "upload_failed_reasons".equals(str2) && str3 != null && !str3.isEmpty() && !"(null)".equals(str3)) {
            try {
                long jOptLong = new JSONObject(str3).optLong("retry_total", 0L);
                if (jOptLong > 0) {
                    return "(retry_total=" + jOptLong + ")";
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static String o(Cursor cursor, String str, int i9, String str2) {
        String strValueOf;
        String str3;
        try {
            int type = cursor.getType(i9);
            boolean z10 = true;
            if (type == 0) {
                strValueOf = "(null)";
            } else if (type == 1) {
                strValueOf = String.valueOf(cursor.getLong(i9));
            } else if (type == 2) {
                strValueOf = String.valueOf(cursor.getDouble(i9));
            } else if (type == 3) {
                strValueOf = cursor.getString(i9);
            } else if (type != 4) {
                strValueOf = "(unknown)";
            } else {
                byte[] blob = cursor.getBlob(i9);
                strValueOf = "<BLOB len=" + (blob == null ? 0 : blob.length) + ">";
            }
            String strM = m(str, str2, strValueOf);
            if (strM != null) {
                return strValueOf + " (" + strM + ")";
            }
            String strN = n(str, str2, strValueOf);
            if (strN == null) {
                z10 = false;
            }
            if (strN != null) {
                strValueOf = strValueOf + " " + strN;
            }
            if (!z10 && strValueOf != null && strValueOf.length() > 50 && !strValueOf.startsWith("<BLOB")) {
                strValueOf = strValueOf.substring(0, 47) + "...";
            }
            if (strValueOf == null || strValueOf.equals("(null)")) {
                return strValueOf;
            }
            String lowerCase = str2.toLowerCase();
            if ((!lowerCase.contains("time") && !lowerCase.contains("timestamp") && !lowerCase.equals("created_at") && !lowerCase.equals("updated_at") && !lowerCase.equals("day_start_ms")) || !t(strValueOf)) {
                return strValueOf;
            }
            try {
                long j2 = Long.parseLong(strValueOf);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strValueOf);
                sb2.append(" (");
                try {
                    str3 = d.format(new Date(j2));
                } catch (Exception unused) {
                    str3 = "invalid";
                }
                sb2.append(str3);
                sb2.append(")");
                return sb2.toString();
            } catch (NumberFormatException unused2) {
                return strValueOf;
            }
        } catch (Exception e3) {
            d.d(5, "DumpExecutor", "Error reading column " + str2 + " at index " + i9, e3);
            return "(error)";
        }
    }

    public static long p(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA page_count", null);
                if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                    long j2 = cursorRawQuery.getLong(0) * sQLiteDatabase.getPageSize();
                    cursorRawQuery.close();
                    return j2;
                }
                if (cursorRawQuery == null) {
                    return 0L;
                }
            } catch (Exception e3) {
                d.d(5, "DumpExecutor", "Error getting database size", e3);
                if (cursorRawQuery == null) {
                    return 0L;
                }
            }
            cursorRawQuery.close();
            return 0L;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public static int q(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA ".concat(str), null);
                if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                    if (cursorRawQuery != null) {
                    }
                    return 0;
                }
                int i9 = cursorRawQuery.getInt(0);
                cursorRawQuery.close();
                return i9;
            } catch (Exception e3) {
                d.d(5, "DumpExecutor", "Error getting PRAGMA ".concat(str), e3);
                if (cursorRawQuery != null) {
                }
            }
            cursorRawQuery.close();
            return 0;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public static long s(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM " + str, null);
                if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                    long j2 = cursorRawQuery.getLong(0);
                    cursorRawQuery.close();
                    return j2;
                }
                if (cursorRawQuery == null) {
                    return 0L;
                }
                cursorRawQuery.close();
                return 0L;
            } catch (Exception e3) {
                d.d(5, "DumpExecutor", "Error counting rows in " + str, e3);
                if (cursorRawQuery == null) {
                    return 0L;
                }
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public static boolean t(String str) {
        if (str == null || str.equals("(null)")) {
            return false;
        }
        try {
            long j2 = Long.parseLong(str);
            return j2 > 946684800000L && j2 < 4102444800000L;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final void a(PrintWriter printWriter) {
        e(printWriter);
        printWriter.println("Dumping all tables...");
        printWriter.println();
        try {
            SQLiteDatabase readableDatabase = j9.b.a(this.f11413a).getReadableDatabase();
            SQLiteDatabase sQLiteDatabaseR = r();
            printWriter.println("RT independent DB enabled: " + u4.d.Q(q8.a.f12648b, "ff_core_rt_independent_db", true));
            printWriter.println("Main DB path: " + readableDatabase.getPath());
            StringBuilder sb2 = new StringBuilder("RT DB path: ");
            sb2.append(sQLiteDatabaseR != null ? sQLiteDatabaseR.getPath() : "(same as main / disabled)");
            printWriter.println(sb2.toString());
            printWriter.println();
            for (String str : this.f11414b) {
                if (!"common_info_rt".equals(str)) {
                    l(printWriter, readableDatabase, str, null);
                } else if (sQLiteDatabaseR != null) {
                    l(printWriter, sQLiteDatabaseR, "common_info_rt", "rt_db");
                    printWriter.println();
                    l(printWriter, readableDatabase, "common_info_rt", "main_db(legacy_rt)");
                } else {
                    l(printWriter, readableDatabase, "common_info_rt", "main_db");
                }
                printWriter.println();
            }
            b(printWriter);
            printWriter.println();
            j(printWriter);
            printWriter.println();
        } catch (Exception e3) {
            printWriter.println("Error dumping all tables: " + e3.getMessage());
            e3.printStackTrace(printWriter);
            d.d(5, "DumpExecutor", "Error dumping all tables", e3);
        }
    }

    public final void b(PrintWriter printWriter) {
        String str;
        String str2;
        String string;
        printWriter.println("--------------------------------------------------");
        printWriter.println("CommonConfig (from SharedPreferences):");
        printWriter.println("SP name: drs_app_storage, key: common_config");
        printWriter.println("--------------------------------------------------");
        try {
            w8.b bVarA = w8.b.a(q8.a.f12648b, "drs_app_storage");
            String strC = bVarA.c("common_config", null);
            long jB = bVarA.b("last_update_config_time", 0L);
            String strValueOf = String.valueOf(jB);
            if (strC != null && !strC.isEmpty()) {
                if (t(strValueOf)) {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(strValueOf);
                        sb2.append(" (");
                        try {
                            str = strValueOf;
                            try {
                                str2 = d.format(new Date(jB));
                            } catch (Exception unused) {
                                str2 = "invalid";
                            }
                        } catch (Exception unused2) {
                            str = strValueOf;
                        }
                        try {
                            sb2.append(str2);
                            sb2.append(")");
                            string = sb2.toString();
                        } catch (NumberFormatException unused3) {
                            string = str;
                        }
                    } catch (NumberFormatException unused4) {
                        str = strValueOf;
                    }
                } else {
                    str = strValueOf;
                    string = str;
                }
                printWriter.println("Last update time: " + string);
                printWriter.println();
                try {
                    MinCommonConfig minCommonConfig = (MinCommonConfig) this.c.c(strC, MinCommonConfig.class);
                    if (minCommonConfig == null) {
                        printWriter.println("Parsed CommonConfig is null.");
                        return;
                    }
                    printWriter.println("Parsed CommonConfig (Basic Info):");
                    printWriter.println("  version: " + minCommonConfig.getV());
                    printWriter.println("  ipcFreq: " + minCommonConfig.getIpcFreq() + " seconds");
                    StringBuilder sb3 = new StringBuilder("  enableHLog: ");
                    sb3.append(minCommonConfig.getEnableHLog());
                    printWriter.println(sb3.toString());
                    printWriter.println("  grayPkgs: " + minCommonConfig.getGrayPkgs());
                    printWriter.println("  reconciliationAppIds: " + minCommonConfig.getReconciliationAppIds());
                    printWriter.println("  areaRegionMapping: " + minCommonConfig.getAreaRegionMapping());
                    minCommonConfig.getDefaultHost();
                    printWriter.println();
                    printWriter.println("Raw JSON:");
                    printWriter.println(strC);
                    return;
                } catch (Exception e3) {
                    printWriter.println("Failed to parse CommonConfig JSON: " + e3.getMessage());
                    e3.printStackTrace(printWriter);
                    d.d(5, "DumpExecutor", "Failed to parse CommonConfig JSON", e3);
                    return;
                }
            }
            printWriter.println("CommonConfig not found in SharedPreferences.");
        } catch (Exception e10) {
            printWriter.println("Error dumping CommonConfig: " + e10.getMessage());
            e10.printStackTrace(printWriter);
            d.d(5, "DumpExecutor", "Error dumping CommonConfig", e10);
        }
    }

    public final void c(PrintWriter printWriter) {
        e(printWriter);
        printWriter.println("=== Database PRAGMA & Cache Statistics ===");
        printWriter.println();
        try {
            SQLiteDatabase readableDatabase = j9.b.a(this.f11413a).getReadableDatabase();
            SQLiteDatabase sQLiteDatabaseR = r();
            h(readableDatabase, printWriter, "main_db");
            if (sQLiteDatabaseR != null) {
                h(sQLiteDatabaseR, printWriter, "rt_db");
            }
            printWriter.println("Device Configuration:");
            printWriter.println("--------------------------------------------------------");
            printWriter.println("  device_tier: " + r8.e.f12779a);
            printWriter.println();
        } catch (Exception e3) {
            printWriter.println("Error dumping database stats: " + e3.getMessage());
            e3.printStackTrace(printWriter);
            d.d(5, "DumpExecutor", "Error dumping database stats", e3);
        }
    }

    public final void e(PrintWriter printWriter) {
        try {
            int iMyPid = Process.myPid();
            int iMyUid = Process.myUid();
            String str = "(unknown)";
            try {
                Context context = this.f11413a;
                String packageName = context != null ? context.getPackageName() : null;
                if (packageName != null) {
                    str = packageName;
                }
            } catch (Throwable unused) {
            }
            printWriter.println("Process Info:");
            printWriter.println("  processName: ".concat(str));
            printWriter.println("  pid: " + iMyPid);
            printWriter.println("  uid: " + iMyUid);
            printWriter.println("  thread: " + Thread.currentThread().getName());
            printWriter.println();
        } catch (Throwable th) {
            printWriter.println("Process Info: (error: " + th.getMessage() + ")");
            printWriter.println();
            d.d(4, "DumpExecutor", "dumpProcessInfo failed", th);
        }
    }

    public final void f(PrintWriter printWriter) throws Throwable {
        e(printWriter);
        printWriter.println("Database Schema:");
        printWriter.println();
        try {
            SQLiteDatabase readableDatabase = j9.b.a(this.f11413a).getReadableDatabase();
            SQLiteDatabase sQLiteDatabaseR = r();
            for (String str : this.f11414b) {
                if (!"common_info_rt".equals(str) || sQLiteDatabaseR == null) {
                    g(printWriter, readableDatabase, str, "main_db");
                } else {
                    g(printWriter, readableDatabase, str, "main_db(legacy_rt)");
                    g(printWriter, sQLiteDatabaseR, str, "rt_db");
                }
            }
        } catch (Exception e3) {
            printWriter.println("Error dumping schema: " + e3.getMessage());
            e3.printStackTrace(printWriter);
            d.d(5, "DumpExecutor", "Error dumping schema", e3);
        }
    }

    public final void i(PrintWriter printWriter) {
        e(printWriter);
        printWriter.println("Database Statistics:");
        printWriter.println();
        boolean z10 = true;
        try {
            SQLiteDatabase readableDatabase = j9.b.a(this.f11413a).getReadableDatabase();
            SQLiteDatabase sQLiteDatabaseR = r();
            printWriter.println("RT independent DB enabled: " + u4.d.Q(q8.a.f12648b, "ff_core_rt_independent_db", true));
            printWriter.println();
            printWriter.println("Main Database: oplus_statistic_rom");
            printWriter.println("Version: 6");
            printWriter.println("Path: " + readableDatabase.getPath());
            printWriter.println("Size: " + p(readableDatabase) + " bytes");
            printWriter.println("Page Size: " + readableDatabase.getPageSize() + " bytes");
            if (sQLiteDatabaseR != null) {
                printWriter.println();
                printWriter.println("Realtime Database: oplus_statistic_rom_realtime");
                printWriter.println("Path: " + sQLiteDatabaseR.getPath());
                printWriter.println("Size: " + p(sQLiteDatabaseR) + " bytes");
                printWriter.println("Page Size: " + sQLiteDatabaseR.getPageSize() + " bytes");
            }
            printWriter.println();
            printWriter.println("Table Statistics:");
            printWriter.println(String.format("%-30s %-15s", "Table Name", "Row Count"));
            printWriter.println("--------------------------------------------------------");
            for (String str : this.f11414b) {
                if (!"common_info_rt".equals(str) || sQLiteDatabaseR == null) {
                    printWriter.println(String.format("%-30s %-15d", str, Long.valueOf(s(readableDatabase, str))));
                } else {
                    long jS = s(readableDatabase, str);
                    long jS2 = s(sQLiteDatabaseR, str);
                    printWriter.println(String.format("%-30s %-15d", "common_info_rt_main", Long.valueOf(jS)));
                    printWriter.println(String.format("%-30s %-15d", "common_info_rt_rtdb", Long.valueOf(jS2)));
                }
            }
            printWriter.println();
        } catch (Exception e3) {
            printWriter.println("Error dumping stats: " + e3.getMessage());
            e3.printStackTrace(printWriter);
            d.d(5, "DumpExecutor", "Error dumping stats", e3);
        }
        printWriter.println("Thread Model Statistics:");
        printWriter.println();
        try {
            g gVarH = g.h();
            printWriter.println("  TrackPreprocessThread:");
            printWriter.println("    pending_count:    " + ((AtomicInteger) gVarH.c).get());
            StringBuilder sb2 = new StringBuilder("    is_overloaded:    ");
            if (((AtomicInteger) gVarH.c).get() <= 200) {
                z10 = false;
            }
            sb2.append(z10);
            printWriter.println(sb2.toString());
            printWriter.println("  IngestWorker:");
            StringBuilder sb3 = new StringBuilder("    queue_size:       ");
            r8.e.d();
            sb3.append(r8.e.f12788l.size());
            printWriter.println(sb3.toString());
            ThreadPoolExecutor threadPoolExecutorC = r8.e.c();
            c cVar = threadPoolExecutorC == null ? null : new c(threadPoolExecutorC.getCompletedTaskCount(), threadPoolExecutorC.getPoolSize(), threadPoolExecutorC.getActiveCount(), threadPoolExecutorC.getQueue().size());
            if (cVar != null) {
                printWriter.println("  DB-Write:");
                printWriter.println("    " + cVar);
            }
            printWriter.println("  Reconciliation:");
            printWriter.println("    pending_count:    " + r8.e.f12791o.get());
            printWriter.println("  Threading Model: refactored (inline db write, preprocess thread, single reconciliation thread)");
        } catch (Throwable th) {
            printWriter.println("  (error: " + th.getMessage() + ")");
        }
        printWriter.println();
    }

    public final void k(PrintWriter printWriter, String str) {
        if (!this.f11414b.contains(str) && !"event_rules".equals(str) && !"common_info_rt_main".equals(str) && !"common_info_rt_rtdb".equals(str)) {
            printWriter.println("Error: Unknown table '" + str + "'");
            return;
        }
        e(printWriter);
        printWriter.println("Dumping table: " + str);
        printWriter.println();
        try {
            SQLiteDatabase readableDatabase = j9.b.a(this.f11413a).getReadableDatabase();
            SQLiteDatabase sQLiteDatabaseR = r();
            if ("common_info_rt".equals(str)) {
                if (sQLiteDatabaseR != null) {
                    l(printWriter, sQLiteDatabaseR, "common_info_rt", "rt_db");
                    printWriter.println();
                    l(printWriter, readableDatabase, "common_info_rt", "main_db(legacy_rt)");
                } else {
                    l(printWriter, readableDatabase, "common_info_rt", "main_db");
                }
            } else if ("common_info_rt_main".equals(str)) {
                l(printWriter, readableDatabase, "common_info_rt", "main_db(legacy_rt)");
            } else if (!"common_info_rt_rtdb".equals(str)) {
                l(printWriter, readableDatabase, str, null);
            } else if (sQLiteDatabaseR == null) {
                printWriter.println("RT DB unavailable (flag disabled or open failed)");
            } else {
                l(printWriter, sQLiteDatabaseR, "common_info_rt", "rt_db");
            }
        } catch (Exception e3) {
            StringBuilder sbV = e.v("Error dumping table '", str, "': ");
            sbV.append(e3.getMessage());
            printWriter.println(sbV.toString());
            e3.printStackTrace(printWriter);
            d.d(5, "DumpExecutor", "Error dumping table " + str, e3);
        }
    }

    public final SQLiteDatabase r() {
        if (!u4.d.Q(q8.a.f12648b, "ff_core_rt_independent_db", true)) {
            return null;
        }
        try {
            return j9.b.b(this.f11413a).getReadableDatabase();
        } catch (Throwable th) {
            d.k("DumpExecutor", "realtime db unavailable in dump: " + th.getMessage());
            return null;
        }
    }
}

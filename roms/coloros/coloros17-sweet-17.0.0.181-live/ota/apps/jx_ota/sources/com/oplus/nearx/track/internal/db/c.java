package com.oplus.nearx.track.internal.db;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.heytap.msp.v2.result.BaseAppError;
import com.oplus.drs.base.concurrent.DeviceTier;
import kotlin.reflect.w;
import n8.l;
import r8.e;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public final class c extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile c f7924b;
    public static volatile SQLiteDatabase c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7925a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i9, int i10) {
        super(context, str, cursorFactory, i9);
        this.f7925a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0019  */
    public static void a(SQLiteDatabase sQLiteDatabase) {
        boolean z10;
        if (sQLiteDatabase == null) {
            return;
        }
        Cursor cursorRawQuery = null;
        try {
            Cursor cursorRawQuery2 = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table' AND name='app_secrets'", null);
            int i9 = 0;
            if (cursorRawQuery2 != null) {
                try {
                    if (cursorRawQuery2.moveToFirst()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } catch (Throwable unused) {
                    cursorRawQuery = cursorRawQuery2;
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                        return;
                    }
                    return;
                }
            } else {
                z10 = false;
            }
            if (cursorRawQuery2 != null) {
                cursorRawQuery2.close();
            }
            if (!z10) {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS app_secrets (appId TEXT NOT NULL,app_key TEXT NOT NULL DEFAULT '',app_secret TEXT,PRIMARY KEY (appId, app_key))");
                return;
            }
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(app_secrets)", null);
                int i10 = 0;
                boolean z11 = false;
                while (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
                    String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("name"));
                    int i11 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("pk"));
                    if ("appId".equals(string)) {
                        i9 = i11;
                    } else if ("app_key".equals(string)) {
                        z11 = true;
                        i10 = i11;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                if (i9 <= 0 || i10 <= 0) {
                    if (!z11) {
                        try {
                            sQLiteDatabase.execSQL("ALTER TABLE app_secrets ADD COLUMN app_key TEXT");
                        } catch (Throwable unused2) {
                        }
                    }
                    sQLiteDatabase.beginTransaction();
                    try {
                        sQLiteDatabase.execSQL("CREATE TABLE app_secrets_v5 (appId TEXT NOT NULL,app_key TEXT NOT NULL DEFAULT '',app_secret TEXT,PRIMARY KEY (appId, app_key))");
                        sQLiteDatabase.execSQL("INSERT OR IGNORE INTO app_secrets_v5 (appId, app_key, app_secret) SELECT appId, COALESCE(app_key, ''), app_secret FROM app_secrets");
                        sQLiteDatabase.execSQL("DROP TABLE app_secrets");
                        sQLiteDatabase.execSQL("ALTER TABLE app_secrets_v5 RENAME TO app_secrets");
                        sQLiteDatabase.setTransactionSuccessful();
                        d.j("DrsSQLiteOpenHelper", "app_secrets migrated to composite PK (appId, app_key)");
                    } finally {
                        sQLiteDatabase.endTransaction();
                    }
                }
            } catch (Throwable unused3) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public static void b(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            return;
        }
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS biz_track_daily_stats (day_start_ms INTEGER NOT NULL,app_id TEXT NOT NULL,cache_count INTEGER DEFAULT -1,upload_count INTEGER DEFAULT -1,channel INTEGER DEFAULT 0,app_version TEXT,create_time INTEGER,update_time INTEGER,PRIMARY KEY (day_start_ms, app_id))");
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_biz_track_stats_day ON biz_track_daily_stats(day_start_ms)");
            d(sQLiteDatabase, "biz_track_daily_stats", "app_version", "TEXT");
        } catch (Throwable th) {
            d.d(5, "DrsSQLiteOpenHelper", "ensure biz_track_daily_stats failed", th);
        }
    }

    public static void c(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(common_info_rt)", null);
            while (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
                if (str.equals(cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("name")))) {
                    cursorRawQuery.close();
                    return;
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            sQLiteDatabase.execSQL("ALTER TABLE common_info_rt ADD COLUMN " + str + " " + str2);
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public static void d(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(" + str + ")", null);
            while (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
                if (str2.equals(cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("name")))) {
                    cursorRawQuery.close();
                    return;
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            StringBuilder sbL = dc.a.l("ALTER TABLE ", str, " ADD COLUMN ", str2, " ");
            sbL.append(str3);
            sQLiteDatabase.execSQL(sbL.toString());
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public static void e(SQLiteDatabase sQLiteDatabase) {
        boolean z10;
        Cursor cursorRawQuery;
        if (sQLiteDatabase == null) {
            return;
        }
        try {
            d(sQLiteDatabase, "common_info_rt", "app_key", "TEXT");
            d(sQLiteDatabase, "common_info_nr", "app_key", "TEXT");
        } catch (Throwable th) {
            d.d(5, "DrsSQLiteOpenHelper", "ensure app_key column failed (CRITICAL, INSERT will fail)", th);
        }
        Cursor cursorRawQuery2 = null;
        try {
            try {
                try {
                    try {
                        cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(data_reconciliation)", null);
                        boolean z11 = false;
                        boolean z12 = false;
                        boolean z13 = false;
                        while (cursorRawQuery != null) {
                            try {
                                if (!cursorRawQuery.moveToNext()) {
                                    break;
                                }
                                String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("name"));
                                if ("source_process".equals(string)) {
                                    z11 = true;
                                } else if ("upload_request_count".equals(string)) {
                                    z12 = true;
                                } else if ("app_event_version".equals(string)) {
                                    z13 = true;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                throw th;
                            }
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        if (!z11) {
                            sQLiteDatabase.execSQL("ALTER TABLE data_reconciliation ADD COLUMN source_process INTEGER DEFAULT 0");
                        }
                        if (!z12) {
                            sQLiteDatabase.execSQL("ALTER TABLE data_reconciliation ADD COLUMN upload_request_count INTEGER DEFAULT 0");
                        }
                        if (!z13) {
                            sQLiteDatabase.execSQL("ALTER TABLE data_reconciliation ADD COLUMN app_event_version INTEGER DEFAULT 0");
                        }
                        while (true) {
                            if (cursorRawQuery2 == null || !cursorRawQuery2.moveToNext()) {
                                z10 = false;
                                break;
                            } else if ("area".equals(cursorRawQuery2.getString(cursorRawQuery2.getColumnIndexOrThrow("name")))) {
                                z10 = true;
                                break;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cursorRawQuery = null;
                    }
                } catch (Throwable th4) {
                    d.d(5, "DrsSQLiteOpenHelper", "ensure data_reconciliation columns failed", th4);
                }
                cursorRawQuery2 = sQLiteDatabase.rawQuery("PRAGMA table_info(host_config)", null);
                if (cursorRawQuery2 != null) {
                    cursorRawQuery2.close();
                }
                if (!z10) {
                    sQLiteDatabase.execSQL("ALTER TABLE host_config ADD COLUMN area TEXT");
                }
            } catch (Throwable th5) {
                if (cursorRawQuery2 != null) {
                    cursorRawQuery2.close();
                }
                throw th5;
            }
        } catch (Throwable th6) {
            d.d(5, "DrsSQLiteOpenHelper", "ensure host_config.area failed", th6);
        }
        try {
            d(sQLiteDatabase, "common_info_rt", "upload_claim_id", "TEXT");
            d(sQLiteDatabase, "common_info_rt", "upload_claim_time", "INTEGER DEFAULT 0");
            d(sQLiteDatabase, "common_info_rt", "upload_success_time", "INTEGER DEFAULT 0");
            d(sQLiteDatabase, "common_info_nr", "upload_claim_id", "TEXT");
            d(sQLiteDatabase, "common_info_nr", "upload_claim_time", "INTEGER DEFAULT 0");
            d(sQLiteDatabase, "common_info_nr", "upload_success_time", "INTEGER DEFAULT 0");
        } catch (Throwable th7) {
            d.d(5, "DrsSQLiteOpenHelper", "ensure upload_claim columns failed", th7);
        }
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS upload_success_log (record_key TEXT PRIMARY KEY,app_id TEXT,event_time INTEGER,source_table TEXT,local_id INTEGER,sequence_id TEXT,create_time INTEGER)");
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_recon_source ON data_reconciliation(source_process)");
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_rt_claim ON common_info_rt(cache_flag, upload_claim_id)");
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_nr_claim ON common_info_nr(cache_flag, upload_claim_id)");
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_upload_success_time ON upload_success_log(create_time)");
        } catch (Throwable th8) {
            d.d(5, "DrsSQLiteOpenHelper", "ensure upload_success_log + indexes failed", th8);
        }
        try {
            a(sQLiteDatabase);
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_app_secrets_appid ON app_secrets(appId)");
        } catch (Throwable th9) {
            d.d(5, "DrsSQLiteOpenHelper", "ensure app_secrets composite key failed", th9);
        }
    }

    public static void f(SQLiteDatabase sQLiteDatabase) {
        try {
            c(sQLiteDatabase, "upload_claim_id", "TEXT");
            c(sQLiteDatabase, "upload_claim_time", "INTEGER DEFAULT 0");
            c(sQLiteDatabase, "upload_success_time", "INTEGER DEFAULT 0");
            sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_rt_claim ON common_info_rt(cache_flag, upload_claim_id)");
        } catch (Throwable unused) {
        }
    }

    public static void g(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA " + str + "=" + str2, null);
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Exception e3) {
            d.d(4, "DrsSQLiteOpenHelper", dc.a.f("Failed to set PRAGMA ", str, "=", str2), e3);
        }
    }

    public static void h(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA " + str + "=" + str2, null);
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Throwable th) {
            StringBuilder sbL = dc.a.l("Failed to set PRAGMA ", str, "=", str2, ", err=");
            sbL.append(th);
            d.k("RealtimeSQLiteOpenHelper", sbL.toString());
        }
    }

    public static String i(SQLiteDatabase sQLiteDatabase, String str) throws Throwable {
        String[] strArr;
        Cursor cursor = null;
        strArr = null;
        String[] strArr2 = null;
        Cursor cursor2 = null;
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(" + str + ")", null);
            if (cursorRawQuery != null) {
                try {
                    int columnIndex = cursorRawQuery.getColumnIndex("name");
                    if (-1 == columnIndex) {
                        try {
                            cursorRawQuery.close();
                        } catch (Exception unused) {
                        }
                        return null;
                    }
                    strArr2 = new String[cursorRawQuery.getCount()];
                    cursorRawQuery.moveToFirst();
                    int i9 = 0;
                    while (!cursorRawQuery.isAfterLast()) {
                        strArr2[i9] = cursorRawQuery.getString(columnIndex);
                        i9++;
                        cursorRawQuery.moveToNext();
                    }
                } catch (Exception unused2) {
                    String[] strArr3 = strArr2;
                    cursor2 = cursorRawQuery;
                    strArr = strArr3;
                    if (cursor2 != null) {
                        try {
                            cursor2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    strArr2 = strArr;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQuery;
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            }
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused5) {
                }
            }
        } catch (Exception unused6) {
            strArr = null;
        } catch (Throwable th2) {
            th = th2;
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (strArr2 != null) {
            for (int i10 = 0; i10 < strArr2.length; i10++) {
                if (i10 == strArr2.length - 1) {
                    stringBuffer.append(strArr2[i10]);
                } else {
                    stringBuffer.append(strArr2[i10] + ",");
                }
            }
        }
        return stringBuffer.toString();
    }

    public static SQLiteDatabase j() {
        if (f7924b == null) {
            synchronized (c.class) {
                try {
                    if (f7924b == null) {
                        f7924b = new c(ac.b.f219b, "track_crash_collector_db", null, 1, 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c == null || !c.isOpen()) {
            synchronized (c.class) {
                try {
                    if (c == null || !c.isOpen()) {
                        c = f7924b.getWritableDatabase();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return c;
    }

    private final void k(SQLiteDatabase sQLiteDatabase) {
    }

    private final void l(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
    }

    public static boolean m(SQLiteDatabase sQLiteDatabase, String str) {
        boolean z10 = false;
        if (str == null) {
            return false;
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("select count(*) as c from sqlite_master where type ='table' and name ='" + str.trim() + "' ", null);
                if (cursorRawQuery.moveToNext() && cursorRawQuery.getInt(0) > 0) {
                    z10 = true;
                }
            } catch (Exception unused) {
                if (cursorRawQuery != null) {
                }
                return z10;
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
            cursorRawQuery.close();
        } catch (Exception unused3) {
        }
        return z10;
    }

    public static void n(SQLiteDatabase sQLiteDatabase, String[] strArr) {
        try {
            try {
                if (strArr.length == 0) {
                    try {
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                sQLiteDatabase.beginTransaction();
                for (String str : strArr) {
                    if (m(sQLiteDatabase, str)) {
                        sQLiteDatabase.execSQL("ALTER TABLE " + str + " RENAME TO " + (str + "_temp"));
                    }
                }
                sQLiteDatabase.execSQL("CREATE TABLE table_exception_cache (_id INTEGER PRIMARY KEY AUTOINCREMENT,module_id INTEGER,event_time INTEGER,exception Text,count INTEGER,module_version Text,md5 Text,kv_properties Text);");
                for (String str2 : strArr) {
                    String str3 = str2 + "_temp";
                    if (m(sQLiteDatabase, str3)) {
                        String strI = i(sQLiteDatabase, str3);
                        try {
                            sQLiteDatabase.execSQL("INSERT INTO " + str2 + " (" + strI + ")  SELECT " + strI + " FROM " + str3);
                        } catch (Exception unused2) {
                        }
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str3);
                    }
                }
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Exception unused3) {
                for (String str4 : strArr) {
                    try {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str4);
                    } catch (Exception unused4) {
                    }
                }
                sQLiteDatabase.execSQL("CREATE TABLE table_exception_cache (_id INTEGER PRIMARY KEY AUTOINCREMENT,module_id INTEGER,event_time INTEGER,exception Text,count INTEGER,module_version Text,md5 Text,kv_properties Text);");
            }
        } finally {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Exception unused5) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0088  */
    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        switch (this.f7925a) {
            case 2:
                sQLiteDatabase.enableWriteAheadLogging();
                int i9 = 0;
                sQLiteDatabase.setForeignKeyConstraintsEnabled(false);
                g(sQLiteDatabase, "synchronous", "NORMAL");
                g(sQLiteDatabase, "temp_store", "MEMORY");
                g(sQLiteDatabase, "busy_timeout", String.valueOf(5000));
                DeviceTier deviceTier = e.f12779a;
                g(sQLiteDatabase, "cache_size", String.valueOf(-8192));
                g(sQLiteDatabase, "mmap_size", String.valueOf(8388608L));
                long j2 = 50331648;
                if (deviceTier != null) {
                    int i10 = f9.a.f8888a[deviceTier.ordinal()];
                    if (i10 == 1) {
                        j2 = 33554432;
                    } else if (i10 == 2) {
                        j2 = 67108864;
                    }
                }
                g(sQLiteDatabase, "journal_size_limit", String.valueOf(j2));
                if (deviceTier != null) {
                    int i11 = f9.a.f8888a[deviceTier.ordinal()];
                    if (i11 == 1) {
                        i9 = BaseAppError.COMMON_BUNDLE_PARAMS_ERROR;
                    } else if (i11 != 2) {
                        i9 = 8000;
                    }
                } else {
                    i9 = 8000;
                }
                g(sQLiteDatabase, "wal_autocheckpoint", String.valueOf(i9));
                g(sQLiteDatabase, "auto_vacuum", "INCREMENTAL");
                d.j("DrsSQLiteOpenHelper", "PRAGMA configured: tier=" + deviceTier + ", cache_size=-8192, mmap_size=8388608, wal_autocheckpoint=" + i9 + ", journal_size_limit=" + j2);
                break;
            case 3:
                sQLiteDatabase.enableWriteAheadLogging();
                sQLiteDatabase.setForeignKeyConstraintsEnabled(false);
                h(sQLiteDatabase, "synchronous", "NORMAL");
                h(sQLiteDatabase, "temp_store", "MEMORY");
                h(sQLiteDatabase, "busy_timeout", "5000");
                break;
            default:
                super.onConfigure(sQLiteDatabase);
                break;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        switch (this.f7925a) {
            case 0:
                sQLiteDatabase.execSQL("CREATE TABLE table_exception_cache (_id INTEGER PRIMARY KEY AUTOINCREMENT,module_id INTEGER,event_time INTEGER,exception Text,count INTEGER,module_version Text,md5 Text,kv_properties Text);");
                break;
            case 1:
                break;
            case 2:
                d.j("DrsSQLiteOpenHelper", "onCreate: creating tables and indexes");
                String[] strArr = {"CREATE TABLE IF NOT EXISTS common_info_rt (_id INTEGER PRIMARY KEY AUTOINCREMENT,event_key_long INTEGER,header_index INTEGER,common_header TEXT,body_blob BLOB NOT NULL,sequence_id TEXT,common_appid TEXT,common_logtag TEXT,common_eventid TEXT,head_switch INTEGER,event_level INTEGER,network_type INTEGER,upload_type INTEGER,event_time INTEGER,cache_flag INTEGER,event_source INTEGER,raw_size INTEGER DEFAULT 0,upload_claim_id TEXT,upload_claim_time INTEGER DEFAULT 0,upload_success_time INTEGER DEFAULT 0,app_key TEXT)", "CREATE TABLE IF NOT EXISTS common_info_nr (_id INTEGER PRIMARY KEY AUTOINCREMENT,event_key_long INTEGER,header_index INTEGER,common_header TEXT,body_blob BLOB NOT NULL,sequence_id TEXT,common_appid TEXT,common_logtag TEXT,common_eventid TEXT,head_switch INTEGER,event_level INTEGER,network_type INTEGER,upload_type INTEGER,event_time INTEGER,cache_flag INTEGER,event_source INTEGER,raw_size INTEGER DEFAULT 0,upload_claim_id TEXT,upload_claim_time INTEGER DEFAULT 0,upload_success_time INTEGER DEFAULT 0,app_key TEXT)", "CREATE TABLE IF NOT EXISTS dynamic_event_log (_id INTEGER PRIMARY KEY AUTOINCREMENT,event_key_long INTEGER,common_header TEXT,common_body TEXT,common_appid TEXT,event_time INTEGER,upload_mode INTEGER,cache_flag INTEGER)", "CREATE TABLE IF NOT EXISTS static_event_log (_id INTEGER PRIMARY KEY AUTOINCREMENT,event_key_long INTEGER,common_header TEXT,common_body TEXT,common_appid TEXT,event_time INTEGER,upload_mode INTEGER,cache_flag INTEGER)", "CREATE TABLE IF NOT EXISTS event_rules (appId TEXT,event_key_long INTEGER,eventGroup TEXT,eventId TEXT,acceptNetType INTEGER,headSwitch INTEGER,eventLevel INTEGER,uploadType INTEGER,status INTEGER,sample_rate INTEGER DEFAULT 100000,v INTEGER,updated_at INTEGER,PRIMARY KEY (appId, eventGroup, eventId))", "CREATE TABLE IF NOT EXISTS host_config (scope TEXT,appId TEXT,bizHost TEXT,techHost TEXT,v INTEGER,is_expired INTEGER,updated_at INTEGER,area TEXT,PRIMARY KEY (scope, appId))", "CREATE TABLE IF NOT EXISTS header_index (_id INTEGER PRIMARY KEY AUTOINCREMENT,headerJson TEXT,created_at INTEGER)", "CREATE TABLE IF NOT EXISTS rate_limit_quota (date_key TEXT NOT NULL,app_id TEXT NOT NULL,quota_type INTEGER NOT NULL,used_bytes INTEGER DEFAULT 0,dropped_bytes INTEGER DEFAULT 0,dropped_count INTEGER DEFAULT 0,updated_at INTEGER,PRIMARY KEY (date_key, app_id, quota_type))", "CREATE TABLE IF NOT EXISTS stats_aggregate (stat_type TEXT,appId TEXT,code INTEGER,reason TEXT,count INTEGER DEFAULT 0,updated_at INTEGER,PRIMARY KEY (stat_type, appId, code, reason))", "CREATE TABLE IF NOT EXISTS app_secrets (appId TEXT NOT NULL,app_key TEXT NOT NULL DEFAULT '',app_secret TEXT,PRIMARY KEY (appId, app_key))", "CREATE TABLE IF NOT EXISTS data_reconciliation (_id INTEGER PRIMARY KEY AUTOINCREMENT,app_id TEXT,event_time INTEGER,source_process INTEGER DEFAULT 0,received_count INTEGER DEFAULT 0,validation_failed_reasons TEXT DEFAULT '{}',filtered_reasons TEXT DEFAULT '{}',cached_count INTEGER DEFAULT 0,cached_pending_count INTEGER DEFAULT 0,flow_control_reasons TEXT DEFAULT '{}',upload_attempt_count INTEGER DEFAULT 0,upload_request_count INTEGER DEFAULT 0,upload_failed_reasons TEXT DEFAULT '{}',upload_retry_distribution TEXT DEFAULT '{}',uploaded_count INTEGER DEFAULT 0,clear_reasons TEXT DEFAULT '{}',sequence_id TEXT DEFAULT '0',record_date INTEGER,create_time INTEGER,update_time INTEGER,app_event_version INTEGER DEFAULT 0)", "CREATE TABLE IF NOT EXISTS upload_success_log (record_key TEXT PRIMARY KEY,app_id TEXT,event_time INTEGER,source_table TEXT,local_id INTEGER,sequence_id TEXT,create_time INTEGER)", "CREATE TABLE IF NOT EXISTS biz_track_daily_stats (day_start_ms INTEGER NOT NULL,app_id TEXT NOT NULL,cache_count INTEGER DEFAULT -1,upload_count INTEGER DEFAULT -1,channel INTEGER DEFAULT 0,app_version TEXT,create_time INTEGER,update_time INTEGER,PRIMARY KEY (day_start_ms, app_id))"};
                for (int i9 = 0; i9 < 13; i9++) {
                    sQLiteDatabase.execSQL(strArr[i9]);
                }
                String[] strArrH = w.h();
                for (int i10 = 0; i10 < 20; i10++) {
                    sQLiteDatabase.execSQL(strArrH[i10]);
                }
                break;
            case 3:
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS common_info_rt (_id INTEGER PRIMARY KEY AUTOINCREMENT,event_key_long INTEGER,header_index INTEGER,common_header TEXT,body_blob BLOB NOT NULL,sequence_id TEXT,common_appid TEXT,common_logtag TEXT,common_eventid TEXT,head_switch INTEGER,event_level INTEGER,network_type INTEGER,upload_type INTEGER,event_time INTEGER,cache_flag INTEGER,event_source INTEGER,raw_size INTEGER DEFAULT 0,upload_claim_id TEXT,upload_claim_time INTEGER DEFAULT 0,upload_success_time INTEGER DEFAULT 0)");
                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_rt_event_time ON common_info_rt(event_time)");
                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_rt_state ON common_info_rt(cache_flag, event_time, _id)");
                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_rt_triplet ON common_info_rt(common_appid, common_logtag, common_eventid)");
                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_rt_sequence ON common_info_rt(sequence_id)");
                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_rt_claim ON common_info_rt(cache_flag, upload_claim_id)");
                d.j("RealtimeSQLiteOpenHelper", "Realtime DB created");
                break;
            case 4:
                sQLiteDatabase.execSQL("CREATE TABLE patch (_id INTEGER PRIMARY KEY, orderName TEXT, createTime TEXT, packageSize BIGINT DEFAULT 0, rollbackAble INTEGER DEFAULT 0, packageUrl TEXT, packageMd5 TEXT, updateString TEXT, privicyPolicy TEXT, version TEXT, localVersion TEXT, downloadedSize BIGINT DEFAULT 0, totalSize BIGINT DEFAULT 0, otaState INTEGER DEFAULT 0, localPkgPath TEXT, downloadStateReason INTEGER DEFAULT 0  );");
                l.i("EnterpriseDBHelper", "table-created");
                break;
            default:
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_ClientDataBase", "Creating table: %s", "client_data");
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS client_data (_id INTEGER PRIMARY KEY AUTOINCREMENT,data TEXT NOT NULL,event_time INTEGER,app_id TEXT,status INTEGER,retry_count INTEGER,create_time INTEGER,update_time INTEGER,data_size INTEGER,priority INTEGER,is_exception_event INTEGER,exception_type TEXT,exception_code TEXT,owner_epoch INTEGER DEFAULT 0,claim_at INTEGER DEFAULT 0);");
                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS index_client_data_status ON client_data (status);");
                sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS index_client_data_claim ON client_data (status,owner_epoch);");
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_ClientDataBase", "Table %s created (v2)", "client_data");
                break;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        switch (this.f7925a) {
            case 0:
                n(sQLiteDatabase, new String[]{"table_exception_cache"});
                break;
            case 4:
                l.g("EnterpriseDBHelper", "SQLiteOpenHelper.onDowngrade oldVersion=" + i9 + ", newVersion=" + i10);
                if (i10 < i9) {
                    sQLiteDatabase.execSQL("DROP TABLE if EXISTS patch;");
                    onCreate(sQLiteDatabase);
                }
                break;
            case 5:
                com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_ClientDataBase", "Database downgrade: %s -> %s", Integer.valueOf(i9), Integer.valueOf(i10));
                break;
            default:
                super.onDowngrade(sQLiteDatabase, i9, i10);
                break;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        switch (this.f7925a) {
            case 2:
                super.onOpen(sQLiteDatabase);
                e(sQLiteDatabase);
                b(sQLiteDatabase);
                break;
            case 3:
                super.onOpen(sQLiteDatabase);
                f(sQLiteDatabase);
                break;
            default:
                super.onOpen(sQLiteDatabase);
                break;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        switch (this.f7925a) {
            case 0:
                n(sQLiteDatabase, new String[]{"table_exception_cache"});
                break;
            case 1:
                break;
            case 2:
                d.j("DrsSQLiteOpenHelper", "onUpgrade: " + i9 + " -> " + i10);
                e(sQLiteDatabase);
                b(sQLiteDatabase);
                String[] strArrH = w.h();
                for (int i11 = 0; i11 < 20; i11++) {
                    sQLiteDatabase.execSQL(strArrH[i11]);
                }
                break;
            case 3:
                d.j("RealtimeSQLiteOpenHelper", "onUpgrade " + i9 + " -> " + i10);
                f(sQLiteDatabase);
                break;
            case 4:
                l.g("EnterpriseDBHelper", "SQLiteOpenHelper.onUpgrade oldVersion=" + i9 + ", newVersion=" + i10);
                if (i10 < i9) {
                    sQLiteDatabase.execSQL("DROP TABLE if EXISTS patch;");
                    onCreate(sQLiteDatabase);
                }
                break;
            default:
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_ClientDataBase", "Database upgrade: %s -> %s", Integer.valueOf(i9), Integer.valueOf(i10));
                if (i9 < 2) {
                    try {
                        sQLiteDatabase.execSQL("ALTER TABLE client_data ADD COLUMN owner_epoch INTEGER DEFAULT 0;");
                        sQLiteDatabase.execSQL("ALTER TABLE client_data ADD COLUMN claim_at INTEGER DEFAULT 0;");
                        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS index_client_data_claim ON client_data (status,owner_epoch);");
                        com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_ClientDataBase", "Migrated v1 -> v2: added owner_epoch/claim_at columns.", new Object[0]);
                    } catch (Exception e3) {
                        com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_ClientDataBase", "v1->v2 migration failed", e3, new Object[0]);
                    }
                }
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context) {
        this.f7925a = 2;
        Context context2 = q8.a.f12648b;
        super(context2 != null ? context2 : context, "oplus_statistic_rom", (SQLiteDatabase.CursorFactory) null, 6);
    }
}

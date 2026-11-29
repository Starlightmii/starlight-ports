package ic;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f9937a;

    public final void a() {
        int iE = f.f9938f.e(-1, "update_state");
        if (iE == 17 || iE == 13) {
            return;
        }
        new Thread(new d(this)).start();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE pkgList (_id INTEGER PRIMARY KEY, package_name TEXT, version_name TEXT, type INTEGER, size BIGINT, md5 TEXT, url TEXT, active_url TEXT, download_state INTEGER, downloaded_size BIGINT DEFAULT 0, path TEXT, id TEXT, streaming_property_files TEXT, streaming_extra_params TEXT, streaming_properties TEXT, apk_sota_name TEXT DEFAULT \"\", apk_sota_version TEXT DEFAULT \"\", apk_request_version TEXT DEFAULT \"\",size_all BIGINT DEFAULT 0,md5_all TEXT DEFAULT \"\", patch_result INTEGER, patch_fail_reason TEXT DEFAULT \"\",shards_size BIGINT DEFAULT 0, pcdn_auto_url TEXT DEFAULT \"\",rus_code TEXT DEFAULT \"\",rus_package_names TEXT DEFAULT \"\",rus_is_txt INTEGER, source_md5 TEXT DEFAULT \"\" );");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        l.g("OTAProvider", "SQLiteOpenHelper.onDowngrade oldVersion=" + i9 + ", newVersion=" + i10);
        sQLiteDatabase.execSQL("DROP TABLE if EXISTS patch;");
        sQLiteDatabase.execSQL("DROP TABLE if EXISTS pkgList;");
        sQLiteDatabase.execSQL("CREATE TABLE pkgList (_id INTEGER PRIMARY KEY, package_name TEXT, version_name TEXT, type INTEGER, size BIGINT, md5 TEXT, url TEXT, active_url TEXT, download_state INTEGER, downloaded_size BIGINT DEFAULT 0, path TEXT, id TEXT, streaming_property_files TEXT, streaming_extra_params TEXT, streaming_properties TEXT, apk_sota_name TEXT DEFAULT \"\", apk_sota_version TEXT DEFAULT \"\", apk_request_version TEXT DEFAULT \"\",size_all BIGINT DEFAULT 0,md5_all TEXT DEFAULT \"\", patch_result INTEGER, patch_fail_reason TEXT DEFAULT \"\",shards_size BIGINT DEFAULT 0, pcdn_auto_url TEXT DEFAULT \"\",rus_code TEXT DEFAULT \"\",rus_package_names TEXT DEFAULT \"\",rus_is_txt INTEGER, source_md5 TEXT DEFAULT \"\" );");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        l.g("OTAProvider", "SQLiteOpenHelper.onUpgrade oldVersion=" + i9 + ", newVersion=" + i10);
        sQLiteDatabase.execSQL("DROP TABLE if EXISTS patch;");
        String str = (String) f.f9938f.l(n8.g.k0(), "old_colorosVersion");
        l.i("OTAProvider", "SQLiteOpenHelper.onUpgrade lastOSVersion=" + str);
        try {
            if (!TextUtils.isEmpty(str) && str.contains("16")) {
                l.c("OTAProvider", "lastOSVersion = ".concat(str));
                if (i9 == 5 || i9 == 6) {
                    l.c("OTAProvider", "onUpgrade oldVersion is 5 or 6 drop table");
                    sQLiteDatabase.execSQL("DROP TABLE if EXISTS pkgList;");
                }
            }
            sQLiteDatabase.execSQL("CREATE TABLE pkgList (_id INTEGER PRIMARY KEY, package_name TEXT, version_name TEXT, type INTEGER, size BIGINT, md5 TEXT, url TEXT, active_url TEXT, download_state INTEGER, downloaded_size BIGINT DEFAULT 0, path TEXT, id TEXT, streaming_property_files TEXT, streaming_extra_params TEXT, streaming_properties TEXT, apk_sota_name TEXT DEFAULT \"\", apk_sota_version TEXT DEFAULT \"\", apk_request_version TEXT DEFAULT \"\",size_all BIGINT DEFAULT 0,md5_all TEXT DEFAULT \"\", patch_result INTEGER, patch_fail_reason TEXT DEFAULT \"\",shards_size BIGINT DEFAULT 0, pcdn_auto_url TEXT DEFAULT \"\",rus_code TEXT DEFAULT \"\",rus_package_names TEXT DEFAULT \"\",rus_is_txt INTEGER, source_md5 TEXT DEFAULT \"\" );");
        } catch (Exception e3) {
            l.i("OTAProvider", "create pkgList exception: " + e3.getMessage());
        }
        if (i9 < 2) {
            try {
                sQLiteDatabase.execSQL("alter table pkgList add column streaming_property_files TEXT");
                sQLiteDatabase.execSQL("alter table pkgList add column streaming_extra_params TEXT");
                sQLiteDatabase.execSQL("alter table pkgList add column streaming_properties TEXT");
                if (ec.g.r()) {
                    a();
                }
            } catch (Exception e10) {
                l.i("OTAProvider", "upgradeDatabase exception: " + e10.getMessage());
                return;
            }
        }
        if (i9 < 3) {
            sQLiteDatabase.execSQL("alter table pkgList add column apk_sota_name TEXT DEFAULT \"\"");
            sQLiteDatabase.execSQL("alter table pkgList add column apk_sota_version TEXT DEFAULT \"\"");
            sQLiteDatabase.execSQL("alter table pkgList add column apk_request_version TEXT DEFAULT \"\"");
            sQLiteDatabase.execSQL("alter table pkgList add column size_all BIGINT DEFAULT 0");
            sQLiteDatabase.execSQL("alter table pkgList add column md5_all TEXT DEFAULT \"\"");
        }
        if (i9 < 4) {
            sQLiteDatabase.execSQL("alter table pkgList add column patch_result INTEGER");
            sQLiteDatabase.execSQL("alter table pkgList add column patch_fail_reason TEXT DEFAULT \"\"");
        }
        if (i9 < 5) {
            l.i("OTAProvider", "upgradeDatabase adb DB_VERSION_5");
            sQLiteDatabase.execSQL("alter table pkgList add column shards_size BIGINT DEFAULT 0");
            sQLiteDatabase.execSQL("alter table pkgList add column pcdn_auto_url TEXT DEFAULT \"\"");
            a();
        }
        if (i9 < 6) {
            sQLiteDatabase.execSQL("alter table pkgList add column rus_code TEXT DEFAULT \"\"");
            sQLiteDatabase.execSQL("alter table pkgList add column rus_package_names TEXT DEFAULT \"\"");
            sQLiteDatabase.execSQL("alter table pkgList add column rus_is_txt INTEGER");
            sQLiteDatabase.execSQL("alter table pkgList add column source_md5 TEXT DEFAULT \"\"");
        }
        if (i9 < 7) {
            l.i("OTAProvider", "upgradeDatabase adb DB_VERSION_7 Do nothing");
        }
    }
}

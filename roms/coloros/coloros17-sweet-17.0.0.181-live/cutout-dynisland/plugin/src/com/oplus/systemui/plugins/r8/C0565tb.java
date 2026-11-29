package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.pantanal.server.content.upkmanage.database.SeedlingDatabase_Impl;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.tb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0565tb extends SQLiteOpenHelper implements AutoCloseable {
    public final C0509rb[] b;
    public final C0555t1 c;
    public boolean d;

    public C0565tb(Context context, String str, C0509rb[] c0509rbArr, C0555t1 c0555t1) {
        super(context, str, null, c0555t1.b, new C0537sb(c0555t1, c0509rbArr));
        this.c = c0555t1;
        this.b = c0509rbArr;
    }

    public static C0509rb a(C0509rb[] c0509rbArr, SQLiteDatabase sQLiteDatabase) {
        C0509rb c0509rb = c0509rbArr[0];
        if (c0509rb == null || c0509rb.b != sQLiteDatabase) {
            c0509rbArr[0] = new C0509rb(sQLiteDatabase);
        }
        return c0509rbArr[0];
    }

    public final synchronized InterfaceC0048an b() {
        this.d = false;
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (!this.d) {
            return a(this.b, writableDatabase);
        }
        close();
        return b();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final synchronized void close() {
        super.close();
        this.b[0] = null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        a(this.b, sQLiteDatabase);
        this.c.getClass();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        C0509rb c0509rbA = a(this.b, sQLiteDatabase);
        C0555t1 c0555t1 = this.c;
        c0555t1.getClass();
        Cursor cursorZ = c0509rbA.z("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = cursorZ.moveToFirst() && cursorZ.getInt(0) == 0;
            cursorZ.close();
            Wg wg = (Wg) c0555t1.d;
            c0509rbA.g("CREATE TABLE IF NOT EXISTS `UpkEntity` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `service_id` TEXT, `hashed_service_id` TEXT, `package_name` TEXT, `label` TEXT, `icons` TEXT, `version_code` INTEGER NOT NULL, `version_name` TEXT, `files_directory_path` TEXT, `last_launch_time` INTEGER NOT NULL, `click_json_string` TEXT, `host_package_name` TEXT, `host_component_name` TEXT, `install_time` INTEGER NOT NULL, `use_template` INTEGER NOT NULL DEFAULT -1, `need_delete` INTEGER NOT NULL DEFAULT -1)");
            c0509rbA.g("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            c0509rbA.g("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '465943d8479475d90b62886a73327eef')");
            if (!z) {
                Wj wjK = Wg.k(c0509rbA);
                if (!wjK.b) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + ((String) wjK.c));
                }
            }
            c0555t1.g(c0509rbA);
            SeedlingDatabase_Impl seedlingDatabase_Impl = (SeedlingDatabase_Impl) wg.c;
            if (seedlingDatabase_Impl.mCallbacks == null || seedlingDatabase_Impl.mCallbacks.size() <= 0) {
                return;
            }
            seedlingDatabase_Impl.mCallbacks.get(0).getClass();
            throw new ClassCastException();
        } catch (Throwable th) {
            cursorZ.close();
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.d = true;
        this.c.e(a(this.b, sQLiteDatabase), i, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (this.d) {
            return;
        }
        C0509rb c0509rbA = a(this.b, sQLiteDatabase);
        C0555t1 c0555t1 = this.c;
        c0555t1.getClass();
        Cursor cursorZ = c0509rbA.z("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z = cursorZ.moveToFirst() && cursorZ.getInt(0) != 0;
            cursorZ.close();
            Wg wg = (Wg) c0555t1.d;
            Object obj = null;
            if (z) {
                Cursor cursorE = c0509rbA.e(new C0667x1(23, "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1", obj));
                try {
                    String string = cursorE.moveToFirst() ? cursorE.getString(0) : null;
                    cursorE.close();
                    if (!"465943d8479475d90b62886a73327eef".equals(string) && !"c3b48c64b8aa14362eba6921952d080d".equals(string)) {
                        throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
                    }
                } catch (Throwable th) {
                    cursorE.close();
                    throw th;
                }
            } else {
                Wj wjK = Wg.k(c0509rbA);
                if (!wjK.b) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + ((String) wjK.c));
                }
                c0555t1.g(c0509rbA);
            }
            SeedlingDatabase_Impl seedlingDatabase_Impl = (SeedlingDatabase_Impl) wg.c;
            seedlingDatabase_Impl.mDatabase = c0509rbA;
            seedlingDatabase_Impl.internalInitInvalidationTracker(c0509rbA);
            if (seedlingDatabase_Impl.mCallbacks == null || seedlingDatabase_Impl.mCallbacks.size() <= 0) {
                c0555t1.c = null;
            } else {
                seedlingDatabase_Impl.mCallbacks.get(0).getClass();
                throw new ClassCastException();
            }
        } catch (Throwable th2) {
            cursorZ.close();
            throw th2;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.d = true;
        this.c.e(a(this.b, sQLiteDatabase), i, i2);
    }
}

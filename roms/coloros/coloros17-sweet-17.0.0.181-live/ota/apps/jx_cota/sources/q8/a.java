package q8;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class a extends SQLiteOpenHelper {
    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE statistics (_id INTEGER PRIMARY KEY, logTag TEXT, eventID TEXT, map2JsonObject TEXT  );");
        sQLiteDatabase.execSQL("CREATE TABLE module_infos (id TEXT PRIMARY KEY, moduleType TEXT, pkgName TEXT, zipDownloadUrl TEXT, zipSize TEXT, imgMd5 TEXT, zipMd5 TEXT, iconDownloadUrl TEXT, iconSize TEXT, iconMd5 TEXT, multiLangAppNames TEXT, choose TEXT );");
        g0.d("DBHelper", "statistics table-created");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i7, int i10) {
        g0.c("DBHelper", "SQLiteOpenHelper.onDowngrade oldVersion=" + i7 + ", newVersion=" + i10);
        if (i10 < i7) {
            sQLiteDatabase.execSQL("DROP TABLE if EXISTS  statistics ;");
            onCreate(sQLiteDatabase);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i7, int i10) {
        g0.c("DBHelper", "SQLiteOpenHelper.onUpgrade oldVersion=" + i7 + ", newVersion=" + i10);
        if (i10 < i7) {
            sQLiteDatabase.execSQL("DROP TABLE if EXISTS statistics ;");
            onCreate(sQLiteDatabase);
        }
    }
}

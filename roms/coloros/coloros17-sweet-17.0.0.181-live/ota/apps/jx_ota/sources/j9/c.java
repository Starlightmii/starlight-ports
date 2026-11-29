package j9;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f10407a = Collections.synchronizedMap(new WeakHashMap());

    public static boolean a(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(" + str + ")", null);
            while (cursorRawQuery != null && cursorRawQuery.moveToNext()) {
                if ("app_key".equals(cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("name")))) {
                    cursorRawQuery.close();
                    return true;
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return false;
        } catch (Throwable unused) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return false;
        }
    }

    public static void b(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        Map map = f10407a;
        if (bool.equals(map.get(sQLiteDatabase))) {
            return;
        }
        try {
            c(sQLiteDatabase, "common_info_rt");
            c(sQLiteDatabase, "common_info_nr");
            map.put(sQLiteDatabase, bool);
        } catch (Throwable th) {
            d.d(5, "DrsSchemaPatcher", "ensureAppKeyColumn failed, follow-up INSERT will throw", th);
        }
    }

    public static void c(SQLiteDatabase sQLiteDatabase, String str) {
        boolean z10 = false;
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table' AND name=?", new String[]{str});
            if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                z10 = true;
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Throwable unused) {
            if (cursorRawQuery != null) {
            }
        }
        if (z10 && !a(sQLiteDatabase, str)) {
            try {
                sQLiteDatabase.execSQL("ALTER TABLE " + str + " ADD COLUMN app_key TEXT");
                d.j("DrsSchemaPatcher", "ALTER TABLE " + str + " ADD COLUMN app_key TEXT (lazy patch)");
            } catch (Throwable th) {
                if (a(sQLiteDatabase, str)) {
                    return;
                }
                if (!(th instanceof RuntimeException)) {
                    throw new RuntimeException(th);
                }
            }
        }
    }
}

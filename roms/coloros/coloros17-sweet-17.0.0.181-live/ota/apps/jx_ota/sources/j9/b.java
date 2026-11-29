package j9;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile com.oplus.nearx.track.internal.db.c f10405a;
    public static volatile com.oplus.nearx.track.internal.db.c c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f10406b = new Object();
    public static final Object d = new Object();

    public static com.oplus.nearx.track.internal.db.c a(Context context) {
        if (f10405a == null) {
            synchronized (f10406b) {
                try {
                    if (f10405a == null) {
                        Context applicationContext = q8.a.f12648b;
                        if (applicationContext == null && context != null) {
                            applicationContext = context.getApplicationContext();
                        }
                        if (applicationContext == null) {
                            throw new IllegalStateException("DbConnectionProvider: storageContext is null and context is null");
                        }
                        f10405a = new com.oplus.nearx.track.internal.db.c(applicationContext);
                        d.j("DbConnectionProvider", "DbConnectionProvider initialized");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10405a;
    }

    public static com.oplus.nearx.track.internal.db.c b(Context context) {
        if (c == null) {
            synchronized (d) {
                try {
                    if (c == null) {
                        Context applicationContext = q8.a.f12648b;
                        if (applicationContext == null && context != null) {
                            applicationContext = context.getApplicationContext();
                        }
                        if (applicationContext == null) {
                            throw new IllegalStateException("storageContext is null");
                        }
                        Context context2 = q8.a.f12648b;
                        c = new com.oplus.nearx.track.internal.db.c(context2 != null ? context2 : applicationContext, "oplus_statistic_rom_realtime", null, 2, 3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static long c(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(str, null);
        try {
            if (cursorRawQuery.moveToFirst()) {
                return cursorRawQuery.getLong(0);
            }
            return -1L;
        } finally {
            cursorRawQuery.close();
        }
    }
}

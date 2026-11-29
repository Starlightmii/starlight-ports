package qa;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.oplus.nearx.track.internal.db.c;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference f12656a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReference f12657b = new AtomicReference();
    public static final AtomicReference c = new AtomicReference();

    public static SQLiteDatabase a(Context context) {
        SQLiteDatabase sQLiteDatabase;
        AtomicReference atomicReference = f12656a;
        SQLiteDatabase sQLiteDatabase2 = (SQLiteDatabase) atomicReference.get();
        if (sQLiteDatabase2 != null && sQLiteDatabase2.isOpen()) {
            return sQLiteDatabase2;
        }
        synchronized (a.class) {
            try {
                sQLiteDatabase = (SQLiteDatabase) atomicReference.get();
                if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                    Context applicationContext = context.getApplicationContext();
                    Context context2 = applicationContext != null ? applicationContext : context;
                    String str = w.u(context2).replace(":", "_") + "_drs_obus_sqlite";
                    c cVar = new c(context2, str, null, 2, 5);
                    SQLiteDatabase writableDatabase = cVar.getWritableDatabase();
                    f12657b.set(cVar);
                    atomicReference.set(writableDatabase);
                    com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_ClientDataBase", "obus-sdk SQLite database created/opened successfully, name=%s", str);
                    sQLiteDatabase = writableDatabase;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sQLiteDatabase;
    }
}

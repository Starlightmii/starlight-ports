package k0;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.heytap.baselib.database.TapDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class d extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b[] f10584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TapDatabase.Callback f10585b;
    public boolean c;

    public d(Context context, String str, b[] bVarArr, TapDatabase.Callback callback) {
        super(context, str, null, callback.version, new c(callback, bVarArr));
        this.f10585b = callback;
        this.f10584a = bVarArr;
    }

    public static b b(b[] bVarArr, SQLiteDatabase sQLiteDatabase) {
        b bVar = bVarArr[0];
        if (bVar == null || bVar.f10581a != sQLiteDatabase) {
            bVarArr[0] = new b(sQLiteDatabase);
        }
        return bVarArr[0];
    }

    public final synchronized j0.a a() {
        this.c = false;
        SQLiteDatabase readableDatabase = getReadableDatabase();
        if (!this.c) {
            return b(this.f10584a, readableDatabase);
        }
        close();
        return a();
    }

    public final synchronized j0.a c() {
        this.c = false;
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (!this.c) {
            return b(this.f10584a, writableDatabase);
        }
        close();
        return c();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final synchronized void close() {
        super.close();
        this.f10584a[0] = null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f10585b.onConfigure(b(this.f10584a, sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.f10585b.onCreate(b(this.f10584a, sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        this.c = true;
        this.f10585b.onDowngrade(b(this.f10584a, sQLiteDatabase), i9, i10);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (this.c) {
            return;
        }
        this.f10585b.onOpen(b(this.f10584a, sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        this.c = true;
        this.f10585b.onUpgrade(b(this.f10584a, sQLiteDatabase), i9, i10);
    }
}

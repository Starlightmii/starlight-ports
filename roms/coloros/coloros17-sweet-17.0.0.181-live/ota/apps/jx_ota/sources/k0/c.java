package k0;

import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import com.heytap.baselib.database.TapDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class c implements DatabaseErrorHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TapDatabase.Callback f10582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b[] f10583b;

    public c(TapDatabase.Callback callback, b[] bVarArr) {
        this.f10582a = callback;
        this.f10583b = bVarArr;
    }

    @Override // android.database.DatabaseErrorHandler
    public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
        this.f10582a.onCorruption(d.b(this.f10583b, sQLiteDatabase));
    }
}

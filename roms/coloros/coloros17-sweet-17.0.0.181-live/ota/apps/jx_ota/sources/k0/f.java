package k0;

import android.database.sqlite.SQLiteProgram;
import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public class f implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteProgram f10589a;

    public f(SQLiteProgram sQLiteProgram) {
        this.f10589a = sQLiteProgram;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10589a.close();
    }
}

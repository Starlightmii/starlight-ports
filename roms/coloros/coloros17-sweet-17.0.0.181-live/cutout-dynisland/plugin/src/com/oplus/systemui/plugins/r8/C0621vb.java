package com.oplus.systemui.plugins.r8;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.vb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0621vb implements InterfaceC0104cn {
    public final SQLiteProgram b;

    public C0621vb(SQLiteProgram sQLiteProgram) {
        this.b = sQLiteProgram;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0104cn
    public final void h(int i, String str) {
        this.b.bindString(i, str);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0104cn
    public final void j(double d, int i) {
        this.b.bindDouble(i, d);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0104cn
    public final void n(int i) {
        this.b.bindNull(i);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0104cn
    public final void s(int i, long j) {
        this.b.bindLong(i, j);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0104cn
    public final void v(int i, byte[] bArr) {
        this.b.bindBlob(i, bArr);
    }
}

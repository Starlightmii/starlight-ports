package com.oplus.systemui.plugins.r8;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.CancellationSignal;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.rb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0509rb implements InterfaceC0048an {
    public static final String[] c = new String[0];
    public final SQLiteDatabase b;

    public C0509rb(SQLiteDatabase sQLiteDatabase) {
        this.b = sQLiteDatabase;
    }

    public final void a(String str, Object[] objArr) {
        this.b.execSQL(str, objArr);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0048an
    public final void c() {
        this.b.endTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0048an
    public final void d() {
        this.b.beginTransaction();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0048an
    public final Cursor e(InterfaceC0132dn interfaceC0132dn) {
        return this.b.rawQueryWithFactory(new C0482qb(interfaceC0132dn, 0), interfaceC0132dn.m(), c, null);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0048an
    public final void g(String str) {
        this.b.execSQL(str);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0048an
    public final boolean isOpen() {
        return this.b.isOpen();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0048an
    public final InterfaceC0159en l(String str) {
        return new C0649wb(this.b.compileStatement(str));
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0048an
    public final boolean o() {
        return this.b.inTransaction();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0048an
    public final boolean r() {
        return this.b.isWriteAheadLoggingEnabled();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0048an
    public final void t() {
        this.b.setTransactionSuccessful();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0048an
    public final void u() {
        this.b.beginTransactionNonExclusive();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0048an
    public final Cursor w(InterfaceC0132dn interfaceC0132dn, CancellationSignal cancellationSignal) {
        String strM = interfaceC0132dn.m();
        String[] strArr = c;
        return this.b.rawQueryWithFactory(new C0482qb(interfaceC0132dn, 1), strM, strArr, null, cancellationSignal);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0048an
    public final Cursor z(String str) {
        return e(new C0667x1(23, str, (Object) null));
    }
}

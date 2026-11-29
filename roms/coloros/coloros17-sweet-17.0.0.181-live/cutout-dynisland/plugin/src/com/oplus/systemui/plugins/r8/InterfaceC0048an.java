package com.oplus.systemui.plugins.r8;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.an, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0048an extends Closeable {
    void c();

    void d();

    Cursor e(InterfaceC0132dn interfaceC0132dn);

    void g(String str);

    boolean isOpen();

    InterfaceC0159en l(String str);

    boolean o();

    boolean r();

    void t();

    void u();

    Cursor w(InterfaceC0132dn interfaceC0132dn, CancellationSignal cancellationSignal);

    Cursor z(String str);
}

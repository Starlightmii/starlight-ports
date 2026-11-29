package com.oplus.systemui.plugins.seedling.state;

import com.android.systemui.plugins.statusbar.SysUiStateController;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class q implements com.oplus.systemui.plugins.baseservice.d {
    public static final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e i = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(16);
    public static volatile q j;
    public boolean a;
    public final n b;
    public final com.oplus.systemui.plugins.baseservice.g c;
    public SysUiStateController d;
    public final CopyOnWriteArrayList e;
    public final CopyOnWriteArrayList f;
    public final p g;
    public final o h;

    public q() {
        n nVar = new n();
        nVar.k = new v(false, false);
        this.b = nVar;
        com.oplus.systemui.plugins.baseservice.g gVar = new com.oplus.systemui.plugins.baseservice.g();
        gVar.a = true;
        gVar.i = -1;
        this.c = gVar;
        this.e = new CopyOnWriteArrayList();
        this.f = new CopyOnWriteArrayList();
        this.g = new p(this);
        this.h = new o(this);
    }

    public final void a(e stateListener) {
        Intrinsics.checkNotNullParameter(stateListener, "stateListener");
        CopyOnWriteArrayList copyOnWriteArrayList = this.f;
        if (copyOnWriteArrayList.contains(stateListener)) {
            return;
        }
        copyOnWriteArrayList.add(stateListener);
    }

    public final void b(f stateListener) {
        Intrinsics.checkNotNullParameter(stateListener, "stateListener");
        CopyOnWriteArrayList copyOnWriteArrayList = this.e;
        if (copyOnWriteArrayList.contains(stateListener)) {
            return;
        }
        copyOnWriteArrayList.add(stateListener);
    }

    public final boolean c() {
        return this.b.l == 1;
    }

    public final void d(e stateListener) {
        Intrinsics.checkNotNullParameter(stateListener, "stateListener");
        this.f.remove(stateListener);
    }

    public final void e(f stateListener) {
        Intrinsics.checkNotNullParameter(stateListener, "stateListener");
        this.e.remove(stateListener);
    }
}

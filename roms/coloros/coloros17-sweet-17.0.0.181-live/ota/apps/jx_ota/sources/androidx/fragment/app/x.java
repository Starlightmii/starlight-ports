package androidx.fragment.app;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.y0;
import androidx.lifecycle.z0;

/* JADX INFO: loaded from: classes.dex */
public final class x extends s4.a implements z0, androidx.view.o, m0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final FragmentActivity f1784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final FragmentActivity f1785j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Handler f1786p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final k0 f1787r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f1788s;

    public x(FragmentActivity fragmentActivity) {
        this.f1788s = fragmentActivity;
        Handler handler = new Handler();
        this.f1787r = new k0();
        this.f1784i = fragmentActivity;
        v6.a.h(fragmentActivity, "context == null");
        this.f1785j = fragmentActivity;
        this.f1786p = handler;
    }

    @Override // s4.a
    public final View J(int i9) {
        return this.f1788s.findViewById(i9);
    }

    @Override // s4.a
    public final boolean K() {
        Window window = this.f1788s.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // androidx.lifecycle.z0
    public final y0 Q() {
        return this.f1788s.Q();
    }

    @Override // androidx.fragment.app.m0
    public final void a() {
        this.f1788s.getClass();
    }

    @Override // androidx.lifecycle.y
    public final androidx.lifecycle.r getLifecycle() {
        return this.f1788s.f1606y;
    }
}

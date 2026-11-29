package com.oplus.drs.core.upload.upload;

import androidx.appcompat.widget.c0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f7653a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f7654b = false;

    public boolean a() {
        return false;
    }

    public abstract ChannelType b();

    public abstract void c();

    public void d(String str) {
        this.f7653a.b();
    }

    public void e() {
        this.f7654b = false;
    }

    public void f(List list, c0 c0Var, boolean z10) {
    }

    public abstract List g(c0 c0Var, boolean z10);

    public abstract ContinueAction h();

    public final String toString() {
        return b().toString();
    }
}

package com.oplus.systemui.plugins.r8;

import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class Vq {
    public static final Wq b = new Oq().b().a.a().a.b().a.c();
    public final Wq a;

    public Vq(Wq wq) {
        this.a = wq;
    }

    public Wq a() {
        return this.a;
    }

    public Wq b() {
        return this.a;
    }

    public Wq c() {
        return this.a;
    }

    public void d(View view) {
    }

    public T8 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Vq)) {
            return false;
        }
        Vq vq = (Vq) obj;
        return j() == vq.j() && i() == vq.i() && Objects.equals(g(), vq.g()) && Objects.equals(f(), vq.f()) && Objects.equals(e(), vq.e());
    }

    public Lc f() {
        return Lc.e;
    }

    public Lc g() {
        return Lc.e;
    }

    public Wq h(int i, int i2, int i3, int i4) {
        return b;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(j()), Boolean.valueOf(i()), g(), f(), e());
    }

    public boolean i() {
        return false;
    }

    public boolean j() {
        return false;
    }

    public void k(Lc[] lcArr) {
    }

    public void l(Wq wq) {
    }
}

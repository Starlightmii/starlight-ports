package com.oplus.systemui.plugins.r8;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class T2 implements S2 {
    public final List b;
    public Xd d = null;
    public float e = -1.0f;
    public Xd c = a(0.0f);

    public T2(List list) {
        this.b = list;
    }

    public final Xd a(float f) {
        List list = this.b;
        Xd xd = (Xd) list.get(list.size() - 1);
        if (f >= xd.b()) {
            return xd;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            Xd xd2 = (Xd) list.get(size);
            if (this.c != xd2 && f >= xd2.b() && f < xd2.a()) {
                return xd2;
            }
        }
        return (Xd) list.get(0);
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public final float d() {
        List list = this.b;
        return ((Xd) list.get(list.size() - 1)).a();
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public final boolean g(float f) {
        Xd xd = this.d;
        Xd xd2 = this.c;
        if (xd == xd2 && this.e == f) {
            return true;
        }
        this.d = xd2;
        this.e = f;
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public final float h() {
        return ((Xd) this.b.get(0)).b();
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public final Xd i() {
        return this.c;
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public final boolean isEmpty() {
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.S2
    public final boolean j(float f) {
        Xd xd = this.c;
        if (f >= xd.b() && f < xd.a()) {
            return !this.c.c();
        }
        this.c = a(f);
        return true;
    }
}

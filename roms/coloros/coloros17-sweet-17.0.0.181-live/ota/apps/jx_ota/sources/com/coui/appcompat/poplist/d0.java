package com.coui.appcompat.poplist;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends s2.a {
    public final d0 x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d0 f3969y;

    public d0(Context context, d0 d0Var) {
        super(context, 1);
        this.x = null;
        this.f3969y = null;
        if (d0Var == null) {
            this.x = new d0(context, this);
        } else {
            this.f3969y = d0Var;
        }
        this.f12928p = false;
        this.f12927j = false;
    }

    @Override // s2.i, s2.f
    public final void e() {
        d0 d0Var = this.x;
        if (d0Var != null) {
            super.e();
        }
        d0 d0Var2 = this.f3969y;
        if (d0Var2 != null) {
            super.e();
        }
        super.e();
    }

    @Override // s2.i, s2.f
    public final void f() {
        d0 d0Var = this.x;
        if (d0Var != null) {
            super.f();
        }
        d0 d0Var2 = this.f3969y;
        if (d0Var2 != null) {
            super.f();
        }
        super.f();
    }
}

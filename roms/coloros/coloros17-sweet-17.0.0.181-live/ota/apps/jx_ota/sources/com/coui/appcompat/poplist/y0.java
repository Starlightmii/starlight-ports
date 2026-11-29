package com.coui.appcompat.poplist;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f4146a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f4147b;
    public final /* synthetic */ a1 c;

    public y0(a1 a1Var) {
        this.c = a1Var;
        this.f4147b = new Rect(0, a1Var.G, 0, 0);
    }

    @Override // com.coui.appcompat.poplist.p0
    public final int getBarrierDirection() {
        return 3;
    }

    @Override // com.coui.appcompat.poplist.p0
    public final Rect getDisplayFrame() {
        a1 a1Var = this.c;
        Rect rect = a1Var.f3915b;
        int i9 = rect.bottom;
        int i10 = i9 - (i9 - a1Var.f3916e.bottom);
        int iAbs = Math.abs(rect.width());
        int i11 = a1Var.f3915b.bottom;
        Rect rect2 = this.f4146a;
        rect2.set(0, i10, iAbs, i11);
        return rect2;
    }

    @Override // com.coui.appcompat.poplist.p0
    public final Rect getOutsets() {
        return this.f4147b;
    }

    @Override // com.coui.appcompat.poplist.p0
    public final int getType() {
        return 2;
    }
}

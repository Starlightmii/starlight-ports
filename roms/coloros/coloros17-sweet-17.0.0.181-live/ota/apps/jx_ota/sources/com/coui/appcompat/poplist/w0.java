package com.coui.appcompat.poplist;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a1 f4141b;

    public /* synthetic */ w0(a1 a1Var, int i9) {
        this.f4140a = i9;
        this.f4141b = a1Var;
    }

    @Override // com.coui.appcompat.poplist.p0
    public final int getBarrierDirection() {
        switch (this.f4140a) {
        }
        return -1;
    }

    @Override // com.coui.appcompat.poplist.p0
    public final Rect getDisplayFrame() {
        switch (this.f4140a) {
            case 0:
                return this.f4141b.f3915b;
            case 1:
                return this.f4141b.f3917f;
            case 2:
                return this.f4141b.f3917f;
            default:
                return this.f4141b.f3919h;
        }
    }

    @Override // com.coui.appcompat.poplist.p0
    public final Rect getOutsets() {
        switch (this.f4140a) {
            case 0:
                return a1.S;
            case 1:
                return a1.S;
            case 2:
                return a1.T;
            default:
                return a1.S;
        }
    }

    @Override // com.coui.appcompat.poplist.p0
    public final int getType() {
        switch (this.f4140a) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 1;
            default:
                return 3;
        }
    }
}

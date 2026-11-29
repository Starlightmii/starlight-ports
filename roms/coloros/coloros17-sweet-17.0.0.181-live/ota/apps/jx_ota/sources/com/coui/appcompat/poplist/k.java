package com.coui.appcompat.poplist;

/* JADX INFO: loaded from: classes.dex */
public final class k extends androidx.recyclerview.widget.e0 {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f4027f;

    public k(int i9, int i10, m0 m0Var) {
        this.d = i9;
        this.f4026e = i10;
        this.f4027f = m0Var;
    }

    @Override // androidx.recyclerview.widget.e0
    public final int d(int i9) {
        int i10 = this.f4026e;
        if (i9 < 0 || i9 >= this.d || this.f4027f.getItemViewType(i9) != 0) {
            return i10;
        }
        return 1;
    }
}

package com.oplus.systemui.plugins.r8;

/* JADX INFO: loaded from: classes.dex */
public final class N9 implements Cc {
    public final boolean b;

    public N9(boolean z) {
        this.b = z;
    }

    @Override // com.oplus.systemui.plugins.r8.Cc
    public final boolean a() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.r8.Cc
    public final Yg c() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.b ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}

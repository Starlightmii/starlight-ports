package com.oplus.drs.core.upload.gate;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final h d = new h(null, null, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7598b;
    public final String c;

    public h(String str, String str2, boolean z10) {
        this.f7597a = z10;
        this.f7598b = str;
        this.c = str2;
    }

    public static h a(String str, String str2) {
        return new h(str, str2, false);
    }

    public final String toString() {
        if (this.f7597a) {
            return "GateResult{PASS}";
        }
        StringBuilder sb2 = new StringBuilder("GateResult{BLOCKED by ");
        sb2.append(this.f7598b);
        sb2.append(": ");
        return androidx.view.e.p(sb2, this.c, "}");
    }
}

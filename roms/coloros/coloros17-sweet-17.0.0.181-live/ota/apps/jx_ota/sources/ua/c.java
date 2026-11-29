package ua;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13318b;
    public final boolean c;
    public final String d;

    public c(String str, int i9, boolean z10, boolean z11) {
        this.f13317a = z10;
        this.f13318b = i9;
        this.c = z11;
        this.d = str;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProbeResult{avail=");
        sb2.append(this.f13317a);
        sb2.append(", ver=");
        sb2.append(this.f13318b);
        sb2.append(", tooLow=");
        sb2.append(this.c);
        sb2.append(", reason=");
        return e.o(sb2, this.d, '}');
    }
}

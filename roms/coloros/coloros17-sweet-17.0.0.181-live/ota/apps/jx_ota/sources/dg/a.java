package dg;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8596b;
    public c c;
    public long d;

    public a(String name, boolean z10) {
        j.g(name, "name");
        this.f8595a = name;
        this.f8596b = z10;
        this.d = -1L;
    }

    public abstract long a();

    public final String toString() {
        return this.f8595a;
    }
}

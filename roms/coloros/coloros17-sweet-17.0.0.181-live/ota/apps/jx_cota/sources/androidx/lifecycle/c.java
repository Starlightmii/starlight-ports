package androidx.lifecycle;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f1687b;

    public c(int i7, Method method) {
        this.f1686a = i7;
        this.f1687b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f1686a == cVar.f1686a && this.f1687b.getName().equals(cVar.f1687b.getName());
    }

    public final int hashCode() {
        return this.f1687b.getName().hashCode() + (this.f1686a * 31);
    }
}

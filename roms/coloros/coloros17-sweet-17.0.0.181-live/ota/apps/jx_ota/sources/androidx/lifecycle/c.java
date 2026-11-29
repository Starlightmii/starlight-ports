package androidx.lifecycle;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f1822b;

    public c(Method method, int i9) {
        this.f1821a = i9;
        this.f1822b = method;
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
        return this.f1821a == cVar.f1821a && this.f1822b.getName().equals(cVar.f1822b.getName());
    }

    public final int hashCode() {
        return this.f1822b.getName().hashCode() + (this.f1821a * 31);
    }
}

package z0;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13709a;

    public h(String name) {
        j.g(name, "name");
        this.f13709a = name;
    }

    @Override // z0.g
    public final String a() {
        return this.f13709a;
    }

    public abstract float b(Object obj);

    public abstract void c(Object obj, float f3);

    @Override // z0.g
    public final int getKey() {
        return this.f13709a.hashCode() + 11200;
    }
}

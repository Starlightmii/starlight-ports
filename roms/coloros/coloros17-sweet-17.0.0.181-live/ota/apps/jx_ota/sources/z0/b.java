package z0;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f13705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13706b;

    public b(h definition, Object owner) {
        j.g(definition, "definition");
        j.g(owner, "owner");
        this.f13705a = definition;
        this.f13706b = owner;
    }

    @Override // z0.f
    public final Object a() {
        return this.f13706b;
    }

    @Override // z0.f
    public final g b() {
        return this.f13705a;
    }

    public float c() {
        return this.f13705a.b(this.f13706b);
    }

    @Override // z0.f
    public final String getName() {
        return this.f13705a.f13709a;
    }
}

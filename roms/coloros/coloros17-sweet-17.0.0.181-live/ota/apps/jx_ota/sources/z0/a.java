package z0;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f13704b;

    public a(c definition, Object owner) {
        j.g(definition, "definition");
        j.g(owner, "owner");
        this.f13703a = owner;
        this.f13704b = new float[2];
    }

    @Override // z0.f
    public final Object a() {
        return this.f13703a;
    }

    @Override // z0.f
    public final g b() {
        return null;
    }

    @Override // z0.f
    public final String getName() {
        throw null;
    }
}

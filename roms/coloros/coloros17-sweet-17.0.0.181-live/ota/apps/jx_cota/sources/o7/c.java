package o7;

import java.util.List;
import l7.g;
import l7.m;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f7588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f7589b;

    public c(b bVar, b bVar2) {
        this.f7588a = bVar;
        this.f7589b = bVar2;
    }

    @Override // o7.e
    public final l7.c a() {
        return new m((g) this.f7588a.a(), (g) this.f7589b.a());
    }

    @Override // o7.e
    public final List b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // o7.e
    public final boolean c() {
        return this.f7588a.c() && this.f7589b.c();
    }
}

package k1;

import h1.h;
import h1.o;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f6478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f6479b;

    public c(b bVar, b bVar2) {
        this.f6478a = bVar;
        this.f6479b = bVar2;
    }

    @Override // k1.e
    public final h1.d a() {
        return new o((h) this.f6478a.a(), (h) this.f6479b.a());
    }

    @Override // k1.e
    public final List b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // k1.e
    public final boolean c() {
        return this.f6478a.c() && this.f6479b.c();
    }
}

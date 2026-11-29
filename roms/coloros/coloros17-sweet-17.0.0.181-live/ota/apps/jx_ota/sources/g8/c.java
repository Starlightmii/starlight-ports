package g8;

import d8.i;
import d8.o;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f9156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9157b;

    public c(b bVar, b bVar2) {
        this.f9156a = bVar;
        this.f9157b = bVar2;
    }

    @Override // g8.e
    public final d8.e c() {
        return new o((i) this.f9156a.c(), (i) this.f9157b.c());
    }

    @Override // g8.e
    public final List e() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // g8.e
    public final boolean g() {
        return this.f9156a.g() && this.f9157b.g();
    }
}

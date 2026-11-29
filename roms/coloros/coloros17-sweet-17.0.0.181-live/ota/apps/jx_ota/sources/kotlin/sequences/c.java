package kotlin.sequences;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements j, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f10945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10946b;

    public c(j jVar, int i9) {
        this.f10945a = jVar;
        this.f10946b = i9;
        if (i9 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i9 + '.').toString());
    }

    @Override // kotlin.sequences.d
    public final j a(int i9) {
        int i10 = this.f10946b + i9;
        return i10 < 0 ? new c(this, i9) : new c(this.f10945a, i10);
    }

    @Override // kotlin.sequences.j
    public final Iterator iterator() {
        return new kotlin.i(this);
    }
}

package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class s3 extends f {
    public final h9 c;
    public h9 d = i4.d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImmutableRangeSet.AsSet f6487e;

    public s3(ImmutableRangeSet.AsSet asSet) {
        this.f6487e = asSet;
        this.c = ImmutableRangeSet.this.f6207a.reverse().iterator();
    }

    @Override // com.google.common.collect.f
    public final Object a() {
        while (!this.d.hasNext()) {
            h9 h9Var = this.c;
            if (!h9Var.hasNext()) {
                this.f6332a = AbstractIterator$State.DONE;
                return null;
            }
            this.d = ContiguousSet.create((Range) h9Var.next(), this.f6487e.domain).descendingIterator();
        }
        return (Comparable) this.d.next();
    }
}

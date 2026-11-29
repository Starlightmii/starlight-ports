package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class a4 extends u3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Comparator f6270f;

    public a4(Comparator comparator) {
        super(4);
        comparator.getClass();
        this.f6270f = comparator;
    }

    @Override // com.google.common.collect.u3, com.google.common.collect.x2
    public final x2 a(Object obj) {
        super.a(obj);
        return this;
    }

    @Override // com.google.common.collect.u3
    /* JADX INFO: renamed from: g */
    public final u3 a(Object obj) {
        super.a(obj);
        return this;
    }

    @Override // com.google.common.collect.u3
    public final u3 i(u3 u3Var) {
        super.i(u3Var);
        return this;
    }

    public final void j(Object obj) {
        super.a(obj);
    }

    @Override // com.google.common.collect.u3
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final ImmutableSortedSet b() {
        ImmutableSortedSet immutableSortedSetConstruct = ImmutableSortedSet.construct(this.f6270f, this.f6519b, this.f6518a);
        this.f6519b = immutableSortedSetConstruct.size();
        this.c = true;
        return immutableSortedSetConstruct;
    }

    public final void l(a4 a4Var) {
        super.i(a4Var);
    }
}

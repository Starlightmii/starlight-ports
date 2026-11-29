package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public class v extends q implements SortedSet {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f6507f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, SortedSet sortedSet, q qVar) {
        super(abstractMapBasedMultimap, obj, sortedSet, qVar);
        this.f6507f = abstractMapBasedMultimap;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return i().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        b();
        return i().first();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        b();
        SortedSet sortedSetHeadSet = i().headSet(obj);
        q qVar = this.c;
        if (qVar == null) {
            qVar = this;
        }
        return new v(this.f6507f, this.f6459a, sortedSetHeadSet, qVar);
    }

    public SortedSet i() {
        return (SortedSet) this.f6460b;
    }

    @Override // java.util.SortedSet
    public final Object last() {
        b();
        return i().last();
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        b();
        SortedSet sortedSetSubSet = i().subSet(obj, obj2);
        q qVar = this.c;
        if (qVar == null) {
            qVar = this;
        }
        return new v(this.f6507f, this.f6459a, sortedSetSubSet, qVar);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        b();
        SortedSet sortedSetTailSet = i().tailSet(obj);
        q qVar = this.c;
        if (qVar == null) {
            qVar = this;
        }
        return new v(this.f6507f, this.f6459a, sortedSetTailSet, qVar);
    }
}

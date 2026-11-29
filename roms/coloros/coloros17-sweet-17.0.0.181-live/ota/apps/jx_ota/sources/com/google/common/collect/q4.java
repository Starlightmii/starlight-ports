package com.google.common.collect;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class q4 extends t7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedHashMultimap.ValueEntry[] f6466b;
    public int c = 0;
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LinkedHashMultimap.ValueEntry f6467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinkedHashMultimap.ValueEntry f6468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMultimap f6469g;

    public q4(LinkedHashMultimap linkedHashMultimap, Object obj, int i9) {
        this.f6469g = linkedHashMultimap;
        this.f6465a = obj;
        this.f6466b = new LinkedHashMultimap.ValueEntry[u6.t(i9, 1.0d)];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int iC0 = u6.c0(obj);
        LinkedHashMultimap.ValueEntry[] valueEntryArr = this.f6466b;
        int length = (valueEntryArr.length - 1) & iC0;
        LinkedHashMultimap.ValueEntry valueEntry = valueEntryArr[length];
        for (LinkedHashMultimap.ValueEntry valueEntry2 = valueEntry; valueEntry2 != null; valueEntry2 = valueEntry2.nextInValueBucket) {
            if (valueEntry2.matchesValue(obj, iC0)) {
                return false;
            }
        }
        LinkedHashMultimap.ValueEntry valueEntry3 = new LinkedHashMultimap.ValueEntry(this.f6465a, obj, iC0, valueEntry);
        LinkedHashMultimap.ValueEntry valueEntry4 = this.f6468f;
        if (valueEntry4 == null) {
            this.f6467e = valueEntry3;
        } else {
            valueEntry4.successorInValueSet = valueEntry3;
        }
        valueEntry3.predecessorInValueSet = valueEntry4;
        this.f6468f = valueEntry3;
        o4 o4Var = this.f6469g.f6220h;
        LinkedHashMultimap.ValueEntry valueEntry5 = o4Var.f6444b;
        if (valueEntry5 == null) {
            o4Var.f6443a = valueEntry3;
        } else {
            valueEntry5.successorInMultimap = valueEntry3;
        }
        valueEntry3.predecessorInMultimap = valueEntry5;
        o4Var.f6444b = valueEntry3;
        LinkedHashMultimap.ValueEntry[] valueEntryArr2 = this.f6466b;
        valueEntryArr2[length] = valueEntry3;
        int i9 = this.c + 1;
        this.c = i9;
        this.d++;
        int length2 = valueEntryArr2.length;
        if (i9 > 1.0d * ((double) length2) && length2 < 1073741824) {
            int length3 = valueEntryArr2.length * 2;
            LinkedHashMultimap.ValueEntry[] valueEntryArr3 = new LinkedHashMultimap.ValueEntry[length3];
            this.f6466b = valueEntryArr3;
            int i10 = length3 - 1;
            for (LinkedHashMultimap.ValueEntry valueEntry6 = this.f6467e; valueEntry6 != null; valueEntry6 = valueEntry6.successorInValueSet) {
                int i11 = valueEntry6.smearedValueHash & i10;
                valueEntry6.nextInValueBucket = valueEntryArr3[i11];
                valueEntryArr3[i11] = valueEntry6;
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Arrays.fill(this.f6466b, (Object) null);
        this.c = 0;
        for (LinkedHashMultimap.ValueEntry valueEntry = this.f6467e; valueEntry != null; valueEntry = valueEntry.successorInValueSet) {
            o4 o4Var = this.f6469g.f6220h;
            o4Var.getClass();
            LinkedHashMultimap.ValueEntry valueEntry2 = valueEntry.predecessorInMultimap;
            LinkedHashMultimap.ValueEntry valueEntry3 = valueEntry.successorInMultimap;
            if (valueEntry2 == null) {
                o4Var.f6443a = valueEntry3;
            } else {
                valueEntry2.successorInMultimap = valueEntry3;
            }
            if (valueEntry3 == null) {
                o4Var.f6444b = valueEntry2;
            } else {
                valueEntry3.predecessorInMultimap = valueEntry2;
            }
        }
        this.f6467e = null;
        this.f6468f = null;
        this.d++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int iC0 = u6.c0(obj);
        LinkedHashMultimap.ValueEntry[] valueEntryArr = this.f6466b;
        for (LinkedHashMultimap.ValueEntry valueEntry = valueEntryArr[(valueEntryArr.length - 1) & iC0]; valueEntry != null; valueEntry = valueEntry.nextInValueBucket) {
            if (valueEntry.matchesValue(obj, iC0)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new p4(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iC0 = u6.c0(obj);
        LinkedHashMultimap.ValueEntry[] valueEntryArr = this.f6466b;
        int length = (valueEntryArr.length - 1) & iC0;
        LinkedHashMultimap.ValueEntry valueEntry = null;
        for (LinkedHashMultimap.ValueEntry valueEntry2 = valueEntryArr[length]; valueEntry2 != null; valueEntry2 = valueEntry2.nextInValueBucket) {
            if (valueEntry2.matchesValue(obj, iC0)) {
                if (valueEntry == null) {
                    this.f6466b[length] = valueEntry2.nextInValueBucket;
                } else {
                    valueEntry.nextInValueBucket = valueEntry2.nextInValueBucket;
                }
                LinkedHashMultimap.ValueEntry valueEntry3 = valueEntry2.predecessorInValueSet;
                LinkedHashMultimap.ValueEntry valueEntry4 = valueEntry2.successorInValueSet;
                if (valueEntry3 == null) {
                    this.f6467e = valueEntry4;
                } else {
                    valueEntry3.successorInValueSet = valueEntry4;
                }
                if (valueEntry4 == null) {
                    this.f6468f = valueEntry3;
                } else {
                    valueEntry4.predecessorInValueSet = valueEntry3;
                }
                o4 o4Var = this.f6469g.f6220h;
                o4Var.getClass();
                LinkedHashMultimap.ValueEntry valueEntry5 = valueEntry2.predecessorInMultimap;
                LinkedHashMultimap.ValueEntry valueEntry6 = valueEntry2.successorInMultimap;
                if (valueEntry5 == null) {
                    o4Var.f6443a = valueEntry6;
                } else {
                    valueEntry5.successorInMultimap = valueEntry6;
                }
                if (valueEntry6 == null) {
                    o4Var.f6444b = valueEntry5;
                } else {
                    valueEntry6.predecessorInMultimap = valueEntry5;
                }
                this.c--;
                this.d++;
                return true;
            }
            valueEntry = valueEntry2;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.c;
    }
}

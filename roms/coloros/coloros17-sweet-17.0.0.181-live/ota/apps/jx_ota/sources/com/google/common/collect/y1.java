package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class y1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6544a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6545b = -1;
    public final /* synthetic */ EnumMultiset c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EnumMultiset f6546e;

    public y1(EnumMultiset enumMultiset, int i9) {
        this.d = i9;
        this.f6546e = enumMultiset;
        this.c = enumMultiset;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i9 = this.f6544a;
            EnumMultiset enumMultiset = this.c;
            if (i9 >= enumMultiset.d.length) {
                return false;
            }
            int[] iArr = enumMultiset.f6180e;
            int i10 = this.f6544a;
            if (iArr[i10] > 0) {
                return true;
            }
            this.f6544a = i10 + 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object z1Var;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i9 = this.f6544a;
        switch (this.d) {
            case 0:
                z1Var = this.f6546e.d[i9];
                break;
            default:
                z1Var = new z1(this, i9);
                break;
        }
        int i10 = this.f6544a;
        this.f6545b = i10;
        this.f6544a = i10 + 1;
        return z1Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        u6.r(this.f6545b >= 0);
        EnumMultiset enumMultiset = this.c;
        if (enumMultiset.f6180e[this.f6545b] > 0) {
            EnumMultiset.access$210(enumMultiset);
            EnumMultiset.access$322(enumMultiset, enumMultiset.f6180e[this.f6545b]);
            enumMultiset.f6180e[this.f6545b] = 0;
        }
        this.f6545b = -1;
    }
}

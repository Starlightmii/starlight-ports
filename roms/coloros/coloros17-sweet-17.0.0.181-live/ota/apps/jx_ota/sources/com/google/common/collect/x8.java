package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class x8 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z8 f6542b;
    public z6 c;
    public final /* synthetic */ TreeMultiset d;

    public x8(TreeMultiset treeMultiset, int i9) {
        this.f6541a = i9;
        switch (i9) {
            case 1:
                this.d = treeMultiset;
                this.f6542b = TreeMultiset.access$1700(treeMultiset);
                this.c = null;
                break;
            default:
                this.d = treeMultiset;
                this.f6542b = TreeMultiset.access$1300(treeMultiset);
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f6541a) {
            case 0:
                if (this.f6542b == null) {
                    return false;
                }
                if (!this.d.f6259e.tooHigh(this.f6542b.f6567a)) {
                    return true;
                }
                this.f6542b = null;
                return false;
            default:
                if (this.f6542b == null) {
                    return false;
                }
                if (!this.d.f6259e.tooLow(this.f6542b.f6567a)) {
                    return true;
                }
                this.f6542b = null;
                return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f6541a) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                z8 z8Var = this.f6542b;
                Objects.requireNonNull(z8Var);
                TreeMultiset treeMultiset = this.d;
                z6 z6VarAccess$1500 = TreeMultiset.access$1500(treeMultiset, z8Var);
                this.c = z6VarAccess$1500;
                z8 z8Var2 = this.f6542b.f6573i;
                Objects.requireNonNull(z8Var2);
                if (z8Var2 == treeMultiset.f6260f) {
                    this.f6542b = null;
                } else {
                    z8 z8Var3 = this.f6542b.f6573i;
                    Objects.requireNonNull(z8Var3);
                    this.f6542b = z8Var3;
                }
                return z6VarAccess$1500;
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Objects.requireNonNull(this.f6542b);
                z8 z8Var4 = this.f6542b;
                TreeMultiset treeMultiset2 = this.d;
                z6 z6VarAccess$1501 = TreeMultiset.access$1500(treeMultiset2, z8Var4);
                this.c = z6VarAccess$1501;
                z8 z8Var5 = this.f6542b.f6572h;
                Objects.requireNonNull(z8Var5);
                if (z8Var5 == treeMultiset2.f6260f) {
                    this.f6542b = null;
                } else {
                    z8 z8Var6 = this.f6542b.f6572h;
                    Objects.requireNonNull(z8Var6);
                    this.f6542b = z8Var6;
                }
                return z6VarAccess$1501;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f6541a) {
            case 0:
                com.google.common.base.y.p("no calls to next() since the last call to remove()", this.c != null);
                this.d.setCount(this.c.getElement(), 0);
                this.c = null;
                break;
            default:
                com.google.common.base.y.p("no calls to next() since the last call to remove()", this.c != null);
                this.d.setCount(this.c.getElement(), 0);
                this.c = null;
                break;
        }
    }
}

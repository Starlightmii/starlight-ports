package com.google.common.collect;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class u3 extends w2 {
    public Object[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6501e;

    @Override // com.google.common.collect.x2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public u3 a(Object obj) {
        obj.getClass();
        if (this.d != null) {
            int iChooseTableSize = ImmutableSet.chooseTableSize(this.f6519b);
            Object[] objArr = this.d;
            if (iChooseTableSize <= objArr.length) {
                int length = objArr.length - 1;
                int iHashCode = obj.hashCode();
                int iB0 = u6.b0(iHashCode);
                while (true) {
                    int i9 = iB0 & length;
                    Object[] objArr2 = this.d;
                    Object obj2 = objArr2[i9];
                    if (obj2 == null) {
                        objArr2[i9] = obj;
                        this.f6501e += iHashCode;
                        d(obj);
                        break;
                    }
                    if (obj2.equals(obj)) {
                        break;
                    }
                    iB0 = i9 + 1;
                }
                return this;
            }
        }
        this.d = null;
        d(obj);
        return this;
    }

    @Override // com.google.common.collect.x2
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public ImmutableSet b() {
        ImmutableSet immutableSetA;
        int i9 = this.f6519b;
        if (i9 == 0) {
            return ImmutableSet.of();
        }
        if (i9 == 1) {
            Object obj = this.f6518a[0];
            Objects.requireNonNull(obj);
            return ImmutableSet.of(obj);
        }
        if (this.d == null || ImmutableSet.chooseTableSize(i9) != this.d.length) {
            immutableSetA = ImmutableSet.a(this.f6519b, this.f6518a);
            this.f6519b = immutableSetA.size();
        } else {
            Object[] objArrCopyOf = ImmutableSet.access$000(this.f6519b, this.f6518a.length) ? Arrays.copyOf(this.f6518a, this.f6519b) : this.f6518a;
            int i10 = this.f6501e;
            Object[] objArr = this.d;
            immutableSetA = new RegularImmutableSet(objArrCopyOf, i10, objArr, objArr.length - 1, this.f6519b);
        }
        this.c = true;
        this.d = null;
        return immutableSetA;
    }

    public u3 i(u3 u3Var) {
        if (this.d != null) {
            for (int i9 = 0; i9 < u3Var.f6519b; i9++) {
                Object obj = u3Var.f6518a[i9];
                Objects.requireNonNull(obj);
                a(obj);
            }
        } else {
            e(u3Var.f6519b, u3Var.f6518a);
        }
        return this;
    }
}

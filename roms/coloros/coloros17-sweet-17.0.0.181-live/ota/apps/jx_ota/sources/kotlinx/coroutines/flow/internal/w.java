package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.o2;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends h2 implements o2 {
    @Override // kotlinx.coroutines.flow.o2
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f11082f;
            kotlin.jvm.internal.j.d(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.f11083g + ((long) ((int) ((o() + ((long) this.f11085i)) - this.f11083g)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void v(int i9) {
        synchronized (this) {
            Object[] objArr = this.f11082f;
            kotlin.jvm.internal.j.d(objArr);
            c(Integer.valueOf(((Number) objArr[((int) ((this.f11083g + ((long) ((int) ((o() + ((long) this.f11085i)) - this.f11083g)))) - 1)) & (objArr.length - 1)]).intValue() + i9));
        }
    }
}

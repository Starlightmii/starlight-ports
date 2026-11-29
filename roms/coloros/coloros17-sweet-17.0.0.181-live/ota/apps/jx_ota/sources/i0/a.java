package i0;

import androidx.lifecycle.w0;
import k.k;

/* JADX INFO: loaded from: classes.dex */
public final class a extends w0 {
    public final k c = new k();

    @Override // androidx.lifecycle.w0
    public final void a() {
        k kVar = this.c;
        int i9 = kVar.c;
        if (i9 > 0) {
            kVar.f10578b[0].getClass();
            throw new ClassCastException();
        }
        Object[] objArr = kVar.f10578b;
        for (int i10 = 0; i10 < i9; i10++) {
            objArr[i10] = null;
        }
        kVar.c = 0;
    }
}

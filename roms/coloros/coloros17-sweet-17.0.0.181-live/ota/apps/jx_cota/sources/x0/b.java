package x0;

import androidx.lifecycle.v0;
import l.m;
import w6.e;

/* JADX INFO: loaded from: classes.dex */
public class b extends v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f10227e = new e(28);
    public final m d = new m();

    @Override // androidx.lifecycle.v0
    public final void b() {
        m mVar = this.d;
        int i7 = mVar.f6875c;
        if (i7 > 0) {
            mVar.f6874b[0].getClass();
            throw new ClassCastException();
        }
        Object[] objArr = mVar.f6874b;
        for (int i10 = 0; i10 < i7; i10++) {
            objArr[i10] = null;
        }
        mVar.f6875c = 0;
    }
}

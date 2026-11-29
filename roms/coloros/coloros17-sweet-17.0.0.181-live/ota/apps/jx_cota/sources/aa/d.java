package aa;

import ja.p;
import ka.m;

/* JADX INFO: loaded from: classes.dex */
public final class d extends ka.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k[] f193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f194b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k[] kVarArr, m mVar) {
        super(2);
        this.f193a = kVarArr;
        this.f194b = mVar;
    }

    @Override // ja.p
    public final Object invoke(Object obj, Object obj2) {
        i iVar = (i) obj2;
        ka.i.e((w9.k) obj, "<anonymous parameter 0>");
        ka.i.e(iVar, "element");
        m mVar = this.f194b;
        int i7 = mVar.f6746a;
        mVar.f6746a = i7 + 1;
        this.f193a[i7] = iVar;
        return w9.k.f10214a;
    }
}

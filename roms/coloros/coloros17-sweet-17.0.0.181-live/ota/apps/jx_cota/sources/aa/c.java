package aa;

import ja.p;

/* JADX INFO: loaded from: classes.dex */
public final class c extends ka.j implements p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f190b = new c(2, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f191c = new c(2, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f192a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i7, int i10) {
        super(i7);
        this.f192a = i10;
    }

    @Override // ja.p
    public final Object invoke(Object obj, Object obj2) {
        e eVar;
        switch (this.f192a) {
            case 0:
                String str = (String) obj;
                i iVar = (i) obj2;
                ka.i.e(str, "acc");
                ka.i.e(iVar, "element");
                if (str.length() == 0) {
                    return iVar.toString();
                }
                return str + ", " + iVar;
            default:
                k kVar = (k) obj;
                i iVar2 = (i) obj2;
                ka.i.e(kVar, "acc");
                ka.i.e(iVar2, "element");
                k kVarN = kVar.n(iVar2.getKey());
                l lVar = l.f198a;
                if (kVarN == lVar) {
                    return iVar2;
                }
                g gVar = g.f197a;
                h hVar = (h) kVarN.o(gVar);
                if (hVar == null) {
                    eVar = new e(iVar2, kVarN);
                } else {
                    k kVarN2 = kVarN.n(gVar);
                    if (kVarN2 == lVar) {
                        return new e(hVar, iVar2);
                    }
                    eVar = new e(hVar, new e(iVar2, kVarN2));
                }
                return eVar;
        }
    }
}

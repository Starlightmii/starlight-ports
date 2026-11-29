package s1;

/* JADX INFO: loaded from: classes.dex */
public final class k implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8802b;

    public /* synthetic */ k(int i7, Object obj) {
        this.f8801a = i7;
        this.f8802b = obj;
    }

    @Override // s1.b0
    public final Object a(g0 g0Var, Object obj, Object obj2) {
        switch (this.f8801a) {
            case 0:
                if (obj2 != null) {
                    b bVar = new b();
                    boolean z10 = obj2 instanceof Iterable;
                    i iVar = (i) this.f8802b;
                    if (z10) {
                        for (Object obj3 : (Iterable) obj2) {
                            if (iVar.a(g0Var, obj, obj2, obj3)) {
                                bVar.add(obj3);
                            }
                        }
                        return bVar;
                    }
                    if (iVar.a(g0Var, obj, obj2, obj2)) {
                        return obj2;
                    }
                }
                return null;
            default:
                int[] iArr = (int[]) this.f8802b;
                b bVar2 = new b(iArr.length);
                for (int i7 : iArr) {
                    g0Var.getClass();
                    bVar2.add(g0.f(i7, obj2));
                }
                return bVar2;
        }
    }
}

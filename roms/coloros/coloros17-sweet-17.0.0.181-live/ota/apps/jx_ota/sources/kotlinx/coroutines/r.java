package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements sf.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11207a;

    public /* synthetic */ r(int i9) {
        this.f11207a = i9;
    }

    @Override // sf.c
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11207a) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 1:
                return ((kotlin.coroutines.i) obj).plus((kotlin.coroutines.g) obj2);
            case 2:
                return ((kotlin.coroutines.i) obj).plus((kotlin.coroutines.g) obj2);
            case 3:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 4:
                kotlin.coroutines.g gVar = (kotlin.coroutines.g) obj2;
                if (!(gVar instanceof m1)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? gVar : Integer.valueOf(iIntValue + 1);
            case 5:
                m1 m1Var = (m1) obj;
                kotlin.coroutines.g gVar2 = (kotlin.coroutines.g) obj2;
                if (m1Var != null) {
                    return m1Var;
                }
                if (gVar2 instanceof m1) {
                    return (m1) gVar2;
                }
                return null;
            default:
                kotlinx.coroutines.internal.u uVar = (kotlinx.coroutines.internal.u) obj;
                kotlin.coroutines.g gVar3 = (kotlin.coroutines.g) obj2;
                if (gVar3 instanceof m1) {
                    m1 m1Var2 = (m1) gVar3;
                    Object objUpdateThreadContext = m1Var2.updateThreadContext(uVar.f11184a);
                    int i9 = uVar.d;
                    uVar.f11185b[i9] = objUpdateThreadContext;
                    uVar.d = i9 + 1;
                    uVar.c[i9] = m1Var2;
                }
                return uVar;
        }
    }
}

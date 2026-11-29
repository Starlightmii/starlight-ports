package kotlinx.coroutines.internal;

import ta.c1;

/* JADX INFO: loaded from: classes.dex */
public final class t extends ka.j implements ja.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f6782b = new t(2, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f6783c = new t(2, 1);
    public static final t d = new t(2, 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6784a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(int i7, int i10) {
        super(i7);
        this.f6784a = i10;
    }

    @Override // ja.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f6784a) {
            case 0:
                aa.i iVar = (aa.i) obj2;
                if (!(iVar instanceof c1)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? iVar : Integer.valueOf(iIntValue + 1);
            case 1:
                c1 c1Var = (c1) obj;
                aa.i iVar2 = (aa.i) obj2;
                if (c1Var != null) {
                    return c1Var;
                }
                if (iVar2 instanceof c1) {
                    return (c1) iVar2;
                }
                return null;
            default:
                return (u) obj;
        }
    }
}

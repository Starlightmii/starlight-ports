package retrofit2;

import java.lang.reflect.Array;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12908b;
    public final /* synthetic */ o c;

    public /* synthetic */ u(o oVar, int i9) {
        this.f12908b = i9;
        this.c = oVar;
    }

    @Override // retrofit2.o
    public final void a(h0 h0Var, Object obj) {
        switch (this.f12908b) {
            case 0:
                Iterable iterable = (Iterable) obj;
                if (iterable != null) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.c.a(h0Var, it.next());
                    }
                    break;
                }
                break;
            default:
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i9 = 0; i9 < length; i9++) {
                        this.c.a(h0Var, Array.get(obj, i9));
                    }
                    break;
                }
                break;
        }
    }
}

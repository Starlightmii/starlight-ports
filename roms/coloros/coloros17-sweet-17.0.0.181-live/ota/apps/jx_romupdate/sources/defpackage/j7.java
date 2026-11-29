package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class j7 {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;

    public /* synthetic */ j7(int i) {
        this.a = i;
    }

    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                n7 n7Var = (n7) obj;
                x2 x2Var = (x2) this.b;
                if (n7Var == null) {
                    x2Var.a(1);
                    return;
                }
                int i = n7Var.b;
                if (i == 0) {
                    x2Var.b(n7Var.a);
                    return;
                } else {
                    x2Var.a(i);
                    return;
                }
            default:
                n7 n7Var2 = (n7) obj;
                synchronized (o7.c) {
                    try {
                        yd ydVar = o7.d;
                        ArrayList arrayList = (ArrayList) ydVar.getOrDefault((String) this.b, null);
                        if (arrayList == null) {
                            return;
                        }
                        ydVar.remove((String) this.b);
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((j7) arrayList.get(i2)).a(n7Var2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}

package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class mc {
    public String a;
    public Field b;
    public String c;
    public boolean d;
    public boolean e;
    public /* synthetic */ Method f;
    public /* synthetic */ boolean g;
    public /* synthetic */ jf h;
    public /* synthetic */ bc i;
    public /* synthetic */ pf j;
    public /* synthetic */ boolean k;
    public /* synthetic */ boolean l;

    public final void a(w8 w8Var, Object obj) {
        Object objInvoke;
        jf x9Var = this.h;
        Field field = this.b;
        Method method = this.f;
        if (this.d) {
            if (method != null) {
                try {
                    objInvoke = method.invoke(obj, null);
                } catch (InvocationTargetException e) {
                    throw new q8(a9.d("Accessor ", lc.d(method, false), " threw exception"), e.getCause());
                }
            } else {
                objInvoke = field.get(obj);
            }
            if (objInvoke == obj) {
                return;
            }
            w8Var.D(this.a);
            if (!this.g) {
                x9Var = new x9(this.i, x9Var, this.j.b);
            }
            x9Var.c(w8Var, objInvoke);
        }
    }
}

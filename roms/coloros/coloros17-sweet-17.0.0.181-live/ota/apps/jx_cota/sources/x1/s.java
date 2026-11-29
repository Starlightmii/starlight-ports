package x1;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public final class s implements f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f10356b = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccessibleObject f10357a;

    public s() {
        this.f10357a = null;
    }

    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) {
        AccessibleObject accessibleObject = this.f10357a;
        String string = null;
        if (accessibleObject != null) {
            try {
                xVar.m(accessibleObject instanceof Field ? ((Field) accessibleObject).get(obj) : ((Method) accessibleObject).invoke(obj, null));
                return;
            } catch (Exception e10) {
                throw new s1.d("getEnumValue error", e10);
            }
        }
        n0 n0Var = xVar.j;
        Enum r5 = (Enum) obj;
        if (r5 == null) {
            n0Var.N();
            return;
        }
        if (n0Var.j && !n0Var.f10324k) {
            string = r5.name();
        } else if (n0Var.f10324k) {
            string = r5.toString();
        }
        if (string == null) {
            n0Var.L(r5.ordinal());
            return;
        }
        int i10 = n0Var.o(o0.UseSingleQuotes) ? 39 : 34;
        n0Var.write(i10);
        n0Var.write(string);
        n0Var.write(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s(Member member) {
        this.f10357a = (AccessibleObject) member;
    }
}

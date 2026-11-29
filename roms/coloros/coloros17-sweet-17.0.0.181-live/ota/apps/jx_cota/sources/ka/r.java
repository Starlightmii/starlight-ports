package ka;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static List a(Object obj) {
        if ((obj instanceof la.a) && !(obj instanceof la.b)) {
            d(obj, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e10) {
            i.g(e10, r.class.getName());
            throw e10;
        }
    }

    public static void b(int i7, Object obj) {
        if (obj == null || c(i7, obj)) {
            return;
        }
        d(obj, "kotlin.jvm.functions.Function" + i7);
        throw null;
    }

    public static boolean c(int i7, Object obj) {
        int arity;
        if (obj instanceof w9.a) {
            if (obj instanceof g) {
                arity = ((g) obj).getArity();
            } else if (obj instanceof ja.a) {
                arity = 0;
            } else if (obj instanceof ja.l) {
                arity = 1;
            } else if (obj instanceof ja.p) {
                arity = 2;
            } else {
                arity = obj instanceof ja.q ? 3 : -1;
            }
            if (arity == i7) {
                return true;
            }
        }
        return false;
    }

    public static void d(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        i.g(classCastException, r.class.getName());
        throw classCastException;
    }
}

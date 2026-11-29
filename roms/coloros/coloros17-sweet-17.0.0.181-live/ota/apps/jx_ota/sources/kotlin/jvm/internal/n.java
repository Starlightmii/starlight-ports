package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n {
    public static void a(int i9, Object obj) {
        if (obj == null || b(i9, obj)) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(dc.a.e(obj.getClass().getName(), " cannot be cast to ", androidx.view.e.f(i9, "kotlin.jvm.functions.Function")));
        j.l(classCastException, n.class.getName());
        throw classCastException;
    }

    public static boolean b(int i9, Object obj) {
        int arity;
        if (!(obj instanceof kotlin.a)) {
            return false;
        }
        if (obj instanceof h) {
            arity = ((h) obj).getArity();
        } else if (obj instanceof sf.a) {
            arity = 0;
        } else if (obj instanceof sf.b) {
            arity = 1;
        } else if (obj instanceof sf.c) {
            arity = 2;
        } else if (obj instanceof sf.d) {
            arity = 3;
        } else if (obj instanceof sf.e) {
            arity = 4;
        } else if (obj instanceof sf.f) {
            arity = 5;
        } else if (obj instanceof sf.g) {
            arity = 6;
        } else if (obj instanceof sf.h) {
            arity = 7;
        } else {
            boolean z10 = obj instanceof FunctionImpl;
            if (z10) {
                arity = 8;
            } else if (z10) {
                arity = 9;
            } else if (z10) {
                arity = 10;
            } else if (z10) {
                arity = 11;
            } else if (z10) {
                arity = 12;
            } else if (z10) {
                arity = 13;
            } else if (z10) {
                arity = 14;
            } else if (z10) {
                arity = 15;
            } else if (z10) {
                arity = 16;
            } else if (z10) {
                arity = 17;
            } else if (z10) {
                arity = 18;
            } else if (z10) {
                arity = 19;
            } else if (z10) {
                arity = 20;
            } else if (z10) {
                arity = 21;
            } else {
                arity = z10 ? 22 : -1;
            }
        }
        return arity == i9;
    }
}

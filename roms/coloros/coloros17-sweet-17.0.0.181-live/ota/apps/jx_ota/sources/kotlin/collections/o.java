package kotlin.collections;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o extends o9.e {
    public static EmptyList q0() {
        return EmptyList.INSTANCE;
    }

    public static int r0(List list) {
        kotlin.jvm.internal.j.g(list, "<this>");
        return list.size() - 1;
    }

    public static List s0(Object... elements) {
        kotlin.jvm.internal.j.g(elements, "elements");
        return elements.length > 0 ? k.I(elements) : EmptyList.INSTANCE;
    }

    public static void t0() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}

package x9;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends t2.d {
    public static int w(List list) {
        ka.i.e(list, "<this>");
        return list.size() - 1;
    }

    public static void x() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}

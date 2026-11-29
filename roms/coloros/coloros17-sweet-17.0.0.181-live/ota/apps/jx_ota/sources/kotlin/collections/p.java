package kotlin.collections;

import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p extends o {
    public static int u0(Iterable iterable) {
        kotlin.jvm.internal.j.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}

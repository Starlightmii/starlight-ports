package com.google.common.reflect;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.j7;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f6702a = new n(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f6703b = new n(1);

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(Object obj, HashMap map) {
        Integer num = (Integer) map.get(obj);
        if (num != null) {
            return num.intValue();
        }
        boolean zIsInterface = d(obj).isInterface();
        Iterator it = c(obj).iterator();
        int iMax = zIsInterface;
        while (it.hasNext()) {
            iMax = Math.max(iMax, a(it.next(), map));
        }
        Object objE = e(obj);
        int iMax2 = iMax;
        if (objE != null) {
            iMax2 = Math.max(iMax, a(objE, map));
        }
        int i9 = iMax2 + 1;
        map.put(obj, Integer.valueOf(i9));
        return i9;
    }

    public ImmutableList b(ImmutableCollection immutableCollection) {
        HashMap map = new HashMap();
        Iterator<E> it = immutableCollection.iterator();
        while (it.hasNext()) {
            a(it.next(), map);
        }
        return new p(j7.natural().reverse(), map).immutableSortedCopy(map.keySet());
    }

    public abstract Iterable c(Object obj);

    public abstract Class d(Object obj);

    public abstract Object e(Object obj);
}

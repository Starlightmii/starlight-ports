package com.squareup.wire.internal;

import androidx.view.e;
import com.squareup.wire.h;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static void a(List list) {
        if (list == null) {
            throw new NullPointerException("list == null");
        }
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (list.get(i9) == null) {
                throw new NullPointerException(e.h(i9, "Element at index ", " is null"));
            }
        }
    }

    public static AbstractList b(String str, List list) {
        if (list != null) {
            return (list == Collections.emptyList() || (list instanceof ImmutableList)) ? new MutableOnWriteList(list) : new ArrayList(list);
        }
        throw new NullPointerException(str.concat(" == null"));
    }

    public static boolean c(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static List d(String str, List list) {
        if (list == null) {
            throw new NullPointerException(str.concat(" == null"));
        }
        if (list instanceof MutableOnWriteList) {
            list = ((MutableOnWriteList) list).mutableList;
        }
        if (list == Collections.emptyList() || (list instanceof ImmutableList)) {
            return list;
        }
        ImmutableList immutableList = new ImmutableList(list);
        if (immutableList.contains(null)) {
            throw new IllegalArgumentException(str.concat(".contains(null)"));
        }
        return immutableList;
    }

    public static List e() {
        return new MutableOnWriteList(Collections.emptyList());
    }

    public static void f(List list, h hVar) {
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            list.set(i9, hVar.redact(list.get(i9)));
        }
    }
}

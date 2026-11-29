package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractMap f6406a;

    public k3(int i9) {
        if (i9 > 0) {
            this.f6406a = new LinkedHashMap(u6.l(i9));
        }
    }

    public final void a(k3 k3Var) {
        AbstractMap abstractMap = k3Var.f6406a;
        if (abstractMap != null) {
            for (Map.Entry entry : abstractMap.entrySet()) {
                Object key = entry.getKey();
                ImmutableCollection immutableCollectionB = ((x2) entry.getValue()).b();
                if (key == null) {
                    throw new NullPointerException("null key in entry: null=" + u6.h0(immutableCollectionB));
                }
                Iterator<E> it = immutableCollectionB.iterator();
                if (it.hasNext()) {
                    AbstractMap abstractMapCreate = this.f6406a;
                    if (abstractMapCreate == null) {
                        abstractMapCreate = CompactHashMap.create();
                        this.f6406a = abstractMapCreate;
                    }
                    x2 x2VarC = (x2) abstractMapCreate.get(key);
                    if (x2VarC == null) {
                        x2VarC = c(b(immutableCollectionB));
                        AbstractMap abstractMapCreate2 = this.f6406a;
                        if (abstractMapCreate2 == null) {
                            abstractMapCreate2 = CompactHashMap.create();
                            this.f6406a = abstractMapCreate2;
                        }
                        abstractMapCreate2.put(key, x2VarC);
                    }
                    while (it.hasNext()) {
                        Object next = it.next();
                        u6.n(key, next);
                        x2VarC.a(next);
                    }
                }
            }
        }
    }

    public int b(ImmutableCollection immutableCollection) {
        if (immutableCollection != null) {
            return Math.max(4, immutableCollection.size());
        }
        return 4;
    }

    public x2 c(int i9) {
        return ImmutableList.builderWithExpectedSize(i9);
    }

    public k3 d(Object obj, Object obj2) {
        u6.n(obj, obj2);
        AbstractMap abstractMapCreate = this.f6406a;
        if (abstractMapCreate == null) {
            abstractMapCreate = CompactHashMap.create();
            this.f6406a = abstractMapCreate;
        }
        x2 x2VarC = (x2) abstractMapCreate.get(obj);
        if (x2VarC == null) {
            x2VarC = c(4);
            AbstractMap abstractMapCreate2 = this.f6406a;
            if (abstractMapCreate2 == null) {
                abstractMapCreate2 = CompactHashMap.create();
                this.f6406a = abstractMapCreate2;
            }
            abstractMapCreate2.put(obj, x2VarC);
        }
        x2VarC.a(obj2);
        return this;
    }

    public void e(Map.Entry entry) {
        d(entry.getKey(), entry.getValue());
    }
}

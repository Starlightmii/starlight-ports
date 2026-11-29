package com.google.common.reflect;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {
    public final /* synthetic */ TypeVariable c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AtomicInteger atomicInteger, TypeVariable typeVariable) {
        super(atomicInteger);
        this.c = typeVariable;
    }

    @Override // com.google.common.reflect.i
    public final TypeVariable b(Type[] typeArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(typeArr));
        linkedHashSet.addAll(Arrays.asList(this.c.getBounds()));
        if (linkedHashSet.size() > 1) {
            linkedHashSet.remove(Object.class);
        }
        return super.b((Type[]) linkedHashSet.toArray(new Type[0]));
    }
}

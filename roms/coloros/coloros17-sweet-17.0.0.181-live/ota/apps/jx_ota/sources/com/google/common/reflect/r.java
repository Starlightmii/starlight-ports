package com.google.common.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class r extends c7.g {
    public final /* synthetic */ AtomicReference c;

    public r(AtomicReference atomicReference) {
        this.c = atomicReference;
    }

    @Override // c7.g
    public final void s(Class cls) {
        this.c.set(cls.getComponentType());
    }

    @Override // c7.g
    public final void t(GenericArrayType genericArrayType) {
        this.c.set(genericArrayType.getGenericComponentType());
    }

    @Override // c7.g
    public final void v(TypeVariable typeVariable) {
        this.c.set(y.a(typeVariable.getBounds()));
    }

    @Override // c7.g
    public final void w(WildcardType wildcardType) {
        this.c.set(y.a(wildcardType.getUpperBounds()));
    }
}

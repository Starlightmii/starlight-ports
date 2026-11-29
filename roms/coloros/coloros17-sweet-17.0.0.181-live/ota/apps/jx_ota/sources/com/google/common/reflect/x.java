package com.google.common.reflect;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.e3;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessControlException;

/* JADX INFO: loaded from: classes.dex */
public final class x implements InvocationHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ImmutableMap f6709b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f6710a;

    static {
        e3 e3VarBuilder = ImmutableMap.builder();
        for (Method method : w.class.getMethods()) {
            if (method.getDeclaringClass().equals(w.class)) {
                try {
                    method.setAccessible(true);
                } catch (AccessControlException unused) {
                }
                e3VarBuilder.g(method.getName(), method);
            }
        }
        f6709b = e3VarBuilder.c();
    }

    public x(w wVar) {
        this.f6710a = wVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        Method method2 = (Method) f6709b.get(name);
        if (method2 == null) {
            throw new UnsupportedOperationException(name);
        }
        try {
            return method2.invoke(this.f6710a, objArr);
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }
}

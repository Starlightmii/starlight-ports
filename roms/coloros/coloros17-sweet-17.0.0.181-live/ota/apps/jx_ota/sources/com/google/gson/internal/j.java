package com.google.gson.internal;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class j extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f7079b;

    public j(Method method) {
        this.f7079b = method;
    }

    @Override // com.google.gson.internal.l
    public final boolean a(Object obj, AccessibleObject accessibleObject) {
        try {
            return ((Boolean) this.f7079b.invoke(accessibleObject, obj)).booleanValue();
        } catch (Exception e3) {
            throw new RuntimeException("Failed invoking canAccess", e3);
        }
    }
}

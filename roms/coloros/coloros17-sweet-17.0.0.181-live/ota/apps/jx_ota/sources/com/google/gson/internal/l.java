package com.google.gson.internal;

import java.lang.reflect.AccessibleObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f7080a;

    static {
        l jVar;
        if (d.f7066a >= 9) {
            try {
                jVar = new j(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
            } catch (NoSuchMethodException unused) {
                jVar = null;
            }
        } else {
            jVar = null;
        }
        if (jVar == null) {
            jVar = new k();
        }
        f7080a = jVar;
    }

    public abstract boolean a(Object obj, AccessibleObject accessibleObject);
}

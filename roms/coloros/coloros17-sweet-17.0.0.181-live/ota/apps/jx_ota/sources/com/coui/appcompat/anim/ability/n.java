package com.coui.appcompat.anim.ability;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class n extends z0.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3214b;
    public final WeakReference c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p controller, String propertyName, String str) {
        super(propertyName);
        kotlin.jvm.internal.j.g(controller, "controller");
        kotlin.jvm.internal.j.g(propertyName, "propertyName");
        this.f3214b = str;
        this.c = new WeakReference(controller);
    }

    @Override // z0.h
    public final float b(Object obj) {
        q target = (q) obj;
        kotlin.jvm.internal.j.g(target, "target");
        return target.f3241a;
    }

    @Override // z0.h
    public final void c(Object obj, float f3) {
        q target = (q) obj;
        kotlin.jvm.internal.j.g(target, "target");
        target.f3241a = f3;
        p pVar = (p) this.c.get();
        if (pVar != null) {
            pVar.e(this.f3214b, f3);
        }
    }
}

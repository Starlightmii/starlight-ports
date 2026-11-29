package com.coui.appcompat.anim.ability;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class j extends z0.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3210b;
    public final WeakReference c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p controller, String propertyName, String str) {
        super(propertyName);
        kotlin.jvm.internal.j.g(controller, "controller");
        kotlin.jvm.internal.j.g(propertyName, "propertyName");
        this.f3210b = str;
        this.c = new WeakReference(controller);
    }

    @Override // z0.h
    public final float b(Object obj) {
        a target = (a) obj;
        kotlin.jvm.internal.j.g(target, "target");
        return target.f3184a;
    }

    @Override // z0.h
    public final void c(Object obj, float f3) {
        a target = (a) obj;
        kotlin.jvm.internal.j.g(target, "target");
        target.f3184a = f3;
        p pVar = (p) this.c.get();
        if (pVar != null) {
            String str = this.f3210b;
            if (str == null || pVar.h(str)) {
                f fVar = pVar.f3219b;
                fVar.getClass();
                fVar.f3201f = hg.c.h(f3, 0.0f, 1.0f);
                fVar.f3199b.y();
            }
        }
    }
}

package com.coui.appcompat.anim.ability;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class l extends z0.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f3212b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p controller, String propertyName) {
        super(propertyName);
        kotlin.jvm.internal.j.g(controller, "controller");
        kotlin.jvm.internal.j.g(propertyName, "propertyName");
        this.f3212b = new WeakReference(controller);
    }

    @Override // z0.h
    public final float b(Object obj) {
        View target = (View) obj;
        kotlin.jvm.internal.j.g(target, "target");
        p pVar = (p) this.f3212b.get();
        if (pVar != null) {
            return pVar.f3223h.f3197a;
        }
        return 0.0f;
    }

    @Override // z0.h
    public final void c(Object obj, float f3) {
        View target = (View) obj;
        kotlin.jvm.internal.j.g(target, "target");
        p pVar = (p) this.f3212b.get();
        if (pVar != null) {
            pVar.f3223h.f3197a = f3;
            pVar.c();
        }
    }
}

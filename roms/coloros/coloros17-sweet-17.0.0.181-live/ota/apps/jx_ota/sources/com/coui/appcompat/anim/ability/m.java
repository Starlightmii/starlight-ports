package com.coui.appcompat.anim.ability;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class m extends z0.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f3213b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p controller, String propertyName) {
        super(propertyName);
        kotlin.jvm.internal.j.g(controller, "controller");
        kotlin.jvm.internal.j.g(propertyName, "propertyName");
        this.f3213b = new WeakReference(controller);
    }

    @Override // z0.h
    public final float b(Object obj) {
        View target = (View) obj;
        kotlin.jvm.internal.j.g(target, "target");
        p pVar = (p) this.f3213b.get();
        if (pVar != null) {
            return pVar.f3225j.f3241a;
        }
        return 1.0f;
    }

    @Override // z0.h
    public final void c(Object obj, float f3) {
        View target = (View) obj;
        kotlin.jvm.internal.j.g(target, "target");
        p pVar = (p) this.f3213b.get();
        if (pVar != null) {
            pVar.f3225j.f3241a = hg.c.g(f3, 0.0f);
            pVar.f3219b.f3200e = hg.c.g(pVar.f3225j.f3241a, 0.0f);
            pVar.c();
        }
    }
}

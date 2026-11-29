package com.oplus.systemui.plugins.seedling.engine.queueengine;

import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public boolean a;
    public boolean b;
    public final ArrayList c;
    public final ArrayList d;
    public final com.oplus.systemui.plugins.baseservice.common.d e;
    public com.oplus.systemui.plugins.seedling.engine.utils.d f;
    public com.oplus.systemui.plugins.seedling.engine.utils.d g;
    public com.oplus.systemui.plugins.seedling.engine.utils.d h;

    public e(a defaultEnqueueStrategy) {
        Intrinsics.checkNotNullParameter(defaultEnqueueStrategy, "defaultEnqueueStrategy");
        this.a = true;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new com.oplus.systemui.plugins.baseservice.common.d(17, this);
    }

    public final synchronized EnqueueResult a(C0822a c0822a, c enqueueStrategy) {
        EnqueueResult enqueueResultA;
        Intrinsics.checkNotNullParameter(enqueueStrategy, "enqueueStrategy");
        this.b = true;
        enqueueResultA = enqueueStrategy.a(c0822a, this.e);
        this.b = false;
        d();
        return enqueueResultA;
    }

    public final boolean b() {
        if (!this.b) {
            com.oplus.systemui.plugins.seedling.engine.utils.d dVar = this.f;
            if (!(dVar != null ? dVar.f.get() : false)) {
                com.oplus.systemui.plugins.seedling.engine.utils.d dVar2 = this.g;
                if (!(dVar2 != null ? dVar2.f.get() : false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void c() {
        if (this.c.isEmpty() && this.d.isEmpty() && b()) {
            this.a = true;
            com.oplus.systemui.plugins.seedling.engine.utils.d dVar = this.f;
            if (dVar != null) {
                dVar.c(new d(this, 0));
            }
            d();
        }
    }

    public final void d() {
        if (this.a && !this.c.isEmpty() && b()) {
            this.a = false;
            com.oplus.systemui.plugins.seedling.engine.utils.d dVar = this.g;
            if (dVar != null) {
                dVar.c(new d(this, 1));
            }
            c();
        }
    }
}

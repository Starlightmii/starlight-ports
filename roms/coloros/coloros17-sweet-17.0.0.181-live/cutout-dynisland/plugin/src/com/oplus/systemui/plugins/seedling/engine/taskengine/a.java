package com.oplus.systemui.plugins.seedling.engine.taskengine;

import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.Q2;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends c {
    public final AtomicBoolean j;
    public long k;
    public long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.j = new AtomicBoolean(false);
        this.l = -1L;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.h
    public final Q2 b(Object obj) {
        if (this.j.compareAndSet(false, true)) {
            if (i(ActionStatus.c, H6.S(ActionStatus.b, ActionStatus.d, ActionStatus.e))) {
                this.k = System.currentTimeMillis();
                this.l = -1L;
                d dVarM = m(obj);
                p(obj);
                return dVarM;
            }
            com.heytap.log.core.bean.b.g("Action", new com.oplus.systemui.livealert.classic.origin.a(19, this));
        }
        return new d(this, obj);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.h
    public final long c() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.h
    public final long d() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.c
    public final boolean j() {
        if (this.j.compareAndSet(true, false)) {
            this.l = System.currentTimeMillis();
        }
        return super.j();
    }

    public abstract void p(Object obj);
}

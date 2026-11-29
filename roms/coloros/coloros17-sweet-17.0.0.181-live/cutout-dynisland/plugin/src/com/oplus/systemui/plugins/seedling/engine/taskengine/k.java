package com.oplus.systemui.plugins.seedling.engine.taskengine;

import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.Q2;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends c implements i {
    public final boolean j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public long m;
    public long n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String name, boolean z) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.j = z;
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.h
    public final Q2 b(Object obj) {
        boolean z;
        synchronized (this) {
            z = false;
            if (!this.k.get() && this.l.compareAndSet(false, true)) {
                z = true;
            }
        }
        if (z) {
            if (this.k.get()) {
                com.heytap.log.core.bean.b.g("InterruptAction", new j(this, 2));
                d dVarM = m(obj);
                r();
                return dVarM;
            }
            if (i(ActionStatus.c, H6.S(ActionStatus.b, ActionStatus.d, ActionStatus.e))) {
                this.m = System.currentTimeMillis();
                this.n = -1L;
                d dVarM2 = m(obj);
                s(obj);
                return dVarM2;
            }
            com.heytap.log.core.bean.b.g("InterruptAction", new j(this, 3));
        }
        return new d(this, obj);
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.h
    public final long c() {
        return this.n;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.h
    public final long d() {
        return this.m;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.i
    public boolean e() {
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.c
    public boolean j() {
        if (this.l.compareAndSet(true, false)) {
            this.n = System.currentTimeMillis();
        }
        this.k.set(false);
        return super.j();
    }

    public final InterruptResult p(Object obj) {
        InterruptAction$InterruptType interruptAction$InterruptType;
        synchronized (this) {
            try {
                if (!e()) {
                    interruptAction$InterruptType = InterruptAction$InterruptType.e;
                } else if (this.k.compareAndSet(false, true)) {
                    interruptAction$InterruptType = this.l.get() ? InterruptAction$InterruptType.c : InterruptAction$InterruptType.b;
                } else {
                    interruptAction$InterruptType = InterruptAction$InterruptType.d;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int iOrdinal = interruptAction$InterruptType.ordinal();
        if (iOrdinal == 0) {
            com.heytap.log.core.bean.b.g("InterruptAction", new j(this, 0));
            m(obj);
            r();
            return InterruptResult.b;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return InterruptResult.d;
            }
            if (iOrdinal == 3) {
                return InterruptResult.c;
            }
            throw new NoWhenBranchMatchedException();
        }
        com.heytap.log.core.bean.b.g("InterruptAction", new j(this, 1));
        InterruptResult interruptResultQ = q(obj);
        if (interruptResultQ != InterruptResult.e && interruptResultQ != InterruptResult.c) {
            return interruptResultQ;
        }
        this.k.set(false);
        return interruptResultQ;
    }

    public abstract InterruptResult q(Object obj);

    public boolean r() {
        if (this.l.compareAndSet(true, false)) {
            this.n = System.currentTimeMillis();
        }
        this.k.set(false);
        boolean zI = i(ActionStatus.e, H6.S(ActionStatus.c, ActionStatus.b));
        this.f = null;
        return zI;
    }

    public abstract void s(Object obj);
}

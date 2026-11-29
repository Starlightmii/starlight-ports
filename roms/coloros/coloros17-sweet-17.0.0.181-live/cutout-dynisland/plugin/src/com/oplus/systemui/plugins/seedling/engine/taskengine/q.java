package com.oplus.systemui.plugins.seedling.engine.taskengine;

import com.oplus.systemui.plugins.seedling.animatorscenes.C0753c;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class q extends r {
    public final SequenceTask$InterruptStrategy p;
    public final AtomicReference q;
    public p r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(String name, SequenceTask$InterruptStrategy interruptStrategy, int i) {
        super(name);
        interruptStrategy = (i & 2) != 0 ? SequenceTask$InterruptStrategy.b : interruptStrategy;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(interruptStrategy, "interruptStrategy");
        this.p = interruptStrategy;
        this.q = new AtomicReference();
        this.s = -1;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.k, com.oplus.systemui.plugins.seedling.engine.taskengine.c
    public final boolean j() {
        v(false);
        return super.j();
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.k
    public final InterruptResult q(Object obj) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.q) {
            objectRef.element = this.q.get();
            Unit unit = Unit.a;
        }
        com.heytap.log.core.bean.b.g("SequenceTask", new com.oplus.systemui.livealert.classic.origin.a(22, objectRef));
        T t = objectRef.element;
        return ((t instanceof i) && ((i) t).e()) ? ((k) ((i) objectRef.element)).p(obj) : InterruptResult.b;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.k
    public final boolean r() {
        v(true);
        return super.r();
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.k
    public final void s(Object obj) {
        ArrayList arrayList = this.o;
        if (arrayList.size() <= 0) {
            j();
        } else {
            this.r = new p(this, obj);
            w((h) arrayList.get(0), obj);
        }
    }

    public final void v(boolean z) {
        int iIndexOf;
        synchronized (this.q) {
            try {
                this.r = null;
                if (z) {
                    h hVar = (h) this.q.get();
                    iIndexOf = hVar != null ? this.o.indexOf(hVar) : this.s;
                } else {
                    iIndexOf = -1;
                }
                this.s = iIndexOf;
                this.q.set(null);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w(h hVar, Object obj) {
        synchronized (this.q) {
            if (this.k.get()) {
                SequenceTask$InterruptStrategy sequenceTask$InterruptStrategy = this.p;
                if (sequenceTask$InterruptStrategy != SequenceTask$InterruptStrategy.b) {
                    if (sequenceTask$InterruptStrategy == SequenceTask$InterruptStrategy.c && com.heytap.log.strategy.f.S(hVar)) {
                    }
                }
                com.heytap.log.core.bean.b.g("SequenceTask", new C0753c(15, this, hVar));
                r();
                return;
            }
            p pVar = this.r;
            if (pVar != null) {
                ((c) hVar).h(pVar);
            }
            this.q.set(hVar);
            hVar.b(obj);
        }
    }
}

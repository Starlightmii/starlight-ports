package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import com.oplus.systemui.plugins.seedling.animatorscenes.w0;
import com.oplus.systemui.plugins.seedling.engine.taskengine.ActionStatus;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o implements com.oplus.systemui.plugins.seedling.engine.taskengine.e {
    public final /* synthetic */ q b;

    public o(q qVar) {
        this.b = qVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.e
    public final void b(com.oplus.systemui.plugins.seedling.engine.taskengine.h action, ActionStatus source, ActionStatus target) {
        Object objA;
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar;
        Object objA2;
        com.oplus.systemui.plugins.seedling.engine.utils.d dVar2;
        Object objA3;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        com.oplus.systemui.plugins.seedling.engine.taskengine.c cVar = (com.oplus.systemui.plugins.seedling.engine.taskengine.c) action;
        if (cVar.l()) {
            cVar.n(this);
            q qVar = this.b;
            n nVar = (n) qVar.e.get();
            StateMachineListener$Action stateMachineListener$Action = nVar == null ? StateMachineListener$Action.b : StateMachineListener$Action.c;
            AtomicReference atomicReference = qVar.f;
            Object obj = atomicReference.get();
            Intrinsics.checkNotNull(obj);
            p pVar = (p) obj;
            boolean zAreEqual = Intrinsics.areEqual(pVar.a, cVar);
            r rVar = pVar.b;
            if (!zAreEqual) {
                throw new StateMachineException(rVar, qVar.f(), "curTask.action != StatusChangedListener.action", null);
            }
            qVar.g.set(null);
            atomicReference.set(null);
            qVar.e.set(null);
            qVar.h.set(false);
            if (qVar.m != null && nVar != null && !qVar.i.get() && (dVar2 = qVar.m) != null) {
                try {
                    dVar2.c(new w0(4, nVar, pVar));
                    objA3 = Unit.a;
                } catch (Throwable th) {
                    objA3 = kotlin.b.a(th);
                }
                Throwable thA = Result.a(objA3);
                if (thA != null) {
                    qVar.i(rVar, thA);
                }
            }
            if (qVar.n != null && nVar == null && !qVar.j.get() && (dVar = qVar.n) != null) {
                try {
                    dVar.c(new w0(5, qVar, pVar));
                    objA2 = Unit.a;
                } catch (Throwable th2) {
                    objA2 = kotlin.b.a(th2);
                }
                Throwable thA2 = Result.a(objA2);
                if (thA2 != null) {
                    qVar.i(rVar, thA2);
                }
            }
            com.oplus.systemui.plugins.seedling.engine.utils.d dVar3 = qVar.l;
            if (dVar3 != null) {
                w0 consumer = new w0(6, stateMachineListener$Action, pVar);
                Intrinsics.checkNotNullParameter(consumer, "consumer");
                try {
                    dVar3.c(consumer);
                    objA = Unit.a;
                } catch (Throwable th3) {
                    objA = kotlin.b.a(th3);
                }
                Throwable thA3 = Result.a(objA);
                if (thA3 != null) {
                    qVar.i(rVar, thA3);
                }
            }
        }
    }
}

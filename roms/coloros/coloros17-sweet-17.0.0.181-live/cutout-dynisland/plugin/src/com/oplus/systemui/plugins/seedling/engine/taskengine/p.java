package com.oplus.systemui.plugins.seedling.engine.taskengine;

import com.oplus.systemui.plugins.seedling.animatorscenes.C0753c;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class p implements e, com.oplus.systemui.plugins.seedling.engine.utils.b {
    public final Object b;
    public final /* synthetic */ q c;

    public p(q qVar, Object obj) {
        this.c = qVar;
        this.b = obj;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.utils.b
    public final int a() {
        return 99;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.e
    public final void b(h action, ActionStatus source, ActionStatus target) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        if (target != ActionStatus.e) {
            if (target == ActionStatus.d) {
                c cVar = (c) action;
                cVar.n(this);
                c(cVar);
                return;
            }
            return;
        }
        c cVar2 = (c) action;
        cVar2.n(this);
        q qVar = this.c;
        if (qVar.p == SequenceTask$InterruptStrategy.d) {
            c(cVar2);
        } else {
            qVar.r();
        }
    }

    public final void c(h hVar) {
        q qVar = this.c;
        if (qVar.k() == ActionStatus.c) {
            Ref.IntRef intRef = new Ref.IntRef();
            ArrayList arrayList = qVar.o;
            int iIndexOf = arrayList.indexOf(hVar) + 1;
            intRef.element = iIndexOf;
            if (iIndexOf >= arrayList.size()) {
                qVar.j();
                return;
            }
            boolean z = qVar.k.get();
            Object obj = this.b;
            if (z) {
                if (qVar.p == SequenceTask$InterruptStrategy.d) {
                    while (intRef.element < arrayList.size() && com.heytap.log.strategy.f.S((h) arrayList.get(intRef.element))) {
                        com.heytap.log.core.bean.b.g("SequenceTask", new C0753c(16, qVar, intRef));
                        intRef.element++;
                    }
                    if (intRef.element < arrayList.size()) {
                        qVar.w((h) arrayList.get(intRef.element), obj);
                        return;
                    } else {
                        qVar.j();
                        return;
                    }
                }
            }
            qVar.w((h) arrayList.get(intRef.element), obj);
        }
    }
}

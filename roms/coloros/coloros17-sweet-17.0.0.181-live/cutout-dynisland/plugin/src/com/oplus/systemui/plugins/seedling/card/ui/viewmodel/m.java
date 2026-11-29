package com.oplus.systemui.plugins.seedling.card.ui.viewmodel;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class m implements com.oplus.systemui.plugins.common.util.l {
    public final /* synthetic */ o a;

    public m(o oVar) {
        this.a = oVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.oplus.systemui.plugins.common.util.l
    public final void a(boolean z) {
        Object next;
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardRootViewModel", AbstractC0517rj.j("onScreenOn:", z), null, 8);
        if (z) {
            return;
        }
        o oVar = this.a;
        oVar.getClass();
        e eVar = com.oplus.systemui.plugins.seedling.state.q.i;
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardRootViewModel", "onDisplayChanged: truekeyguardOccluded" + eVar.D().c.f + "StateEventManager.getCurrentState()" + com.oplus.systemui.plugins.seedling.statemachine.i.b());
        boolean zAreEqual = Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "INSTANT_CARD_STATE");
        int i = 0;
        h hVar = oVar.c;
        if (zAreEqual) {
            if (oVar.o(oVar.h, false)) {
                com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_DISPLAY_OFF", new n(oVar, hVar.e, false), null));
                return;
            }
            return;
        }
        if (eVar.D().c.b) {
            return;
        }
        Iterator it = hVar.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String serviceId = ((com.oplus.systemui.plugins.seedling.card.data.model.a) next).x;
            InterfaceC0206ge interfaceC0206ge = com.oplus.systemui.plugins.seedling.util.c.a;
            Intrinsics.checkNotNullParameter(serviceId, "serviceId");
            String[] strArr = (String[]) com.oplus.systemui.plugins.seedling.util.c.a.getValue();
            if (strArr != null && F2.Q(strArr, serviceId)) {
                break;
            }
        }
        boolean z2 = next != null;
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "hasCallService:" + z2 + " currentState:" + hVar.g, null, 8);
        if (Intrinsics.areEqual(hVar.g, "CARD_STATE_AUTO") && z2) {
            return;
        }
        ?? r12 = hVar.e;
        ArrayList arrayList = new ArrayList();
        for (Object obj : r12) {
            if (((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).k.h() == 2) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                H6.V();
                throw null;
            }
            ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).k.g(i2 == arrayList.size() - 1);
            i2 = i4;
        }
        com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_DISPLAY_OFF", new n(oVar, hVar.e, false), null));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj3 = arrayList.get(i);
            i++;
            ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj3).k.c();
        }
    }

    @Override // com.oplus.systemui.plugins.common.util.l
    public final void b(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardRootViewModel", AbstractC0517rj.j("isPowerSaveMode:", z), null, 8);
        com.oplus.systemui.plugins.seedling.state.q qVarD = com.oplus.systemui.plugins.seedling.state.q.i.D();
        com.oplus.systemui.plugins.common.util.o.d("Base", "SysUiStateHelper", AbstractC0517rj.j("updateSaveMode saveMode: ", z), null, 8);
        com.oplus.systemui.plugins.seedling.state.n nVar = qVarD.b;
        if (z != nVar.b) {
            nVar.b = z;
            Iterator it = qVarD.e.iterator();
            while (it.hasNext()) {
                ((com.oplus.systemui.plugins.seedling.state.f) it.next()).f();
            }
        }
    }
}

package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import android.animation.Animator;

/* JADX INFO: loaded from: classes.dex */
public final class m implements com.oplus.systemui.plugins.seedling.statemachine.event.a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void a() {
        switch (this.a) {
            case 0:
                u.e((u) this.b, false, "event refused");
                break;
            case 1:
                com.oplus.systemui.plugins.seedling.capsule.data.model.c cVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.c) this.b;
                StringBuilder sb = new StringBuilder("postEvent EVENT_CAPSULE_WIDTH_CHANGE refused! animator=");
                Animator animator = cVar.c;
                sb.append(animator);
                com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleViewModel", sb.toString());
                if (animator != null) {
                    animator.setDuration(0L);
                    animator.start();
                }
                break;
            case 2:
                com.oplus.systemui.plugins.seedling.card.ui.viewmodel.l lVar = ((com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h) this.b).m;
                if (lVar != null) {
                    lVar.a(true);
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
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
    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void b() {
        switch (this.a) {
            case 0:
                u.e((u) this.b, false, "event accepted");
                break;
            case 1:
                break;
            case 2:
                com.oplus.systemui.plugins.seedling.card.ui.viewmodel.l lVar = ((com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h) this.b).m;
                if (lVar != null) {
                    lVar.a(true);
                }
                break;
            case 3:
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardRootViewModel", "close instant service when notification on", null, 8);
                com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o oVar = (com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o) this.b;
                ?? r0 = oVar.h;
                if (r0 != 0) {
                    oVar.d.f(r0, true);
                }
                break;
            default:
                ((com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s) this.b).e = null;
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void onStart() {
        switch (this.a) {
            case 0:
                com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
                if (!com.oplus.systemui.plugins.seedling.statemachine.i.b.b()) {
                    u.e((u) this.b, true, "event start");
                }
                break;
        }
    }
}

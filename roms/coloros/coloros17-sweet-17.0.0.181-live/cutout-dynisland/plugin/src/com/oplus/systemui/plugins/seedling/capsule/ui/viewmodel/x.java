package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class x implements com.oplus.systemui.plugins.seedling.statemachine.event.a {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.capsule.ui.model.f b;
    public final /* synthetic */ com.oplus.systemui.plugins.seedling.capsule.ui.model.f c;
    public final /* synthetic */ int d;
    public final /* synthetic */ u e;

    public x(C c, com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar, com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar2, int i) {
        this.e = c;
        this.b = fVar;
        this.c = fVar2;
        this.d = i;
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void a() {
        switch (this.a) {
            case 0:
                com.oplus.systemui.plugins.common.util.o.d("Capsule", "CapsuleContainerViewModel", "EVENT_DATA_CAPSULE refused", null, 8);
                boolean zAreEqual = Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "CAPSULE_STATE");
                com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar = this.b;
                com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar2 = this.c;
                z zVar = (z) this.e;
                if (!zAreEqual) {
                    super/*com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u*/.D(fVar2, fVar, this.d);
                } else {
                    com.oplus.systemui.plugins.common.util.o.d("Capsule", "CapsuleContainerViewModel", "pending uiStateChange", null, 8);
                    zVar.J = fVar2;
                    zVar.K = fVar;
                }
                break;
            default:
                com.oplus.systemui.plugins.common.util.o.d("Capsule", "LockCpContainerViewModel", "EVENT_DATA_CAPSULE refused", null, 8);
                super/*com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u*/.D(this.b, this.c, this.d);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void b() {
        switch (this.a) {
            case 0:
                ContentState contentState = this.b.c;
                ContentState contentState2 = ContentState.d;
                z zVar = (z) this.e;
                if (contentState == contentState2) {
                    zVar.I();
                } else if (contentState == ContentState.b) {
                    zVar.s.u();
                }
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.event.a
    public final void onStart() {
        int i = this.a;
    }

    public x(int i, com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar, com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar2, z zVar) {
        this.b = fVar;
        this.e = zVar;
        this.c = fVar2;
        this.d = i;
    }
}

package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.engine.taskengine.SequenceTask$InterruptStrategy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0771l extends C0 {
    public final /* synthetic */ int i;
    public final AnimatorSceneType j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0771l(Context context, int i) {
        super(context);
        this.i = i;
        switch (i) {
            case 1:
                Intrinsics.checkNotNullParameter(context, "context");
                super(context);
                this.j = AnimatorSceneType.NONE;
                break;
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                this.j = AnimatorSceneType.NONE;
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0, com.oplus.systemui.plugins.seedling.statemachine.animation.c
    public /* bridge */ /* synthetic */ com.oplus.systemui.plugins.seedling.engine.taskengine.h a(com.oplus.systemui.plugins.seedling.statemachine.event.b bVar) {
        switch (this.i) {
            case 0:
                return a(bVar);
            default:
                return super.a(bVar);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    /* JADX INFO: renamed from: b */
    public com.oplus.systemui.plugins.seedling.engine.taskengine.q a(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext) {
        switch (this.i) {
            case 0:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                return new com.oplus.systemui.plugins.seedling.engine.taskengine.q(getName(), SequenceTask$InterruptStrategy.d, 4);
            default:
                return super.a(seedlingContext);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        switch (this.i) {
            case 0:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
            default:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "InstantCardNoneSceneBuilder", "none scene without anim.");
                return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h("InstantCardNoneSceneBuilder", true);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        switch (this.i) {
            case 0:
                break;
        }
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        switch (this.i) {
        }
        return 0;
    }
}

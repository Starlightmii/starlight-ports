package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0912p implements Ra {
    public final /* synthetic */ Ra b;

    public C0912p(Ra ra) {
        this.b = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        MPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1 mPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1;
        if (continuation instanceof MPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1) {
            mPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1 = (MPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1) continuation;
            int i = mPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                mPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1.label = i - Integer.MIN_VALUE;
            } else {
                mPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1 = new MPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1(this, continuation);
            }
        } else {
            mPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1 = new MPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1(this, continuation);
        }
        Object obj2 = mPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = mPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            C0896h c0896h = (C0896h) obj;
            com.oplus.systemui.plugins.shared.data.media.model.u uVar = c0896h != null ? c0896h.d : null;
            if (uVar != null) {
                mPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1.label = 1;
                if (this.b.a(uVar, mPImmersiveSectionViewModel$special$$inlined$mapNotNull$1$2$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj2);
        }
        return Unit.a;
    }
}

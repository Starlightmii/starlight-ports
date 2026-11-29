package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Ra {
    public final /* synthetic */ Ra b;

    public t(Ra ra) {
        this.b = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        CapsulePageViewModel$special$$inlined$mapNotNull$1$2$1 capsulePageViewModel$special$$inlined$mapNotNull$1$2$1;
        if (continuation instanceof CapsulePageViewModel$special$$inlined$mapNotNull$1$2$1) {
            capsulePageViewModel$special$$inlined$mapNotNull$1$2$1 = (CapsulePageViewModel$special$$inlined$mapNotNull$1$2$1) continuation;
            int i = capsulePageViewModel$special$$inlined$mapNotNull$1$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                capsulePageViewModel$special$$inlined$mapNotNull$1$2$1.label = i - Integer.MIN_VALUE;
            } else {
                capsulePageViewModel$special$$inlined$mapNotNull$1$2$1 = new CapsulePageViewModel$special$$inlined$mapNotNull$1$2$1(this, continuation);
            }
        } else {
            capsulePageViewModel$special$$inlined$mapNotNull$1$2$1 = new CapsulePageViewModel$special$$inlined$mapNotNull$1$2$1(this, continuation);
        }
        Object obj2 = capsulePageViewModel$special$$inlined$mapNotNull$1$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = capsulePageViewModel$special$$inlined$mapNotNull$1$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            com.oplus.systemui.plugins.shared.data.model.b bVar = (com.oplus.systemui.plugins.shared.data.model.b) obj;
            if (bVar != null) {
                capsulePageViewModel$special$$inlined$mapNotNull$1$2$1.label = 1;
                if (this.b.a(bVar, capsulePageViewModel$special$$inlined$mapNotNull$1$2$1) == coroutine_suspended) {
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

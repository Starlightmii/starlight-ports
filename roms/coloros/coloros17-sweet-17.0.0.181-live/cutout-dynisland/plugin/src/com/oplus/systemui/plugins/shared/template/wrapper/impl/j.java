package com.oplus.systemui.plugins.shared.template.wrapper.impl;

import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.data.model.LiveAlertCapsuleStyle;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Ra {
    public final /* synthetic */ Ra b;
    public final /* synthetic */ k c;

    public j(Ra ra, k kVar) {
        this.b = ra;
        this.c = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        NormalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1 normalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1;
        List listB;
        if (continuation instanceof NormalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1) {
            normalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1 = (NormalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1) continuation;
            int i = normalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                normalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1.label = i - Integer.MIN_VALUE;
            } else {
                normalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1 = new NormalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1(this, continuation);
            }
        } else {
            normalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1 = new NormalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1(this, continuation);
        }
        Object obj2 = normalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = normalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            com.oplus.systemui.plugins.shared.data.model.c cVarA = ((com.oplus.systemui.plugins.shared.data.model.g) obj).a(LiveAlertCapsuleStyle.class, this.c.d);
            com.oplus.systemui.plugins.shared.data.model.b bVar = (cVarA == null || (listB = cVarA.b()) == null) ? null : (com.oplus.systemui.plugins.shared.data.model.b) L6.d0(listB, 0);
            if (bVar != null) {
                normalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1.label = 1;
                if (this.b.a(bVar, normalCapsuleWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1) == coroutine_suspended) {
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

package com.oplus.systemui.plugins.shared.template.wrapper.impl;

import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.data.model.LiveAlertMiniCardStyle;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Ra {
    public final /* synthetic */ Ra b;
    public final /* synthetic */ h c;

    public g(Ra ra, h hVar) {
        this.b = ra;
        this.c = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        MiniCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1 miniCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1;
        List listB;
        if (continuation instanceof MiniCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1) {
            miniCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1 = (MiniCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1) continuation;
            int i = miniCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                miniCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1.label = i - Integer.MIN_VALUE;
            } else {
                miniCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1 = new MiniCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1(this, continuation);
            }
        } else {
            miniCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1 = new MiniCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1(this, continuation);
        }
        Object obj2 = miniCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = miniCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            com.oplus.systemui.plugins.shared.data.model.c cVarA = ((com.oplus.systemui.plugins.shared.data.model.g) obj).a(LiveAlertMiniCardStyle.class, this.c.d);
            com.oplus.systemui.plugins.shared.data.model.b bVar = (cVarA == null || (listB = cVarA.b()) == null) ? null : (com.oplus.systemui.plugins.shared.data.model.b) L6.d0(listB, 0);
            if (bVar != null) {
                miniCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1.label = 1;
                if (this.b.a(bVar, miniCardWrapper$createPageViewModel$$inlined$mapNotNull$1$2$1) == coroutine_suspended) {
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

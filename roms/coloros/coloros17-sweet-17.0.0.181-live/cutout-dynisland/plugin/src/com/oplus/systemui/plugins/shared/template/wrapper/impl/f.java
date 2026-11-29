package com.oplus.systemui.plugins.shared.template.wrapper.impl;

import com.oplus.systemui.plugins.r8.Ra;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Ra {
    public final /* synthetic */ Ra b;

    public f(Ra ra) {
        this.b = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        MiniCardWrapper$createPageViewModel$$inlined$map$1$2$1 miniCardWrapper$createPageViewModel$$inlined$map$1$2$1;
        if (continuation instanceof MiniCardWrapper$createPageViewModel$$inlined$map$1$2$1) {
            miniCardWrapper$createPageViewModel$$inlined$map$1$2$1 = (MiniCardWrapper$createPageViewModel$$inlined$map$1$2$1) continuation;
            int i = miniCardWrapper$createPageViewModel$$inlined$map$1$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                miniCardWrapper$createPageViewModel$$inlined$map$1$2$1.label = i - Integer.MIN_VALUE;
            } else {
                miniCardWrapper$createPageViewModel$$inlined$map$1$2$1 = new MiniCardWrapper$createPageViewModel$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            miniCardWrapper$createPageViewModel$$inlined$map$1$2$1 = new MiniCardWrapper$createPageViewModel$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = miniCardWrapper$createPageViewModel$$inlined$map$1$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = miniCardWrapper$createPageViewModel$$inlined$map$1$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            LinkedHashMap linkedHashMap = ((com.oplus.systemui.plugins.shared.data.model.g) obj).b;
            miniCardWrapper$createPageViewModel$$inlined$map$1$2$1.label = 1;
            if (this.b.a(linkedHashMap, miniCardWrapper$createPageViewModel$$inlined$map$1$2$1) == coroutine_suspended) {
                return coroutine_suspended;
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

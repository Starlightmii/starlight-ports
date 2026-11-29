package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements Ra {
    public final /* synthetic */ Ra b;

    public z(Ra ra) {
        this.b = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        MultiCardPageViewModel$special$$inlined$map$3$2$1 multiCardPageViewModel$special$$inlined$map$3$2$1;
        if (continuation instanceof MultiCardPageViewModel$special$$inlined$map$3$2$1) {
            multiCardPageViewModel$special$$inlined$map$3$2$1 = (MultiCardPageViewModel$special$$inlined$map$3$2$1) continuation;
            int i = multiCardPageViewModel$special$$inlined$map$3$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                multiCardPageViewModel$special$$inlined$map$3$2$1.label = i - Integer.MIN_VALUE;
            } else {
                multiCardPageViewModel$special$$inlined$map$3$2$1 = new MultiCardPageViewModel$special$$inlined$map$3$2$1(this, continuation);
            }
        } else {
            multiCardPageViewModel$special$$inlined$map$3$2$1 = new MultiCardPageViewModel$special$$inlined$map$3$2$1(this, continuation);
        }
        Object obj2 = multiCardPageViewModel$special$$inlined$map$3$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = multiCardPageViewModel$special$$inlined$map$3$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            Integer numBoxInt = Boxing.boxInt(((com.oplus.systemui.plugins.shared.data.model.b) ((com.oplus.systemui.plugins.shared.data.model.c) obj).b().get(0)).b);
            multiCardPageViewModel$special$$inlined$map$3$2$1.label = 1;
            if (this.b.a(numBoxInt, multiCardPageViewModel$special$$inlined$map$3$2$1) == coroutine_suspended) {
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

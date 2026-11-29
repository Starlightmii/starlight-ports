package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes2.dex */
public final class y implements Ra {
    public final /* synthetic */ Ra b;

    public y(Ra ra) {
        this.b = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        MultiCardPageViewModel$special$$inlined$map$2$2$1 multiCardPageViewModel$special$$inlined$map$2$2$1;
        if (continuation instanceof MultiCardPageViewModel$special$$inlined$map$2$2$1) {
            multiCardPageViewModel$special$$inlined$map$2$2$1 = (MultiCardPageViewModel$special$$inlined$map$2$2$1) continuation;
            int i = multiCardPageViewModel$special$$inlined$map$2$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                multiCardPageViewModel$special$$inlined$map$2$2$1.label = i - Integer.MIN_VALUE;
            } else {
                multiCardPageViewModel$special$$inlined$map$2$2$1 = new MultiCardPageViewModel$special$$inlined$map$2$2$1(this, continuation);
            }
        } else {
            multiCardPageViewModel$special$$inlined$map$2$2$1 = new MultiCardPageViewModel$special$$inlined$map$2$2$1(this, continuation);
        }
        Object obj2 = multiCardPageViewModel$special$$inlined$map$2$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = multiCardPageViewModel$special$$inlined$map$2$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            InterfaceC0856l interfaceC0856lD = ((com.oplus.systemui.plugins.shared.data.model.c) obj).d();
            multiCardPageViewModel$special$$inlined$map$2$2$1.label = 1;
            if (this.b.a(interfaceC0856lD, multiCardPageViewModel$special$$inlined$map$2$2$1) == coroutine_suspended) {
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

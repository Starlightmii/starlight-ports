package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Ra {
    public final /* synthetic */ Ra b;
    public final /* synthetic */ int c;

    public w(Ra ra, int i) {
        this.b = ra;
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        MultiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1 multiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1;
        if (continuation instanceof MultiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1) {
            multiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1 = (MultiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1) continuation;
            int i = multiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                multiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1.label = i - Integer.MIN_VALUE;
            } else {
                multiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1 = new MultiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            multiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1 = new MultiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = multiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = multiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            Object obj3 = ((com.oplus.systemui.plugins.shared.data.model.c) obj).b().get(this.c);
            multiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1.label = 1;
            if (this.b.a(obj3, multiCardPageViewModel$getSingleCardViewModel$$inlined$map$1$2$1) == coroutine_suspended) {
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

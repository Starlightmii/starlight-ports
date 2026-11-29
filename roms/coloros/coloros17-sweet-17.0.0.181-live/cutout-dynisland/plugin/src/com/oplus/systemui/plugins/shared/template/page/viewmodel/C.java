package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class C implements Ra {
    public final /* synthetic */ Ra b;
    public final /* synthetic */ String c;

    public C(Ra ra, String str) {
        this.b = ra;
        this.c = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        SingleCardPageViewModel$getSectionViewModel$$inlined$map$1$2$1 singleCardPageViewModel$getSectionViewModel$$inlined$map$1$2$1;
        if (continuation instanceof SingleCardPageViewModel$getSectionViewModel$$inlined$map$1$2$1) {
            singleCardPageViewModel$getSectionViewModel$$inlined$map$1$2$1 = (SingleCardPageViewModel$getSectionViewModel$$inlined$map$1$2$1) continuation;
            int i = singleCardPageViewModel$getSectionViewModel$$inlined$map$1$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                singleCardPageViewModel$getSectionViewModel$$inlined$map$1$2$1.label = i - Integer.MIN_VALUE;
            } else {
                singleCardPageViewModel$getSectionViewModel$$inlined$map$1$2$1 = new SingleCardPageViewModel$getSectionViewModel$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            singleCardPageViewModel$getSectionViewModel$$inlined$map$1$2$1 = new SingleCardPageViewModel$getSectionViewModel$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = singleCardPageViewModel$getSectionViewModel$$inlined$map$1$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = singleCardPageViewModel$getSectionViewModel$$inlined$map$1$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            Object obj3 = ((com.oplus.systemui.plugins.shared.data.model.b) obj).f.get(this.c);
            singleCardPageViewModel$getSectionViewModel$$inlined$map$1$2$1.label = 1;
            if (this.b.a(obj3, singleCardPageViewModel$getSectionViewModel$$inlined$map$1$2$1) == coroutine_suspended) {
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

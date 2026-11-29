package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.oplus.systemui.plugins.r8.Ra;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes.dex */
public final class H implements Ra {
    public final /* synthetic */ Ra b;
    public final /* synthetic */ Q c;

    public H(Ra ra, Q q) {
        this.b = ra;
        this.c = q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        SingleCardPageViewModel$special$$inlined$map$12$2$1 singleCardPageViewModel$special$$inlined$map$12$2$1;
        if (continuation instanceof SingleCardPageViewModel$special$$inlined$map$12$2$1) {
            singleCardPageViewModel$special$$inlined$map$12$2$1 = (SingleCardPageViewModel$special$$inlined$map$12$2$1) continuation;
            int i = singleCardPageViewModel$special$$inlined$map$12$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                singleCardPageViewModel$special$$inlined$map$12$2$1.label = i - Integer.MIN_VALUE;
            } else {
                singleCardPageViewModel$special$$inlined$map$12$2$1 = new SingleCardPageViewModel$special$$inlined$map$12$2$1(this, continuation);
            }
        } else {
            singleCardPageViewModel$special$$inlined$map$12$2$1 = new SingleCardPageViewModel$special$$inlined$map$12$2$1(this, continuation);
        }
        Object obj2 = singleCardPageViewModel$special$$inlined$map$12$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = singleCardPageViewModel$special$$inlined$map$12$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            List listQ = this.c.q(((com.oplus.systemui.plugins.shared.data.model.b) obj).i);
            singleCardPageViewModel$special$$inlined$map$12$2$1.label = 1;
            if (this.b.a(listQ, singleCardPageViewModel$special$$inlined$map$12$2$1) == coroutine_suspended) {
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

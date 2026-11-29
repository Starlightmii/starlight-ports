package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.viewmodel.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0868d implements Ra {
    public final /* synthetic */ Ra b;

    public C0868d(Ra ra) {
        this.b = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        BasePageViewModel$special$$inlined$map$3$2$1 basePageViewModel$special$$inlined$map$3$2$1;
        if (continuation instanceof BasePageViewModel$special$$inlined$map$3$2$1) {
            basePageViewModel$special$$inlined$map$3$2$1 = (BasePageViewModel$special$$inlined$map$3$2$1) continuation;
            int i = basePageViewModel$special$$inlined$map$3$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                basePageViewModel$special$$inlined$map$3$2$1.label = i - Integer.MIN_VALUE;
            } else {
                basePageViewModel$special$$inlined$map$3$2$1 = new BasePageViewModel$special$$inlined$map$3$2$1(this, continuation);
            }
        } else {
            basePageViewModel$special$$inlined$map$3$2$1 = new BasePageViewModel$special$$inlined$map$3$2$1(this, continuation);
        }
        Object obj2 = basePageViewModel$special$$inlined$map$3$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = basePageViewModel$special$$inlined$map$3$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            com.oplus.systemui.plugins.shared.data.model.h hVar = (com.oplus.systemui.plugins.shared.data.model.h) obj;
            Boolean boolBoxBoolean = Boxing.boxBoolean(hVar.g && !hVar.i && hVar.y);
            basePageViewModel$special$$inlined$map$3$2$1.label = 1;
            if (this.b.a(boolBoxBoolean, basePageViewModel$special$$inlined$map$3$2$1) == coroutine_suspended) {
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

package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: loaded from: classes2.dex */
public final class C0 implements Ra {
    public final /* synthetic */ Ra b;

    public C0(Ra ra) {
        this.b = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        MPSectionViewModel$special$$inlined$map$44$2$1 mPSectionViewModel$special$$inlined$map$44$2$1;
        if (continuation instanceof MPSectionViewModel$special$$inlined$map$44$2$1) {
            mPSectionViewModel$special$$inlined$map$44$2$1 = (MPSectionViewModel$special$$inlined$map$44$2$1) continuation;
            int i = mPSectionViewModel$special$$inlined$map$44$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                mPSectionViewModel$special$$inlined$map$44$2$1.label = i - Integer.MIN_VALUE;
            } else {
                mPSectionViewModel$special$$inlined$map$44$2$1 = new MPSectionViewModel$special$$inlined$map$44$2$1(this, continuation);
            }
        } else {
            mPSectionViewModel$special$$inlined$map$44$2$1 = new MPSectionViewModel$special$$inlined$map$44$2$1(this, continuation);
        }
        Object obj2 = mPSectionViewModel$special$$inlined$map$44$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = mPSectionViewModel$special$$inlined$map$44$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            com.oplus.systemui.plugins.shared.data.media.model.t tVar = (com.oplus.systemui.plugins.shared.data.media.model.t) obj;
            Boolean boolBoxBoolean = Boxing.boxBoolean(tVar != null ? tVar.q : false);
            mPSectionViewModel$special$$inlined$map$44$2$1.label = 1;
            if (this.b.a(boolBoxBoolean, mPSectionViewModel$special$$inlined$map$44$2$1) == coroutine_suspended) {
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

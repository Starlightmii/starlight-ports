package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0915q0 implements Ra {
    public final /* synthetic */ Ra b;

    public C0915q0(Ra ra) {
        this.b = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        MPSectionViewModel$special$$inlined$map$33$2$1 mPSectionViewModel$special$$inlined$map$33$2$1;
        if (continuation instanceof MPSectionViewModel$special$$inlined$map$33$2$1) {
            mPSectionViewModel$special$$inlined$map$33$2$1 = (MPSectionViewModel$special$$inlined$map$33$2$1) continuation;
            int i = mPSectionViewModel$special$$inlined$map$33$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                mPSectionViewModel$special$$inlined$map$33$2$1.label = i - Integer.MIN_VALUE;
            } else {
                mPSectionViewModel$special$$inlined$map$33$2$1 = new MPSectionViewModel$special$$inlined$map$33$2$1(this, continuation);
            }
        } else {
            mPSectionViewModel$special$$inlined$map$33$2$1 = new MPSectionViewModel$special$$inlined$map$33$2$1(this, continuation);
        }
        Object obj2 = mPSectionViewModel$special$$inlined$map$33$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = mPSectionViewModel$special$$inlined$map$33$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            com.oplus.systemui.plugins.shared.data.media.model.k kVar = (com.oplus.systemui.plugins.shared.data.media.model.k) obj;
            Integer numBoxInt = Boxing.boxInt(kVar != null ? kVar.b : 0);
            mPSectionViewModel$special$$inlined$map$33$2$1.label = 1;
            if (this.b.a(numBoxInt, mPSectionViewModel$special$$inlined$map$33$2$1) == coroutine_suspended) {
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

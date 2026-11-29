package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.data.media.model.C0844a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0916r0 implements Ra {
    public final /* synthetic */ Ra b;

    public C0916r0(Ra ra) {
        this.b = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        MPSectionViewModel$special$$inlined$map$34$2$1 mPSectionViewModel$special$$inlined$map$34$2$1;
        com.oplus.systemui.plugins.shared.data.media.model.A a;
        com.oplus.systemui.plugins.shared.data.media.model.b bVar;
        if (continuation instanceof MPSectionViewModel$special$$inlined$map$34$2$1) {
            mPSectionViewModel$special$$inlined$map$34$2$1 = (MPSectionViewModel$special$$inlined$map$34$2$1) continuation;
            int i = mPSectionViewModel$special$$inlined$map$34$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                mPSectionViewModel$special$$inlined$map$34$2$1.label = i - Integer.MIN_VALUE;
            } else {
                mPSectionViewModel$special$$inlined$map$34$2$1 = new MPSectionViewModel$special$$inlined$map$34$2$1(this, continuation);
            }
        } else {
            mPSectionViewModel$special$$inlined$map$34$2$1 = new MPSectionViewModel$special$$inlined$map$34$2$1(this, continuation);
        }
        Object obj2 = mPSectionViewModel$special$$inlined$map$34$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = mPSectionViewModel$special$$inlined$map$34$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            com.oplus.systemui.plugins.shared.data.media.model.y yVar = (com.oplus.systemui.plugins.shared.data.media.model.y) obj;
            C0844a c0844a = (yVar == null || (a = yVar.a) == null || (bVar = a.e) == null) ? new C0844a(0, 0, 0, 0, 0, 0, 0) : bVar.b;
            mPSectionViewModel$special$$inlined$map$34$2$1.label = 1;
            if (this.b.a(c0844a, mPSectionViewModel$special$$inlined$map$34$2$1) == coroutine_suspended) {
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

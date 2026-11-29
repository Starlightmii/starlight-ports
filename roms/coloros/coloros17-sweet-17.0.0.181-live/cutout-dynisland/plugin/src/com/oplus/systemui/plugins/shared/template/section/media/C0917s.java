package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.data.media.model.C0844a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0917s implements Ra {
    public final /* synthetic */ Ra b;

    public C0917s(Ra ra) {
        this.b = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        MPMiniSectionViewModel$special$$inlined$map$10$2$1 mPMiniSectionViewModel$special$$inlined$map$10$2$1;
        if (continuation instanceof MPMiniSectionViewModel$special$$inlined$map$10$2$1) {
            mPMiniSectionViewModel$special$$inlined$map$10$2$1 = (MPMiniSectionViewModel$special$$inlined$map$10$2$1) continuation;
            int i = mPMiniSectionViewModel$special$$inlined$map$10$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                mPMiniSectionViewModel$special$$inlined$map$10$2$1.label = i - Integer.MIN_VALUE;
            } else {
                mPMiniSectionViewModel$special$$inlined$map$10$2$1 = new MPMiniSectionViewModel$special$$inlined$map$10$2$1(this, continuation);
            }
        } else {
            mPMiniSectionViewModel$special$$inlined$map$10$2$1 = new MPMiniSectionViewModel$special$$inlined$map$10$2$1(this, continuation);
        }
        Object obj2 = mPMiniSectionViewModel$special$$inlined$map$10$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = mPMiniSectionViewModel$special$$inlined$map$10$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            com.oplus.systemui.plugins.shared.data.media.model.x xVar = (com.oplus.systemui.plugins.shared.data.media.model.x) obj;
            C0844a c0844a = xVar != null ? xVar.i : new C0844a(0, 0, 0, 0, 0, 0, 0);
            mPMiniSectionViewModel$special$$inlined$map$10$2$1.label = 1;
            if (this.b.a(c0844a, mPMiniSectionViewModel$special$$inlined$map$10$2$1) == coroutine_suspended) {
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

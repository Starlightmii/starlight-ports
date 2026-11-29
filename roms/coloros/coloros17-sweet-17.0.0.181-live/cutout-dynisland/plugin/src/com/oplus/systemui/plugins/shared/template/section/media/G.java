package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.Ra;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: loaded from: classes.dex */
public final class G implements Ra {
    public final /* synthetic */ Ra b;

    public G(Ra ra) {
        this.b = ra;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        MPMultiCardSectionViewModel$special$$inlined$map$1$2$1 mPMultiCardSectionViewModel$special$$inlined$map$1$2$1;
        if (continuation instanceof MPMultiCardSectionViewModel$special$$inlined$map$1$2$1) {
            mPMultiCardSectionViewModel$special$$inlined$map$1$2$1 = (MPMultiCardSectionViewModel$special$$inlined$map$1$2$1) continuation;
            int i = mPMultiCardSectionViewModel$special$$inlined$map$1$2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                mPMultiCardSectionViewModel$special$$inlined$map$1$2$1.label = i - Integer.MIN_VALUE;
            } else {
                mPMultiCardSectionViewModel$special$$inlined$map$1$2$1 = new MPMultiCardSectionViewModel$special$$inlined$map$1$2$1(this, continuation);
            }
        } else {
            mPMultiCardSectionViewModel$special$$inlined$map$1$2$1 = new MPMultiCardSectionViewModel$special$$inlined$map$1$2$1(this, continuation);
        }
        Object obj2 = mPMultiCardSectionViewModel$special$$inlined$map$1$2$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = mPMultiCardSectionViewModel$special$$inlined$map$1$2$1.label;
        if (i2 == 0) {
            kotlin.b.b(obj2);
            com.oplus.systemui.plugins.shared.data.media.model.k kVar = (com.oplus.systemui.plugins.shared.data.media.model.k) obj;
            ArrayList arrayList = new ArrayList();
            if (kVar != null) {
                arrayList.add(kVar);
                ArrayList arrayList2 = kVar.d;
                if (arrayList2 != null) {
                    Boxing.boxBoolean(arrayList.addAll(arrayList2));
                }
            }
            mPMultiCardSectionViewModel$special$$inlined$map$1$2$1.label = 1;
            if (this.b.a(arrayList, mPMultiCardSectionViewModel$special$$inlined$map$1$2$1) == coroutine_suspended) {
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

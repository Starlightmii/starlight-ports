package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPImmersiveSectionViewModel$mediaModelBlockModelFlow$1", f = "MPImmersiveSectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MPImmersiveSectionViewModel$mediaModelBlockModelFlow$1 extends SuspendLambda implements Function3<com.oplus.systemui.plugins.shared.data.media.model.l, com.oplus.systemui.plugins.shared.data.model.h, Continuation<? super C0896h>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(com.oplus.systemui.plugins.shared.data.media.model.l lVar, com.oplus.systemui.plugins.shared.data.model.h hVar, Continuation<? super C0896h> continuation) {
        MPImmersiveSectionViewModel$mediaModelBlockModelFlow$1 mPImmersiveSectionViewModel$mediaModelBlockModelFlow$1 = new MPImmersiveSectionViewModel$mediaModelBlockModelFlow$1(3, continuation);
        mPImmersiveSectionViewModel$mediaModelBlockModelFlow$1.L$0 = lVar;
        mPImmersiveSectionViewModel$mediaModelBlockModelFlow$1.L$1 = hVar;
        return mPImmersiveSectionViewModel$mediaModelBlockModelFlow$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        com.oplus.systemui.plugins.shared.data.media.model.l lVar = (com.oplus.systemui.plugins.shared.data.media.model.l) this.L$0;
        com.oplus.systemui.plugins.shared.data.model.h hVar = (com.oplus.systemui.plugins.shared.data.model.h) this.L$1;
        ArrayList arrayList = new ArrayList();
        if ((lVar != null ? lVar.b : null) != null) {
            arrayList.add(lVar.b);
            ArrayList arrayList2 = lVar.b.d;
            if (arrayList2 != null) {
                Boxing.boxBoolean(arrayList.addAll(arrayList2));
            }
        }
        ArrayList arrayList3 = new ArrayList(I6.W(arrayList));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            String str = ((com.oplus.systemui.plugins.shared.data.media.model.k) obj2).c.a.m;
            if (str == null) {
                str = "";
            }
            arrayList3.add(str);
        }
        int i2 = hVar.u;
        com.oplus.systemui.plugins.shared.data.media.model.k kVar = (com.oplus.systemui.plugins.shared.data.media.model.k) L6.d0(arrayList, i2);
        return new C0896h(arrayList3, i2, hVar.f, kVar != null ? kVar.c : null);
    }
}

package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.oplus.systemui.plugins.r8.I6;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.viewmodel.SingleCardPageViewModel$effectiveMultiLight$1", f = "SingleCardPageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SingleCardPageViewModel$effectiveMultiLight$1 extends SuspendLambda implements Function5<List<? extends com.oplus.systemui.plugins.shared.template.component.model.F>, Map<String, ? extends Boolean>, Boolean, Boolean, Continuation<? super List<? extends com.oplus.systemui.plugins.shared.template.component.model.F>>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(List<? extends com.oplus.systemui.plugins.shared.template.component.model.F> list, Map<String, ? extends Boolean> map, Boolean bool, Boolean bool2, Continuation<? super List<? extends com.oplus.systemui.plugins.shared.template.component.model.F>> continuation) {
        boolean zBooleanValue = bool.booleanValue();
        boolean zBooleanValue2 = bool2.booleanValue();
        SingleCardPageViewModel$effectiveMultiLight$1 singleCardPageViewModel$effectiveMultiLight$1 = new SingleCardPageViewModel$effectiveMultiLight$1(5, continuation);
        singleCardPageViewModel$effectiveMultiLight$1.L$0 = list;
        singleCardPageViewModel$effectiveMultiLight$1.L$1 = map;
        singleCardPageViewModel$effectiveMultiLight$1.Z$0 = zBooleanValue;
        singleCardPageViewModel$effectiveMultiLight$1.Z$1 = zBooleanValue2;
        return singleCardPageViewModel$effectiveMultiLight$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        boolean zAreEqual;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        List<com.oplus.systemui.plugins.shared.template.component.model.F> list = (List) this.L$0;
        Map map = (Map) this.L$1;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        ArrayList arrayList = new ArrayList(I6.W(list));
        for (com.oplus.systemui.plugins.shared.template.component.model.F fB : list) {
            String str = fB.i;
            if (!StringsKt.isBlank(str) && (((i = fB.b) == 0 || i == 3) && fB.f != (zAreEqual = Intrinsics.areEqual(map.get(str), Boolean.TRUE)))) {
                fB = com.oplus.systemui.plugins.shared.template.component.model.F.b(fB, null, zAreEqual, 2015);
            }
            arrayList.add(fB);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            int i3 = ((com.oplus.systemui.plugins.shared.template.component.model.F) obj2).b;
            if (i3 == 0 || i3 == 3) {
                if (z2) {
                    arrayList2.add(obj2);
                }
            } else if (z) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }
}

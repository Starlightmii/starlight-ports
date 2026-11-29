package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import com.oplus.systemui.plugins.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.viewmodel.SingleCardPageViewModel$strokeColor$2", f = "SingleCardPageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SingleCardPageViewModel$strokeColor$2 extends SuspendLambda implements Function3<Boolean, Integer, Continuation<? super Integer>, Object> {
    /* synthetic */ int I$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ Q this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleCardPageViewModel$strokeColor$2(Q q, Continuation continuation) {
        super(3, continuation);
        this.this$0 = q;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Boolean bool, Integer num, Continuation<? super Integer> continuation) {
        boolean zBooleanValue = bool.booleanValue();
        int iIntValue = num.intValue();
        SingleCardPageViewModel$strokeColor$2 singleCardPageViewModel$strokeColor$2 = new SingleCardPageViewModel$strokeColor$2(this.this$0, continuation);
        singleCardPageViewModel$strokeColor$2.Z$0 = zBooleanValue;
        singleCardPageViewModel$strokeColor$2.I$0 = iIntValue;
        return singleCardPageViewModel$strokeColor$2.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        boolean z = this.Z$0;
        int color = this.I$0;
        if (!z) {
            color = 0;
        } else if (color == 0) {
            color = this.this$0.c.getResources().getColor(R.color.card_stroke_default_color);
        }
        return Boxing.boxInt(color);
    }
}

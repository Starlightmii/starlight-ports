package com.oplus.systemui.plugins.seedling.util;

import android.graphics.Bitmap;
import android.graphics.OplusPalette;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.seedling.util.BitmapColorUtilsKt$getDominantColor$2", f = "BitmapColorUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BitmapColorUtilsKt$getDominantColor$2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Integer>, Object> {
    final /* synthetic */ int $defaultColor;
    final /* synthetic */ Bitmap $this_getDominantColor;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BitmapColorUtilsKt$getDominantColor$2(Bitmap bitmap, int i, Continuation continuation) {
        super(2, continuation);
        this.$this_getDominantColor = bitmap;
        this.$defaultColor = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BitmapColorUtilsKt$getDominantColor$2(this.$this_getDominantColor, this.$defaultColor, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Integer> continuation) {
        return ((BitmapColorUtilsKt$getDominantColor$2) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List sortedColorList;
        Integer num;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        int iIntValue = (this.$this_getDominantColor.isRecycled() || (sortedColorList = OplusPalette.from(this.$this_getDominantColor).generate().getSortedColorList()) == null || (num = (Integer) sortedColorList.get(0)) == null) ? this.$defaultColor : num.intValue();
        return Boxing.boxInt(iIntValue);
    }
}

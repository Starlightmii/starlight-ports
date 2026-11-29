package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$26$1", f = "MediaPlayerSection.kt", i = {}, l = {1163}, m = "invokeSuspend", n = {}, s = {})
final class MediaPlayerSection$updatePageContent$1$26$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ Lm $flow;
    final /* synthetic */ CustomLottieView $view;
    int label;
    final /* synthetic */ s1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaPlayerSection$updatePageContent$1$26$1(Lm lm, s1 s1Var, CustomLottieView customLottieView, Continuation continuation) {
        super(2, continuation);
        this.$flow = lm;
        this.this$0 = s1Var;
        this.$view = customLottieView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaPlayerSection$updatePageContent$1$26$1(this.$flow, this.this$0, this.$view, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((MediaPlayerSection$updatePageContent$1$26$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            kotlin.b.b(obj);
            Lm lm = this.$flow;
            com.oplus.systemui.plugins.shared.template.section.entity.a aVar = new com.oplus.systemui.plugins.shared.template.section.entity.a(2, this.this$0, this.$view);
            this.label = 1;
            if (lm.l(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj);
        }
        throw new KotlinNothingValueException();
    }
}

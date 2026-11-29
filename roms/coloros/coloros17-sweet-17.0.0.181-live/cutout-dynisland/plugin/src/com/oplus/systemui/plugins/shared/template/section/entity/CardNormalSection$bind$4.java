package com.oplus.systemui.plugins.shared.template.section.entity;

import android.view.View;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0457pe;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.Qa;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.entity.CardNormalSection$bind$4", f = "CardNormalSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CardNormalSection$bind$4 extends SuspendLambda implements Function3<InterfaceC0457pe, View, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ s this$0;

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.entity.CardNormalSection$bind$4$1, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.entity.CardNormalSection$bind$4$1", f = "CardNormalSection.kt", i = {}, l = {242}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ s this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(s sVar, Continuation continuation) {
            super(2, continuation);
            this.this$0 = sVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                InterfaceC0172f8 interfaceC0172f8 = (InterfaceC0172f8) this.L$0;
                Qa qaF = this.this$0.l.f();
                a aVar = new a(1, interfaceC0172f8, this.this$0);
                this.label = 1;
                if (qaF.l(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.entity.CardNormalSection$bind$4$2, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.entity.CardNormalSection$bind$4$2", f = "CardNormalSection.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(s sVar, Continuation continuation) {
            super(2, continuation);
            this.this$0 = sVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                Lm lmK = this.this$0.l.k();
                com.oplus.systemui.plugins.shared.template.page.entity.o oVar = new com.oplus.systemui.plugins.shared.template.page.entity.o(3, this.this$0);
                this.label = 1;
                if (lmK.l(oVar, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardNormalSection$bind$4(s sVar, Continuation continuation) {
        super(3, continuation);
        this.this$0 = sVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC0457pe interfaceC0457pe, View view, Continuation<? super Unit> continuation) {
        CardNormalSection$bind$4 cardNormalSection$bind$4 = new CardNormalSection$bind$4(this.this$0, continuation);
        cardNormalSection$bind$4.L$0 = interfaceC0457pe;
        return cardNormalSection$bind$4.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        InterfaceC0457pe interfaceC0457pe = (InterfaceC0457pe) this.L$0;
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass1(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass2(this.this$0, null), 3);
        return Unit.a;
    }
}

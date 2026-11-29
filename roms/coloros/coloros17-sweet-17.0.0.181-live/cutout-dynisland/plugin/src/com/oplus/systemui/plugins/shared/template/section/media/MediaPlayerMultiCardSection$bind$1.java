package com.oplus.systemui.plugins.shared.template.section.media;

import android.view.View;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0457pe;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerMultiCardSection$bind$1", f = "MediaPlayerMultiCardSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MediaPlayerMultiCardSection$bind$1 extends SuspendLambda implements Function3<InterfaceC0457pe, View, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ e1 this$0;

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerMultiCardSection$bind$1$1, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerMultiCardSection$bind$1$1", f = "MediaPlayerMultiCardSection.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ e1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e1 e1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = e1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                e1 e1Var = this.this$0;
                C0294jj c0294jj = e1Var.l.d;
                d1 d1Var = new d1(e1Var, 0);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(d1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerMultiCardSection$bind$1$2, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerMultiCardSection$bind$1$2", f = "MediaPlayerMultiCardSection.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ e1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(e1 e1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = e1Var;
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
                e1 e1Var = this.this$0;
                C0294jj c0294jj = e1Var.l.f;
                d1 d1Var = new d1(e1Var, 1);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(d1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerMultiCardSection$bind$1$3, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerMultiCardSection$bind$1$3", f = "MediaPlayerMultiCardSection.kt", i = {}, l = {171}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass3 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ e1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(e1 e1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = e1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                e1 e1Var = this.this$0;
                C0294jj c0294jj = e1Var.l.h;
                d1 d1Var = new d1(e1Var, 2);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(d1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerMultiCardSection$bind$1$4, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerMultiCardSection$bind$1$4", f = "MediaPlayerMultiCardSection.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass4 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ e1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(e1 e1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = e1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass4(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                e1 e1Var = this.this$0;
                C0294jj c0294jj = e1Var.l.e;
                d1 d1Var = new d1(e1Var, 3);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(d1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerMultiCardSection$bind$1$5, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerMultiCardSection$bind$1$5", f = "MediaPlayerMultiCardSection.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass5 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ e1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(e1 e1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = e1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass5(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                e1 e1Var = this.this$0;
                C0294jj c0294jj = e1Var.l.i;
                d1 d1Var = new d1(e1Var, 4);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(d1Var, this) == coroutine_suspended) {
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
    public MediaPlayerMultiCardSection$bind$1(e1 e1Var, Continuation continuation) {
        super(3, continuation);
        this.this$0 = e1Var;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC0457pe interfaceC0457pe, View view, Continuation<? super Unit> continuation) {
        MediaPlayerMultiCardSection$bind$1 mediaPlayerMultiCardSection$bind$1 = new MediaPlayerMultiCardSection$bind$1(this.this$0, continuation);
        mediaPlayerMultiCardSection$bind$1.L$0 = interfaceC0457pe;
        return mediaPlayerMultiCardSection$bind$1.invokeSuspend(Unit.a);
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
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass3(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass4(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass5(this.this$0, null), 3);
        return Unit.a;
    }
}

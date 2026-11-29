package com.oplus.systemui.plugins.shared.template.section.media;

import android.view.View;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0457pe;
import com.oplus.systemui.plugins.r8.Lm;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerImmersiveSection$bind$6", f = "MediaPlayerImmersiveSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MediaPlayerImmersiveSection$bind$6 extends SuspendLambda implements Function3<InterfaceC0457pe, View, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ Y0 this$0;

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerImmersiveSection$bind$6$1, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerImmersiveSection$bind$6$1", f = "MediaPlayerImmersiveSection.kt", i = {}, l = {784}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ Y0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Y0 y0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = y0;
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
                Y0 y0 = this.this$0;
                C0294jj c0294jj = y0.e.e;
                V0 v0 = new V0(y0, 0);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(v0, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerImmersiveSection$bind$6$2, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerImmersiveSection$bind$6$2", f = "MediaPlayerImmersiveSection.kt", i = {}, l = {794}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ Y0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Y0 y0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = y0;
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
                Lm lmG = this.this$0.e.b.g();
                V0 v0 = new V0(this.this$0, 1);
                this.label = 1;
                if (lmG.l(v0, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerImmersiveSection$bind$6$3, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerImmersiveSection$bind$6$3", f = "MediaPlayerImmersiveSection.kt", i = {}, l = {VibrateUtils.STRENGTH_MIN_EDGE}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass3 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ Y0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Y0 y0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = y0;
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
                Y0 y0 = this.this$0;
                C0294jj c0294jj = y0.e.d;
                V0 v0 = new V0(y0, 2);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(v0, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerImmersiveSection$bind$6$4, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerImmersiveSection$bind$6$4", f = "MediaPlayerImmersiveSection.kt", i = {}, l = {808}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass4 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ Y0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Y0 y0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = y0;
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
                Y0 y0 = this.this$0;
                C0294jj c0294jj = y0.e.m;
                V0 v0 = new V0(y0, 3);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(v0, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerImmersiveSection$bind$6$5, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerImmersiveSection$bind$6$5", f = "MediaPlayerImmersiveSection.kt", i = {}, l = {827}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass5 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ Y0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(Y0 y0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = y0;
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
                Y0 y0 = this.this$0;
                C0294jj c0294jj = y0.e.l;
                V0 v0 = new V0(y0, 4);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(v0, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerImmersiveSection$bind$6$6, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerImmersiveSection$bind$6$6", f = "MediaPlayerImmersiveSection.kt", i = {}, l = {849}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass6 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ Y0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(Y0 y0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = y0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass6(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                Y0 y0 = this.this$0;
                C0294jj c0294jj = y0.e.j;
                V0 v0 = new V0(y0, 5);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(v0, this) == coroutine_suspended) {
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
    public MediaPlayerImmersiveSection$bind$6(Y0 y0, Continuation continuation) {
        super(3, continuation);
        this.this$0 = y0;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC0457pe interfaceC0457pe, View view, Continuation<? super Unit> continuation) {
        MediaPlayerImmersiveSection$bind$6 mediaPlayerImmersiveSection$bind$6 = new MediaPlayerImmersiveSection$bind$6(this.this$0, continuation);
        mediaPlayerImmersiveSection$bind$6.L$0 = interfaceC0457pe;
        return mediaPlayerImmersiveSection$bind$6.invokeSuspend(Unit.a);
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
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass6(this.this$0, null), 3);
        return Unit.a;
    }
}

package com.oplus.systemui.plugins.shared.template.section.media;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.coui.appcompat.seekbar.PlaybackState;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.C0317ke;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.InterfaceC0457pe;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.shared.template.component.media.view.DirectionAwareSeekBar;
import com.oplus.systemui.plugins.shared.template.component.media.view.RotatableImageView;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1", f = "MediaPlayerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MediaPlayerSection$updatePageContent$1 extends SuspendLambda implements Function3<InterfaceC0457pe, View, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ s1 this$0;

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$1, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$1", f = "MediaPlayerSection.kt", i = {}, l = {939}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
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
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.j;
                r1 r1Var = new r1(s1Var, 0);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$10, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$10", f = "MediaPlayerSection.kt", i = {}, l = {1032}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass10 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$10$1, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$10$1", f = "MediaPlayerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        final class AnonymousClass1 extends SuspendLambda implements Function3<Long, Boolean, Continuation<? super Unit>, Object> {
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Long l, Boolean bool, Continuation<? super Unit> continuation) {
                bool.booleanValue();
                return new AnonymousClass1(3, continuation).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$10$2, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$10$2", f = "MediaPlayerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        final class AnonymousClass2 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ s1 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(s1 s1Var, Continuation continuation) {
                super(2, continuation);
                this.this$0 = s1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(unit, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                if (!s1Var.I && !((Boolean) s1Var.k.c.g().getValue()).booleanValue()) {
                    s1 s1Var2 = this.this$0;
                    AppCompatTextView appCompatTextView = s1Var2.D;
                    Long l = (Long) ((kotlinx.coroutines.flow.p) s1Var2.k.t.b).getValue();
                    s1Var2.P(appCompatTextView, l != null ? Boxing.boxLong(l.longValue() / 1000) : null);
                }
                if (!((Boolean) ((kotlinx.coroutines.flow.p) this.this$0.k.U.b).getValue()).booleanValue() || ((Boolean) ((kotlinx.coroutines.flow.p) this.this$0.k.O.b).getValue()).booleanValue() || ((Boolean) this.this$0.k.c.g().getValue()).booleanValue()) {
                    this.this$0.J(false);
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass10(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass10) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                K0 k0 = this.this$0.k;
                kotlinx.coroutines.flow.k kVar = new kotlinx.coroutines.flow.k(k0.t, k0.O, new AnonymousClass1(3, null));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.c.a(kVar, anonymousClass2, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$11, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$11", f = "MediaPlayerSection.kt", i = {}, l = {1046}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass11 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass11(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass11) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.r;
                r1 r1Var = new r1(s1Var, 1);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$12, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$12", f = "MediaPlayerSection.kt", i = {}, l = {1052}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass12 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass12(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass12) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.C;
                r1 r1Var = new r1(s1Var, 2);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$13, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$13", f = "MediaPlayerSection.kt", i = {}, l = {1059}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass13 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass13(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass13(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass13) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.A;
                r1 r1Var = new r1(s1Var, 3);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$14, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$14", f = "MediaPlayerSection.kt", i = {}, l = {1066}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass14 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass14(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass14(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass14) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.x;
                r1 r1Var = new r1(s1Var, 4);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$15, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$15", f = "MediaPlayerSection.kt", i = {}, l = {1073}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass15 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass15(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass15(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass15) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.R;
                r1 r1Var = new r1(s1Var, 5);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$16, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$16", f = "MediaPlayerSection.kt", i = {}, l = {1079}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass16 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass16(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass16(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass16) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.S;
                r1 r1Var = new r1(s1Var, 6);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$17, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$17", f = "MediaPlayerSection.kt", i = {}, l = {1085}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass17 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass17(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass17(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass17) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.T;
                r1 r1Var = new r1(s1Var, 7);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$18, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$18", f = "MediaPlayerSection.kt", i = {}, l = {1096}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass18 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$18$3, reason: invalid class name */
        final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3<com.oplus.systemui.plugins.shared.data.media.model.o, Boolean, Continuation<? super Pair<? extends com.oplus.systemui.plugins.shared.data.media.model.o, ? extends Boolean>>, Object>, SuspendFunction {
            public static final AnonymousClass3 b = new AnonymousClass3();

            public AnonymousClass3() {
                super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(com.oplus.systemui.plugins.shared.data.media.model.o oVar, Boolean bool, Continuation<? super Pair<? extends com.oplus.systemui.plugins.shared.data.media.model.o, ? extends Boolean>> continuation) {
                return new Pair(oVar, bool);
            }
        }

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$18$4, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$18$4", f = "MediaPlayerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        final class AnonymousClass4 extends SuspendLambda implements Function2<Pair<? extends com.oplus.systemui.plugins.shared.data.media.model.o, ? extends Boolean>, Continuation<? super Unit>, Object> {
            final /* synthetic */ InterfaceC0172f8 $$this$launch;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ s1 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(s1 s1Var, InterfaceC0172f8 interfaceC0172f8, Continuation continuation) {
                super(2, continuation);
                this.this$0 = s1Var;
                this.$$this$launch = interfaceC0172f8;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, this.$$this$launch, continuation);
                anonymousClass4.L$0 = obj;
                return anonymousClass4;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Pair<? extends com.oplus.systemui.plugins.shared.data.media.model.o, ? extends Boolean> pair, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(pair, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                Pair pair = (Pair) this.L$0;
                s1 s1Var = this.this$0;
                Boolean bool = (Boolean) pair.d();
                InterfaceC0206ge interfaceC0206ge = s1.B0;
                s1Var.getClass();
                boolean zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
                s1Var.K = zAreEqual;
                com.oplus.systemui.plugins.shared.template.common.c cVar = s1Var.k0;
                if (cVar != null) {
                    cVar.c(zAreEqual);
                }
                boolean z = s1Var.K;
                DirectionAwareSeekBar directionAwareSeekBar = s1Var.G;
                if (z) {
                    directionAwareSeekBar.setPlaybackState(PlaybackState.d);
                } else {
                    directionAwareSeekBar.setPlaybackState(PlaybackState.e);
                }
                com.oplus.systemui.plugins.shared.data.media.model.o oVar = (com.oplus.systemui.plugins.shared.data.media.model.o) pair.c();
                com.oplus.systemui.plugins.shared.data.media.model.o oVar2 = oVar != null ? oVar.i : null;
                if ((oVar2 != null ? oVar2.c : null) == null || oVar.c == null) {
                    this.this$0.z.setOnClickListener(null);
                    this.this$0.z.setClickable(false);
                    this.this$0.w();
                    com.oplus.systemui.plugins.shared.template.common.c cVar2 = this.this$0.k0;
                    if (cVar2 != null) {
                        cVar2.dispose();
                    }
                    this.this$0.k0 = null;
                } else {
                    s1 s1Var2 = this.this$0;
                    s1Var2.K(oVar, s1Var2.K);
                    s1 s1Var3 = this.this$0;
                    if (s1Var3.K) {
                        oVar = oVar2;
                    }
                    com.oplus.systemui.plugins.shared.template.common.c cVar3 = s1Var3.k0;
                    if (cVar3 == null) {
                        s1Var3.u();
                    } else if (cVar3.d()) {
                        s1Var3.H(s1Var3.z, oVar, true);
                    }
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass18(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass18 anonymousClass18 = new AnonymousClass18(this.this$0, continuation);
            anonymousClass18.L$0 = obj;
            return anonymousClass18;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass18) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                InterfaceC0172f8 interfaceC0172f8 = (InterfaceC0172f8) this.L$0;
                s1 s1Var = this.this$0;
                K0 k0 = s1Var.k;
                kotlinx.coroutines.flow.k kVar = new kotlinx.coroutines.flow.k(k0.y, k0.w, AnonymousClass3.b);
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(s1Var, interfaceC0172f8, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.c.a(kVar, anonymousClass4, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$19, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$19", f = "MediaPlayerSection.kt", i = {}, l = {1121}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass19 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass19(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass19(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass19) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.z;
                r1 r1Var = new r1(s1Var, 8);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$2, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$2", f = "MediaPlayerSection.kt", i = {}, l = {947}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$2$1, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$2$1", f = "MediaPlayerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        final class AnonymousClass1 extends SuspendLambda implements Function4<com.oplus.systemui.plugins.shared.data.media.model.y, String, Boolean, Continuation<? super Boolean>, Object> {
            /* synthetic */ boolean Z$0;
            int label;

            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(com.oplus.systemui.plugins.shared.data.media.model.y yVar, String str, Boolean bool, Continuation<? super Boolean> continuation) {
                boolean zBooleanValue = bool.booleanValue();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(4, continuation);
                anonymousClass1.Z$0 = zBooleanValue;
                return anonymousClass1.invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                return Boxing.boxBoolean(this.Z$0);
            }
        }

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$2$2, reason: invalid class name and collision with other inner class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$2$2", f = "MediaPlayerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        final class C00072 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ s1 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00072(s1 s1Var, Continuation continuation) {
                super(2, continuation);
                this.this$0 = s1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00072 c00072 = new C00072(this.this$0, continuation);
                c00072.Z$0 = ((Boolean) obj).booleanValue();
                return c00072;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((C00072) create(bool2, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                this.this$0.v0 = this.Z$0;
                if (com.oplus.systemui.plugins.common.util.a.b()) {
                    s1 s1Var = this.this$0;
                    RotatableImageView rotatableImageView = s1Var.r;
                    String str = (String) ((kotlinx.coroutines.flow.p) s1Var.k.E.b).getValue();
                    if (str == null) {
                        str = "rotate-r";
                    }
                    rotatableImageView.setRotationDirection(str);
                } else {
                    this.this$0.r.setRotationDirection(null);
                }
                s1 s1Var2 = this.this$0;
                s1Var2.F((com.oplus.systemui.plugins.shared.data.media.model.y) ((kotlinx.coroutines.flow.p) s1Var2.k.k.b).getValue());
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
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
                K0 k0 = this.this$0.k;
                C0294jj c0294jj = k0.k;
                Qa qaP = k0.c.p();
                kotlinx.coroutines.flow.j jVar = new kotlinx.coroutines.flow.j(new Qa[]{c0294jj, k0.E, qaP}, new AnonymousClass1(4, null));
                C00072 c00072 = new C00072(this.this$0, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.c.a(jVar, c00072, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$20, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$20", f = "MediaPlayerSection.kt", i = {}, l = {1128}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass20 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass20(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass20(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass20) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.B;
                r1 r1Var = new r1(s1Var, 9);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$21, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$21", f = "MediaPlayerSection.kt", i = {}, l = {1133}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass21 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass21(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass21(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass21) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.D;
                r1 r1Var = new r1(s1Var, 10);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$22, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$22", f = "MediaPlayerSection.kt", i = {}, l = {1134}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass22 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass22(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass22(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass22) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.F;
                r1 r1Var = new r1(s1Var, 11);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$23, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$23", f = "MediaPlayerSection.kt", i = {}, l = {1137}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass23 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass23(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass23(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass23) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.M;
                r1 r1Var = new r1(s1Var, 12);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$24, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$24", f = "MediaPlayerSection.kt", i = {}, l = {1146}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass24 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass24(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass24(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass24) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.N;
                r1 r1Var = new r1(s1Var, 13);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$25, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$25", f = "MediaPlayerSection.kt", i = {}, l = {1154}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass25 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass25(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass25(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass25) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                Lm lmG = this.this$0.k.c.g();
                r1 r1Var = new r1(this.this$0, 14);
                this.label = 1;
                if (lmG.l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$27, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$27", f = "MediaPlayerSection.kt", i = {}, l = {1170}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass27 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass27(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass27(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass27) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                Lm lm = s1Var.k.b;
                r1 r1Var = new r1(s1Var, 15);
                this.label = 1;
                if (lm.l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$3, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$3", f = "MediaPlayerSection.kt", i = {}, l = {958}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass3 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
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
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.a0;
                r1 r1Var = new r1(s1Var, 16);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$4, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$4", f = "MediaPlayerSection.kt", i = {}, l = {971}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass4 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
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
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.l;
                r1 r1Var = new r1(s1Var, 17);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$5, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$5", f = "MediaPlayerSection.kt", i = {}, l = {977}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass5 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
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
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.m;
                r1 r1Var = new r1(s1Var, 18);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$6, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$6", f = "MediaPlayerSection.kt", i = {}, l = {983}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass6 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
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
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.n;
                r1 r1Var = new r1(s1Var, 19);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$7, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$7", f = "MediaPlayerSection.kt", i = {}, l = {995}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass7 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$7$1, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$7$1", f = "MediaPlayerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        final class AnonymousClass1 extends SuspendLambda implements Function6<String, String, List<? extends com.oplus.systemui.plugins.shared.data.media.model.r>, Boolean, Boolean, Continuation<? super Unit>, Object> {
            int label;

            public AnonymousClass1(Continuation continuation) {
                super(6, continuation);
            }

            @Override // kotlin.jvm.functions.Function6
            public final Object invoke(String str, String str2, List<? extends com.oplus.systemui.plugins.shared.data.media.model.r> list, Boolean bool, Boolean bool2, Continuation<? super Unit> continuation) {
                bool.booleanValue();
                bool2.booleanValue();
                return new AnonymousClass1(continuation).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$7$2, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$7$2", f = "MediaPlayerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        final class AnonymousClass2 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ s1 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(s1 s1Var, Continuation continuation) {
                super(2, continuation);
                this.this$0 = s1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(unit, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                if (!Intrinsics.areEqual(s1Var.i0, ((kotlinx.coroutines.flow.p) s1Var.k.Q.b).getValue())) {
                    s1 s1Var2 = this.this$0;
                    s1Var2.i0 = (Boolean) ((kotlinx.coroutines.flow.p) s1Var2.k.Q.b).getValue();
                }
                if (!((Boolean) ((kotlinx.coroutines.flow.p) this.this$0.k.U.b).getValue()).booleanValue() || ((Boolean) ((kotlinx.coroutines.flow.p) this.this$0.k.O.b).getValue()).booleanValue() || ((Boolean) this.this$0.k.c.g().getValue()).booleanValue()) {
                    this.this$0.O(false);
                    s1.q(this.this$0);
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass7(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                K0 k0 = this.this$0.k;
                C0294jj c0294jj = k0.p;
                kotlinx.coroutines.flow.j jVar = new kotlinx.coroutines.flow.j(new Qa[]{c0294jj, k0.q, k0.o, k0.Q, k0.O}, new AnonymousClass1(null));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.c.a(jVar, anonymousClass2, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$8, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$8", f = "MediaPlayerSection.kt", i = {}, l = {1016}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass8 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$8$1, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$8$1", f = "MediaPlayerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        final class AnonymousClass1 extends SuspendLambda implements Function4<Long, Boolean, Boolean, Continuation<? super Unit>, Object> {
            int label;

            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Long l, Boolean bool, Boolean bool2, Continuation<? super Unit> continuation) {
                bool.booleanValue();
                bool2.booleanValue();
                return new AnonymousClass1(4, continuation).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$8$2, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$8$2", f = "MediaPlayerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        final class AnonymousClass2 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ s1 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(s1 s1Var, Continuation continuation) {
                super(2, continuation);
                this.this$0 = s1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(unit, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                s1Var.P(s1Var.E, (Long) ((kotlinx.coroutines.flow.p) s1Var.k.s.b).getValue());
                s1 s1Var2 = this.this$0;
                s1Var2.N(s1Var2.G, ((Number) ((kotlinx.coroutines.flow.p) s1Var2.k.r.b).getValue()).intValue(), true);
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass8(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                K0 k0 = this.this$0.k;
                C0294jj c0294jj = k0.s;
                Lm lmG = k0.c.g();
                kotlinx.coroutines.flow.j jVar = new kotlinx.coroutines.flow.j(new Qa[]{c0294jj, k0.u, lmG}, new AnonymousClass1(4, null));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.c.a(jVar, anonymousClass2, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$9, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaPlayerSection$updatePageContent$1$9", f = "MediaPlayerSection.kt", i = {}, l = {1023}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass9 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ s1 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(s1 s1Var, Continuation continuation) {
            super(2, continuation);
            this.this$0 = s1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass9(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass9) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                s1 s1Var = this.this$0;
                C0294jj c0294jj = s1Var.k.v;
                r1 r1Var = new r1(s1Var, 20);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(r1Var, this) == coroutine_suspended) {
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
    public MediaPlayerSection$updatePageContent$1(s1 s1Var, Continuation continuation) {
        super(3, continuation);
        this.this$0 = s1Var;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC0457pe interfaceC0457pe, View view, Continuation<? super Unit> continuation) {
        MediaPlayerSection$updatePageContent$1 mediaPlayerSection$updatePageContent$1 = new MediaPlayerSection$updatePageContent$1(this.this$0, continuation);
        mediaPlayerSection$updatePageContent$1.L$0 = interfaceC0457pe;
        return mediaPlayerSection$updatePageContent$1.invokeSuspend(Unit.a);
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
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass7(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass8(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass9(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass10(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass11(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass12(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass13(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass14(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass15(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass16(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass17(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass18(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass19(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass20(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass21(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass22(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass23(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass24(this.this$0, null), 3);
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass25(this.this$0, null), 3);
        s1 s1Var = this.this$0;
        ArrayList arrayList = s1Var.P;
        ArrayList other = s1Var.Q;
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Iterator it = arrayList.iterator();
        Iterator it2 = other.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(I6.W(arrayList), I6.W(other)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList2.add(new Pair(it.next(), it2.next()));
        }
        s1 s1Var2 = this.this$0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj2;
            CustomLottieView customLottieView = (CustomLottieView) pair.a();
            kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new MediaPlayerSection$updatePageContent$1$26$1((Lm) pair.b(), s1Var2, customLottieView, null), 3);
        }
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass27(this.this$0, null), 3);
        T0 t0 = this.this$0.a0;
        if (t0 != null) {
            C0317ke lifecycleScope = androidx.lifecycle.a.a(interfaceC0457pe);
            Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
            com.oplus.systemui.plugins.shared.template.animator.media.card.b bVarA = t0.a();
            bVarA.getClass();
            S0 listener = t0.m;
            Intrinsics.checkNotNullParameter(listener, "listener");
            CopyOnWriteArrayList copyOnWriteArrayList = bVarA.s;
            if (!copyOnWriteArrayList.contains(listener)) {
                copyOnWriteArrayList.add(listener);
            }
            kotlinx.coroutines.a.d(lifecycleScope, null, new MediaPlayerImmersiveAdapter$bind$1(t0, null), 3);
            kotlinx.coroutines.a.d(lifecycleScope, null, new MediaPlayerImmersiveAdapter$bind$2(t0, null), 3);
            kotlinx.coroutines.a.d(lifecycleScope, null, new MediaPlayerImmersiveAdapter$bind$3(t0, null), 3);
        }
        return Unit.a;
    }
}

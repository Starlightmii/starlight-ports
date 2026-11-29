package com.oplus.systemui.plugins.shared.template.section.media;

import android.view.View;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0457pe;
import com.oplus.systemui.plugins.r8.Qa;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1", f = "MediaMiniPlayerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MediaMiniPlayerSection$bind$1 extends SuspendLambda implements Function3<InterfaceC0457pe, View, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ N0 this$0;

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$1, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$1", f = "MediaMiniPlayerSection.kt", i = {}, l = {342}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ N0 this$0;

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$1$1, reason: invalid class name and collision with other inner class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$1$1", f = "MediaMiniPlayerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        final class C00061 extends SuspendLambda implements Function2<com.oplus.systemui.plugins.shared.data.media.model.i, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ N0 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00061(N0 n0, Continuation continuation) {
                super(2, continuation);
                this.this$0 = n0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00061 c00061 = new C00061(this.this$0, continuation);
                c00061.L$0 = obj;
                return c00061;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(com.oplus.systemui.plugins.shared.data.media.model.i iVar, Continuation<? super Unit> continuation) {
                return ((C00061) create(iVar, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                com.oplus.systemui.plugins.shared.data.media.model.i iVar = (com.oplus.systemui.plugins.shared.data.media.model.i) this.L$0;
                this.this$0.j(iVar != null ? iVar.a() : null);
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(N0 n0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = n0;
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
                N0 n0 = this.this$0;
                C0294jj c0294jj = n0.b.c;
                C00061 c00061 = new C00061(n0, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.c.a(c0294jj, c00061, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$10, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$10", f = "MediaMiniPlayerSection.kt", i = {}, l = {413}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass10 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ N0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(N0 n0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = n0;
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
                Qa qaP = this.this$0.b.b.p();
                M0 m0 = new M0(this.this$0, 0);
                this.label = 1;
                if (qaP.l(m0, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$2, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$2", f = "MediaMiniPlayerSection.kt", i = {}, l = {348}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ N0 this$0;

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$2$1, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$2$1", f = "MediaMiniPlayerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        final class AnonymousClass1 extends SuspendLambda implements Function2<CharSequence, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ N0 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(N0 n0, Continuation continuation) {
                super(2, continuation);
                this.this$0 = n0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CharSequence charSequence, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(charSequence, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                this.this$0.i();
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(N0 n0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = n0;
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
                N0 n0 = this.this$0;
                C0294jj c0294jj = n0.b.e;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(n0, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.c.a(c0294jj, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$3, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$3", f = "MediaMiniPlayerSection.kt", i = {}, l = {354}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass3 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ N0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(N0 n0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = n0;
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
                N0 n0 = this.this$0;
                C0294jj c0294jj = n0.b.d;
                M0 m0 = new M0(n0, 1);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(m0, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$4, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$4", f = "MediaMiniPlayerSection.kt", i = {}, l = {360}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass4 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ N0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(N0 n0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = n0;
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
                N0 n0 = this.this$0;
                C0294jj c0294jj = n0.b.f;
                M0 m0 = new M0(n0, 2);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(m0, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$5, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$5", f = "MediaMiniPlayerSection.kt", i = {}, l = {366}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass5 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ N0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(N0 n0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = n0;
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
                N0 n0 = this.this$0;
                C0294jj c0294jj = n0.b.g;
                M0 m0 = new M0(n0, 3);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(m0, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$6, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$6", f = "MediaMiniPlayerSection.kt", i = {}, l = {372}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass6 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ N0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(N0 n0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = n0;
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
                N0 n0 = this.this$0;
                C0294jj c0294jj = n0.b.h;
                M0 m0 = new M0(n0, 4);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(m0, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$7, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$7", f = "MediaMiniPlayerSection.kt", i = {}, l = {378}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass7 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ N0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(N0 n0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = n0;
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
                N0 n0 = this.this$0;
                C0294jj c0294jj = n0.b.n;
                M0 m0 = new M0(n0, 5);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(m0, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$8, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$8", f = "MediaMiniPlayerSection.kt", i = {}, l = {384}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass8 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ N0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(N0 n0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = n0;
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
                N0 n0 = this.this$0;
                C0294jj c0294jj = n0.b.l;
                M0 m0 = new M0(n0, 6);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(m0, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$9, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$9", f = "MediaMiniPlayerSection.kt", i = {}, l = {390}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass9 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ N0 this$0;

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$9$3, reason: invalid class name */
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

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$9$4, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MediaMiniPlayerSection$bind$1$9$4", f = "MediaMiniPlayerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        final class AnonymousClass4 extends SuspendLambda implements Function2<Pair<? extends com.oplus.systemui.plugins.shared.data.media.model.o, ? extends Boolean>, Continuation<? super Unit>, Object> {
            final /* synthetic */ InterfaceC0172f8 $$this$launch;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ N0 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(N0 n0, InterfaceC0172f8 interfaceC0172f8, Continuation continuation) {
                super(2, continuation);
                this.this$0 = n0;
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
                N0 n0 = this.this$0;
                Boolean bool = (Boolean) pair.d();
                n0.getClass();
                n0.m = Intrinsics.areEqual(bool, Boolean.TRUE);
                com.oplus.systemui.plugins.shared.data.media.model.o oVar = (com.oplus.systemui.plugins.shared.data.media.model.o) pair.c();
                com.oplus.systemui.plugins.shared.data.media.model.o oVar2 = oVar != null ? oVar.i : null;
                if ((oVar2 != null ? oVar2.c : null) == null || oVar.c == null) {
                    this.this$0.k.setOnClickListener(null);
                    this.this$0.k.setClickable(false);
                    com.oplus.systemui.plugins.shared.template.common.c cVar = this.this$0.o;
                    if (cVar != null) {
                        cVar.dispose();
                    }
                    this.this$0.o = null;
                } else {
                    N0 n1 = this.this$0;
                    if (n1.m) {
                        oVar = oVar2;
                    }
                    com.oplus.systemui.plugins.shared.template.common.c cVar2 = n1.o;
                    if (cVar2 == null) {
                        n1.d();
                    } else if (cVar2.d()) {
                        n1.k(n1.k, oVar);
                    }
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(N0 n0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = n0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass9 anonymousClass9 = new AnonymousClass9(this.this$0, continuation);
            anonymousClass9.L$0 = obj;
            return anonymousClass9;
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
                InterfaceC0172f8 interfaceC0172f8 = (InterfaceC0172f8) this.L$0;
                N0 n0 = this.this$0;
                F f = n0.b;
                kotlinx.coroutines.flow.k kVar = new kotlinx.coroutines.flow.k(f.i, f.j, AnonymousClass3.b);
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(n0, interfaceC0172f8, null);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaMiniPlayerSection$bind$1(N0 n0, Continuation continuation) {
        super(3, continuation);
        this.this$0 = n0;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC0457pe interfaceC0457pe, View view, Continuation<? super Unit> continuation) {
        MediaMiniPlayerSection$bind$1 mediaMiniPlayerSection$bind$1 = new MediaMiniPlayerSection$bind$1(this.this$0, continuation);
        mediaMiniPlayerSection$bind$1.L$0 = interfaceC0457pe;
        return mediaMiniPlayerSection$bind$1.invokeSuspend(Unit.a);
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
        return Unit.a;
    }
}

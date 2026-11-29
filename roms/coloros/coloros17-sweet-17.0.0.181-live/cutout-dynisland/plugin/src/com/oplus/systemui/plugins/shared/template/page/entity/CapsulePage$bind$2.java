package com.oplus.systemui.plugins.shared.template.page.entity;

import android.view.View;
import com.coui.appcompat.vibrateutil.VibrateUtils;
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
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.entity.CapsulePage$bind$2", f = "CapsulePage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CapsulePage$bind$2 extends SuspendLambda implements Function3<InterfaceC0457pe, View, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ f this$0;

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.entity.CapsulePage$bind$2$1, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.entity.CapsulePage$bind$2$1", f = "CapsulePage.kt", i = {}, l = {VibrateUtils.TYPE_STEPABLE_EDGE}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ f this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f fVar, Continuation continuation) {
            super(2, continuation);
            this.this$0 = fVar;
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
                f fVar = this.this$0;
                C0294jj c0294jj = fVar.j.k;
                d dVar = new d(fVar, 1);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(dVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.entity.CapsulePage$bind$2$2, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.entity.CapsulePage$bind$2$2", f = "CapsulePage.kt", i = {}, l = {246}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ f this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(f fVar, Continuation continuation) {
            super(2, continuation);
            this.this$0 = fVar;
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
                f fVar = this.this$0;
                C0294jj c0294jj = fVar.j.q;
                d dVar = new d(fVar, 2);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(dVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.entity.CapsulePage$bind$2$3, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.entity.CapsulePage$bind$2$3", f = "CapsulePage.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass3 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ f this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(f fVar, Continuation continuation) {
            super(2, continuation);
            this.this$0 = fVar;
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
                f fVar = this.this$0;
                C0294jj c0294jj = fVar.j.r;
                d dVar = new d(fVar, 3);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(dVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.entity.CapsulePage$bind$2$4, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.entity.CapsulePage$bind$2$4", f = "CapsulePage.kt", i = {}, l = {268}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass4 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ f this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(f fVar, Continuation continuation) {
            super(2, continuation);
            this.this$0 = fVar;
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
                f fVar = this.this$0;
                C0294jj c0294jj = fVar.j.p;
                d dVar = new d(fVar, 4);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(dVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.entity.CapsulePage$bind$2$5, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.entity.CapsulePage$bind$2$5", f = "CapsulePage.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass5 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ f this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(f fVar, Continuation continuation) {
            super(2, continuation);
            this.this$0 = fVar;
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
                f fVar = this.this$0;
                C0294jj c0294jj = fVar.j.n;
                d dVar = new d(fVar, 5);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(dVar, this) == coroutine_suspended) {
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
    public CapsulePage$bind$2(f fVar, Continuation continuation) {
        super(3, continuation);
        this.this$0 = fVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC0457pe interfaceC0457pe, View view, Continuation<? super Unit> continuation) {
        CapsulePage$bind$2 capsulePage$bind$2 = new CapsulePage$bind$2(this.this$0, continuation);
        capsulePage$bind$2.L$0 = interfaceC0457pe;
        return capsulePage$bind$2.invokeSuspend(Unit.a);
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

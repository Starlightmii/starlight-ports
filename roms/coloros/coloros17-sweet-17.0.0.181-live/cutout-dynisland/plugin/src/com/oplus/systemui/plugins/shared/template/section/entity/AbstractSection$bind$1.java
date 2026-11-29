package com.oplus.systemui.plugins.shared.template.section.entity;

import android.view.View;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0457pe;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.entity.AbstractSection$bind$1", f = "AbstractSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AbstractSection$bind$1 extends SuspendLambda implements Function3<InterfaceC0457pe, View, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.entity.AbstractSection$bind$1$2, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.entity.AbstractSection$bind$1$2", f = "AbstractSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ d this$0;

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.entity.AbstractSection$bind$1$2$1, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.entity.AbstractSection$bind$1$2$1", f = "AbstractSection.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
        final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ d this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(d dVar, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dVar;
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
                    Lm lmM = this.this$0.c().m();
                    c cVar = new c(this.this$0, 0);
                    this.label = 1;
                    if (lmM.l(cVar, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.entity.AbstractSection$bind$1$2$2, reason: invalid class name and collision with other inner class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.entity.AbstractSection$bind$1$2$2", f = "AbstractSection.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
        final class C00052 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ d this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00052(d dVar, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00052(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
                return ((C00052) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    kotlin.b.b(obj);
                    Lm lmI = this.this$0.c().i();
                    c cVar = new c(this.this$0, 1);
                    this.label = 1;
                    if (lmI.l(cVar, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.entity.AbstractSection$bind$1$2$3, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.entity.AbstractSection$bind$1$2$3", f = "AbstractSection.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
        final class AnonymousClass3 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ d this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(d dVar, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dVar;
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
                    Lm lmD = this.this$0.c().d();
                    c cVar = new c(this.this$0, 2);
                    this.label = 1;
                    if (lmD.l(cVar, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.entity.AbstractSection$bind$1$2$4, reason: invalid class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.entity.AbstractSection$bind$1$2$4", f = "AbstractSection.kt", i = {}, l = {EntranceTypeKt.ENTRANCE_HOST_ID_UMS_AI_FLOW}, m = "invokeSuspend", n = {}, s = {})
        final class AnonymousClass4 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ d this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(d dVar, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dVar;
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
                    Qa qaA = this.this$0.c().a();
                    c cVar = new c(this.this$0, 3);
                    this.label = 1;
                    if (qaA.l(cVar, this) == coroutine_suspended) {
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
        public AnonymousClass2(d dVar, Continuation continuation) {
            super(2, continuation);
            this.this$0 = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj);
            InterfaceC0172f8 interfaceC0172f8 = (InterfaceC0172f8) this.L$0;
            kotlinx.coroutines.a.d(interfaceC0172f8, null, new AnonymousClass1(this.this$0, null), 3);
            kotlinx.coroutines.a.d(interfaceC0172f8, null, new C00052(this.this$0, null), 3);
            kotlinx.coroutines.a.d(interfaceC0172f8, null, new AnonymousClass3(this.this$0, null), 3);
            kotlinx.coroutines.a.d(interfaceC0172f8, null, new AnonymousClass4(this.this$0, null), 3);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractSection$bind$1(d dVar, Continuation continuation) {
        super(3, continuation);
        this.this$0 = dVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC0457pe interfaceC0457pe, View view, Continuation<? super Unit> continuation) {
        AbstractSection$bind$1 abstractSection$bind$1 = new AbstractSection$bind$1(this.this$0, continuation);
        abstractSection$bind$1.L$0 = interfaceC0457pe;
        return abstractSection$bind$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        InterfaceC0457pe interfaceC0457pe = (InterfaceC0457pe) this.L$0;
        Map mapG = this.this$0.g();
        d dVar = this.this$0;
        for (Map.Entry entry : mapG.entrySet()) {
            kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AbstractSection$bind$1$1$1(dVar, entry, null), 3);
            kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AbstractSection$bind$1$1$2(dVar, entry, null), 3);
            ((AbstractC0863a) entry.getValue()).h(((Boolean) dVar.c().b().getValue()).booleanValue());
            kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AbstractSection$bind$1$1$3(dVar, entry, null), 3);
            ((AbstractC0863a) entry.getValue()).g(((Boolean) dVar.c().l().getValue()).booleanValue());
            kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AbstractSection$bind$1$1$4(dVar, entry, null), 3);
            ((AbstractC0863a) entry.getValue()).m(((Boolean) dVar.c().g().getValue()).booleanValue());
            kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AbstractSection$bind$1$1$5(dVar, entry, null), 3);
        }
        kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new AnonymousClass2(this.this$0, null), 3);
        return Unit.a;
    }
}

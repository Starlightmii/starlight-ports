package com.oplus.systemui.plugins.shared.template.page.entity;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0457pe;
import com.oplus.systemui.plugins.shared.template.component.model.C0846b;
import com.oplus.systemui.plugins.shared.template.component.model.C0853i;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.C0855k;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0852h;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.systemui.plugins.shared.template.page.view.PageBackgroundView;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.Q;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.entity.SingleCardPage$bind$1", f = "SingleCardPage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SingleCardPage$bind$1 extends SuspendLambda implements Function3<InterfaceC0457pe, View, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ t this$0;

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.entity.SingleCardPage$bind$1$1, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.entity.SingleCardPage$bind$1$1", f = "SingleCardPage.kt", i = {}, l = {236}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ t this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(t tVar, Continuation continuation) {
            super(2, continuation);
            this.this$0 = tVar;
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
                t tVar = this.this$0;
                C0294jj c0294jj = tVar.j.o;
                s sVar = new s(tVar, 0);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(sVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.entity.SingleCardPage$bind$1$2, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.entity.SingleCardPage$bind$1$2", f = "SingleCardPage.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ t this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(t tVar, Continuation continuation) {
            super(2, continuation);
            this.this$0 = tVar;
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
                t tVar = this.this$0;
                C0294jj c0294jj = tVar.j.k;
                s sVar = new s(tVar, 1);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(sVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.entity.SingleCardPage$bind$1$3, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.entity.SingleCardPage$bind$1$3", f = "SingleCardPage.kt", i = {}, l = {246}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass3 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ t this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(t tVar, Continuation continuation) {
            super(2, continuation);
            this.this$0 = tVar;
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
                t tVar = this.this$0;
                C0294jj c0294jj = (C0294jj) tVar.j.a;
                s sVar = new s(tVar, 2);
                this.label = 1;
                if (((kotlinx.coroutines.flow.p) c0294jj.b).l(sVar, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.entity.SingleCardPage$bind$1$4, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.entity.SingleCardPage$bind$1$4", f = "SingleCardPage.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass4 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ t this$0;

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.entity.SingleCardPage$bind$1$4$3, reason: invalid class name */
        final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3<Boolean, InterfaceC0856l, Continuation<? super Pair<? extends Boolean, ? extends InterfaceC0856l>>, Object>, SuspendFunction {
            public static final AnonymousClass3 b = new AnonymousClass3();

            public AnonymousClass3() {
                super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Boolean bool, InterfaceC0856l interfaceC0856l, Continuation<? super Pair<? extends Boolean, ? extends InterfaceC0856l>> continuation) {
                return new Pair(Boxing.boxBoolean(bool.booleanValue()), interfaceC0856l);
            }
        }

        /* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.page.entity.SingleCardPage$bind$1$4$4, reason: invalid class name and collision with other inner class name */
        @DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.entity.SingleCardPage$bind$1$4$4", f = "SingleCardPage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        final class C00044 extends SuspendLambda implements Function2<Pair<? extends Boolean, ? extends InterfaceC0856l>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ t this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00044(t tVar, Continuation continuation) {
                super(2, continuation);
                this.this$0 = tVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00044 c00044 = new C00044(this.this$0, continuation);
                c00044.L$0 = obj;
                return c00044;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Pair<? extends Boolean, ? extends InterfaceC0856l> pair, Continuation<? super Unit> continuation) {
                return ((C00044) create(pair, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
                Pair pair = (Pair) this.L$0;
                com.oplus.systemui.plugins.common.util.o.d("Template", "SingleCardPage", "backgroundColor " + pair + " disableBgColor " + ((kotlinx.coroutines.flow.p) this.this$0.j.l.b).getValue(), null, 8);
                t tVar = this.this$0;
                InterfaceC0856l interfaceC0856l = (InterfaceC0856l) pair.d();
                ViewGroup viewGroup = tVar.k;
                viewGroup.setBackground(null);
                if (interfaceC0856l instanceof C0854j) {
                    viewGroup.setBackgroundColor(!((Boolean) ((kotlinx.coroutines.flow.p) tVar.j.l.b).getValue()).booleanValue() ? ((C0854j) interfaceC0856l).a : 0);
                } else if (interfaceC0856l instanceof C0855k) {
                    viewGroup.setBackground(com.heytap.log.core.bean.b.L(((C0855k) interfaceC0856l).a));
                } else {
                    if (!(interfaceC0856l instanceof C0853i)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    InterfaceC0852h interfaceC0852h = ((C0853i) interfaceC0856l).a;
                    if (interfaceC0852h instanceof C0846b) {
                        viewGroup.setBackground(com.heytap.log.core.bean.b.L(((C0846b) interfaceC0852h).a));
                    }
                }
                if (((Boolean) pair.c()).booleanValue()) {
                    t tVar2 = this.this$0;
                    int i = tVar2.x;
                    Q q = tVar2.j;
                    com.oplus.systemui.plugins.common.util.o.d("Template", "SingleCardPage", "curBgColor " + i + " newBg " + ((kotlinx.coroutines.flow.p) q.m.b).getValue(), null, 8);
                    InterfaceC0856l interfaceC0856l2 = (InterfaceC0856l) ((kotlinx.coroutines.flow.p) q.m.b).getValue();
                    int i2 = interfaceC0856l2 instanceof C0854j ? ((C0854j) interfaceC0856l2).a : 0;
                    if (tVar2.x != i2) {
                        tVar2.x = i2;
                        com.oplus.systemui.plugins.shared.template.animator.page.d dVar = tVar2.d;
                        if (dVar != null) {
                            dVar.onStatusChanged("onCardBgColorChanged", new Bundle());
                        }
                    }
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(t tVar, Continuation continuation) {
            super(2, continuation);
            this.this$0 = tVar;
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
                t tVar = this.this$0;
                Q q = tVar.j;
                kotlinx.coroutines.flow.k kVar = new kotlinx.coroutines.flow.k(q.l, q.m, AnonymousClass3.b);
                C00044 c00044 = new C00044(tVar, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.c.a(kVar, c00044, this) == coroutine_suspended) {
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
    public SingleCardPage$bind$1(t tVar, Continuation continuation) {
        super(3, continuation);
        this.this$0 = tVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC0457pe interfaceC0457pe, View view, Continuation<? super Unit> continuation) {
        SingleCardPage$bind$1 singleCardPage$bind$1 = new SingleCardPage$bind$1(this.this$0, continuation);
        singleCardPage$bind$1.L$0 = interfaceC0457pe;
        return singleCardPage$bind$1.invokeSuspend(Unit.a);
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
        t tVar = this.this$0;
        PageBackgroundView pageBackgroundView = tVar.u;
        if (pageBackgroundView != null) {
            kotlinx.coroutines.a.d(androidx.lifecycle.a.a(interfaceC0457pe), null, new SingleCardPage$bind$1$5$1(tVar, pageBackgroundView, null), 3);
        }
        return Unit.a;
    }
}

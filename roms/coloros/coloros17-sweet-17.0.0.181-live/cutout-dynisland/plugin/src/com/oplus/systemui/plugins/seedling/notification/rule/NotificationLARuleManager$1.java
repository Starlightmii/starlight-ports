package com.oplus.systemui.plugins.seedling.notification.rule;

import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.k;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.seedling.notification.rule.NotificationLARuleManager$1", f = "NotificationLARuleManager.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
final class NotificationLARuleManager$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ d this$0;

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.notification.rule.NotificationLARuleManager$1$1, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.seedling.notification.rule.NotificationLARuleManager$1$1", f = "NotificationLARuleManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function3<Set<? extends a>, Set<? extends NotificationLAStyle>, Continuation<? super Unit>, Object> {
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Set<? extends a> set, Set<? extends NotificationLAStyle> set2, Continuation<? super Unit> continuation) {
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

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.notification.rule.NotificationLARuleManager$1$2, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.seedling.notification.rule.NotificationLARuleManager$1$2", f = "NotificationLARuleManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass2 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(d dVar, Continuation continuation) {
            super(2, continuation);
            this.this$0 = dVar;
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
            d dVar = this.this$0;
            Object obj2 = d.c;
            dVar.getClass();
            o.t("Notification", "NotificationLARuleManager", "notifyRuleChanged");
            CallHandler.Companion.getInstance().notifyLiveAlertRuleChanged();
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationLARuleManager$1(d dVar, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationLARuleManager$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((NotificationLARuleManager$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            kotlin.b.b(obj);
            b bVar = this.this$0.a;
            Qa qaB = kotlinx.coroutines.flow.c.b(new k(bVar.b, bVar.d, new AnonymousClass1(3, null)));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
            this.label = 1;
            if (kotlinx.coroutines.flow.c.a(qaB, anonymousClass2, this) == coroutine_suspended) {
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

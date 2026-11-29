package com.pantanal.server.content.decision.cardsupport.shelf;

import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.systemui.plugins.r8.ExecutorC0618v8;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.R8;
import com.pantanal.server.content.recommendlist.ListObserver;
import com.pantanal.server.content.recommendlist.ServiceInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.pantanal.server.content.decision.cardsupport.shelf.ShelfDecisionCenter$query$1", f = "ShelfDecisionCenter.kt", i = {}, l = {VibrateUtils.VIBRATE_SOFT_MIN_INTENSITY}, m = "invokeSuspend", n = {}, s = {})
final class ShelfDecisionCenter$query$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShelfDecisionCenter$query$1(2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((ShelfDecisionCenter$query$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            kotlin.b.b(obj);
            ExecutorC0618v8 executorC0618v8 = R8.c;
            ShelfDecisionCenter$query$1$newList$1 shelfDecisionCenter$query$1$newList$1 = new ShelfDecisionCenter$query$1$newList$1(2, null);
            this.label = 1;
            obj = kotlinx.coroutines.a.f(executorC0618v8, shelfDecisionCenter$query$1$newList$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj);
        }
        List<ServiceInfo> list = (List) obj;
        ListObserver listObserver = b.d;
        if (listObserver != null) {
            listObserver.onListChanged(list, null);
        }
        return Unit.a;
    }
}

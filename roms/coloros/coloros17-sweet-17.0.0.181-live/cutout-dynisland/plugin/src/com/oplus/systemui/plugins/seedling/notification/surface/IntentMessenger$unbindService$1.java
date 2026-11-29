package com.oplus.systemui.plugins.seedling.notification.surface;

import com.android.systemui.plugins.statusbar.UserProxy;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.seedling.notification.surface.IntentMessenger$unbindService$1", f = "IntentMessenger.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class IntentMessenger$unbindService$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntentMessenger$unbindService$1(b bVar, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        IntentMessenger$unbindService$1 intentMessenger$unbindService$1 = new IntentMessenger$unbindService$1(this.this$0, continuation);
        intentMessenger$unbindService$1.L$0 = obj;
        return intentMessenger$unbindService$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((IntentMessenger$unbindService$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        o.d("Notification", "IntentMessenger", "[unbindService] scheduled: ".concat(this.this$0.c), null, 8);
        b bVar = this.this$0;
        try {
            Object value = bVar.h.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((UserProxy) value).unbindService(bVar.a, bVar.b, bVar.k);
            Unit unit = Unit.a;
        } catch (Throwable th) {
            kotlin.b.a(th);
        }
        b bVar2 = this.this$0;
        synchronized (bVar2.i) {
            bVar2.g = null;
            Unit unit2 = Unit.a;
        }
        this.this$0.j.set(0);
        return Unit.a;
    }
}

package com.oplus.systemui.plugins.seedling.notification.surface;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.seedling.notification.surface.IntentMessenger$sendMessage$1", f = "IntentMessenger.kt", i = {0}, l = {212}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class IntentMessenger$sendMessage$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bundle $data;
    final /* synthetic */ int $what;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntentMessenger$sendMessage$1(int i, Bundle bundle, b bVar, Continuation continuation) {
        super(2, continuation);
        this.$what = i;
        this.$data = bundle;
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        IntentMessenger$sendMessage$1 intentMessenger$sendMessage$1 = new IntentMessenger$sendMessage$1(this.$what, this.$data, this.this$0, continuation);
        intentMessenger$sendMessage$1.L$0 = obj;
        return intentMessenger$sendMessage$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((IntentMessenger$sendMessage$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object objA = null;
        if (i == 0) {
            kotlin.b.b(obj);
            InterfaceC0172f8 interfaceC0172f8 = (InterfaceC0172f8) this.L$0;
            o.d("Notification", "IntentMessenger", "[sendMessage] " + this.$what + ", data=" + this.$data + ", msgSender=" + this.this$0.g, null, 8);
            b bVar = this.this$0;
            this.L$0 = interfaceC0172f8;
            this.label = 1;
            if (b.a(bVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj);
        }
        Message messageObtain = Message.obtain((Handler) null, this.$what);
        messageObtain.replyTo = this.this$0.f;
        messageObtain.setData(this.$data);
        b bVar2 = this.this$0;
        try {
            synchronized (bVar2.i) {
                Messenger messenger = bVar2.g;
                if (messenger != null) {
                    messenger.send(messageObtain);
                    objA = Unit.a;
                }
            }
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.heytap.log.a.q(8, "[sendMessage] exception ", thA.getMessage(), "Notification", "IntentMessenger");
        }
        return Unit.a;
    }
}

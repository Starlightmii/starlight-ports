package com.pantanal.server.content.upkmanage.config;

import com.oplus.systemui.plugins.r8.ExecutorC0618v8;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.R8;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.pantanal.server.content.upkmanage.config.IServiceListCenter$queryAndNotify$1", f = "IServiceListCenter.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
final class IServiceListCenter$queryAndNotify$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IServiceListCenter$queryAndNotify$1(a aVar, Continuation continuation) {
        super(2, continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new IServiceListCenter$queryAndNotify$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((IServiceListCenter$queryAndNotify$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            b.b(obj);
            ExecutorC0618v8 executorC0618v8 = R8.c;
            IServiceListCenter$queryAndNotify$1$newList$1 iServiceListCenter$queryAndNotify$1$newList$1 = new IServiceListCenter$queryAndNotify$1$newList$1(this.this$0, null);
            this.label = 1;
            obj = kotlinx.coroutines.a.f(executorC0618v8, iServiceListCenter$queryAndNotify$1$newList$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b.b(obj);
        }
        this.this$0.getClass();
        return Unit.a;
    }
}

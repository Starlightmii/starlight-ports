package com.oplus.seedling.sdk.plugin;

import com.oplus.seedling.sdk.callback.InitCallback;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.oplus.seedling.sdk.plugin.PluginManager$handleInitAsync$1$1", f = "PluginManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class PluginManager$handleInitAsync$1$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ InitCallback $initCallback;
    final /* synthetic */ PluginManager.InstallMonitor $installMonitorCallback;
    int label;
    final /* synthetic */ PluginManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PluginManager$handleInitAsync$1$1(PluginManager pluginManager, PluginManager.InstallMonitor installMonitor, InitCallback initCallback, Continuation<? super PluginManager$handleInitAsync$1$1> continuation) {
        super(2, continuation);
        this.this$0 = pluginManager;
        this.$installMonitorCallback = installMonitor;
        this.$initCallback = initCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PluginManager$handleInitAsync$1$1(this.this$0, this.$installMonitorCallback, this.$initCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((PluginManager$handleInitAsync$1$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj);
        this.this$0.invokeInitSdk(this.$installMonitorCallback, this.$initCallback);
        return Unit.a;
    }
}

package com.oplus.seedling.sdk;

import com.oplus.seedling.sdk.callback.InitCallback;
import com.oplus.systemui.plugins.r8.AbstractC0212gk;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.oplus.seedling.sdk.SeedlingSdk$buildInitCallbackWrapper$1$onPluginCheckUpdateResult$1", f = "SeedlingSdk.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SeedlingSdk$buildInitCallbackWrapper$1$onPluginCheckUpdateResult$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $downloadSize;
    final /* synthetic */ InitCallback $entranceCallBack;
    final /* synthetic */ int $newVersion;
    final /* synthetic */ int $oldVersion;
    final /* synthetic */ int $status;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeedlingSdk$buildInitCallbackWrapper$1$onPluginCheckUpdateResult$1(InitCallback initCallback, int i, int i2, int i3, long j, Continuation<? super SeedlingSdk$buildInitCallbackWrapper$1$onPluginCheckUpdateResult$1> continuation) {
        super(2, continuation);
        this.$entranceCallBack = initCallback;
        this.$status = i;
        this.$newVersion = i2;
        this.$oldVersion = i3;
        this.$downloadSize = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SeedlingSdk$buildInitCallbackWrapper$1$onPluginCheckUpdateResult$1(this.$entranceCallBack, this.$status, this.$newVersion, this.$oldVersion, this.$downloadSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((SeedlingSdk$buildInitCallbackWrapper$1$onPluginCheckUpdateResult$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj);
        AbstractC0212gk.a("panta:sdk:SeedlingSdk.InitCb.pluginCheckUpdateResult");
        this.$entranceCallBack.onPluginCheckUpdateResult(this.$status, this.$newVersion, this.$oldVersion, this.$downloadSize);
        AbstractC0212gk.b();
        return Unit.a;
    }
}

package com.oplus.seedling.sdk;

import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.callback.InitCallback;
import com.oplus.systemui.plugins.r8.AbstractC0212gk;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Oh;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.oplus.seedling.sdk.SeedlingSdk$buildInitCallbackWrapper$1$onFailed$1", f = "SeedlingSdk.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SeedlingSdk$buildInitCallbackWrapper$1$onFailed$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ InitCallback $entranceCallBack;
    final /* synthetic */ int $errorCode;
    final /* synthetic */ String $errorMsg;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeedlingSdk$buildInitCallbackWrapper$1$onFailed$1(int i, String str, InitCallback initCallback, Continuation<? super SeedlingSdk$buildInitCallbackWrapper$1$onFailed$1> continuation) {
        super(2, continuation);
        this.$errorCode = i;
        this.$errorMsg = str;
        this.$entranceCallBack = initCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SeedlingSdk$buildInitCallbackWrapper$1$onFailed$1(this.$errorCode, this.$errorMsg, this.$entranceCallBack, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((SeedlingSdk$buildInitCallbackWrapper$1$onFailed$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj);
        String entrancePkgName$pantanal_client_release = SeedlingSdk.INSTANCE.getEntrancePkgName$pantanal_client_release();
        int i = this.$errorCode;
        String str = this.$errorMsg;
        StringBuilder sbL = a.l(i, "notify entrance sdk init fail, pkgName:", entrancePkgName$pantanal_client_release, ", errorCode:", ", errorMsg:");
        sbL.append(str);
        ILog.DefaultImpls.e$default(Oh.b, "SeedlingSdkInterface", sbL.toString(), false, null, false, 0, false, null, 252, null);
        AbstractC0212gk.a("panta:sdk:SeedlingSdk.InitCb.failed");
        this.$entranceCallBack.onFailed(this.$errorCode, this.$errorMsg);
        AbstractC0212gk.b();
        return Unit.a;
    }
}

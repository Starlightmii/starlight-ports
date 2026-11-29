package com.pantanal.server.content.upkmanage.protocol;

import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.C0272ip;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ze;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.pantanal.server.content.upkmanage.protocol.UpkDaoRoomImpl$watchDatabase$1", f = "UpkDaoRoomImpl.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
final class UpkDaoRoomImpl$watchDatabase$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpkDaoRoomImpl$watchDatabase$1(a aVar, Continuation continuation) {
        super(2, continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UpkDaoRoomImpl$watchDatabase$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((UpkDaoRoomImpl$watchDatabase$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Throwable thA;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                b.b(obj);
                a aVar = this.this$0;
                Ze.e("UpkDaoRoomImpl", "call watchDatabase..");
                List<String> listJ = aVar.a().j();
                if (listJ != null) {
                    for (String str : listJ) {
                        Ze.b("FileUtils", Intrinsics.stringPlus("delete file:", str));
                        if (str != null && str.length() != 0) {
                            AbstractC0324kl.I(new File(str));
                        }
                    }
                }
                aVar.a().f();
                Qa qaG = aVar.a().g();
                if (qaG == null) {
                    objA = null;
                } else {
                    C0272ip c0272ip = new C0272ip(aVar);
                    this.label = 1;
                    if (qaG.l(c0272ip, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                thA = Result.a(objA);
                if (thA != null) {
                    Ze.c("UpkDaoRoomImpl", Intrinsics.stringPlus("watchDatabase exception:", thA.getMessage()));
                }
                return Unit.a;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b.b(obj);
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        thA = Result.a(objA);
        if (thA != null) {
            Ze.c("UpkDaoRoomImpl", Intrinsics.stringPlus("watchDatabase exception:", thA.getMessage()));
        }
        return Unit.a;
    }
}

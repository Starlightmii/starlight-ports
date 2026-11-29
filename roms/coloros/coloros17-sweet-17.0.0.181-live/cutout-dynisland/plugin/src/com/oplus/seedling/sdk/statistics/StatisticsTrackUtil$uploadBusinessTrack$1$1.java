package com.oplus.seedling.sdk.statistics;

import android.content.Context;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.pantanal.track.TrackUtil;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Oh;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.oplus.seedling.sdk.statistics.StatisticsTrackUtil$uploadBusinessTrack$1$1", f = "StatisticsTrackUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class StatisticsTrackUtil$uploadBusinessTrack$1$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Map<String, String> $data;
    final /* synthetic */ String $eventId;
    final /* synthetic */ String $logTag;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatisticsTrackUtil$uploadBusinessTrack$1$1(Map<String, String> map, Context context, String str, String str2, Continuation<? super StatisticsTrackUtil$uploadBusinessTrack$1$1> continuation) {
        super(2, continuation);
        this.$data = map;
        this.$context = context;
        this.$logTag = str;
        this.$eventId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StatisticsTrackUtil$uploadBusinessTrack$1$1(this.$data, this.$context, this.$logTag, this.$eventId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((StatisticsTrackUtil$uploadBusinessTrack$1$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LinkedHashMap linkedHashMapP;
        Object objA;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.b(obj);
        Map<String, String> map = this.$data;
        Context context = this.$context;
        String str = this.$logTag;
        String str2 = this.$eventId;
        if (map != null) {
            try {
                linkedHashMapP = a.P(map);
            } catch (Throwable th) {
                objA = b.a(th);
            }
        } else {
            linkedHashMapP = null;
        }
        if (linkedHashMapP != null) {
        }
        TrackUtil.uploadBusinessTrack(context, str, str2, linkedHashMapP != null ? a.N(linkedHashMapP) : null);
        ILog.DefaultImpls.d$default(Oh.b, "StatisticsTrackUtil", "uploadBusinessTrack success, eventId: " + str2 + ", mutableMap: " + linkedHashMapP, false, null, false, 0, false, null, 252, null);
        objA = Unit.a;
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "StatisticsTrackUtil", com.heytap.log.a.B("uploadBusinessTrack error, msg: ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
        return Unit.a;
    }
}

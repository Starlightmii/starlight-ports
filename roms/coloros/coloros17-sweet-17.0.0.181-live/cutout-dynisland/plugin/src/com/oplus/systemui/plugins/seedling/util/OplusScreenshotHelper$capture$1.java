package com.oplus.systemui.plugins.seedling.util;

import com.coui.appcompat.vibrateutil.VibrateUtils;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.seedling.util.OplusScreenshotHelper", f = "OplusScreenshotHelper.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3}, l = {141, VibrateUtils.TYPE_STEPABLE_REGULATE, 156, 158}, m = "capture", n = {"context", "from", "$this$capture_u24lambda_u247", "options", "shouldExclude", "context", "from", "$this$capture_u24lambda_u247", "allVisibleWindowInfo", "context", "from", "$this$capture_u24lambda_u247", "it", "from"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0"})
final class OplusScreenshotHelper$capture$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusScreenshotHelper$capture$1(h hVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return h.a(this.this$0, null, null, false, false, this);
    }
}

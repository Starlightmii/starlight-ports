package com.oplus.systemui.plugins.r8;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.q3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0474q3 {
    public static final C0309k6 a = new C0309k6(-1, null, null, 0);
    public static final int b = AbstractC0510rc.C(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");
    public static final int c = AbstractC0510rc.C(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");
    public static final C0248i0 d = new C0248i0(12, "BUFFERED");
    public static final C0248i0 e = new C0248i0(12, "SHOULD_BUFFER");
    public static final C0248i0 f = new C0248i0(12, "S_RESUMING_BY_RCV");
    public static final C0248i0 g = new C0248i0(12, "RESUMING_BY_EB");
    public static final C0248i0 h = new C0248i0(12, "POISONED");
    public static final C0248i0 i = new C0248i0(12, "DONE_RCV");
    public static final C0248i0 j = new C0248i0(12, "INTERRUPTED_SEND");
    public static final C0248i0 k = new C0248i0(12, "INTERRUPTED_RCV");
    public static final C0248i0 l = new C0248i0(12, "CHANNEL_CLOSED");
    public static final C0248i0 m = new C0248i0(12, "SUSPEND");
    public static final C0248i0 n = new C0248i0(12, "SUSPEND_NO_WAITER");
    public static final C0248i0 o = new C0248i0(12, "FAILED");
    public static final C0248i0 p = new C0248i0(12, "NO_RECEIVE_RESULT");
    public static final C0248i0 q = new C0248i0(12, "CLOSE_HANDLER_CLOSED");
    public static final C0248i0 r = new C0248i0(12, "CLOSE_HANDLER_INVOKED");
    public static final C0248i0 s = new C0248i0(12, "NO_CLOSE_CAUSE");

    public static final boolean a(B5 b5, Object obj, Function1 function1) {
        C5 c5 = (C5) b5;
        if (c5.y(function1, obj) == null) {
            return false;
        }
        c5.m(c5.d);
        return true;
    }
}

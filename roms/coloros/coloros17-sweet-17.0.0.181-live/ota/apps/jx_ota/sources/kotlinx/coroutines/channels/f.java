package kotlinx.coroutines.channels;

import com.allawn.cryptography.entity.ExceptionCode;
import com.oplus.thirdkit.sdk.util.Constants;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f11027a = new m(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f11028b = kotlinx.coroutines.internal.a.l("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);
    public static final int c = kotlinx.coroutines.internal.a.l("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR, 0, 0, 12);
    public static final com.google.gson.internal.b d = new com.google.gson.internal.b("BUFFERED", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.gson.internal.b f11029e = new com.google.gson.internal.b("SHOULD_BUFFER", 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.gson.internal.b f11030f = new com.google.gson.internal.b("S_RESUMING_BY_RCV", 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.gson.internal.b f11031g = new com.google.gson.internal.b("RESUMING_BY_EB", 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.gson.internal.b f11032h = new com.google.gson.internal.b("POISONED", 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.gson.internal.b f11033i = new com.google.gson.internal.b("DONE_RCV", 2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.google.gson.internal.b f11034j = new com.google.gson.internal.b("INTERRUPTED_SEND", 2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.gson.internal.b f11035k = new com.google.gson.internal.b("INTERRUPTED_RCV", 2);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.google.gson.internal.b f11036l = new com.google.gson.internal.b("CHANNEL_CLOSED", 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.google.gson.internal.b f11037m = new com.google.gson.internal.b("SUSPEND", 2);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final com.google.gson.internal.b f11038n = new com.google.gson.internal.b("SUSPEND_NO_WAITER", 2);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final com.google.gson.internal.b f11039o = new com.google.gson.internal.b(Constants.REPAIR_RESULT_FAILED, 2);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.google.gson.internal.b f11040p = new com.google.gson.internal.b("NO_RECEIVE_RESULT", 2);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final com.google.gson.internal.b f11041q = new com.google.gson.internal.b("CLOSE_HANDLER_CLOSED", 2);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final com.google.gson.internal.b f11042r = new com.google.gson.internal.b("CLOSE_HANDLER_INVOKED", 2);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.google.gson.internal.b f11043s = new com.google.gson.internal.b("NO_CLOSE_CAUSE", 2);

    public static final boolean a(kotlinx.coroutines.g gVar, Object obj, sf.d dVar) {
        com.google.gson.internal.b bVarO = gVar.o(obj, dVar);
        if (bVarO == null) {
            return false;
        }
        gVar.x(bVarO);
        return true;
    }
}

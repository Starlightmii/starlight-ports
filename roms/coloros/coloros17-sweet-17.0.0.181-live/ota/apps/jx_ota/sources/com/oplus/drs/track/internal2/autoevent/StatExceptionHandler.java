package com.oplus.drs.track.internal2.autoevent;

import android.content.Context;
import com.oplus.drs.track.TrackApi;
import com.oplus.drs.track.routing.TrackApiRouter;
import i6.e;
import kotlin.Metadata;
import s4.a;
import zb.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/oplus/drs/track/internal2/autoevent/StatExceptionHandler;", "", "<init>", "()V", "Lkotlin/n;", "init$obus_sdk_release", "init", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StatExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final StatExceptionHandler f7844a = new StatExceptionHandler();

    private StatExceptionHandler() {
    }

    public final void init$obus_sdk_release() {
        a.f12973h = new ac.a(1);
        TrackApi.Companion.getClass();
        TrackApi instanceForApp = TrackApiRouter.f7871a.getInstanceForApp();
        if ((instanceForApp != null ? instanceForApp.getExceptionProcess() : null) == null && instanceForApp != null) {
            instanceForApp.setExceptionProcess(new e(21));
        }
        Context contextS = a8.e.s();
        b bVar = new b();
        if (ac.b.f219b == null) {
            ac.b.f219b = contextS;
        }
        bVar.f13811a = 30388L;
        bVar.a(new k9.a(21));
    }
}

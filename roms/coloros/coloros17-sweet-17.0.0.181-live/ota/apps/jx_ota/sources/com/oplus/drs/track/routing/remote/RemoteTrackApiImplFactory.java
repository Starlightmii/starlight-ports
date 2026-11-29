package com.oplus.drs.track.routing.remote;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.drs.track.ITrackApi;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/drs/track/routing/remote/RemoteTrackApiImplFactory;", "Lcom/oplus/drs/track/impl/a;", "<init>", "()V", "", "appId", "Lcom/oplus/drs/track/ITrackApi;", "createTrackApi", "(J)Lcom/oplus/drs/track/ITrackApi;", "Landroid/content/Context;", "context", "Lcom/oplus/drs/rom/sdk/comm/b;", "staticConfig", "Lkotlin/n;", "staticInit", "(Landroid/content/Context;Lcom/oplus/drs/rom/sdk/comm/b;)V", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RemoteTrackApiImplFactory extends com.oplus.drs.track.impl.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RemoteTrackApiImplFactory f7878b = new RemoteTrackApiImplFactory();

    private RemoteTrackApiImplFactory() {
    }

    @Override // com.oplus.drs.track.impl.a
    public ITrackApi createTrackApi(long appId) {
        return new c(appId);
    }

    @Override // com.oplus.drs.track.routing.ITrackApiFactory
    public void staticInit(Context context, com.oplus.drs.rom.sdk.comm.b staticConfig) {
        j.g(context, "context");
        j.g(staticConfig, "staticConfig");
        com.oplus.drs.rom.sdk.comm.log.c.e("RemoteTrackApiImplFactory", "staticInit START", new Object[0]);
        e9.a.b0(context.getApplicationContext(), false);
        u8.a.b().c(context);
        u8.a.b().f13286b = true;
        d.a(context);
        x8.b.b(context);
        boolean z10 = staticConfig.f7696m;
        x8.b.f(z10);
        com.oplus.drs.rom.sdk.comm.log.c.e("RemoteTrackApiImplFactory", "DrsCore.setForceJsonSerialization: " + z10, new Object[0]);
        Context context2 = q8.a.f12647a;
        if (!TextUtils.isEmpty("4.2.8.0")) {
            q8.a.d = "4.2.8.0";
        }
        com.oplus.drs.rom.sdk.comm.log.c.e("RemoteTrackApiImplFactory", "DrsCore initialized for failover support", new Object[0]);
        re.c.D(context);
        com.oplus.drs.rom.sdk.comm.log.c.e("RemoteTrackApiImplFactory", "IPCServerManager initialized", new Object[0]);
        sb.b.a(context);
        com.oplus.drs.rom.sdk.comm.log.c.e("RemoteTrackApiImplFactory", "staticInit COMPLETE", new Object[0]);
    }
}

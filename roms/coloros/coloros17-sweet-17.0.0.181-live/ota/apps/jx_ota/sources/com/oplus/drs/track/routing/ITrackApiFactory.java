package com.oplus.drs.track.routing;

import android.content.Context;
import com.oplus.drs.rom.sdk.comm.b;
import com.oplus.drs.track.ITrackApi;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/drs/track/routing/ITrackApiFactory;", "", "Landroid/content/Context;", "context", "Lcom/oplus/drs/rom/sdk/comm/b;", "staticConfig", "Lkotlin/n;", "staticInit", "(Landroid/content/Context;Lcom/oplus/drs/rom/sdk/comm/b;)V", "", "appId", "Lcom/oplus/drs/track/ITrackApi;", "getInstance", "(J)Lcom/oplus/drs/track/ITrackApi;", "getInstanceForApp", "()Lcom/oplus/drs/track/ITrackApi;", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ITrackApiFactory {
    ITrackApi getInstance(long appId);

    ITrackApi getInstanceForApp();

    void staticInit(Context context, b staticConfig);
}

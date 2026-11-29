package com.oplus.drs.track.internal2.common;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.j;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppLifeManager f7853a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppLifeManager appLifeManager, Looper looper) {
        super(looper);
        this.f7853a = appLifeManager;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) throws JSONException {
        j.g(msg, "msg");
        Object obj = msg.obj;
        j.e(obj, "null cannot be cast to non-null type java.lang.ref.WeakReference<android.app.Activity>");
        Activity activity = (Activity) ((WeakReference) obj).get();
        if (activity == null) {
            com.oplus.drs.rom.sdk.comm.log.c.g("Handler", "Activity is null, message not handled: " + msg.what, null, new Object[0]);
            return;
        }
        int i9 = msg.what;
        AppLifeManager appLifeManager = this.f7853a;
        if (i9 == 1100) {
            appLifeManager.handleStartedMessage(activity);
        } else {
            if (i9 != 1200) {
                return;
            }
            appLifeManager.handleStoppedMessage(activity);
        }
    }
}

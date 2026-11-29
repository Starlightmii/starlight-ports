package com.google.android.setupcompat.internal;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static c f5935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f5936f = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadPoolExecutor f5938b = a.f5933b.f5934a;
    public final ThreadPoolExecutor c = a.c.f5934a;
    public final long d = f5936f;

    public c(Context context) {
        this.f5937a = context;
    }

    public static synchronized c a(Context context) {
        try {
            if (f5935e == null) {
                f5935e = new c(context.getApplicationContext());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5935e;
    }

    public final void b(int i9, Bundle bundle) {
        try {
            this.f5938b.execute(new ae.c(this, i9, bundle, 2));
        } catch (RejectedExecutionException e3) {
            Log.e("SucServiceInvoker", String.format("Metric of type %d dropped since queue is full.", Integer.valueOf(i9)), e3);
        }
    }
}

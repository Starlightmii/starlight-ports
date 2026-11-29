package com.bumptech.glide.manager;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a0;
import androidx.fragment.app.q0;
import androidx.lifecycle.w;
import g3.u;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Handler.Callback {
    public static final w6.e d = new w6.e(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.bumptech.glide.l f2977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r2.b f2978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x1.i f2979c = new x1.i(d);

    public h() {
        File file = u.d;
        this.f2978b = new r2.b(11);
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public final com.bumptech.glide.l b(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        char[] cArr = s3.o.f8879a;
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                if (!(Looper.myLooper() == Looper.getMainLooper())) {
                    return b(fragmentActivity.getApplicationContext());
                }
                if (fragmentActivity.isDestroyed()) {
                    throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
                }
                this.f2978b.getClass();
                Activity activityA = a(fragmentActivity);
                boolean z10 = activityA == null || !activityA.isFinishing();
                com.bumptech.glide.b bVarA = com.bumptech.glide.b.a(fragmentActivity.getApplicationContext());
                q0 q0Var = ((a0) fragmentActivity.f1446s.f1601b).d;
                x1.i iVar = this.f2979c;
                iVar.getClass();
                s3.o.a();
                w wVar = fragmentActivity.d;
                s3.o.a();
                com.bumptech.glide.l lVar = (com.bumptech.glide.l) ((HashMap) iVar.f10276b).get(wVar);
                if (lVar != null) {
                    return lVar;
                }
                LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(wVar);
                r2.b bVar = new r2.b(iVar, q0Var);
                ((w6.e) iVar.f10277c).getClass();
                com.bumptech.glide.l lVar2 = new com.bumptech.glide.l(bVarA, lifecycleLifecycle, bVar, fragmentActivity);
                ((HashMap) iVar.f10276b).put(wVar, lVar2);
                lifecycleLifecycle.c(new f(iVar, wVar));
                if (z10) {
                    lVar2.h();
                }
                return lVar2;
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return b(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.f2977a == null) {
            synchronized (this) {
                try {
                    if (this.f2977a == null) {
                        this.f2977a = new com.bumptech.glide.l(com.bumptech.glide.b.a(context.getApplicationContext()), new r2.b(10), new w6.e(11), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f2977a;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return false;
    }
}

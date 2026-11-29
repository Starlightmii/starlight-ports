package com.coui.animatekit.core.handler;

import android.util.Log;
import i6.e;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ThreadLocal f3165f = new ThreadLocal();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy f3166g = LazyKt.lazy(new sf.a() { // from class: com.coui.animatekit.core.handler.AnimationHandler$Companion$rtAnimationHandler$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final c mo43invoke() {
            return new c(new e(4));
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile a f3167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3168b;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3169e;

    public c(a aVar) {
        this.f3167a = aVar;
    }

    public final void a(b bVar) {
        ArrayList arrayList = this.c;
        if (arrayList.remove(bVar)) {
            if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("AnimationHandler", 3)) {
                int iIdentityHashCode = System.identityHashCode(this);
                int size = arrayList.size();
                String simpleName = bVar.getClass().getSimpleName();
                int iIdentityHashCode2 = System.identityHashCode(bVar);
                StringBuilder sbT = androidx.view.e.t("removeAnimationFrameCallback: handlerId=", iIdentityHashCode, " callbackCount=", size, " callback=");
                sbT.append(simpleName);
                sbT.append("@");
                sbT.append(iIdentityHashCode2);
                Log.d("AnimationHandler", sbT.toString());
            }
        }
    }

    public final void b() {
        if (this.f3169e) {
            if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("AnimationHandler", 3)) {
                Log.d("AnimationHandler", "scheduleNextFrame: skipped (already scheduled) handlerId=" + System.identityHashCode(this) + " callbackCount=" + this.c.size());
                return;
            }
            return;
        }
        this.f3169e = true;
        if (Log.isLoggable("AnimateKit", 3) || Log.isLoggable("AnimationHandler", 3)) {
            Log.d("AnimationHandler", "scheduleNextFrame: posted handlerId=" + System.identityHashCode(this) + " callbackCount=" + this.c.size());
        }
        this.f3167a.g(this);
    }
}

package com.coui.animatekit.core.context;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.j;
import z0.f;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {
    public static final Lazy c = LazyKt.lazy(new sf.a() { // from class: com.coui.animatekit.core.context.AnimationContext$Companion$mainCached$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final a mo43invoke() {
            Looper mainLooper = Looper.getMainLooper();
            j.f(mainLooper, "getMainLooper()");
            return new a(mainLooper);
        }
    });
    public static final ConcurrentHashMap d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Looper f3101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f3102b;

    public a(Looper looper) {
        this.f3101a = looper;
        this.f3102b = new Handler(looper);
    }

    @Override // com.coui.animatekit.core.context.b
    public final f a(f property) {
        j.g(property, "property");
        return null;
    }

    public final void b(sf.a aVar) {
        if (Looper.myLooper() == this.f3101a) {
            aVar.mo43invoke();
        } else {
            this.f3102b.post(new androidx.view.b(aVar));
        }
    }
}

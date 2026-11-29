package com.oplus.systemui.plugins.seedling.engine.utils;

import android.os.Handler;
import com.oplus.systemui.livealert.seedling.origin.z;
import com.oplus.systemui.plugins.common.util.n;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final z a;
    public Function1 b;
    public Function1 c;
    public final AtomicInteger d;
    public final com.oplus.systemui.plugins.seedling.data.interactor.a e;

    public a(z block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.a = block;
        this.d = new AtomicInteger(0);
        this.e = new com.oplus.systemui.plugins.seedling.data.interactor.a(4, this);
    }

    public final void a() {
        if (this.d.compareAndSet(0, 1)) {
            synchronized (this) {
                n.a.removeCallbacks(this.e);
            }
            Function1 function1 = this.b;
            if (function1 != null) {
                function1.invoke(this);
            }
        }
    }

    public final void b() {
        synchronized (this) {
            Handler handler = n.a;
            handler.removeCallbacks(this.e);
            handler.postDelayed(this.e, 2500L);
        }
        this.a.invoke(this);
    }
}

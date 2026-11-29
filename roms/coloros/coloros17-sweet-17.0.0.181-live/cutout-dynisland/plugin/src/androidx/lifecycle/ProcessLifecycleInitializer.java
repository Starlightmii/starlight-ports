package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import com.oplus.systemui.plugins.r8.AbstractC0373me;
import com.oplus.systemui.plugins.r8.C0222h2;
import com.oplus.systemui.plugins.r8.C0345le;
import com.oplus.systemui.plugins.r8.Gc;
import com.oplus.systemui.plugins.r8.Hi;
import com.oplus.systemui.plugins.r8.Ii;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class ProcessLifecycleInitializer implements Gc {
    @Override // com.oplus.systemui.plugins.r8.Gc
    public final List a() {
        return EmptyList.b;
    }

    @Override // com.oplus.systemui.plugins.r8.Gc
    public final Object b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0222h2 c0222h2J = C0222h2.j(context);
        Intrinsics.checkNotNullExpressionValue(c0222h2J, "getInstance(context)");
        if (!((HashSet) c0222h2J.c).contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        AtomicBoolean atomicBoolean = AbstractC0373me.a;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!AbstractC0373me.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0345le());
        }
        Ii ii = Ii.i;
        Intrinsics.checkNotNullParameter(context, "context");
        Ii ii2 = Ii.i;
        ii2.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        ii2.f = new Handler();
        ii2.g.d(Lifecycle$Event.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new Hi(ii2));
        return ii2;
    }
}

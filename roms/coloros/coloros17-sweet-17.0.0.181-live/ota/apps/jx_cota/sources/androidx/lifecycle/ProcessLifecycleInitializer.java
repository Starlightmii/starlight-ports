package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements a1.b {
    @Override // a1.b
    public final List a() {
        return x9.t.f10713a;
    }

    @Override // a1.b
    public final Object b(Context context) {
        ka.i.e(context, "context");
        a1.a aVarC = a1.a.c(context);
        ka.i.d(aVarC, "getInstance(context)");
        if (!aVarC.f20b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!r.f1734a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            ka.i.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new q());
        }
        g0 g0Var = g0.f1692h;
        g0Var.getClass();
        g0Var.f1696e = new Handler();
        g0Var.f1697f.e(m.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        ka.i.c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new f0(g0Var));
        return g0Var;
    }
}

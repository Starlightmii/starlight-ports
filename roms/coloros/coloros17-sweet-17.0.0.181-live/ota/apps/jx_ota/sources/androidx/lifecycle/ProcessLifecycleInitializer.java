package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements l0.b {
    @Override // l0.b
    public final List a() {
        return Collections.emptyList();
    }

    @Override // l0.b
    public final Object b(Context context) {
        if (!l0.a.c(context).f11310b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily. \nPlease ensure that you have: \n<meta-data\n    android:name='androidx.lifecycle.ProcessLifecycleInitializer' \n    android:value='androidx.startup' /> \nunder InitializationProvider in your AndroidManifest.xml");
        }
        if (!v.f1855a.getAndSet(true)) {
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new u());
        }
        r0 r0Var = r0.f1845h;
        r0Var.getClass();
        r0Var.f1848e = new Handler();
        r0Var.f1849f.e(Lifecycle$Event.ON_CREATE);
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new q0(r0Var));
        return r0Var;
    }
}

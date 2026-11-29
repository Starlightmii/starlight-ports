package defpackage;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class uc {
    public final void a(int i) {
        Handler handler = new Handler(Looper.getMainLooper());
        tc tcVar = new tc(0);
        VarHandle.storeStoreFence();
        handler.post(tcVar);
    }

    public final void b(Typeface typeface) {
        Handler handler = new Handler(Looper.getMainLooper());
        y0 y0Var = new y0(1);
        y0Var.c = this;
        y0Var.b = typeface;
        VarHandle.storeStoreFence();
        handler.post(y0Var);
    }

    public abstract void c(Typeface typeface);
}

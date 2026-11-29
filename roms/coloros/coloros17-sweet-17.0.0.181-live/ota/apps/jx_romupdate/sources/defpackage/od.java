package defpackage;

import android.os.Handler;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class od implements Runnable {
    public /* synthetic */ i7 a;
    public /* synthetic */ Handler b;
    public /* synthetic */ j7 c;

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        try {
            objCall = this.a.call();
        } catch (Exception unused) {
            objCall = null;
        }
        Handler handler = this.b;
        y0 y0Var = new y0(2);
        y0Var.c = this;
        y0Var.b = objCall;
        VarHandle.storeStoreFence();
        handler.post(y0Var);
    }
}

package defpackage;

import android.content.Context;
import com.oplusos.romupdate.receiver.UpdateReceiver;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class cg extends Thread {
    public final /* synthetic */ Context a;
    public final /* synthetic */ UpdateReceiver b;

    public cg(UpdateReceiver updateReceiver, Context context) {
        this.b = updateReceiver;
        this.a = context;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Context context = this.a;
        boolean zD = eg.d(context);
        UpdateReceiver updateReceiver = this.b;
        if (zD) {
            int i = UpdateReceiver.c;
            updateReceiver.e();
        }
        int i2 = UpdateReceiver.c;
        updateReceiver.b(context);
    }
}

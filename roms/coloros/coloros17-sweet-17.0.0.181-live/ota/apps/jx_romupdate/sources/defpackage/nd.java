package defpackage;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class nd implements Handler.Callback {
    public /* synthetic */ qd a;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                return true;
            }
            qd qdVar = this.a;
            ((Runnable) message.obj).run();
            synchronized (qdVar.a) {
                qdVar.c.removeMessages(0);
                Handler handler = qdVar.c;
                handler.sendMessageDelayed(handler.obtainMessage(0), qdVar.e);
            }
            return true;
        }
        qd qdVar2 = this.a;
        synchronized (qdVar2.a) {
            try {
                if (qdVar2.c.hasMessages(1)) {
                    return true;
                }
                qdVar2.b.quit();
                qdVar2.b = null;
                qdVar2.c = null;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

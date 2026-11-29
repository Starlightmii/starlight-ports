package defpackage;

import okhttp3.internal.connection.RealConnectionPool;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ic implements Runnable {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;

    public /* synthetic */ ic(int i) {
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((RealConnectionPool) obj).lambda$new$0();
                break;
            case 1:
                ((RealWebSocket) obj).lambda$new$0();
                break;
            default:
                sd sdVar = (sd) obj;
                sdVar.f = true;
                sdVar.a();
                break;
        }
    }
}

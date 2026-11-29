package k3;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6514b;

    public /* synthetic */ g(int i7, Object obj) {
        this.f6513a = i7;
        this.f6514b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f6513a) {
            case 0:
                int i7 = message.what;
                h hVar = (h) this.f6514b;
                if (i7 == 1) {
                    hVar.b((e) message.obj);
                    return true;
                }
                if (i7 == 2) {
                    hVar.d.l((e) message.obj);
                }
                return false;
            default:
                if (message.what != 0) {
                    return false;
                }
                r7.b bVar = (r7.b) this.f6514b;
                if (message.obj != null) {
                    throw new ClassCastException();
                }
                synchronized (bVar.f8510a) {
                    try {
                        throw null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}

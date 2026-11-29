package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.oplus.cota.CotaApplication;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class i extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f334a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f335b;

    public /* synthetic */ i() {
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        switch (this.f334a) {
            case 0:
                int i7 = message.what;
                if (i7 == -3 || i7 == -2 || i7 == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f335b.get(), message.what);
                    break;
                } else if (i7 == 1) {
                    ((DialogInterface) message.obj).dismiss();
                    break;
                }
                break;
            default:
                ka.i.e(message, "msg");
                super.handleMessage(message);
                h8.a aVar = (h8.a) this.f335b.get();
                if (aVar != null) {
                    aVar.f6273b++;
                    Context context = CotaApplication.f5245c;
                    ka.i.d(context, "getContext(...)");
                    h8.b.a(context);
                }
                break;
        }
    }

    public i(WeakReference weakReference) {
        super(Looper.getMainLooper());
        this.f335b = weakReference;
    }
}

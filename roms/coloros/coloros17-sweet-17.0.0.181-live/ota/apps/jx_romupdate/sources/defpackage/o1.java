package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.oplusos.romupdate.receiver.UpdateReceiver;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class o1 extends Handler {
    public final /* synthetic */ int a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o1(Looper looper) {
        super(looper);
        this.a = 2;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                int i = message.what;
                if (i == -3 || i == -2 || i == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) ((WeakReference) this.b).get(), message.what);
                    break;
                } else if (i == 1) {
                    ((DialogInterface) message.obj).dismiss();
                    break;
                }
                break;
            case 1:
                UpdateReceiver updateReceiver = (UpdateReceiver) ((WeakReference) this.b).get();
                if (updateReceiver != null && message.what == 101) {
                    updateReceiver.h(updateReceiver.a, true, "ENGINEER", "");
                }
                break;
            default:
                if (message.what == 2) {
                    ye.j((Context) this.b);
                    break;
                }
                break;
        }
    }
}

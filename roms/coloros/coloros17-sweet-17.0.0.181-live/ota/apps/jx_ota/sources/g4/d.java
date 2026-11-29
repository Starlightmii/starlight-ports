package g4;

import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: loaded from: classes.dex */
public final class d extends com.google.android.gms.internal.common.f {
    @Override // com.google.android.gms.internal.common.f, android.os.Handler
    public final void handleMessage(Message message) {
        int i9 = message.what;
        if (i9 != 1) {
            if (i9 != 2) {
                Log.wtf("BasePendingResult", androidx.view.e.f(i9, "Don't know how to handle message: "), new Exception());
                return;
            } else {
                ((BasePendingResult) message.obj).X(Status.f5031g);
                return;
            }
        }
        Pair pair = (Pair) message.obj;
        androidx.view.e.y(pair.first);
        try {
            throw null;
        } catch (RuntimeException e3) {
            a8.b bVar = BasePendingResult.f5046y;
            throw e3;
        }
    }
}

package b8;

import android.os.Handler;
import android.os.Message;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {
    @Override // b8.b
    public final boolean a() {
        return true;
    }

    @Override // b8.b
    public final void b(Handler handler, Message message) {
        if (handler.hasMessages(100)) {
            g0.a("a", "has message to search, pass");
        } else {
            handler.sendMessageDelayed(message, com.heytap.mcssdk.constant.a.f5015r);
            g0.a("a", "must trigger changed send message delay 5s");
        }
    }
}

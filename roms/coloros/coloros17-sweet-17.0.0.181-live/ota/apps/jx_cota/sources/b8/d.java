package b8;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.atomic.AtomicBoolean;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f2635a = new AtomicBoolean(false);

    @Override // b8.b
    public final boolean a() {
        return !f2635a.get();
    }

    @Override // b8.b
    public final void b(Handler handler, Message message) {
        if (handler.hasMessages(100)) {
            g0.a("d", "TriggerOnce mode has message to search, pass");
        } else {
            handler.sendMessageDelayed(message, com.heytap.mcssdk.constant.a.f5015r);
            g0.a("d", "send message TriggerOnce mode delay 5s");
        }
    }
}

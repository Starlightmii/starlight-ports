package sb;

import android.content.Context;
import com.oplus.drs.rom.sdk.comm.log.c;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.j;
import kotlin.reflect.w;
import xa.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f13058a = new AtomicBoolean(false);

    public static final void a(Context context) {
        j.g(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (!applicationContext.getPackageName().equals(w.u(applicationContext))) {
            c.b("DRS_OBUS_StandaloneEventConsumerBootstrap", "skip: not main process", new Object[0]);
            return;
        }
        AtomicBoolean atomicBoolean = f13058a;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                a aVar = new a();
                a aVar2 = (a) d.f13611a.getAndSet(aVar);
                if (aVar2 == null || aVar2 == aVar) {
                    c.e("DRS_SDK_COMM_StandaloneRouter", "consumer set", new Object[0]);
                } else {
                    c.g("DRS_SDK_COMM_StandaloneRouter", "consumer replaced", null, new Object[0]);
                }
                c.e("DRS_OBUS_StandaloneEventConsumerBootstrap", "StandaloneEventConsumer registered for main process", new Object[0]);
            } catch (Throwable th) {
                atomicBoolean.set(false);
                c.c("DRS_OBUS_StandaloneEventConsumerBootstrap", "registerIfMainProcess failed", th, new Object[0]);
            }
        }
    }
}

package i4;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f9778a;

    public /* synthetic */ t(u uVar) {
        Objects.requireNonNull(uVar);
        this.f9778a = uVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i9 = message.what;
        if (i9 == 0) {
            u uVar = this.f9778a;
            synchronized (uVar.f9782a) {
                try {
                    r rVar = (r) message.obj;
                    s sVar = (s) uVar.f9782a.get(rVar);
                    if (sVar != null && sVar.f9773a.isEmpty()) {
                        if (sVar.c) {
                            r rVar2 = sVar.f9775e;
                            u uVar2 = sVar.f9777g;
                            uVar2.c.removeMessages(1, rVar2);
                            uVar2.d.a(uVar2.f9783b, sVar);
                            sVar.c = false;
                            sVar.f9774b = 2;
                        }
                        uVar.f9782a.remove(rVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i9 != 1) {
            return false;
        }
        u uVar3 = this.f9778a;
        synchronized (uVar3.f9782a) {
            try {
                r rVar3 = (r) message.obj;
                s sVar2 = (s) uVar3.f9782a.get(rVar3);
                if (sVar2 != null && sVar2.f9774b == 3) {
                    String strValueOf = String.valueOf(rVar3);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 47);
                    sb2.append("Timeout waiting for ServiceConnection callback ");
                    sb2.append(strValueOf);
                    Log.e("GmsClientSupervisor", sb2.toString(), new Exception());
                    ComponentName componentName = sVar2.f9776f;
                    if (componentName == null) {
                        rVar3.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = rVar3.f9772b;
                        l.d(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    sVar2.onServiceDisconnected(componentName);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}

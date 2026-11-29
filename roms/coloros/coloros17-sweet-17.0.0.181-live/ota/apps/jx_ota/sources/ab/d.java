package ab;

import android.content.Context;
import android.os.Process;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.b0;
import com.oplus.drs.statistics.agent.DebugAgent;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f208b;
    public final Object c;
    public final Object d;

    public d(b0 b0Var, Lifecycle$Event lifecycle$Event) {
        this.f207a = 1;
        this.f208b = false;
        this.c = b0Var;
        this.d = lifecycle$Event;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f207a) {
            case 0:
                DebugAgent.setDebug((Context) this.c, (String) this.d, this.f208b);
                break;
            case 1:
                if (!this.f208b) {
                    ((b0) this.c).e((Lifecycle$Event) this.d);
                    this.f208b = true;
                }
                break;
            default:
                Integer num = ((r8.b) this.d).d;
                try {
                    if (num == null) {
                        if (this.f208b) {
                            Process.setThreadPriority(10);
                        }
                        ((Runnable) this.c).run();
                    } else {
                        Process.setThreadPriority(num.intValue());
                    }
                    break;
                } catch (Throwable unused) {
                }
                ((Runnable) this.c).run();
                break;
        }
    }

    public d(r8.b bVar, boolean z10, Runnable runnable) {
        this.f207a = 2;
        this.d = bVar;
        this.f208b = z10;
        this.c = runnable;
    }

    public d(Context context, String str, boolean z10) {
        this.f207a = 0;
        this.c = context;
        this.d = str;
        this.f208b = z10;
    }
}

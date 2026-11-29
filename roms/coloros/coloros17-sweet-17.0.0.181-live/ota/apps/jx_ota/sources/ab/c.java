package ab;

import android.content.Context;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.drs.statistics.agent.OnEventAgent;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f206b;
    public final /* synthetic */ String c;
    public final /* synthetic */ OplusTrack d;

    public /* synthetic */ c(OplusTrack oplusTrack, Context context, String str, int i9) {
        this.f205a = i9;
        this.d = oplusTrack;
        this.f206b = context;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f205a) {
            case 0:
                OnEventAgent.onKVEventEnd(this.f206b, this.d.f7757a, this.c, "");
                break;
            case 1:
                OnEventAgent.onEventStart(this.f206b, this.d.f7757a, this.c, "");
                break;
            default:
                OnEventAgent.onEventEnd(this.f206b, this.d.f7757a, this.c, "");
                break;
        }
    }
}

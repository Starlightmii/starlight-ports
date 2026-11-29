package ab;

import android.content.Context;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.drs.statistics.agent.OnEventAgent;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f203b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OplusTrack f204e;

    public /* synthetic */ b(OplusTrack oplusTrack, Context context, String str, String str2, int i9) {
        this.f202a = i9;
        this.f204e = oplusTrack;
        this.f203b = context;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f202a) {
            case 0:
                OnEventAgent.onKVEventEnd(this.f203b, this.f204e.f7757a, this.c, this.d);
                break;
            case 1:
                OnEventAgent.onEventStart(this.f203b, this.f204e.f7757a, this.c, this.d);
                break;
            default:
                OnEventAgent.onEventEnd(this.f203b, this.f204e.f7757a, this.c, this.d);
                break;
        }
    }
}

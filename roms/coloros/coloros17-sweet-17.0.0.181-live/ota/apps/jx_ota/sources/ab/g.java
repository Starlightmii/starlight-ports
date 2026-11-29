package ab;

import android.content.Context;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.drs.statistics.agent.OnEventAgent;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f214b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Map d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ OplusTrack f216f;

    public g(OplusTrack oplusTrack, Context context, int i9, int i10, Map map, Map map2) {
        this.f216f = oplusTrack;
        this.f213a = context;
        this.f214b = i9;
        this.c = i10;
        this.d = map;
        this.f215e = map2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OnEventAgent.onDynamicEvent(this.f213a, this.f216f.f7757a, this.f214b, this.c, this.d, this.f215e);
    }
}

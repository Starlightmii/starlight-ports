package ab;

import android.content.Context;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.drs.statistics.agent.OnEventAgent;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f197b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ OplusTrack f201h;

    public a(OplusTrack oplusTrack, Context context, int i9, int i10, String str, String str2, String str3, Map map) {
        this.f201h = oplusTrack;
        this.f196a = context;
        this.f197b = i9;
        this.c = i10;
        this.d = str;
        this.f198e = str2;
        this.f199f = str3;
        this.f200g = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OnEventAgent.onStaticEvent(this.f196a, this.f201h.f7757a, this.f197b, this.c, this.d, this.f198e, this.f199f, this.f200g);
    }
}

package ta;

import android.content.ContentProviderClient;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import com.google.common.util.concurrent.d0;
import com.google.common.util.concurrent.w;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.i;
import y.e;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13179b;
    public final Object c;

    public /* synthetic */ a(int i9, Object obj, Object obj2) {
        this.f13178a = i9;
        this.c = obj;
        this.f13179b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13178a) {
            case 0:
                ContentProviderClient contentProviderClient = (ContentProviderClient) this.f13179b;
                b bVar = (b) this.c;
                bVar.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z10 = false;
                try {
                    Bundle bundleCall = contentProviderClient.call("support", null, null);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    boolean z11 = bundleCall != null;
                    com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_CPClientPool", "evict ping: authority=%s, alive=%s, costMs=%s", "com.oplus.framework.network.drs.sdk.track", Boolean.valueOf(z11), Long.valueOf(jCurrentTimeMillis2));
                    z10 = z11;
                } catch (Throwable th) {
                    com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_CPClientPool", "evict ping: authority=%s, dead (%s), costMs=%s", "com.oplus.framework.network.drs.sdk.track", th.getMessage(), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                }
                if (!z10) {
                    ((ConcurrentHashMap) bVar.c).remove("com.oplus.framework.network.drs.sdk.track", contentProviderClient);
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_CPClientPool", "evict confirmed: ping failed, removed from pool, close in %dms, authority=%s", null, 30000L, "com.oplus.framework.network.drs.sdk.track");
                    ((Handler) bVar.f13183e).postDelayed(new db.d(this, 26), 30000L);
                } else {
                    ((Set) bVar.d).remove("com.oplus.framework.network.drs.sdk.track");
                    com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_CPClientPool", "evict cancelled: ping ok, client retained for authority=%s", "com.oplus.framework.network.drs.sdk.track");
                }
                break;
            case 1:
                ((i) this.f13179b).D((xf.d) this.c);
                break;
            case 2:
                t.a aVar = (t.a) ((sc.c) this.f13179b).f13066a;
                if (aVar != null) {
                    aVar.f((Typeface) this.c);
                }
                break;
            case 3:
                ((e) this.f13179b).accept(this.c);
                break;
            case 4:
                d0 d0Var = (d0) this.f13179b;
                boolean zIsCancelled = d0Var.isCancelled();
                i iVar = (i) this.c;
                if (zIsCancelled) {
                    iVar.r(null);
                } else {
                    try {
                        iVar.resumeWith(Result.m48constructorimpl(w.c(d0Var)));
                    } catch (ExecutionException e3) {
                        Throwable cause = e3.getCause();
                        j.d(cause);
                        iVar.resumeWith(Result.m48constructorimpl(kotlin.d.a(cause)));
                        return;
                    }
                }
                break;
            default:
                d.a((d) this.c, (String) this.f13179b, 0, "SDK_INIT");
                break;
        }
    }

    public /* synthetic */ a(Object obj, int i9, Object obj2, boolean z10) {
        this.f13178a = i9;
        this.f13179b = obj;
        this.c = obj2;
    }
}

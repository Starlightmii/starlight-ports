package ta;

import a8.e;
import android.R;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.core.view.t0;
import androidx.viewpager2.widget.j;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.google.android.managementapi.device.model.SoftwareInfo$SystemUpdateInfo$UpdateStatus;
import h5.p;
import java.io.IOException;
import java.time.Instant;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import org.apache.commons.lang3.exception.UncheckedException;
import u3.i;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.google.android.datatransport.runtime.dagger.internal.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile b f13180f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f13182b;
    public Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f13183e;

    public /* synthetic */ b(int i9) {
        this.f13181a = i9;
    }

    public static b d(Context context) {
        b bVar = f13180f;
        if (bVar == null) {
            synchronized (b.class) {
                try {
                    bVar = f13180f;
                    if (bVar == null) {
                        bVar = new b(context);
                        f13180f = bVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bVar;
    }

    public p a() {
        Instant instant;
        SoftwareInfo$SystemUpdateInfo$UpdateStatus softwareInfo$SystemUpdateInfo$UpdateStatus = (SoftwareInfo$SystemUpdateInfo$UpdateStatus) this.f13182b;
        if (softwareInfo$SystemUpdateInfo$UpdateStatus != null && (instant = (Instant) this.d) != null) {
            return new p(softwareInfo$SystemUpdateInfo$UpdateStatus, (h5.b) this.c, instant, (h5.b) this.f13183e);
        }
        StringBuilder sb2 = new StringBuilder();
        if (((SoftwareInfo$SystemUpdateInfo$UpdateStatus) this.f13182b) == null) {
            sb2.append(" updateStatus");
        }
        if (((Instant) this.d) == null) {
            sb2.append(" updateReceivedTime");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public void b() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) ((ConcurrentHashMap) this.c).get("com.oplus.framework.network.drs.sdk.track");
        if (contentProviderClient == null) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_CPClientPool", "evict: no cached client for authority=%s", "com.oplus.framework.network.drs.sdk.track");
        } else if (!((Set) this.d).add("com.oplus.framework.network.drs.sdk.track")) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMM_CPClientPool", "evict: ping already in-flight for authority=%s", "com.oplus.framework.network.drs.sdk.track");
        } else {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_CPClientPool", "evict: ping-verifying before evict, authority=%s", null, "com.oplus.framework.network.drs.sdk.track");
            ((Handler) this.f13183e).post(new a(0, this, contentProviderClient));
        }
    }

    public ContentProviderClient c() {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        ContentProviderClient contentProviderClient = (ContentProviderClient) ((ConcurrentHashMap) this.c).get("com.oplus.framework.network.drs.sdk.track");
        if (contentProviderClient != null) {
            return contentProviderClient;
        }
        synchronized (((ConcurrentHashMap) this.c)) {
            try {
                ContentProviderClient contentProviderClient2 = (ContentProviderClient) ((ConcurrentHashMap) this.c).get("com.oplus.framework.network.drs.sdk.track");
                if (contentProviderClient2 != null) {
                    return contentProviderClient2;
                }
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_CPClientPool", "acquiring new ContentProviderClient, authority=%s", "com.oplus.framework.network.drs.sdk.track");
                ContentResolver contentResolver = ((Context) this.f13182b).getContentResolver();
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient("com.oplus.framework.network.drs.sdk.track");
                } catch (Throwable th) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMM_CPClientPool", "acquire failed, authority=%s, costMs=%s", th, "com.oplus.framework.network.drs.sdk.track", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    contentProviderClientAcquireUnstableContentProviderClient = null;
                }
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMM_CPClientPool", "acquire returned null, authority=%s, costMs=%s", null, "com.oplus.framework.network.drs.sdk.track", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    return null;
                }
                ((ConcurrentHashMap) this.c).put("com.oplus.framework.network.drs.sdk.track", contentProviderClientAcquireUnstableContentProviderClient);
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMM_CPClientPool", "acquired and cached ContentProviderClient, authority=%s, costMs=%s", "com.oplus.framework.network.drs.sdk.track", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return contentProviderClientAcquireUnstableContentProviderClient;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void e(Object[] objArr, StringBuilder sb2) {
        CharSequence charSequence = (CharSequence) this.f13182b;
        CharSequence charSequence2 = (CharSequence) this.c;
        CharSequence charSequence3 = (CharSequence) this.d;
        try {
            sb2.append(charSequence);
            if (objArr != null) {
                int length = objArr.length;
                xg.a aVar = (xg.a) this.f13183e;
                if (length > 0) {
                    aVar.accept(sb2, objArr[0]);
                }
                for (int i9 = 1; i9 < objArr.length; i9++) {
                    sb2.append(charSequence3);
                    aVar.accept(sb2, objArr[i9]);
                }
            }
            sb2.append(charSequence2);
        } catch (IOException e3) {
            throw new UncheckedException(e3);
        }
    }

    public void f(h5.b bVar) {
        this.f13183e = bVar;
    }

    public void g(h5.b bVar) {
        this.c = bVar;
    }

    @Override // lf.a
    public Object get() {
        return new i((Executor) ((lf.a) this.f13182b).get(), (v3.c) ((lf.a) this.c).get(), (u3.c) ((sd.a) this.d).get(), (w3.b) ((lf.a) this.f13183e).get());
    }

    public void h() {
        int itemCount;
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) this.f13183e;
        int i9 = R.id.accessibilityActionPageLeft;
        t0.g(cOUIViewPager2, R.id.accessibilityActionPageLeft);
        t0.h(cOUIViewPager2, R.id.accessibilityActionPageRight);
        boolean z10 = false;
        t0.e(cOUIViewPager2, 0);
        t0.h(cOUIViewPager2, R.id.accessibilityActionPageUp);
        t0.e(cOUIViewPager2, 0);
        t0.h(cOUIViewPager2, R.id.accessibilityActionPageDown);
        t0.e(cOUIViewPager2, 0);
        if (cOUIViewPager2.getAdapter() == null || (itemCount = cOUIViewPager2.getAdapter().getItemCount()) == 0 || !cOUIViewPager2.f4834y) {
            return;
        }
        int orientation = cOUIViewPager2.getOrientation();
        ra.a aVar = (ra.a) this.c;
        nd.b bVar = (nd.b) this.f13182b;
        if (orientation != 0) {
            if (cOUIViewPager2.c < itemCount - 1) {
                t0.i(cOUIViewPager2, new a0.c(R.id.accessibilityActionPageDown), bVar);
            }
            if (cOUIViewPager2.c > 0) {
                t0.i(cOUIViewPager2, new a0.c(R.id.accessibilityActionPageUp), aVar);
                return;
            }
            return;
        }
        j jVar = cOUIViewPager2.f4827p;
        if (jVar != null && jVar.E() == 1) {
            z10 = true;
        }
        int i10 = z10 ? 16908360 : 16908361;
        if (z10) {
            i9 = 16908361;
        }
        if (cOUIViewPager2.c < itemCount - 1) {
            t0.i(cOUIViewPager2, new a0.c(i10), bVar);
        }
        if (cOUIViewPager2.c > 0) {
            t0.i(cOUIViewPager2, new a0.c(i9), aVar);
        }
    }

    public String toString() {
        switch (this.f13181a) {
            case 2:
                return "name=null, type=0, wipe=0, newVersion=null, size=0, md5=null, auto_download_url=null, user_download_url=null, romVersion=null, description=" + ((String) this.f13182b) + ", recommonad=null, share=null, latestNews=null, noticeType=0, googlePatchLevel=0, needDataSpace=0, osVersion=null, androidVersion=null, timestampH5=" + ((String) this.c) + ", versionTypeH5=" + ((String) this.d) + ", firstTitle=" + ((String) this.f13183e);
            default:
                return super.toString();
        }
    }

    public b(lf.a aVar, lf.a aVar2, sd.a aVar3, lf.a aVar4) {
        this.f13181a = 5;
        this.f13182b = aVar;
        this.c = aVar2;
        this.d = aVar3;
        this.f13183e = aVar4;
    }

    public b(Context context) {
        this.f13181a = 0;
        this.c = new ConcurrentHashMap();
        this.d = Collections.newSetFromMap(new ConcurrentHashMap());
        this.f13182b = e.u(context);
        HandlerThread handlerThread = new HandlerThread("DRS-CPPool-Evict");
        handlerThread.start();
        this.f13183e = new Handler(handlerThread.getLooper());
    }

    public b(String str, String str2, String str3, xg.a aVar) {
        this.f13181a = 4;
        this.f13182b = str == null ? "" : str;
        this.c = str2 == null ? "" : str2;
        this.d = str3 == null ? "" : str3;
        this.f13183e = aVar == null ? new org.apache.commons.lang3.d() : aVar;
    }

    public b(COUIViewPager2 cOUIViewPager2) {
        this.f13181a = 1;
        this.f13183e = cOUIViewPager2;
        this.f13182b = new nd.b(this);
        this.c = new ra.a(this);
    }
}

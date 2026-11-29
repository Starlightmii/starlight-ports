package ae;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.HandlerThread;
import android.util.AndroidException;
import android.util.ArrayMap;
import fa.j;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile g f247p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.oplusos.sau.aidl.a f249b;
    public boolean c;
    public j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayMap f251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayMap f252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f253h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f256k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f257l;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f254i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f255j = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f258m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final d f259n = new d(this, 0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final e f260o = new e(this);

    public g(Context context) {
        int i9 = 0;
        String string = "";
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            string = applicationInfo.metaData.getString("update_identifier");
            i9 = applicationInfo.metaData.getInt("sau_aar_version_code");
        } catch (PackageManager.NameNotFoundException e3) {
            a(e3);
        }
        this.f248a = context.getApplicationContext();
        this.f256k = string;
        this.f257l = i9;
        HandlerThread handlerThread = new HandlerThread("sauAar");
        handlerThread.start();
        if (handlerThread.getLooper() != null) {
            this.f250e = new f(this, handlerThread.getLooper());
        }
        this.f251f = new ArrayMap();
        this.f252g = new ArrayMap();
    }

    public static void a(AndroidException androidException) {
        StringBuilder sbA = w.a("the errorInfo is ");
        sbA.append(androidException.getMessage());
        a8.e.d("SauUpdateAgent", sbA.toString());
    }

    public final void b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - this.f253h;
        if (j2 < 0) {
            this.f253h = jCurrentTimeMillis;
            return;
        }
        if (j2 > 240000) {
            this.f253h = jCurrentTimeMillis;
            a8.e.d("SauUpdateAgent", "next unbind message excute after 300000 ms");
            f fVar = this.f250e;
            fVar.removeMessages(1002);
            fVar.sendEmptyMessageDelayed(1002, 300000L);
        }
    }
}

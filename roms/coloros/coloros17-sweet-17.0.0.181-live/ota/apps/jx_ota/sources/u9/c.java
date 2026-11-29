package u9;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import androidx.core.view.h;
import com.oplus.drs.base.ChannelMode;
import com.oplus.drs.core.monitor.IMonitor$RestrictionLevel;
import com.oplus.drs.core.upload.gate.EnvRecoveryDetector$SignalType;
import com.oplus.drs.core.upload.gate.n;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f13294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f13295b;
    public final e c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile sc.c f13296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile IMonitor$RestrictionLevel f13297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f13298g;

    public c(Context context) {
        b bVar;
        IMonitor$RestrictionLevel iMonitor$RestrictionLevel = IMonitor$RestrictionLevel.LOW;
        this.f13297f = iMonitor$RestrictionLevel;
        this.f13298g = true;
        this.f13294a = new a(context);
        g gVar = new g();
        gVar.f13309a = 0;
        gVar.f13311e = iMonitor$RestrictionLevel;
        gVar.f13310b = (PowerManager) context.getSystemService("power");
        gVar.c = new f(gVar);
        this.f13295b = gVar;
        try {
            Class.forName("com.oplus.osense.OsenseResEventClient");
            bVar = (b) e.class.getConstructor(Context.class).newInstance(context);
        } catch (Throwable unused) {
            bVar = null;
        }
        if (bVar instanceof e) {
            this.c = (e) bVar;
        } else {
            this.c = null;
        }
    }

    public final void b() {
        try {
            a aVar = this.f13294a;
            if (aVar != null) {
                aVar.f13291g = new h(this);
                aVar.d(aVar.c());
            }
        } catch (Throwable unused) {
        }
        try {
            e eVar = this.c;
            if (eVar != null) {
                eVar.f13305h = new w9.a(this);
                eVar.e(eVar.d());
            }
        } catch (Throwable unused2) {
        }
        try {
            g gVar = this.f13295b;
            if (gVar != null) {
                gVar.d = new a0.d(this);
                gVar.c(gVar.b());
            }
        } catch (Throwable unused3) {
        }
    }

    public final String c() {
        try {
            IMonitor$RestrictionLevel iMonitor$RestrictionLevelC = this.f13294a.c();
            a aVar = this.f13294a;
            return "BatteryMonitor: enabled=" + this.f13298g + ", level=" + iMonitor$RestrictionLevelC + ", " + ("charging=" + aVar.d + ", percent=" + aVar.f13289e);
        } catch (Throwable th) {
            return "BatteryMonitor: Error - " + th.getMessage();
        }
    }

    public final String d() {
        IMonitor$RestrictionLevel iMonitor$RestrictionLevelB;
        String str;
        String strA;
        e eVar;
        try {
            IMonitor$RestrictionLevel iMonitor$RestrictionLevelC = this.f13294a.c();
            if (!this.d || (eVar = this.c) == null) {
                iMonitor$RestrictionLevelB = this.f13295b.b();
                str = "Thermal";
                strA = this.f13295b.a();
            } else {
                iMonitor$RestrictionLevelB = eVar.d();
                str = "Osense";
                strA = this.c.c();
            }
            StringBuilder sb2 = new StringBuilder("Battery=[");
            sb2.append(iMonitor$RestrictionLevelC);
            sb2.append(", ");
            a aVar = this.f13294a;
            sb2.append("charging=" + aVar.d + ", percent=" + aVar.f13289e);
            sb2.append(", enabled=");
            sb2.append(this.f13298g);
            sb2.append("], ");
            sb2.append(str);
            sb2.append("=[");
            sb2.append(iMonitor$RestrictionLevelB);
            sb2.append(", ");
            sb2.append(strA);
            sb2.append("]");
            return sb2.toString();
        } catch (Throwable th) {
            return "Error:" + th.getMessage();
        }
    }

    public final IMonitor$RestrictionLevel e() {
        e eVar;
        if (q8.a.c == ChannelMode.STANDALONE) {
            return IMonitor$RestrictionLevel.LOW;
        }
        IMonitor$RestrictionLevel iMonitor$RestrictionLevelC = this.f13298g ? this.f13294a.c() : IMonitor$RestrictionLevel.LOW;
        IMonitor$RestrictionLevel iMonitor$RestrictionLevelB = (!this.d || (eVar = this.c) == null) ? this.f13295b.b() : eVar.d();
        return iMonitor$RestrictionLevelC.ordinal() <= iMonitor$RestrictionLevelB.ordinal() ? iMonitor$RestrictionLevelB : iMonitor$RestrictionLevelC;
    }

    public final void f(IMonitor$RestrictionLevel iMonitor$RestrictionLevel) {
        if (iMonitor$RestrictionLevel == null || this.f13297f == iMonitor$RestrictionLevel) {
            return;
        }
        this.f13297f = iMonitor$RestrictionLevel;
        sc.c cVar = this.f13296e;
        if (cVar != null) {
            try {
                cVar.getClass();
                v8.d.e("UploadGateFacade", "restriction level=" + iMonitor$RestrictionLevel);
                ((n) cVar.f13066a).d.c(EnvRecoveryDetector$SignalType.RESTRICTION);
            } catch (Throwable unused) {
            }
        }
    }

    public final void g() {
        if (q8.a.c == ChannelMode.STANDALONE) {
            return;
        }
        a aVar = this.f13294a;
        aVar.e();
        if (a.g(aVar.f13289e, aVar.d)) {
            aVar.a();
        } else {
            aVar.b();
        }
        e eVar = this.c;
        if (eVar != null) {
            try {
                eVar.h();
                e eVar2 = this.c;
                if (eVar2 != null) {
                    this.d = eVar2.f13300a;
                } else {
                    this.d = false;
                }
            } catch (Throwable unused) {
                this.d = false;
            }
        }
        if (!this.d) {
            g gVar = this.f13295b;
            gVar.getClass();
            v8.d.e("ThermalMonitor", "startMonitoring() runtime android-version:" + Build.VERSION.SDK_INT);
            f fVar = gVar.c;
            if (fVar != null) {
                gVar.f13310b.addThermalStatusListener(fVar);
            }
        }
        b();
        f(e());
    }
}

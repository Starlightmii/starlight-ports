package u9;

import android.os.PowerManager;
import com.oplus.drs.core.monitor.IMonitor$RestrictionLevel;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PowerManager f13310b;
    public f c;
    public volatile a0.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile IMonitor$RestrictionLevel f13311e;

    public final String a() {
        String strH;
        StringBuilder sb2 = new StringBuilder("status=");
        int i9 = this.f13309a;
        switch (i9) {
            case 0:
                strH = "NONE";
                break;
            case 1:
                strH = "LIGHT";
                break;
            case 2:
                strH = "MODERATE";
                break;
            case 3:
                strH = "SEVERE";
                break;
            case 4:
                strH = "CRITICAL";
                break;
            case 5:
                strH = "EMERGENCY";
                break;
            case 6:
                strH = "SHUTDOWN";
                break;
            default:
                strH = androidx.view.e.h(i9, "UNKNOWN(", ")");
                break;
        }
        sb2.append(strH);
        return sb2.toString();
    }

    public final IMonitor$RestrictionLevel b() {
        IMonitor$RestrictionLevel iMonitor$RestrictionLevel;
        switch (this.f13309a) {
            case 0:
            case 1:
                iMonitor$RestrictionLevel = IMonitor$RestrictionLevel.LOW;
                break;
            case 2:
                iMonitor$RestrictionLevel = IMonitor$RestrictionLevel.MID;
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                iMonitor$RestrictionLevel = IMonitor$RestrictionLevel.HIGH;
                break;
            default:
                iMonitor$RestrictionLevel = IMonitor$RestrictionLevel.LOW;
                break;
        }
        v8.d.e("ThermalMonitor", "getRestrictionLevel() result:" + iMonitor$RestrictionLevel);
        c(iMonitor$RestrictionLevel);
        return iMonitor$RestrictionLevel;
    }

    public final void c(IMonitor$RestrictionLevel iMonitor$RestrictionLevel) {
        if (iMonitor$RestrictionLevel == null || this.f13311e == iMonitor$RestrictionLevel) {
            return;
        }
        this.f13311e = iMonitor$RestrictionLevel;
        a0.d dVar = this.d;
        if (dVar != null) {
            try {
                c cVar = (c) dVar.f31a;
                cVar.f(cVar.e());
            } catch (Throwable unused) {
            }
        }
    }
}

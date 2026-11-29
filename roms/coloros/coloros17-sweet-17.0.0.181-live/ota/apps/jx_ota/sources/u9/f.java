package u9;

import android.os.PowerManager;
import com.oplus.drs.core.monitor.IMonitor$RestrictionLevel;

/* JADX INFO: loaded from: classes.dex */
public final class f implements PowerManager.OnThermalStatusChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f13308a;

    public f(g gVar) {
        this.f13308a = gVar;
    }

    @Override // android.os.PowerManager.OnThermalStatusChangedListener
    public final void onThermalStatusChanged(int i9) {
        IMonitor$RestrictionLevel iMonitor$RestrictionLevel;
        g gVar = this.f13308a;
        gVar.f13309a = i9;
        switch (i9) {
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
        gVar.c(iMonitor$RestrictionLevel);
    }
}

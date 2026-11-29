package u9;

import android.os.Bundle;
import com.oplus.osense.eventinfo.OsenseEventCallback;
import com.oplus.osense.eventinfo.OsenseEventResult;

/* JADX INFO: loaded from: classes.dex */
public final class d extends OsenseEventCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f13299a;

    public d(e eVar) {
        this.f13299a = eVar;
    }

    public final void onEventSceneChanged(OsenseEventResult osenseEventResult) {
        String str;
        if (osenseEventResult == null) {
            return;
        }
        try {
            int eventType = osenseEventResult.getEventType();
            int eventStateType = osenseEventResult.getEventStateType();
            Bundle extraData = osenseEventResult.getExtraData();
            v8.d.e("OsensePressureMonitor", "onEventSceneChanged in eventType = " + eventType + ", eventStateType=" + eventStateType + ", Bundle=" + e.a(extraData));
            if (eventType != 103) {
                if (eventType == 110) {
                    e eVar = this.f13299a;
                    eVar.c = e.b(extraData, "curOsenseThermalLevel", eVar.c);
                    e eVar2 = this.f13299a;
                    eVar2.f13303f = e.b(extraData, "currentTemperature", eVar2.f13303f);
                    e eVar3 = this.f13299a;
                    long j2 = eVar3.f13304g;
                    if (extraData != null) {
                        try {
                            j2 = extraData.getLong("startTime", j2);
                        } catch (Throwable unused) {
                        }
                    }
                    eVar3.f13304g = j2;
                    this.f13299a.getClass();
                    v8.d.e("OsensePressureMonitor", "onEventSceneChanged THERMAL_LEVEL: level=" + this.f13299a.c + "(" + e.i(this.f13299a.c) + "), temperature=" + this.f13299a.f13303f + ", startTime=" + this.f13299a.f13304g + ", blockLevel=" + e.g() + ", extraKeys=" + e.a(extraData));
                    e eVar4 = this.f13299a;
                    eVar4.e(eVar4.d());
                    return;
                }
                return;
            }
            e eVar5 = this.f13299a;
            eVar5.f13301b = e.b(extraData, "level", eVar5.f13301b);
            e eVar6 = this.f13299a;
            eVar6.d = e.b(extraData, "cpuLoad", eVar6.d);
            e eVar7 = this.f13299a;
            eVar7.f13302e = e.b(extraData, "lastCpuLoadLevel", eVar7.f13302e);
            e eVar8 = this.f13299a;
            long j3 = eVar8.f13304g;
            if (extraData != null) {
                try {
                    j3 = extraData.getLong("startTime", j3);
                } catch (Throwable unused2) {
                }
            }
            eVar8.f13304g = j3;
            this.f13299a.getClass();
            int iF = e.f();
            StringBuilder sb2 = new StringBuilder("onEventSceneChanged CPU: level=");
            sb2.append(this.f13299a.f13301b);
            sb2.append("(");
            int i9 = this.f13299a.f13301b;
            if (i9 == 1) {
                str = "L1(load<80%)";
            } else if (i9 != 2) {
                str = i9 != 3 ? "UNKNOWN" : "L3(load>95%)";
            } else {
                str = "L2(80%<load<95%)";
            }
            sb2.append(str);
            sb2.append("), load=");
            sb2.append(this.f13299a.d);
            sb2.append(", lastLevel=");
            sb2.append(this.f13299a.f13302e);
            sb2.append(", startTime=");
            sb2.append(this.f13299a.f13304g);
            sb2.append(", blockLevel=");
            sb2.append(iF);
            sb2.append(", extraKeys=");
            sb2.append(e.a(extraData));
            v8.d.e("OsensePressureMonitor", sb2.toString());
            e eVar9 = this.f13299a;
            eVar9.e(eVar9.d());
        } catch (Throwable unused3) {
        }
    }
}

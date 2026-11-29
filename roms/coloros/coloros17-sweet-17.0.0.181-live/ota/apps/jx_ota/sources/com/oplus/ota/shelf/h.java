package com.oplus.ota.shelf;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.oplus.ota.service.OTAService;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8145b;

    public /* synthetic */ h(Object obj, int i9) {
        this.f8144a = i9;
        this.f8145b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        switch (this.f8144a) {
            case 0:
                super.onBindingDied(componentName);
                n8.l.c("SotaRusUpdateManager", "mRusConnection onBindingDied");
                m.a((m) this.f8145b);
                break;
            default:
                super.onBindingDied(componentName);
                n8.l.c("SotaUpdateManager", "ShelfService onBindingDied");
                ((p) this.f8145b).m();
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        switch (this.f8144a) {
            case 0:
                n8.l.c("SotaRusUpdateManager", "mRusConnection onServiceConnected");
                break;
            default:
                n8.l.c("SotaUpdateManager", "ShelfService onServiceConnected");
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f8144a) {
            case 0:
                n8.l.c("SotaRusUpdateManager", "mRusConnection onServiceDisconnected");
                m mVar = (m) this.f8145b;
                m.a(mVar);
                com.oplus.ota.service.g gVar = (com.oplus.ota.service.g) mVar.d.get("sotaRusInstall");
                if (gVar != null) {
                    gVar.b(0, mVar.f8155e);
                }
                com.oplus.ota.service.g gVar2 = (com.oplus.ota.service.g) mVar.d.get("sotaNotifyRUSUpdate");
                if (gVar2 != null) {
                    n8.l.c("OTAService", "onSotaRUSUpdateComplete0");
                    OTAService oTAService = gVar2.f8114a;
                    oTAService.D.f("sotaNotifyRUSUpdate", oTAService.K);
                }
                com.oplus.ota.service.g gVar3 = (com.oplus.ota.service.g) mVar.d.get("sotaQueryRUSInfos");
                if (gVar3 != null) {
                    gVar3.a(null, 0);
                }
                break;
            default:
                n8.l.c("SotaUpdateManager", "ShelfService onServiceDisconnected");
                p.b((p) this.f8145b);
                break;
        }
    }
}

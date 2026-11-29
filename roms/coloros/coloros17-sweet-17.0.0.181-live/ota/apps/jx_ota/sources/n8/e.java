package n8;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.oplus.ota.OTAApplication;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OTAApplication f11860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11861b;
    public final /* synthetic */ boolean c;

    public e(OTAApplication oTAApplication, int i9, boolean z10) {
        this.f11860a = oTAApplication;
        this.f11861b = i9;
        this.c = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OTAApplication oTAApplication = this.f11860a;
        try {
            ApplicationInfo applicationInfo = oTAApplication.getPackageManager().getApplicationInfo("com.coloros.operationManual", 128);
            int i9 = this.f11861b;
            if (applicationInfo == null) {
                l.c("CommonUtil", "otaType" + i9 + "applicationinfo is null , return");
                return;
            }
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null) {
                l.c("CommonUtil", "otaType" + i9 + " metaData is null , return");
                return;
            }
            boolean z10 = bundle.getBoolean("support_ota_recommend", false);
            l.c("CommonUtil", "support_ota_recommend : " + z10);
            if (z10) {
                if (i9 != 0) {
                    if (i9 == 1) {
                        l.c("CommonUtil", "Ota Recommend in sota 11");
                        g.c2(11, oTAApplication);
                        return;
                    }
                    return;
                }
                if (this.c) {
                    l.c("CommonUtil", "Ota Recommend in fota 12");
                    g.c2(12, oTAApplication);
                } else {
                    l.c("CommonUtil", "Ota Recommend in fota 10");
                    g.c2(10, oTAApplication);
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            l.c("CommonUtil", "MetaData  Package not found: com.coloros.operationManual");
        }
    }
}

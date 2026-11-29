package hd;

import android.database.ContentObserver;
import android.provider.Settings;
import android.util.Log;
import com.oplus.coreapp.appfeature.AppFeatureCache$CACHE_MODE;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.ota.OTAApplication;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OTAApplication f9624b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(OTAApplication oTAApplication, int i9) {
        super(null);
        this.f9623a = i9;
        this.f9624b = oTAApplication;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        switch (this.f9623a) {
            case 0:
                n8.l.c("AppFeature", "onChange reInit cota appFeature:" + z10);
                long jCurrentTimeMillis = System.currentTimeMillis();
                n8.l.g("AppFeature", "init currentTimeMillis : " + jCurrentTimeMillis);
                OTAApplication oTAApplication = this.f9624b;
                o8.d.a(oTAApplication.getContentResolver(), b.E, AppFeatureCache$CACHE_MODE.CACHE_AND_DB);
                b.f9633k = o8.d.b(oTAApplication.getContentResolver(), "com.oplus.ota.allow_auto_download_under_wifi", true);
                b.x = o8.d.c(oTAApplication.getContentResolver(), "com.oplus.ota.customized_auto_download_type", -1);
                b.f9634l = o8.d.b(oTAApplication.getContentResolver(), "com.oplus.ota.later_button_exist", false);
                b.f9630h = o8.d.b(oTAApplication.getContentResolver(), "com.oplus.ota.show_appointment_entry", true);
                b.f9637o = o8.d.b(oTAApplication.getContentResolver(), "com.oplus.ota.allow_download_under_2g", true);
                b.C = o8.d.b(oTAApplication.getContentResolver(), "com.oplus.ota.allow_download_under_roaming", true);
                b.f9631i = o8.d.c(oTAApplication.getContentResolver(), "com.oplus.ota.cellular_download_choice_type", 1);
                b.f9635m = o8.d.b(oTAApplication.getContentResolver(), "com.oplus.ota.notify_low_memory", true);
                b.f9647z = o8.d.c(oTAApplication.getContentResolver(), "com.oplus.ota.cellular_download_notice_string", 0);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                StringBuilder sbK = dc.a.k("init currentTimeMillis : ", jCurrentTimeMillis2, " ,cost time(ms) :");
                sbK.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                n8.l.g("AppFeature", sbK.toString());
                new Thread(new com.coloros.operationmanual.sdk.b(6)).start();
                b.a(oTAApplication);
                break;
            default:
                super.onChange(z10);
                boolean zEquals = "1".equals(Settings.System.getString(this.f9624b.getContentResolver(), "log_switch_type"));
                if (n8.l.f11878b != zEquals) {
                    n8.l.f11878b = zEquals;
                    Log.i(n8.l.c, "log switch changed, now is: " + n8.l.f11878b);
                    boolean z11 = n8.l.f11878b;
                    s4.a.d = z11;
                    if (!z11) {
                        n8.l.c("DcsUtil", "report Debug close");
                        OplusTrack.setDebug(false);
                    } else {
                        n8.l.c("DcsUtil", "report Debug open");
                        OplusTrack.setDebug(true);
                    }
                }
                break;
        }
    }
}

package ld;

import android.widget.Toast;
import com.oplus.ota.R;
import com.oplus.otaui.enterprise.ui.EnterpriseDownloadActivity;
import hd.m;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f11455b;

    public /* synthetic */ b(c cVar, int i9) {
        this.f11454a = i9;
        this.f11455b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11454a) {
            case 0:
                EnterpriseDownloadActivity enterpriseDownloadActivity = this.f11455b.f11456a.G;
                Toast.makeText(enterpriseDownloadActivity, enterpriseDownloadActivity.getString(R.string.upgrade_network_error), 0).show();
                break;
            case 1:
                EnterpriseDownloadActivity enterpriseDownloadActivity2 = this.f11455b.f11456a;
                enterpriseDownloadActivity2.getClass();
                w1.e eVar = new w1.e(enterpriseDownloadActivity2.G, 2131820878);
                eVar.B(R.string.device_download_notice_no_space_os16);
                eVar.A(R.string.dialog_notice_clean_up_directly, new a(0, enterpriseDownloadActivity2));
                eVar.v(R.string.cancel, new m(10));
                eVar.E();
                break;
            default:
                nd.b.k().p(1, this.f11455b.f11456a.G);
                break;
        }
    }
}

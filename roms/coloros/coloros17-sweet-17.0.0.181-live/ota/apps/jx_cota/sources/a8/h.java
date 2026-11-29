package a8;

import android.content.DialogInterface;
import android.util.ArrayMap;
import android.widget.Toast;
import com.oplus.cota.R;
import com.oplus.cota.main.activity.DownloadActivity;
import r8.f0;

/* JADX INFO: loaded from: classes.dex */
public final class h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DownloadActivity f148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DownloadActivity f149c;

    public /* synthetic */ h(DownloadActivity downloadActivity, DownloadActivity downloadActivity2, int i7) {
        this.f147a = i7;
        this.f149c = downloadActivity;
        this.f148b = downloadActivity2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        switch (this.f147a) {
            case 0:
                r8.t.b().f8635a = false;
                r8.a.z1(false);
                DownloadActivity downloadActivity = this.f149c;
                r8.a.s1(downloadActivity.f5254z, "click_from_dialog_wait_wifi");
                r8.a.d1(this.f148b, 20200511, null);
                Toast.makeText(downloadActivity.f5254z, R.string.toast_connect_wifi_auto_download, 0).show();
                if (downloadActivity.P) {
                    downloadActivity.y(1);
                }
                downloadActivity.finish();
                break;
            case 1:
                r8.a.s1(this.f149c.f5254z, "click_from_dialog_wait_wifi");
                r8.a.n0(this.f148b, 20200511);
                if (8 != z7.e.k().f11098k) {
                    f0.j(this.f149c.getApplicationContext()).c();
                    f0.j(this.f149c.getApplicationContext()).u();
                }
                this.f149c.y(1);
                break;
            case 2:
                ArrayMap arrayMap = new ArrayMap();
                r8.a.c(arrayMap);
                r8.a.b(arrayMap);
                a0.c.u(arrayMap, new StringBuilder("report sendPerformRebootAtNight : "), "StatisticsUtil");
                DownloadActivity downloadActivity2 = this.f148b;
                r8.a.Y0(downloadActivity2, "cota_status_restart_at_night", arrayMap);
                DownloadActivity downloadActivity3 = this.f149c;
                f0.j(downloadActivity3.getApplicationContext()).d.cancel(1988926);
                f0.j(downloadActivity3.getApplicationContext()).r();
                int i10 = DownloadActivity.d0;
                downloadActivity3.y(1);
                r8.a.B1(downloadActivity2);
                r8.t.b().f8637c = true;
                break;
            default:
                r8.a.z1(false);
                r8.a.d1(this.f148b, 20200511, null);
                DownloadActivity downloadActivity4 = this.f149c;
                r8.a.s1(downloadActivity4.f5254z, "click_from_download_wait_wifi");
                dialogInterface.dismiss();
                if (downloadActivity4.P) {
                    downloadActivity4.y(1);
                }
                downloadActivity4.finish();
                break;
        }
    }
}

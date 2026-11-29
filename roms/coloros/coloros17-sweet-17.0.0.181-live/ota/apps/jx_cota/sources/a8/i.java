package a8;

import android.content.DialogInterface;
import android.content.Intent;
import com.oplus.cota.main.activity.DownloadActivity;
import com.oplus.cota.main.service.CotaService;
import r8.f0;

/* JADX INFO: loaded from: classes.dex */
public final class i implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DownloadActivity f151b;

    public /* synthetic */ i(DownloadActivity downloadActivity, int i7) {
        this.f150a = i7;
        this.f151b = downloadActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        DownloadActivity downloadActivity = this.f151b;
        switch (this.f150a) {
            case 0:
                r8.t.b().f8635a = false;
                f0.j(downloadActivity.f5254z).i();
                f0.j(downloadActivity.f5254z).d.cancel(20200512);
                if (downloadActivity.V) {
                    downloadActivity.v(false);
                }
                Intent intent = new Intent("com.oplus.cota.COTA_START_DOWNLOAD");
                intent.putExtra("downloadWithCellular", true);
                downloadActivity.B(intent);
                break;
            case 1:
                if (r8.a.A(downloadActivity.f5254z) >= 20) {
                    downloadActivity.f5253c0 = false;
                    downloadActivity.x(false);
                } else {
                    downloadActivity.y(1);
                }
                break;
            case 2:
                f0.j(downloadActivity.getApplicationContext()).k(41);
                int i10 = DownloadActivity.d0;
                downloadActivity.y(1);
                break;
            case 3:
                int i11 = DownloadActivity.d0;
                downloadActivity.x(true);
                break;
            case 4:
                f0.j(downloadActivity).i();
                f0.j(downloadActivity).d.cancel(20200512);
                Intent intent2 = new Intent("com.oplus.cota.COTA_START_DOWNLOAD");
                intent2.putExtra("downloadWithCellular", true);
                intent2.setClassName(downloadActivity.getPackageName(), CotaService.class.getName());
                downloadActivity.startService(intent2);
                dialogInterface.dismiss();
                break;
            default:
                dialogInterface.dismiss();
                downloadActivity.finish();
                break;
        }
    }
}

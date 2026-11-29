package a8;

import com.oplus.cota.main.activity.DownloadActivity;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f161b;

    public /* synthetic */ n(d dVar, int i7) {
        this.f160a = i7;
        this.f161b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = this.f161b;
        switch (this.f160a) {
            case 0:
                DownloadActivity downloadActivity = (DownloadActivity) dVar.f141b;
                if (downloadActivity.Z.f8630y || downloadActivity.P || downloadActivity.U) {
                    r8.q qVarB = r8.q.b();
                    androidx.appcompat.app.m mVar = qVarB.f8602e;
                    if (mVar != null && mVar.isShowing()) {
                        qVarB.f8602e.dismiss();
                    }
                } else {
                    androidx.appcompat.app.m mVar2 = downloadActivity.f5252b0;
                    if (mVar2 != null && mVar2.isShowing()) {
                        downloadActivity.f5252b0.dismiss();
                    }
                }
                ((DownloadActivity) dVar.f141b).w(false);
                break;
            case 1:
                DownloadActivity downloadActivity2 = (DownloadActivity) dVar.f141b;
                int i7 = DownloadActivity.d0;
                downloadActivity2.w(false);
                break;
            case 2:
                DownloadActivity downloadActivity3 = (DownloadActivity) dVar.f141b;
                int i10 = DownloadActivity.d0;
                downloadActivity3.w(false);
                break;
            default:
                DownloadActivity downloadActivity4 = (DownloadActivity) dVar.f141b;
                int i11 = DownloadActivity.d0;
                downloadActivity4.w(false);
                break;
        }
    }
}

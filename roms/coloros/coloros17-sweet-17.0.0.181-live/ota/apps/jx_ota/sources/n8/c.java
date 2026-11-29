package n8;

import com.oplus.ota.OTAApplication;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OTAApplication f11856b;

    public /* synthetic */ c(OTAApplication oTAApplication, int i9) {
        this.f11855a = i9;
        this.f11856b = oTAApplication;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11855a) {
            case 0:
                g.D(this.f11856b);
                break;
            default:
                l.i("CommonUtil", "deleteRenamedFileDelay dealy");
                OTAApplication oTAApplication = this.f11856b;
                hd.e.e(oTAApplication, ".otaPackage");
                hd.e.e(oTAApplication, ".localUpdatePackage");
                hd.e.e(oTAApplication, ".app");
                hd.e.e(oTAApplication, ".rus");
                break;
        }
    }
}

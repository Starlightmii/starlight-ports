package ld;

import android.content.Intent;
import android.util.ArrayMap;
import android.view.View;
import com.oplus.otaui.enterprise.ui.EnterpriseDownloadActivity;
import com.oplus.otaui.enterprise.ui.LegalActivity;
import com.oplus.otaui.enterprise.ui.PackageInfoActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PackageInfoActivity f11462b;

    public /* synthetic */ g(PackageInfoActivity packageInfoActivity, int i9) {
        this.f11461a = i9;
        this.f11462b = packageInfoActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f11461a) {
            case 0:
                PackageInfoActivity packageInfoActivity = this.f11462b;
                PackageInfoActivity packageInfoActivity2 = packageInfoActivity.J;
                ArrayMap arrayMap = new ArrayMap();
                a.a.d(false, arrayMap);
                dc.a.d(arrayMap, new StringBuilder("report enterprise ota click agree: "), "EnterpriseOplusUpdateUtil", "2002").onCommon(packageInfoActivity2, "ota_enterprise_report", "times_click_agree", arrayMap);
                packageInfoActivity.startActivity(new Intent(packageInfoActivity, (Class<?>) LegalActivity.class));
                break;
            case 1:
                PackageInfoActivity packageInfoActivity3 = this.f11462b;
                packageInfoActivity3.startActivity(new Intent(packageInfoActivity3, (Class<?>) EnterpriseDownloadActivity.class));
                break;
            default:
                this.f11462b.finish();
                break;
        }
    }
}

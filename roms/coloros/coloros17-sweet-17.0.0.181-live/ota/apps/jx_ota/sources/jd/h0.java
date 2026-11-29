package jd;

import android.text.TextUtils;
import android.widget.RelativeLayout;
import com.heytap.webview.extension.theme.H5ThemeHelper;
import com.oplus.otaui.activity.UpgradeInviteActivity;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UpgradeInviteActivity f10472b;

    public /* synthetic */ h0(UpgradeInviteActivity upgradeInviteActivity, int i9) {
        this.f10471a = i9;
        this.f10472b = upgradeInviteActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UpgradeInviteActivity upgradeInviteActivity = this.f10472b;
        switch (this.f10471a) {
            case 0:
                int i9 = UpgradeInviteActivity.T;
                upgradeInviteActivity.r0();
                break;
            default:
                if (upgradeInviteActivity.H.f13070a != null) {
                    RelativeLayout relativeLayout = upgradeInviteActivity.K;
                    relativeLayout.setPadding(relativeLayout.getPaddingLeft(), upgradeInviteActivity.K.getPaddingTop(), upgradeInviteActivity.K.getPaddingRight(), upgradeInviteActivity.K.getPaddingBottom());
                    if (!TextUtils.isEmpty(upgradeInviteActivity.O)) {
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        upgradeInviteActivity.H.f13070a.setVisibility(4);
                        UpgradeInviteActivity upgradeInviteActivity2 = upgradeInviteActivity.G;
                        layoutParams.bottomMargin = n8.g.E(upgradeInviteActivity2, n8.g.d0(upgradeInviteActivity2));
                        UpgradeInviteActivity upgradeInviteActivity3 = upgradeInviteActivity.G;
                        layoutParams.topMargin = n8.g.E(upgradeInviteActivity3, n8.g.B0(upgradeInviteActivity3));
                        upgradeInviteActivity.K.addView(upgradeInviteActivity.H.f13070a, layoutParams);
                        n8.l.c("UpgradeInviteActivity", "H5ThemeHelper.initTheme");
                        H5ThemeHelper.initTheme(upgradeInviteActivity.H.f13070a, true);
                        upgradeInviteActivity.H.a(upgradeInviteActivity.O);
                    }
                    break;
                }
                break;
        }
    }
}

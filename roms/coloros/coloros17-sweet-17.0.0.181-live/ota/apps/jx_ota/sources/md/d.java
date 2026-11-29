package md;

import android.view.View;
import com.oplus.otaui.enterprise.ui.EnterpriseDownloadActivity;
import com.oplus.util.OplusNetworkUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f11625b;

    public /* synthetic */ d(e eVar, int i9) {
        this.f11624a = i9;
        this.f11625b = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f11624a) {
            case 0:
                ((EnterpriseDownloadActivity) this.f11625b.f11626a0).s0();
                break;
            default:
                OplusNetworkUtil.onClickLoginBtn(this.f11625b.f11626a0);
                break;
        }
    }
}

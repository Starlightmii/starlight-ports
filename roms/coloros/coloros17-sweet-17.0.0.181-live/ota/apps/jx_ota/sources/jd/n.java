package jd;

import android.content.DialogInterface;
import com.oplus.otaui.activity.ContributorsListActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ContributorsListActivity f10481b;

    public /* synthetic */ n(ContributorsListActivity contributorsListActivity, int i9) {
        this.f10480a = i9;
        this.f10481b = contributorsListActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        switch (this.f10480a) {
            case 0:
                this.f10481b.H.a("javascript:cancleAction()");
                break;
            default:
                this.f10481b.finish();
                break;
        }
    }
}

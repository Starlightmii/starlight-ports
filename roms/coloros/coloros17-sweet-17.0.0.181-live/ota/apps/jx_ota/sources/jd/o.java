package jd;

import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import com.oplus.otaui.activity.DescriptionActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DescriptionActivity f10483b;

    public /* synthetic */ o(DescriptionActivity descriptionActivity, int i9) {
        this.f10482a = i9;
        this.f10483b = descriptionActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10482a) {
            case 0:
                DescriptionActivity descriptionActivity = this.f10483b;
                descriptionActivity.G = descriptionActivity.J.getMeasuredHeight();
                View view = descriptionActivity.L;
                if (view == null) {
                    n8.l.i("DescriptionActivity", "frame null");
                } else {
                    view.setPaddingRelative(0, descriptionActivity.G, 0, 0);
                }
                break;
            default:
                DescriptionActivity descriptionActivity2 = this.f10483b;
                descriptionActivity2.J.setVisibility(0);
                descriptionActivity2.L.setPaddingRelative(0, descriptionActivity2.G, 0, 0);
                WindowInsetsController insetsController = descriptionActivity2.getWindow().getInsetsController();
                if (insetsController != null) {
                    insetsController.show(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                    insetsController.setSystemBarsBehavior(1);
                }
                break;
        }
    }
}

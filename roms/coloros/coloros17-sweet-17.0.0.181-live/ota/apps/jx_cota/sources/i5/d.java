package i5;

import android.view.ViewGroup;
import com.coui.appcompat.snackbar.COUISnackBar;

/* JADX INFO: loaded from: classes.dex */
public final class d implements y3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f6374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUISnackBar f6375b;

    public d(COUISnackBar cOUISnackBar, boolean z10) {
        this.f6375b = cOUISnackBar;
        this.f6374a = z10;
    }

    @Override // y3.e
    public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
        if (this.f6374a) {
            return;
        }
        int i7 = COUISnackBar.D;
        COUISnackBar cOUISnackBar = this.f6375b;
        ViewGroup viewGroup = cOUISnackBar.f3920h;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = cOUISnackBar.f3919g;
        if (viewGroup2 != null) {
            viewGroup2.removeView(cOUISnackBar.f3923l);
        }
    }
}

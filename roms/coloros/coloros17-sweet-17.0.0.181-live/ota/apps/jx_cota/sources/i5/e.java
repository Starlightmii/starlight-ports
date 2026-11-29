package i5;

import a8.m;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.snackbar.COUISnackBar;
import y3.h;

/* JADX INFO: loaded from: classes.dex */
public final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c8.b f6376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUISnackBar f6377b;

    public e(COUISnackBar cOUISnackBar, c8.b bVar) {
        this.f6377b = cOUISnackBar;
        this.f6376a = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f6376a.onClick(view);
        COUISnackBar cOUISnackBar = this.f6377b;
        if (!cOUISnackBar.f3925n) {
            cOUISnackBar.d();
            return;
        }
        h hVar = cOUISnackBar.f3935x;
        if (hVar != null && hVar.f10770h && !cOUISnackBar.f3934w) {
            hVar.c();
        }
        m mVar = cOUISnackBar.f3929r;
        if (mVar != null) {
            cOUISnackBar.removeCallbacks(mVar);
        }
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

package c8;

import a8.c0;
import android.view.View;
import com.coui.appcompat.snackbar.COUISnackBar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f2718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUISnackBar f2719b;

    public /* synthetic */ b(c0 c0Var, COUISnackBar cOUISnackBar) {
        this.f2718a = c0Var;
        this.f2719b = cOUISnackBar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ((c) this.f2718a.f139c).f2727h.c();
        this.f2719b.d();
    }
}

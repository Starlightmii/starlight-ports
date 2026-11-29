package androidx.appcompat.widget;

import android.R;
import android.view.View;
import android.view.Window;
import androidx.appcompat.view.menu.ActionMenuItem;

/* JADX INFO: loaded from: classes.dex */
public final class u3 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActionMenuItem f870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w3 f871b;

    public u3(w3 w3Var) {
        this.f871b = w3Var;
        this.f870a = new ActionMenuItem(w3Var.f882a.getContext(), 0, R.id.home, 0, 0, w3Var.f888h);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        w3 w3Var = this.f871b;
        Window.Callback callback = w3Var.f890k;
        if (callback == null || !w3Var.f891l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f870a);
    }
}

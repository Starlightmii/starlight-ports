package androidx.appcompat.widget;

import android.R;
import android.view.View;
import android.view.Window;
import androidx.appcompat.view.menu.ActionMenuItem;

/* JADX INFO: loaded from: classes.dex */
public final class w3 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActionMenuItem f891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y3 f892b;

    public w3(y3 y3Var) {
        this.f892b = y3Var;
        this.f891a = new ActionMenuItem(y3Var.f899a.getContext(), 0, R.id.home, 0, 0, y3Var.f904h);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        y3 y3Var = this.f892b;
        Window.Callback callback = y3Var.f907k;
        if (callback == null || !y3Var.f908l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f891a);
    }
}

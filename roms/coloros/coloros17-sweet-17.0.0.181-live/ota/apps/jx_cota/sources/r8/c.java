package r8;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class c implements View.OnSystemUiVisibilityChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Window f8526a;

    public c(Window window) {
        this.f8526a = window;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i7) {
        this.f8526a.getDecorView().setSystemUiVisibility(8192);
    }
}

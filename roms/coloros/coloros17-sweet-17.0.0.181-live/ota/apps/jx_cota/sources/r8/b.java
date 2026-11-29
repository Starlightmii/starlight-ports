package r8;

import android.os.Handler;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class b implements View.OnSystemUiVisibilityChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Window f8521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8522c;

    public /* synthetic */ b(Window window, int i7, int i10) {
        this.f8520a = i10;
        this.f8521b = window;
        this.f8522c = i7;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i7) {
        Handler handler;
        switch (this.f8520a) {
            case 0:
                this.f8521b.getDecorView().setSystemUiVisibility(this.f8522c);
                break;
            default:
                if (i7 == 0 && (handler = a.j) != null) {
                    handler.postDelayed(new a8.m(16, this), 3000L);
                    break;
                }
                break;
        }
    }
}

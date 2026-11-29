package androidx.activity;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Executor, ViewTreeObserver.OnDrawListener, Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Runnable f238b;
    public final /* synthetic */ ComponentActivity d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f237a = SystemClock.uptimeMillis() + com.heytap.mcssdk.constant.a.f5014q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f239c = false;

    public j(ComponentActivity componentActivity) {
        this.d = componentActivity;
    }

    public final void a(View view) {
        if (this.f239c) {
            return;
        }
        this.f239c = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f238b = runnable;
        View decorView = this.d.getWindow().getDecorView();
        if (!this.f239c) {
            decorView.postOnAnimation(new b(1, this));
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z10;
        Runnable runnable = this.f238b;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f237a) {
                this.f239c = false;
                this.d.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f238b = null;
        com.bumptech.glide.manager.o oVar = this.d.f210i;
        synchronized (oVar.f2993c) {
            z10 = oVar.f2992b;
        }
        if (z10) {
            this.f239c = false;
            this.d.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}

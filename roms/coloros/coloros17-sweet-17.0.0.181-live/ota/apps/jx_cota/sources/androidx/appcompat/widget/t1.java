package androidx.appcompat.widget;

import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class t1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u1 f866b;

    public /* synthetic */ t1(u1 u1Var, int i7) {
        this.f865a = i7;
        this.f866b = u1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f865a) {
            case 0:
                ViewParent parent = this.f866b.mSrc.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                this.f866b.onLongPress();
                break;
        }
    }
}

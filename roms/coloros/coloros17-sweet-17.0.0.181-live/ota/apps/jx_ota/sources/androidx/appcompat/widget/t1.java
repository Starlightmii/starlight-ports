package androidx.appcompat.widget;

import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class t1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u1 f876b;

    public /* synthetic */ t1(u1 u1Var, int i9) {
        this.f875a = i9;
        this.f876b = u1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f875a) {
            case 0:
                ViewParent parent = this.f876b.mSrc.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                this.f876b.onLongPress();
                break;
        }
    }
}

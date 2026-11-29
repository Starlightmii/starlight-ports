package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.view.menu.BaseMenuPresenter;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f776c;

    public /* synthetic */ k(int i7, Object obj, Object obj2) {
        this.f774a = i7;
        this.f776c = obj;
        this.f775b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f774a) {
            case 0:
                q qVar = (q) this.f776c;
                if (((BaseMenuPresenter) qVar).mMenu != null) {
                    ((BaseMenuPresenter) qVar).mMenu.changeMenuMode();
                }
                View view = (View) ((BaseMenuPresenter) qVar).mMenuView;
                if (view != null && view.getWindowToken() != null) {
                    n nVar = (n) this.f775b;
                    if (nVar.tryShow()) {
                        qVar.f830k = nVar;
                    }
                }
                qVar.f832m = null;
                break;
            default:
                View view2 = (View) this.f775b;
                int left = view2.getLeft();
                ScrollingTabContainerView scrollingTabContainerView = (ScrollingTabContainerView) this.f776c;
                scrollingTabContainerView.smoothScrollTo(left - ((scrollingTabContainerView.getWidth() - view2.getWidth()) / 2), 0);
                scrollingTabContainerView.f575a = null;
                break;
        }
    }
}

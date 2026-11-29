package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.view.menu.BaseMenuPresenter;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f778b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i(int i9, Object obj, Object obj2) {
        this.f777a = i9;
        this.c = obj;
        this.f778b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f777a) {
            case 0:
                o oVar = (o) this.c;
                if (((BaseMenuPresenter) oVar).mMenu != null) {
                    ((BaseMenuPresenter) oVar).mMenu.changeMenuMode();
                }
                View view = (View) ((BaseMenuPresenter) oVar).mMenuView;
                if (view != null && view.getWindowToken() != null) {
                    l lVar = (l) this.f778b;
                    if (lVar.tryShow()) {
                        oVar.f829p = lVar;
                    }
                }
                oVar.f831s = null;
                break;
            default:
                View view2 = (View) this.f778b;
                int left = view2.getLeft();
                ScrollingTabContainerView scrollingTabContainerView = (ScrollingTabContainerView) this.c;
                scrollingTabContainerView.smoothScrollTo(left - ((scrollingTabContainerView.getWidth() - view2.getWidth()) / 2), 0);
                scrollingTabContainerView.f636a = null;
                break;
        }
    }
}

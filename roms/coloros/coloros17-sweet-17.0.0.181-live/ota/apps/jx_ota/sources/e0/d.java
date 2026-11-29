package e0;

import android.view.View;
import androidx.customview.widget.g;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d extends hg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f8615b;
    public final db.d c = new db.d(this, 2);
    public final /* synthetic */ DrawerLayout d;

    public d(DrawerLayout drawerLayout, int i9) {
        this.d = drawerLayout;
        this.f8614a = i9;
    }

    @Override // hg.c
    public final void H(int i9, int i10) {
        int i11 = i9 & 1;
        DrawerLayout drawerLayout = this.d;
        View viewD = i11 == 1 ? drawerLayout.d(3) : drawerLayout.d(5);
        if (viewD == null || drawerLayout.g(viewD) != 0) {
            return;
        }
        this.f8615b.b(viewD, i10);
    }

    @Override // hg.c
    public final void I() {
        this.d.postDelayed(this.c, 160L);
    }

    @Override // hg.c
    public final void L(View view, int i9) {
        ((c) view.getLayoutParams()).c = false;
        int i10 = this.f8614a == 3 ? 5 : 3;
        DrawerLayout drawerLayout = this.d;
        View viewD = drawerLayout.d(i10);
        if (viewD != null) {
            drawerLayout.b(viewD);
        }
    }

    @Override // hg.c
    public final void M(int i9) {
        int i10;
        int size;
        int size2;
        View rootView;
        int size3;
        View view = this.f8615b.f1484t;
        DrawerLayout drawerLayout = this.d;
        int i11 = drawerLayout.f1491f.f1467a;
        int i12 = drawerLayout.f1492g.f1467a;
        if (i11 == 1 || i12 == 1) {
            i10 = 1;
        } else {
            i10 = 2;
            if (i11 != 2 && i12 != 2) {
                i10 = 0;
            }
        }
        if (view != null && i9 == 0) {
            float f3 = ((c) view.getLayoutParams()).f8613b;
            if (f3 == 0.0f) {
                c cVar = (c) view.getLayoutParams();
                if ((cVar.d & 1) == 1) {
                    cVar.d = 0;
                    ArrayList arrayList = drawerLayout.x;
                    if (arrayList != null && (size3 = arrayList.size() - 1) >= 0) {
                        drawerLayout.x.get(size3).getClass();
                        throw new ClassCastException();
                    }
                    drawerLayout.p(view, false);
                    drawerLayout.o(view);
                    if (drawerLayout.hasWindowFocus() && (rootView = drawerLayout.getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f3 == 1.0f) {
                c cVar2 = (c) view.getLayoutParams();
                if ((cVar2.d & 1) == 0) {
                    cVar2.d = 1;
                    ArrayList arrayList2 = drawerLayout.x;
                    if (arrayList2 != null && (size2 = arrayList2.size() - 1) >= 0) {
                        drawerLayout.x.get(size2).getClass();
                        throw new ClassCastException();
                    }
                    drawerLayout.p(view, true);
                    drawerLayout.o(view);
                    if (drawerLayout.hasWindowFocus()) {
                        drawerLayout.sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i10 != drawerLayout.f1495j) {
            drawerLayout.f1495j = i10;
            ArrayList arrayList3 = drawerLayout.x;
            if (arrayList3 == null || (size = arrayList3.size() - 1) < 0) {
                return;
            }
            drawerLayout.x.get(size).getClass();
            throw new ClassCastException();
        }
    }

    @Override // hg.c
    public final void N(View view, int i9, int i10) {
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.d;
        float width2 = (drawerLayout.a(view, 3) ? i9 + width : drawerLayout.getWidth() - i9) / width;
        drawerLayout.n(view, width2);
        view.setVisibility(width2 == 0.0f ? 4 : 0);
        drawerLayout.invalidate();
    }

    @Override // hg.c
    public final void O(View view, float f3, float f10) {
        int i9;
        DrawerLayout drawerLayout = this.d;
        drawerLayout.getClass();
        float f11 = ((c) view.getLayoutParams()).f8613b;
        int width = view.getWidth();
        if (drawerLayout.a(view, 3)) {
            i9 = (f3 > 0.0f || (f3 == 0.0f && f11 > 0.5f)) ? 0 : -width;
        } else {
            int width2 = drawerLayout.getWidth();
            if (f3 < 0.0f || (f3 == 0.0f && f11 > 0.5f)) {
                width2 -= width;
            }
            i9 = width2;
        }
        this.f8615b.q(i9, view.getTop());
        drawerLayout.invalidate();
    }

    @Override // hg.c
    public final boolean V(View view, int i9) {
        DrawerLayout drawerLayout = this.d;
        drawerLayout.getClass();
        return DrawerLayout.k(view) && drawerLayout.a(view, this.f8614a) && drawerLayout.g(view) == 0;
    }

    @Override // hg.c
    public final int e(View view, int i9) {
        DrawerLayout drawerLayout = this.d;
        if (drawerLayout.a(view, 3)) {
            return Math.max(-view.getWidth(), Math.min(i9, 0));
        }
        int width = drawerLayout.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i9, width));
    }

    @Override // hg.c
    public final int f(View view, int i9) {
        return view.getTop();
    }

    @Override // hg.c
    public final int x(View view) {
        this.d.getClass();
        if (DrawerLayout.k(view)) {
            return view.getWidth();
        }
        return 0;
    }
}

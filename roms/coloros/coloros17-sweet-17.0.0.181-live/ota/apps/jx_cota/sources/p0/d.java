package p0;

import a8.m;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.ArrayList;
import o0.e;

/* JADX INFO: loaded from: classes.dex */
public final class d extends o0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f8108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f8109c = new m(13, this);
    public final /* synthetic */ DrawerLayout d;

    public d(DrawerLayout drawerLayout, int i7) {
        this.d = drawerLayout;
        this.f8107a = i7;
    }

    @Override // o0.d
    public final int clampViewPositionHorizontal(View view, int i7, int i10) {
        DrawerLayout drawerLayout = this.d;
        if (drawerLayout.a(view, 3)) {
            return Math.max(-view.getWidth(), Math.min(i7, 0));
        }
        int width = drawerLayout.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i7, width));
    }

    @Override // o0.d
    public final int clampViewPositionVertical(View view, int i7, int i10) {
        return view.getTop();
    }

    @Override // o0.d
    public final int getViewHorizontalDragRange(View view) {
        if (DrawerLayout.k(view)) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // o0.d
    public final void onEdgeDragStarted(int i7, int i10) {
        int i11 = i7 & 1;
        DrawerLayout drawerLayout = this.d;
        View viewD = i11 == 1 ? drawerLayout.d(3) : drawerLayout.d(5);
        if (viewD == null || drawerLayout.g(viewD) != 0) {
            return;
        }
        this.f8108b.c(viewD, i10);
    }

    @Override // o0.d
    public final boolean onEdgeLock(int i7) {
        return false;
    }

    @Override // o0.d
    public final void onEdgeTouched(int i7, int i10) {
        this.d.postDelayed(this.f8109c, 160L);
    }

    @Override // o0.d
    public final void onViewCaptured(View view, int i7) {
        ((c) view.getLayoutParams()).f8106c = false;
        int i10 = this.f8107a == 3 ? 5 : 3;
        DrawerLayout drawerLayout = this.d;
        View viewD = drawerLayout.d(i10);
        if (viewD != null) {
            drawerLayout.b(viewD);
        }
    }

    @Override // o0.d
    public final void onViewDragStateChanged(int i7) {
        int i10;
        int size;
        int size2;
        View rootView;
        int size3;
        View view = this.f8108b.f7470t;
        DrawerLayout drawerLayout = this.d;
        int i11 = drawerLayout.f1348f.f7453a;
        int i12 = drawerLayout.f1349g.f7453a;
        if (i11 == 1 || i12 == 1) {
            i10 = 1;
        } else {
            i10 = 2;
            if (i11 != 2 && i12 != 2) {
                i10 = 0;
            }
        }
        if (view != null && i7 == 0) {
            float f2 = ((c) view.getLayoutParams()).f8105b;
            if (f2 == 0.0f) {
                c cVar = (c) view.getLayoutParams();
                if ((cVar.d & 1) == 1) {
                    cVar.d = 0;
                    ArrayList arrayList = drawerLayout.f1359r;
                    if (arrayList != null && (size3 = arrayList.size() - 1) >= 0) {
                        throw a0.c.i(drawerLayout.f1359r, size3);
                    }
                    drawerLayout.p(view, false);
                    drawerLayout.o(view);
                    if (drawerLayout.hasWindowFocus() && (rootView = drawerLayout.getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f2 == 1.0f) {
                c cVar2 = (c) view.getLayoutParams();
                if ((cVar2.d & 1) == 0) {
                    cVar2.d = 1;
                    ArrayList arrayList2 = drawerLayout.f1359r;
                    if (arrayList2 != null && (size2 = arrayList2.size() - 1) >= 0) {
                        throw a0.c.i(drawerLayout.f1359r, size2);
                    }
                    drawerLayout.p(view, true);
                    drawerLayout.o(view);
                    if (drawerLayout.hasWindowFocus()) {
                        drawerLayout.sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i10 != drawerLayout.j) {
            drawerLayout.j = i10;
            ArrayList arrayList3 = drawerLayout.f1359r;
            if (arrayList3 != null && (size = arrayList3.size() - 1) >= 0) {
                throw a0.c.i(drawerLayout.f1359r, size);
            }
        }
    }

    @Override // o0.d
    public final void onViewPositionChanged(View view, int i7, int i10, int i11, int i12) {
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.d;
        float width2 = (drawerLayout.a(view, 3) ? i7 + width : drawerLayout.getWidth() - i7) / width;
        drawerLayout.n(view, width2);
        view.setVisibility(width2 == 0.0f ? 4 : 0);
        drawerLayout.invalidate();
    }

    @Override // o0.d
    public final void onViewReleased(View view, float f2, float f10) {
        int i7;
        DrawerLayout drawerLayout = this.d;
        int[] iArr = DrawerLayout.B;
        float f11 = ((c) view.getLayoutParams()).f8105b;
        int width = view.getWidth();
        if (drawerLayout.a(view, 3)) {
            i7 = (f2 > 0.0f || (f2 == 0.0f && f11 > 0.5f)) ? 0 : -width;
        } else {
            int width2 = drawerLayout.getWidth();
            if (f2 < 0.0f || (f2 == 0.0f && f11 > 0.5f)) {
                width2 -= width;
            }
            i7 = width2;
        }
        this.f8108b.s(i7, view.getTop());
        drawerLayout.invalidate();
    }

    @Override // o0.d
    public final boolean tryCaptureView(View view, int i7) {
        DrawerLayout drawerLayout = this.d;
        return DrawerLayout.k(view) && drawerLayout.a(view, this.f8107a) && drawerLayout.g(view) == 0;
    }
}

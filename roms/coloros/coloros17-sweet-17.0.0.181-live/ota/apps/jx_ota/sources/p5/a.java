package p5;

import a5.e;
import android.view.View;
import android.view.ViewParent;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.t0;
import com.google.android.material.behavior.SwipeDismissBehavior;
import hg.c;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12562b = -1;
    public final /* synthetic */ SwipeDismissBehavior c;

    public a(SwipeDismissBehavior swipeDismissBehavior) {
        this.c = swipeDismissBehavior;
    }

    @Override // hg.c
    public final void L(View view, int i9) {
        this.f12562b = i9;
        this.f12561a = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    @Override // hg.c
    public final void M(int i9) {
        this.c.getClass();
    }

    @Override // hg.c
    public final void N(View view, int i9, int i10) {
        float f3 = this.f12561a;
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.c;
        float f10 = (width * swipeDismissBehavior.d) + f3;
        float width2 = (view.getWidth() * swipeDismissBehavior.f5315e) + this.f12561a;
        float f11 = i9;
        if (f11 <= f10) {
            view.setAlpha(1.0f);
        } else if (f11 >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((f11 - f10) / (width2 - f10))), 1.0f));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    @Override // hg.c
    public final void O(View view, float f3, float f10) {
        int left;
        int i9;
        int i10;
        this.f12562b = -1;
        int width = view.getWidth();
        boolean z10 = true;
        SwipeDismissBehavior swipeDismissBehavior = this.c;
        if (f3 != 0.0f) {
            WeakHashMap weakHashMap = t0.f1408a;
            boolean z11 = f0.d(view) == 1;
            int i11 = swipeDismissBehavior.c;
            if (i11 != 2 && (i11 != 0 ? i11 != 1 || (!z11 ? f3 < 0.0f : f3 > 0.0f) : !z11 ? f3 > 0.0f : f3 < 0.0f)) {
                i10 = this.f12561a;
                z10 = false;
            } else {
                left = view.getLeft();
                i9 = this.f12561a;
                if (left < i9) {
                    i10 = i9 - width;
                } else {
                    i10 = i9 + width;
                }
            }
        } else {
            int left2 = view.getLeft() - this.f12561a;
            float width2 = view.getWidth();
            swipeDismissBehavior.getClass();
            if (Math.abs(left2) >= Math.round(width2 * 0.5f)) {
                left = view.getLeft();
                i9 = this.f12561a;
                if (left < i9) {
                    i10 = i9 - width;
                } else {
                    i10 = i9 + width;
                }
            } else {
                i10 = this.f12561a;
                z10 = false;
            }
        }
        if (swipeDismissBehavior.f5313a.q(i10, view.getTop())) {
            e eVar = new e(swipeDismissBehavior, view, z10);
            WeakHashMap weakHashMap2 = t0.f1408a;
            e0.m(view, eVar);
        }
    }

    @Override // hg.c
    public final boolean V(View view, int i9) {
        int i10 = this.f12562b;
        return (i10 == -1 || i10 == i9) && this.c.a(view);
    }

    @Override // hg.c
    public final int e(View view, int i9) {
        int width;
        int width2;
        int width3;
        WeakHashMap weakHashMap = t0.f1408a;
        boolean z10 = f0.d(view) == 1;
        int i10 = this.c.c;
        if (i10 == 0) {
            if (z10) {
                width = this.f12561a - view.getWidth();
                width2 = this.f12561a;
            } else {
                width = this.f12561a;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i10 != 1) {
            width = this.f12561a - view.getWidth();
            width2 = this.f12561a + view.getWidth();
        } else if (z10) {
            width = this.f12561a;
            width3 = view.getWidth();
            width2 = width3 + width;
        } else {
            width = this.f12561a - view.getWidth();
            width2 = this.f12561a;
        }
        return Math.min(Math.max(width, i9), width2);
    }

    @Override // hg.c
    public final int f(View view, int i9) {
        return view.getTop();
    }

    @Override // hg.c
    public final int x(View view) {
        return view.getWidth();
    }
}

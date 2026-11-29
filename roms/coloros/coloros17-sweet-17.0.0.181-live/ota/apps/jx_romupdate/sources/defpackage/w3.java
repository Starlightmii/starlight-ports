package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.b;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.ViewPager;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class w3 implements Runnable {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;

    public /* synthetic */ w3(int i) {
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewD;
        int width;
        b bVar;
        switch (this.a) {
            case 0:
                n9 n9Var = (n9) this.b;
                j6 j6Var = n9Var.c;
                v3 v3Var = n9Var.a;
                if (n9Var.o) {
                    if (n9Var.m) {
                        n9Var.m = false;
                        v3Var.getClass();
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        v3Var.e = jCurrentAnimationTimeMillis;
                        v3Var.g = -1L;
                        v3Var.f = jCurrentAnimationTimeMillis;
                        v3Var.h = 0.5f;
                    }
                    if ((v3Var.g > 0 && AnimationUtils.currentAnimationTimeMillis() > v3Var.g + ((long) v3Var.i)) || !n9Var.e()) {
                        n9Var.o = false;
                        return;
                    }
                    if (n9Var.n) {
                        n9Var.n = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        j6Var.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (v3Var.f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = v3Var.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - v3Var.f;
                    v3Var.f = jCurrentAnimationTimeMillis2;
                    n9Var.q.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * v3Var.d));
                    WeakHashMap weakHashMap = ng.a;
                    j6Var.postOnAnimation(this);
                    return;
                }
                return;
            case 1:
                androidx.drawerlayout.widget.b bVar2 = (androidx.drawerlayout.widget.b) this.b;
                DrawerLayout drawerLayout = bVar2.f;
                int i = bVar2.d.o;
                int i2 = bVar2.c;
                boolean z = i2 == 3;
                if (z) {
                    viewD = drawerLayout.d(3);
                    width = (viewD != null ? -viewD.getWidth() : 0) + i;
                } else {
                    viewD = drawerLayout.d(5);
                    width = drawerLayout.getWidth() - i;
                }
                if (viewD != null) {
                    if (((!z || viewD.getLeft() >= width) && (z || viewD.getLeft() <= width)) || drawerLayout.f(viewD) != 0) {
                        return;
                    }
                    DrawerLayout.LayoutParams layoutParams = (DrawerLayout.LayoutParams) viewD.getLayoutParams();
                    bVar2.d.t(viewD, width, viewD.getTop());
                    layoutParams.c = true;
                    drawerLayout.invalidate();
                    View viewD2 = drawerLayout.d(i2 == 3 ? 5 : 3);
                    if (viewD2 != null) {
                        drawerLayout.b(viewD2);
                    }
                    if (drawerLayout.q) {
                        return;
                    }
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
                    int childCount = drawerLayout.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        drawerLayout.getChildAt(i3).dispatchTouchEvent(motionEventObtain2);
                    }
                    motionEventObtain2.recycle();
                    drawerLayout.q = true;
                    return;
                }
                return;
            case 2:
                j6 j6Var2 = (j6) this.b;
                j6Var2.m = null;
                j6Var2.drawableStateChanged();
                return;
            case 3:
                ((SearchView) this.b).j();
                return;
            case 4:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView == null || (bVar = actionMenuView.t) == null) {
                    return;
                }
                bVar.l();
                return;
            case 5:
                ((pg) this.b).r(0);
                return;
            default:
                ((ViewPager) this.b).j(0);
                return;
        }
    }
}

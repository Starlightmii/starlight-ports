package x4;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.coui.appcompat.poplist.RoundFrameLayout;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RoundFrameLayout f10672a;

    public v0(RoundFrameLayout roundFrameLayout) {
        this.f10672a = roundFrameLayout;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        RoundFrameLayout roundFrameLayout = this.f10672a;
        Rect rect = roundFrameLayout.f3461b;
        boolean zIsEmpty = rect.isEmpty();
        Rect rect2 = roundFrameLayout.f3460a;
        if (zIsEmpty) {
            RectF rectF = roundFrameLayout.f3465g;
            rect2.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        } else {
            outline.setAlpha(roundFrameLayout.j);
            rect2.set(rect);
        }
        float f2 = roundFrameLayout.f3467i;
        if (f2 == 0.0f) {
            f2 = roundFrameLayout.f3466h;
        }
        if (!ra.i.m(roundFrameLayout.f3471n.d) || u3.f.c()) {
            outline.setRoundRect(rect2, f2);
            return;
        }
        if (roundFrameLayout.a()) {
            new OplusOutline(outline).setSmoothRoundRect(rect2, f2, roundFrameLayout.f3470m);
            return;
        }
        if (ra.i.b() != 1) {
            outline.setRoundRect(rect2, f2);
            return;
        }
        OplusOutlineAdapter oplusOutlineAdapter = new OplusOutlineAdapter(outline, 1);
        if (pa.d.l() > 37) {
            oplusOutlineAdapter.setSmoothRoundRect(rect2, f2, roundFrameLayout.f3470m);
            return;
        }
        if (!roundFrameLayout.f3471n.d) {
            f2 = roundFrameLayout.f3463e;
        }
        oplusOutlineAdapter.setSmoothRoundRect(rect2, f2);
    }
}

package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y0 f2029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f2030b;
    public long c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2032f;

    public static void b(w1 w1Var) {
        int i9 = w1Var.mFlags;
        if (!w1Var.isInvalid() && (i9 & 4) == 0) {
            w1Var.getOldPosition();
            w1Var.getAbsoluteAdapterPosition();
        }
    }

    public abstract boolean a(w1 w1Var, w1 w1Var2, z0 z0Var, z0 z0Var2);

    public final void c(w1 w1Var) {
        y0 y0Var = this.f2029a;
        if (y0Var != null) {
            r0 r0Var = (r0) y0Var;
            r0Var.getClass();
            w1Var.setIsRecyclable(true);
            if (w1Var.mShadowedHolder != null && w1Var.mShadowingHolder == null) {
                w1Var.mShadowedHolder = null;
            }
            w1Var.mShadowingHolder = null;
            if (w1Var.shouldBeKeptAsChild()) {
                return;
            }
            View view = w1Var.itemView;
            RecyclerView recyclerView = r0Var.f2195a;
            if (recyclerView.removeAnimatingView(view) || !w1Var.isTmpDetached()) {
                return;
            }
            recyclerView.removeDetachedView(w1Var.itemView, false);
        }
    }

    public abstract void d(w1 w1Var);

    public abstract void e();

    public abstract boolean f();
}

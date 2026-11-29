package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u0 f2079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f2080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2081c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2083f;

    public static void b(s1 s1Var) {
        int i7 = s1Var.mFlags;
        if (!s1Var.isInvalid() && (i7 & 4) == 0) {
            s1Var.getOldPosition();
            s1Var.getAbsoluteAdapterPosition();
        }
    }

    public abstract boolean a(s1 s1Var, s1 s1Var2, v0 v0Var, v0 v0Var2);

    public final void c(s1 s1Var) {
        u0 u0Var = this.f2079a;
        if (u0Var != null) {
            n0 n0Var = (n0) u0Var;
            n0Var.getClass();
            s1Var.setIsRecyclable(true);
            if (s1Var.mShadowedHolder != null && s1Var.mShadowingHolder == null) {
                s1Var.mShadowedHolder = null;
            }
            s1Var.mShadowingHolder = null;
            if (s1Var.shouldBeKeptAsChild()) {
                return;
            }
            View view = s1Var.itemView;
            RecyclerView recyclerView = n0Var.f1993a;
            if (recyclerView.removeAnimatingView(view) || !s1Var.isTmpDetached()) {
                return;
            }
            recyclerView.removeDetachedView(s1Var.itemView, false);
        }
    }

    public abstract void d(s1 s1Var);

    public abstract void e();

    public abstract boolean f();
}

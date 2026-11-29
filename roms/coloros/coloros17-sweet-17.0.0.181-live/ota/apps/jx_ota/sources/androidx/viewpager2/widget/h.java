package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.g1;

/* JADX INFO: loaded from: classes.dex */
public final class h implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2410a;

    @Override // androidx.recyclerview.widget.g1
    public final void a(View view) {
        switch (this.f2410a) {
            case 0:
                f1 f1Var = (f1) view.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) f1Var).width != -1 || ((ViewGroup.MarginLayoutParams) f1Var).height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
                return;
            default:
                f1 f1Var2 = (f1) view.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) f1Var2).width != -1 || ((ViewGroup.MarginLayoutParams) f1Var2).height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
                return;
        }
    }
}

package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.c1;

/* JADX INFO: loaded from: classes.dex */
public final class i implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2310a;

    @Override // androidx.recyclerview.widget.c1
    public final void a(View view) {
        switch (this.f2310a) {
            case 0:
                b1 b1Var = (b1) view.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) b1Var).width != -1 || ((ViewGroup.MarginLayoutParams) b1Var).height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
                return;
            default:
                b1 b1Var2 = (b1) view.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) b1Var2).width != -1 || ((ViewGroup.MarginLayoutParams) b1Var2).height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
                return;
        }
    }
}

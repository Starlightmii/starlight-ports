package r6;

import android.view.View;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.navigationrail.NavigationRailView;
import i0.i1;
import i0.o0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ViewUtils.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NavigationRailView f8505a;

    public b(NavigationRailView navigationRailView) {
        this.f8505a = navigationRailView;
    }

    @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
    public final i1 onApplyWindowInsets(View view, i1 i1Var, ViewUtils.RelativePadding relativePadding) {
        boolean fitsSystemWindows;
        boolean fitsSystemWindows2;
        NavigationRailView navigationRailView = this.f8505a;
        Boolean bool = navigationRailView.f4644i;
        if (bool != null) {
            fitsSystemWindows = bool.booleanValue();
        } else {
            WeakHashMap weakHashMap = o0.f6329a;
            fitsSystemWindows = navigationRailView.getFitsSystemWindows();
        }
        if (fitsSystemWindows) {
            relativePadding.top += i1Var.f6318a.f(7).f11b;
        }
        Boolean bool2 = navigationRailView.j;
        if (bool2 != null) {
            fitsSystemWindows2 = bool2.booleanValue();
        } else {
            WeakHashMap weakHashMap2 = o0.f6329a;
            fitsSystemWindows2 = navigationRailView.getFitsSystemWindows();
        }
        if (fitsSystemWindows2) {
            relativePadding.bottom += i1Var.f6318a.f(7).d;
        }
        WeakHashMap weakHashMap3 = o0.f6329a;
        boolean z10 = view.getLayoutDirection() == 1;
        int iB = i1Var.b();
        int iC = i1Var.c();
        int i7 = relativePadding.start;
        if (z10) {
            iB = iC;
        }
        relativePadding.start = i7 + iB;
        relativePadding.applyToView(view);
        return i1Var;
    }
}

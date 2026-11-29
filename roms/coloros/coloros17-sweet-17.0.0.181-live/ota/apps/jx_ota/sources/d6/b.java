package d6;

import android.view.View;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.n1;
import androidx.core.view.t0;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.navigationrail.NavigationRailView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ViewUtils.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NavigationRailView f8482a;

    public b(NavigationRailView navigationRailView) {
        this.f8482a = navigationRailView;
    }

    @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
    public final n1 onApplyWindowInsets(View view, n1 n1Var, ViewUtils.RelativePadding relativePadding) {
        boolean zB;
        boolean zB2;
        NavigationRailView navigationRailView = this.f8482a;
        Boolean bool = navigationRailView.f5664i;
        if (bool != null) {
            zB = bool.booleanValue();
        } else {
            WeakHashMap weakHashMap = t0.f1408a;
            zB = e0.b(navigationRailView);
        }
        if (zB) {
            relativePadding.top += n1Var.f1401a.f(7).f13209b;
        }
        Boolean bool2 = navigationRailView.f5665j;
        if (bool2 != null) {
            zB2 = bool2.booleanValue();
        } else {
            WeakHashMap weakHashMap2 = t0.f1408a;
            zB2 = e0.b(navigationRailView);
        }
        if (zB2) {
            relativePadding.bottom += n1Var.f1401a.f(7).d;
        }
        WeakHashMap weakHashMap3 = t0.f1408a;
        boolean z10 = f0.d(view) == 1;
        int iB = n1Var.b();
        int iC = n1Var.c();
        int i9 = relativePadding.start;
        if (z10) {
            iB = iC;
        }
        relativePadding.start = i9 + iB;
        relativePadding.applyToView(view);
        return n1Var;
    }
}

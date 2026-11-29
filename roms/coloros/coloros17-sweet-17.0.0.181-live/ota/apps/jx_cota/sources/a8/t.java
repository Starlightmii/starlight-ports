package a8;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.view.ViewTreeObserver;
import com.coui.appcompat.poplist.COUITouchRecyclerView;
import com.google.android.material.internal.ContextUtils;
import com.google.android.material.navigation.NavigationView;
import com.oplus.cota.main.activity.GuideActivity;

/* JADX INFO: loaded from: classes.dex */
public final class t implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f170b;

    public /* synthetic */ t(int i7, Object obj) {
        this.f169a = i7;
        this.f170b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean z10 = true;
        Object obj = this.f170b;
        switch (this.f169a) {
            case 0:
                u uVar = (u) obj;
                ((GuideActivity) uVar.f173c).I.setVisibility(0);
                ((GuideActivity) uVar.f173c).I.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                break;
            case 1:
                NavigationView navigationView = (NavigationView) obj;
                navigationView.getLocationOnScreen(navigationView.d);
                boolean z11 = navigationView.d[1] == 0;
                navigationView.f4623b.setBehindStatusBar(z11);
                navigationView.setDrawTopInsetForeground(z11 && navigationView.f4627g);
                Activity activity = ContextUtils.getActivity(navigationView.getContext());
                if (activity != null) {
                    navigationView.setDrawBottomInsetForeground((activity.findViewById(R.id.content).getHeight() == navigationView.getHeight()) && (Color.alpha(activity.getWindow().getNavigationBarColor()) != 0) && navigationView.f4628h);
                }
                break;
            default:
                boolean z12 = COUITouchRecyclerView.L;
                COUITouchRecyclerView cOUITouchRecyclerView = (COUITouchRecyclerView) obj;
                if (!cOUITouchRecyclerView.canScrollVertically(1) && !cOUITouchRecyclerView.canScrollVertically(-1)) {
                    z10 = false;
                }
                cOUITouchRecyclerView.setOverScrollEnable(z10);
                break;
        }
    }
}

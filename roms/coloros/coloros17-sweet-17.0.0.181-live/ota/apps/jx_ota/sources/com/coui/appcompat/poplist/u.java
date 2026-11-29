package com.coui.appcompat.poplist;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.google.android.material.internal.ContextUtils;
import com.google.android.material.navigation.NavigationView;

/* JADX INFO: loaded from: classes.dex */
public final class u implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f4132b;

    public /* synthetic */ u(ViewGroup viewGroup, int i9) {
        this.f4131a = i9;
        this.f4132b = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean z10 = false;
        ViewGroup viewGroup = this.f4132b;
        switch (this.f4131a) {
            case 0:
                boolean z11 = COUITouchRecyclerView.T;
                COUITouchRecyclerView cOUITouchRecyclerView = (COUITouchRecyclerView) viewGroup;
                cOUITouchRecyclerView.setOverScrollEnable(cOUITouchRecyclerView.canScrollVertically(1) || cOUITouchRecyclerView.canScrollVertically(-1));
                break;
            default:
                NavigationView navigationView = (NavigationView) viewGroup;
                navigationView.getLocationOnScreen(navigationView.d);
                boolean z12 = navigationView.d[1] == 0;
                navigationView.f5644b.setBehindStatusBar(z12);
                navigationView.setDrawTopInsetForeground(z12 && navigationView.f5647g);
                Activity activity = ContextUtils.getActivity(navigationView.getContext());
                if (activity != null) {
                    boolean z13 = activity.findViewById(R.id.content).getHeight() == navigationView.getHeight();
                    boolean z14 = Color.alpha(activity.getWindow().getNavigationBarColor()) != 0;
                    if (z13 && z14 && navigationView.f5648h) {
                        z10 = true;
                    }
                    navigationView.setDrawBottomInsetForeground(z10);
                }
                break;
        }
    }
}

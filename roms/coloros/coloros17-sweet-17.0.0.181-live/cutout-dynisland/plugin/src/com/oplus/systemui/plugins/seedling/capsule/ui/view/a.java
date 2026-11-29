package com.oplus.systemui.plugins.seedling.capsule.ui.view;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ CapsuleContainer c;

    public /* synthetic */ a(CapsuleContainer capsuleContainer, int i) {
        this.b = i;
        this.c = capsuleContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CapsuleContainer capsuleContainer = this.c;
        switch (this.b) {
            case 0:
                CapsuleContainer.d(capsuleContainer);
                break;
            default:
                int i = CapsuleContainer.y;
                ViewGroup.LayoutParams layoutParams = capsuleContainer.getLeftMoon().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginEnd(capsuleContainer.getResources().getDimensionPixelSize(R.dimen.capsule_dewdrop_moon_gap));
                capsuleContainer.getLeftMoon().setLayoutParams(marginLayoutParams);
                ViewGroup.LayoutParams layoutParams2 = capsuleContainer.getRightMoon().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.setMarginStart(capsuleContainer.getResources().getDimensionPixelSize(R.dimen.capsule_dewdrop_moon_gap));
                capsuleContainer.getRightMoon().setLayoutParams(marginLayoutParams2);
                capsuleContainer.getLeftMoon().setImageResource(R.drawable.dewdrop_moon_left_drawable);
                capsuleContainer.getRightMoon().setImageResource(R.drawable.dewdrop_moon_right_drawable);
                ViewGroup.LayoutParams layoutParams3 = capsuleContainer.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                layoutParams4.gravity |= 48;
                capsuleContainer.setLayoutParams(layoutParams4);
                capsuleContainer.getMiniView().setBackground(capsuleContainer.getContext().getDrawable(R.drawable.capsule_view_bg_ic));
                capsuleContainer.setPivotY(0.0f);
                break;
        }
    }
}

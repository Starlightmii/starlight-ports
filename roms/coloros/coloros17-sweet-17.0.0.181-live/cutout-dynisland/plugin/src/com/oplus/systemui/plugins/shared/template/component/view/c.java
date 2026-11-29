package com.oplus.systemui.plugins.shared.template.component.view;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c extends ViewOutlineProvider {
    public final /* synthetic */ CustomLottieView a;

    public c(CustomLottieView customLottieView) {
        this.a = customLottieView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        CustomLottieView customLottieView = this.a;
        int iOrdinal = customLottieView.s.ordinal();
        if (iOrdinal == 0) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), customLottieView.t);
            return;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width > height) {
            width = height;
        }
        int width2 = (view.getWidth() - width) / 2;
        int height2 = (view.getHeight() - width) / 2;
        outline.setOval(width2, height2, width2 + width, width + height2);
    }
}

package com.oplus.systemui.plugins.shared.template.component.media.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.oplus.systemui.plugins.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class MediaFullScreenContentView extends FrameLayout {
    public ImageView b;
    public ImageView c;
    public ImageView d;
    public int e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaFullScreenContentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final ImageView getBottomMirror() {
        ImageView imageView = this.d;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomMirror");
        return null;
    }

    public final ImageView getContentView() {
        ImageView imageView = this.b;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentView");
        return null;
    }

    public final ImageView getTopMirror() {
        ImageView imageView = this.c;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("topMirror");
        return null;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.b = (ImageView) findViewById(R.id.content);
        this.c = (ImageView) findViewById(R.id.topMirror);
        getTopMirror().setScaleY(-1.0f);
        this.d = (ImageView) findViewById(R.id.bottomMirror);
        getBottomMirror().setScaleY(-1.0f);
        getTopMirror().setVisibility(0);
        getBottomMirror().setVisibility(0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.f;
        int i6 = ((i3 - i) - i5) / 2;
        int i7 = this.e;
        int i8 = i6 + i5;
        int i9 = i5 + i7;
        getContentView().layout(i6, i7, i8, i9);
        getTopMirror().layout(i6, i7 - this.f, i8, i7);
        getBottomMirror().layout(i6, i9, i8, this.f + i9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int iMin = Math.min(size, size2);
        this.f = iMin;
        this.e = (int) (size2 * 0.2f);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        getContentView().measure(iMakeMeasureSpec, iMakeMeasureSpec);
        getTopMirror().measure(iMakeMeasureSpec, iMakeMeasureSpec);
        getBottomMirror().measure(iMakeMeasureSpec, iMakeMeasureSpec);
        setMeasuredDimension(size, size2);
    }
}

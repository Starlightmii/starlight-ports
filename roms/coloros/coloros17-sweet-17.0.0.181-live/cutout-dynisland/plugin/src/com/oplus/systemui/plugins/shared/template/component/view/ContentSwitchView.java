package com.oplus.systemui.plugins.shared.template.component.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.R;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ContentSwitchView extends FrameLayout {
    public final r b;
    public final r c;
    public int d;
    public boolean e;
    public boolean f;
    public float g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContentSwitchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setupAttributes(AttributeSet attributeSet) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] ContentSwitchView = com.oplus.systemui.plugins.shared.a.a;
        Intrinsics.checkNotNullExpressionValue(ContentSwitchView, "ContentSwitchView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ContentSwitchView, 0, 0);
        this.g = typedArrayObtainStyledAttributes.getFloat(0, -1.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a() {
        ViewGroup.LayoutParams layoutParams;
        boolean z;
        if ((this.e || this.f) && (layoutParams = getLayoutParams()) != null) {
            boolean z2 = true;
            if (!this.e || layoutParams.width == -2) {
                z = false;
            } else {
                layoutParams.width = -2;
                z = true;
            }
            if (!this.f || layoutParams.height == -2) {
                z2 = z;
            } else {
                layoutParams.height = -2;
            }
            this.e = false;
            this.f = false;
            if (z2) {
                setLayoutParams(layoutParams);
            } else {
                requestLayout();
            }
        }
    }

    public final void b() {
        r rVar = this.c;
        rVar.d();
        rVar.setVisibility(8);
        rVar.setTranslationX(0.0f);
        rVar.setTranslationY(0.0f);
        rVar.setScaleX(1.0f);
        rVar.setScaleY(1.0f);
        rVar.setAlpha(1.0f);
        rVar.setClipBounds(null);
        rVar.setRenderEffect(null);
        rVar.setTag(R.id.tag_content_switch_data, null);
    }

    public final r getCurrentView() {
        return this.b;
    }

    public final r getTargetView() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        r rVar = this.b;
        int layoutWidth = rVar.getLayoutWidth();
        ViewGroup.LayoutParams layoutParams = rVar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (layoutParams2.width != layoutWidth) {
            layoutParams2.width = layoutWidth;
            rVar.setLayoutParams(layoutParams2);
        }
        r rVar2 = this.c;
        int layoutWidth2 = rVar2.getLayoutWidth();
        ViewGroup.LayoutParams layoutParams3 = rVar2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        if (layoutParams4.width != layoutWidth2) {
            layoutParams4.width = layoutWidth2;
            rVar2.setLayoutParams(layoutParams4);
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        float f = this.g;
        if (f > 0.0f) {
            int i3 = (int) (size * f);
            if (i3 < 0) {
                i3 = 0;
            }
            if (i3 <= size) {
                size = i3;
            }
            i = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
        } else {
            int i4 = this.d;
            if (i4 != Integer.MAX_VALUE) {
                if (size > i4) {
                    size = i4;
                }
                i = View.MeasureSpec.makeMeasureSpec(size, mode);
            }
        }
        super.onMeasure(i, i2);
    }

    public final void setMaxTextWidth(int i) {
        this.d = i;
        this.b.setMaxWidth(i);
        this.c.setMaxWidth(i);
        requestLayout();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ContentSwitchView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        r rVar = new r(context, attributeSet);
        this.b = rVar;
        r rVar2 = new r(context, attributeSet);
        this.c = rVar2;
        this.d = IntCompanionObject.MAX_VALUE;
        this.g = -1.0f;
        setupAttributes(attributeSet);
        setClipChildren(false);
        setClipToPadding(false);
        addView(rVar, new FrameLayout.LayoutParams(-2, -2));
        addView(rVar2, new FrameLayout.LayoutParams(-2, -2));
        rVar2.setVisibility(8);
    }
}

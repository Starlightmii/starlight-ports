package com.coui.appcompat.reddot;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.b;
import androidx.appcompat.app.t;
import com.support.reddot.R$dimen;
import com.support.reddot.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIRedDotFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f3693k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3696c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f3700h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public COUIHintRedDot f3701i;
    public final int j;

    public COUIRedDotFrameLayout(Context context) {
        this(context, null);
    }

    public COUIHintRedDot getRedDotView() {
        return this.f3701i;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        if (this.f3694a == 0) {
            return;
        }
        View view = this.f3700h;
        if (view == null || this.f3701i == null) {
            if (view == null || this.f3701i != null) {
                return;
            }
            view.layout(0, 0, view.getMeasuredWidth(), this.f3700h.getMeasuredHeight());
            return;
        }
        if (getLayoutDirection() == 1) {
            View view2 = this.f3700h;
            int i13 = this.d;
            view2.layout(i13, i13, view2.getMeasuredWidth() + i13, this.f3700h.getMeasuredHeight() + this.d);
            COUIHintRedDot cOUIHintRedDot = this.f3701i;
            int i14 = this.f3697e;
            cOUIHintRedDot.layout(i14, i14, cOUIHintRedDot.getWidth() + i14, this.f3701i.getHeight() + this.f3697e);
            return;
        }
        View view3 = this.f3700h;
        view3.layout(0, this.d, view3.getMeasuredWidth(), this.f3700h.getMeasuredHeight() + this.d);
        COUIHintRedDot cOUIHintRedDot2 = this.f3701i;
        int width = getWidth() - this.f3701i.getWidth();
        int i15 = this.f3697e;
        int width2 = getWidth();
        int i16 = this.f3697e;
        cOUIHintRedDot2.layout(width - i15, i15, width2 - i16, this.f3701i.getHeight() + i16);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        if (this.f3694a == 0) {
            return;
        }
        if (this.f3701i == null || this.f3700h == null) {
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof COUIHintRedDot) {
                    this.f3701i = (COUIHintRedDot) childAt;
                } else {
                    this.f3700h = childAt;
                }
            }
        }
        View view = this.f3700h;
        if (view == null || this.f3701i == null) {
            if (view == null || this.f3701i != null) {
                return;
            }
            setMeasuredDimension(view.getWidth(), this.f3700h.getHeight());
        } else {
            setMeasuredDimension(getMeasuredWidth() + this.d, getMeasuredHeight() + this.d);
        }
    }

    public COUIRedDotFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIRedDotFrameLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3694a = 0;
        this.f3696c = 0;
        this.f3699g = getResources().getDimensionPixelSize(R$dimen.coui_height);
        b bVar = new b(17, this);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_icon_size);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_large_icon_size);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIRedDotFrameLayout, i7, 0);
            this.f3694a = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIRedDotFrameLayout_couiHintRedPointMode, 0);
            this.f3695b = typedArrayObtainStyledAttributes.getString(R$styleable.COUIRedDotFrameLayout_couiHintRedPointText);
            this.f3696c = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIRedDotFrameLayout_anchorViewShapeType, 0);
            this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIRedDotFrameLayout_anchorViewDpSize, dimensionPixelSize);
            typedArrayObtainStyledAttributes.recycle();
        }
        int i10 = this.f3694a;
        if (i10 != 0) {
            int i11 = this.j;
            if (i11 < dimensionPixelSize) {
                if (i10 == 1 || i10 == 4) {
                    this.f3698f = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_small_reddot_size);
                }
                if (this.f3696c == 0) {
                    int i12 = this.f3694a;
                    if (i12 != 2 && i12 != 5) {
                        this.d = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_small_icon_topend_margin_rectangle);
                    } else {
                        this.d = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_small_number_topend_margin_rectangle);
                    }
                } else {
                    int i13 = this.f3694a;
                    if (i13 == 1 || i13 == 4) {
                        this.f3697e = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_small_icon_topend_margin_circle);
                    }
                }
            } else if (i11 >= dimensionPixelSize2) {
                if (i10 != 2 && i10 != 5) {
                    this.f3698f = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_large_reddot_size);
                } else {
                    this.f3699g = getResources().getDimensionPixelSize(R$dimen.coui_height_large);
                }
                if (this.f3696c == 0) {
                    int i14 = this.f3694a;
                    if (i14 != 2 && i14 != 5) {
                        this.d = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_large_icon_topend_margin_rectangle);
                    } else {
                        this.d = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_large_number_topend_margin_rectangle);
                    }
                } else {
                    int i15 = this.f3694a;
                    if (i15 == 1 || i15 == 4) {
                        this.f3697e = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_large_icon_topend_margin_circle);
                    }
                }
            } else {
                if (i10 == 1 || i10 == 4) {
                    this.f3698f = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_reddot_size);
                }
                if (this.f3696c == 0) {
                    int i16 = this.f3694a;
                    if (i16 != 2 && i16 != 5) {
                        this.d = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_icon_topend_margin_rectangle);
                    } else {
                        this.d = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_number_topend_margin_rectangle);
                    }
                } else {
                    int i17 = this.f3694a;
                    if (i17 == 1 || i17 == 4) {
                        this.f3697e = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_icon_topend_margin_circle);
                    }
                }
            }
            if (this.f3694a == 4) {
                this.f3698f = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_mode_stroke_extra_diameter) + this.f3698f;
            }
            if (this.f3694a == 5) {
                this.f3699g = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_mode_stroke_extra_diameter) + this.f3699g;
            }
        }
        if (this.f3694a != 0) {
            COUIHintRedDot cOUIHintRedDot = new COUIHintRedDot(getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            cOUIHintRedDot.setLayoutParams(layoutParams);
            layoutParams.gravity = 8388661;
            cOUIHintRedDot.setPointMode(this.f3694a);
            int i18 = this.f3694a;
            if (i18 != 2 && i18 != 5) {
                cOUIHintRedDot.setDotDiameter(this.f3698f);
            } else {
                cOUIHintRedDot.setViewHeight(this.f3699g);
                cOUIHintRedDot.setPointText(this.f3695b);
            }
            post(new t(21, this, cOUIHintRedDot));
            removeCallbacks(bVar);
            post(bVar);
        }
    }
}

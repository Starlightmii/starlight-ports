package com.coui.appcompat.reddot;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.l0;
import androidx.view.b;
import com.support.reddot.R$dimen;
import com.support.reddot.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIRedDotFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f4510p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4512b;
    public final int c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f4516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public COUIHintRedDot f4517i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4518j;

    public COUIRedDotFrameLayout(Context context) {
        this(context, null);
    }

    public COUIHintRedDot getRedDotView() {
        return this.f4517i;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        if (this.f4511a == 0) {
            return;
        }
        View view = this.f4516h;
        if (view == null || this.f4517i == null) {
            if (view == null || this.f4517i != null) {
                return;
            }
            view.layout(0, 0, view.getMeasuredWidth(), this.f4516h.getMeasuredHeight());
            return;
        }
        if (getLayoutDirection() == 1) {
            View view2 = this.f4516h;
            int i13 = this.d;
            view2.layout(i13, i13, view2.getMeasuredWidth() + i13, this.f4516h.getMeasuredHeight() + this.d);
            COUIHintRedDot cOUIHintRedDot = this.f4517i;
            int i14 = this.f4513e;
            cOUIHintRedDot.layout(i14, i14, cOUIHintRedDot.getWidth() + i14, this.f4517i.getHeight() + this.f4513e);
            return;
        }
        View view3 = this.f4516h;
        view3.layout(0, this.d, view3.getMeasuredWidth(), this.f4516h.getMeasuredHeight() + this.d);
        COUIHintRedDot cOUIHintRedDot2 = this.f4517i;
        int width = getWidth() - this.f4517i.getWidth();
        int i15 = this.f4513e;
        int width2 = getWidth();
        int i16 = this.f4513e;
        cOUIHintRedDot2.layout(width - i15, i15, width2 - i16, this.f4517i.getHeight() + i16);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (this.f4511a == 0) {
            return;
        }
        if (this.f4517i == null || this.f4516h == null) {
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt = getChildAt(i11);
                if (childAt instanceof COUIHintRedDot) {
                    this.f4517i = (COUIHintRedDot) childAt;
                } else {
                    this.f4516h = childAt;
                }
            }
        }
        View view = this.f4516h;
        if (view == null || this.f4517i == null) {
            if (view == null || this.f4517i != null) {
                return;
            }
            setMeasuredDimension(view.getWidth(), this.f4516h.getHeight());
        } else {
            setMeasuredDimension(getMeasuredWidth() + this.d, getMeasuredHeight() + this.d);
        }
    }

    public COUIRedDotFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIRedDotFrameLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f4511a = 0;
        this.c = 0;
        this.f4515g = getResources().getDimensionPixelSize(R$dimen.coui_height);
        b bVar = new b(this, 18);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_icon_size);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_large_icon_size);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIRedDotFrameLayout, i9, 0);
            this.f4511a = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIRedDotFrameLayout_couiHintRedPointMode, 0);
            this.f4512b = typedArrayObtainStyledAttributes.getString(R$styleable.COUIRedDotFrameLayout_couiHintRedPointText);
            this.c = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIRedDotFrameLayout_anchorViewShapeType, 0);
            this.f4518j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIRedDotFrameLayout_anchorViewDpSize, dimensionPixelSize);
            typedArrayObtainStyledAttributes.recycle();
        }
        int i10 = this.f4511a;
        if (i10 != 0) {
            int i11 = this.f4518j;
            if (i11 < dimensionPixelSize) {
                if (i10 == 1 || i10 == 4) {
                    this.f4514f = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_small_reddot_size);
                }
                if (this.c == 0) {
                    int i12 = this.f4511a;
                    if (i12 != 2 && i12 != 5) {
                        this.d = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_small_icon_topend_margin_rectangle);
                    } else {
                        this.d = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_small_number_topend_margin_rectangle);
                    }
                } else {
                    int i13 = this.f4511a;
                    if (i13 == 1 || i13 == 4) {
                        this.f4513e = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_small_icon_topend_margin_circle);
                    }
                }
            } else if (i11 >= dimensionPixelSize2) {
                if (i10 != 2 && i10 != 5) {
                    this.f4514f = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_large_reddot_size);
                } else {
                    this.f4515g = getResources().getDimensionPixelSize(R$dimen.coui_height_large);
                }
                if (this.c == 0) {
                    int i14 = this.f4511a;
                    if (i14 != 2 && i14 != 5) {
                        this.d = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_large_icon_topend_margin_rectangle);
                    } else {
                        this.d = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_large_number_topend_margin_rectangle);
                    }
                } else {
                    int i15 = this.f4511a;
                    if (i15 == 1 || i15 == 4) {
                        this.f4513e = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_large_icon_topend_margin_circle);
                    }
                }
            } else {
                if (i10 == 1 || i10 == 4) {
                    this.f4514f = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_reddot_size);
                }
                if (this.c == 0) {
                    int i16 = this.f4511a;
                    if (i16 != 2 && i16 != 5) {
                        this.d = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_icon_topend_margin_rectangle);
                    } else {
                        this.d = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_number_topend_margin_rectangle);
                    }
                } else {
                    int i17 = this.f4511a;
                    if (i17 == 1 || i17 == 4) {
                        this.f4513e = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_medium_icon_topend_margin_circle);
                    }
                }
            }
            if (this.f4511a == 4) {
                this.f4514f = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_mode_stroke_extra_diameter) + this.f4514f;
            }
            if (this.f4511a == 5) {
                this.f4515g = getResources().getDimensionPixelSize(R$dimen.coui_hint_red_dot_mode_stroke_extra_diameter) + this.f4515g;
            }
        }
        if (this.f4511a != 0) {
            COUIHintRedDot cOUIHintRedDot = new COUIHintRedDot(getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            cOUIHintRedDot.setLayoutParams(layoutParams);
            layoutParams.gravity = 8388661;
            cOUIHintRedDot.setPointMode(this.f4511a);
            int i18 = this.f4511a;
            if (i18 != 2 && i18 != 5) {
                cOUIHintRedDot.setDotDiameter(this.f4514f);
            } else {
                cOUIHintRedDot.setViewHeight(this.f4515g);
                cOUIHintRedDot.setPointText(this.f4512b);
            }
            post(new l0(29, this, cOUIHintRedDot));
            removeCallbacks(bVar);
            post(bVar);
        }
    }
}

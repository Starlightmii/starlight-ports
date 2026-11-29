package com.coui.appcompat.completeview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.widget.TextView;
import com.coui.appcompat.grid.COUIPercentWidthLinearLayout;
import com.oplus.anim.EffectiveAnimationView;
import com.support.component.R$layout;
import com.support.component.R$raw;
import com.support.component.R$styleable;
import k4.a;
import w9.i;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public final class COUICompleteStateView extends COUIPercentWidthLinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3119c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f3122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f3123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f3124i;
    public int j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public COUICompleteStateView(Context context) {
        this(context, null, 0, 14, 0);
        ka.i.e(context, "context");
    }

    private final EffectiveAnimationView getAnimView() {
        Object value = this.f3124i.getValue();
        ka.i.d(value, "getValue(...)");
        return (EffectiveAnimationView) value;
    }

    private final TextView getSubTitle() {
        Object value = this.f3123h.getValue();
        ka.i.d(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getTitle() {
        Object value = this.f3122g.getValue();
        ka.i.d(value, "getValue(...)");
        return (TextView) value;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
    }

    public final EffectiveAnimationView getAnimationView() {
        return getAnimView();
    }

    public final boolean getAutoPlay() {
        return this.f3121f;
    }

    public final int getCompleteType() {
        return this.d;
    }

    public final String getSubtitleText() {
        return this.f3120e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f3121f || getAnimView().getVisibility() == 4) {
            return;
        }
        if (getAnimView().j.i()) {
            getAnimView().b();
        }
        if (this.j > 0) {
            getAnimView().setAnimation(this.j);
            getAnimView().e();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (getAnimView().j.i()) {
            getAnimView().b();
        }
    }

    public final void setAutoPlay(boolean z10) {
        this.f3121f = z10;
    }

    public final void setCompleteType(int i7) {
        int i10;
        if (i7 == this.d) {
            return;
        }
        this.d = i7;
        if (i7 == 1) {
            int i11 = this.f3117a;
            if (i11 > 0) {
                this.j = i11;
            }
        } else if (i7 == 2) {
            int i12 = this.f3118b;
            if (i12 > 0) {
                this.j = i12;
            }
        } else if (i7 == 3 && (i10 = this.f3119c) > 0) {
            this.j = i10;
        }
        requestLayout();
    }

    public final void setSubtitle(int i7) {
        TextView subTitle = getSubTitle();
        subTitle.setText(i7);
        CharSequence text = subTitle.getText();
        subTitle.setVisibility(text == null || text.length() == 0 ? 8 : 0);
    }

    public final void setSubtitleText(String str) {
        this.f3120e = str;
    }

    public final void setTitleText(int i7) {
        TextView title = getTitle();
        title.setText(i7);
        CharSequence text = title.getText();
        title.setVisibility(text == null || text.length() == 0 ? 8 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public COUICompleteStateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
        ka.i.e(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public COUICompleteStateView(Context context, AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 8, 0);
        ka.i.e(context, "context");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUICompleteStateView(Context context, AttributeSet attributeSet, int i7, int i10, int i11) {
        attributeSet = (i10 & 2) != 0 ? null : attributeSet;
        i7 = (i10 & 4) != 0 ? 0 : i7;
        super(context, attributeSet, i7, 0);
        this.f3117a = R$raw.complete_page_success_anim;
        this.f3118b = R$raw.complete_page_fail_anim;
        this.f3119c = R$raw.complete_page_wait_anim;
        this.f3122g = j.l(new a(this, 2));
        this.f3123h = j.l(new a(this, 1));
        this.f3124i = j.l(new a(this, 0));
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        LayoutInflater.from(context).inflate(R$layout.coui_component_complete_state, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICompleteStateView, i7, 0);
        this.f3121f = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICompleteStateView_anim_autoPlay, true);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.COUICompleteStateView_titleText);
        this.f3120e = typedArrayObtainStyledAttributes.getString(R$styleable.COUICompleteStateView_subtitleText);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUICompleteStateView_anim_rawRes, 0);
        if (resourceId <= 0) {
            setCompleteType(typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICompleteStateView_completeType, 0));
        } else if (resourceId > 0) {
            this.j = resourceId;
        }
        typedArrayObtainStyledAttributes.recycle();
        getTitle().setText(string);
        getSubTitle().setText(this.f3120e);
    }

    public final void setSubtitle(CharSequence charSequence) {
        ka.i.e(charSequence, "subTitleStr");
        TextView subTitle = getSubTitle();
        subTitle.setText(charSequence);
        CharSequence text = subTitle.getText();
        subTitle.setVisibility(text == null || text.length() == 0 ? 8 : 0);
    }

    public final void setTitleText(CharSequence charSequence) {
        ka.i.e(charSequence, "titleStr");
        TextView title = getTitle();
        title.setText(charSequence);
        CharSequence text = title.getText();
        title.setVisibility(text == null || text.length() == 0 ? 8 : 0);
    }
}

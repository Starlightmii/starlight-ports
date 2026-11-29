package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.MenuBuilder;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionMenuView f472c;
    public q d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i0.u0 f474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f477i;
    public CharSequence j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f478k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f479l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f480m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinearLayout f481n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f482o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f483p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f484q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f485r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f486s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f487t;

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public static int f(View view, int i7, int i10) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE), i10);
        return Math.max(0, i7 - view.getMeasuredWidth());
    }

    public static int g(int i7, int i10, int i11, View view, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i12 = ((i11 - measuredHeight) / 2) + i10;
        if (z10) {
            view.layout(i7 - measuredWidth, i12, i7, measuredHeight + i12);
        } else {
            view.layout(i7, i12, i7 + measuredWidth, measuredHeight + i12);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    public final void c(g.b bVar) {
        View view = this.f478k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f487t, (ViewGroup) this, false);
            this.f478k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f478k);
        }
        View viewFindViewById = this.f478k.findViewById(R$id.action_mode_close_button);
        this.f479l = viewFindViewById;
        viewFindViewById.setOnClickListener(new c(0, bVar));
        MenuBuilder menuBuilderC = bVar.c();
        q qVar = this.d;
        if (qVar != null) {
            qVar.h();
            i iVar = qVar.f831l;
            if (iVar != null) {
                iVar.dismiss();
            }
        }
        q qVar2 = new q(getContext());
        this.d = qVar2;
        qVar2.d = true;
        qVar2.f825e = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        menuBuilderC.addMenuPresenter(this.d, this.f471b);
        ActionMenuView actionMenuView = (ActionMenuView) this.d.getMenuView(this);
        this.f472c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f472c, layoutParams);
    }

    public final void d() {
        if (this.f481n == null) {
            LayoutInflater.from(getContext()).inflate(R$layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f481n = linearLayout;
            this.f482o = (TextView) linearLayout.findViewById(R$id.action_bar_title);
            this.f483p = (TextView) this.f481n.findViewById(R$id.action_bar_subtitle);
            int i7 = this.f484q;
            if (i7 != 0) {
                this.f482o.setTextAppearance(getContext(), i7);
            }
            int i10 = this.f485r;
            if (i10 != 0) {
                this.f483p.setTextAppearance(getContext(), i10);
            }
        }
        this.f482o.setText(this.f477i);
        this.f483p.setText(this.j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f477i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.j);
        this.f483p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f481n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f481n.getParent() == null) {
            addView(this.f481n);
        }
    }

    public final void e() {
        removeAllViews();
        this.f480m = null;
        this.f472c = null;
        this.d = null;
        View view = this.f479l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f474f != null ? this.f470a.f641b : getVisibility();
    }

    public int getContentHeight() {
        return this.f473e;
    }

    public CharSequence getSubtitle() {
        return this.j;
    }

    public CharSequence getTitle() {
        return this.f477i;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i7) {
        if (i7 != getVisibility()) {
            i0.u0 u0Var = this.f474f;
            if (u0Var != null) {
                u0Var.b();
            }
            super.setVisibility(i7);
        }
    }

    public final i0.u0 i(int i7, long j) {
        i0.u0 u0Var = this.f474f;
        if (u0Var != null) {
            u0Var.b();
        }
        a aVar = this.f470a;
        if (i7 != 0) {
            i0.u0 u0VarA = i0.o0.a(this);
            u0VarA.a(0.0f);
            u0VarA.c(j);
            ((ActionBarContextView) aVar.f642c).f474f = u0VarA;
            aVar.f641b = i7;
            u0VarA.d(aVar);
            return u0VarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        i0.u0 u0VarA2 = i0.o0.a(this);
        u0VarA2.a(1.0f);
        u0VarA2.c(j);
        ((ActionBarContextView) aVar.f642c).f474f = u0VarA2;
        aVar.f641b = i7;
        u0VarA2.d(aVar);
        return u0VarA2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ActionBar_height, 0));
        typedArrayObtainStyledAttributes.recycle();
        q qVar = this.d;
        if (qVar != null) {
            qVar.j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q qVar = this.d;
        if (qVar != null) {
            qVar.h();
            i iVar = this.d.f831l;
            if (iVar != null) {
                iVar.dismiss();
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f476h = false;
        }
        if (!this.f476h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f476h = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f476h = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        boolean z11 = getLayoutDirection() == 1;
        int paddingRight = z11 ? (i11 - i7) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i12 - i10) - getPaddingTop()) - getPaddingBottom();
        View view = this.f478k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f478k.getLayoutParams();
            int i13 = z11 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i14 = z11 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i15 = z11 ? paddingRight - i13 : paddingRight + i13;
            int iG = g(i15, paddingTop, paddingTop2, this.f478k, z11) + i15;
            paddingRight = z11 ? iG - i14 : iG + i14;
        }
        LinearLayout linearLayout = this.f481n;
        if (linearLayout != null && this.f480m == null && linearLayout.getVisibility() != 8) {
            paddingRight += g(paddingRight, paddingTop, paddingTop2, this.f481n, z11);
        }
        View view2 = this.f480m;
        if (view2 != null) {
            g(paddingRight, paddingTop, paddingTop2, view2, z11);
        }
        int paddingLeft = z11 ? getPaddingLeft() : (i11 - i7) - getPaddingRight();
        ActionMenuView actionMenuView = this.f472c;
        if (actionMenuView != null) {
            g(paddingLeft, paddingTop, paddingTop2, actionMenuView, !z11);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        if (View.MeasureSpec.getMode(i7) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i10) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i7);
        int size2 = this.f473e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i10);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f478k;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f478k.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f472c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.f472c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.f481n;
        if (linearLayout != null && this.f480m == null) {
            if (this.f486s) {
                this.f481n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f481n.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f481n.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.f480m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i11 = layoutParams.width;
            int i12 = i11 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i11 >= 0) {
                paddingLeft = Math.min(i11, paddingLeft);
            }
            int i13 = layoutParams.height;
            int i14 = i13 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i13 >= 0) {
                iMin = Math.min(i13, iMin);
            }
            this.f480m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i12), View.MeasureSpec.makeMeasureSpec(iMin, i14));
        }
        if (this.f473e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i15 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            int measuredHeight = getChildAt(i16).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i15) {
                i15 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i15);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f475g = false;
        }
        if (!this.f475g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f475g = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f475g = false;
        return true;
    }

    public void setContentHeight(int i7) {
        this.f473e = i7;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f480m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f480m = view;
        if (view != null && (linearLayout = this.f481n) != null) {
            removeView(linearLayout);
            this.f481n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.j = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f477i = charSequence;
        d();
        i0.o0.k(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f486s) {
            requestLayout();
        }
        this.f486s = z10;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i7) {
        Drawable drawable;
        int resourceId;
        super(context, attributeSet, i7);
        this.f470a = new a(this);
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true) && typedValue.resourceId != 0) {
            this.f471b = new ContextThemeWrapper(context, typedValue.resourceId);
        } else {
            this.f471b = context;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ActionMode, i7, 0);
        int i10 = R$styleable.ActionMode_background;
        if (typedArrayObtainStyledAttributes.hasValue(i10) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i10, 0)) != 0) {
            drawable = pa.e.n(context, resourceId);
        } else {
            drawable = typedArrayObtainStyledAttributes.getDrawable(i10);
        }
        setBackground(drawable);
        this.f484q = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ActionMode_titleTextStyle, 0);
        this.f485r = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ActionMode_subtitleTextStyle, 0);
        this.f473e = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ActionMode_height, 0);
        this.f487t = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ActionMode_closeItemLayout, R$layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }
}

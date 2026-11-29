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
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f552b;
    public ActionMenuView c;
    public o d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.core.view.z0 f554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f557i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f558j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f559p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f560r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f561s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public LinearLayout f562t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TextView f563u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public TextView f564v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f565w;
    public final int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f566y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f567z;

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public static int f(View view, int i9, int i10) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i9, Integer.MIN_VALUE), i10);
        return Math.max(0, i9 - view.getMeasuredWidth());
    }

    public static int g(int i9, int i10, int i11, View view, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i12 = ((i11 - measuredHeight) / 2) + i10;
        if (z10) {
            view.layout(i9 - measuredWidth, i12, i9, measuredHeight + i12);
        } else {
            view.layout(i9, i12, i9 + measuredWidth, measuredHeight + i12);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    public final void c(g.a aVar) {
        View view = this.f559p;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f567z, (ViewGroup) this, false);
            this.f559p = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f559p);
        }
        View viewFindViewById = this.f559p.findViewById(R$id.action_mode_close_button);
        this.f560r = viewFindViewById;
        viewFindViewById.setOnClickListener(new c(aVar, 0));
        MenuBuilder menuBuilderC = aVar.c();
        o oVar = this.d;
        if (oVar != null) {
            oVar.h();
            g gVar = oVar.f830r;
            if (gVar != null) {
                gVar.dismiss();
            }
        }
        o oVar2 = new o(getContext());
        this.d = oVar2;
        oVar2.d = true;
        oVar2.f823e = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        menuBuilderC.addMenuPresenter(this.d, this.f552b);
        ActionMenuView actionMenuView = (ActionMenuView) this.d.getMenuView(this);
        this.c = actionMenuView;
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.e0.q(actionMenuView, null);
        addView(this.c, layoutParams);
    }

    public final void d() {
        if (this.f562t == null) {
            LayoutInflater.from(getContext()).inflate(R$layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f562t = linearLayout;
            this.f563u = (TextView) linearLayout.findViewById(R$id.action_bar_title);
            this.f564v = (TextView) this.f562t.findViewById(R$id.action_bar_subtitle);
            int i9 = this.f565w;
            if (i9 != 0) {
                this.f563u.setTextAppearance(getContext(), i9);
            }
            int i10 = this.x;
            if (i10 != 0) {
                this.f564v.setTextAppearance(getContext(), i10);
            }
        }
        this.f563u.setText(this.f557i);
        this.f564v.setText(this.f558j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f557i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f558j);
        this.f564v.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f562t.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f562t.getParent() == null) {
            addView(this.f562t);
        }
    }

    public final void e() {
        removeAllViews();
        this.f561s = null;
        this.c = null;
        this.d = null;
        View view = this.f560r;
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
        return this.f554f != null ? this.f551a.f688b : getVisibility();
    }

    public int getContentHeight() {
        return this.f553e;
    }

    public CharSequence getSubtitle() {
        return this.f558j;
    }

    public CharSequence getTitle() {
        return this.f557i;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i9) {
        if (i9 != getVisibility()) {
            androidx.core.view.z0 z0Var = this.f554f;
            if (z0Var != null) {
                z0Var.b();
            }
            super.setVisibility(i9);
        }
    }

    public final androidx.core.view.z0 i(int i9, long j2) {
        androidx.core.view.z0 z0Var = this.f554f;
        if (z0Var != null) {
            z0Var.b();
        }
        a aVar = this.f551a;
        if (i9 != 0) {
            androidx.core.view.z0 z0VarA = androidx.core.view.t0.a(this);
            z0VarA.a(0.0f);
            z0VarA.c(j2);
            ((ActionBarContextView) aVar.d).f554f = z0VarA;
            aVar.f688b = i9;
            z0VarA.d(aVar);
            return z0VarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        androidx.core.view.z0 z0VarA2 = androidx.core.view.t0.a(this);
        z0VarA2.a(1.0f);
        z0VarA2.c(j2);
        ((ActionBarContextView) aVar.d).f554f = z0VarA2;
        aVar.f688b = i9;
        z0VarA2.d(aVar);
        return z0VarA2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ActionBar_height, 0));
        typedArrayObtainStyledAttributes.recycle();
        o oVar = this.d;
        if (oVar != null) {
            oVar.j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o oVar = this.d;
        if (oVar != null) {
            oVar.h();
            g gVar = this.d.f830r;
            if (gVar != null) {
                gVar.dismiss();
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f556h = false;
        }
        if (!this.f556h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f556h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f556h = false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        boolean zA = c4.a(this);
        int paddingRight = zA ? (i11 - i9) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i12 - i10) - getPaddingTop()) - getPaddingBottom();
        View view = this.f559p;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f559p.getLayoutParams();
            int i13 = zA ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i14 = zA ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i15 = zA ? paddingRight - i13 : paddingRight + i13;
            int iG = g(i15, paddingTop, paddingTop2, this.f559p, zA) + i15;
            paddingRight = zA ? iG - i14 : iG + i14;
        }
        LinearLayout linearLayout = this.f562t;
        if (linearLayout != null && this.f561s == null && linearLayout.getVisibility() != 8) {
            paddingRight += g(paddingRight, paddingTop, paddingTop2, this.f562t, zA);
        }
        View view2 = this.f561s;
        if (view2 != null) {
            g(paddingRight, paddingTop, paddingTop2, view2, zA);
        }
        int paddingLeft = zA ? getPaddingLeft() : (i11 - i9) - getPaddingRight();
        ActionMenuView actionMenuView = this.c;
        if (actionMenuView != null) {
            g(paddingLeft, paddingTop, paddingTop2, actionMenuView, !zA);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        if (View.MeasureSpec.getMode(i9) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i10) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i9);
        int size2 = this.f553e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i10);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f559p;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f559p.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.f562t;
        if (linearLayout != null && this.f561s == null) {
            if (this.f566y) {
                this.f562t.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f562t.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f562t.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.f561s;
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
            this.f561s.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i12), View.MeasureSpec.makeMeasureSpec(iMin, i14));
        }
        if (this.f553e > 0) {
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
            this.f555g = false;
        }
        if (!this.f555g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f555g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f555g = false;
        }
        return true;
    }

    public void setContentHeight(int i9) {
        this.f553e = i9;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f561s;
        if (view2 != null) {
            removeView(view2);
        }
        this.f561s = view;
        if (view != null && (linearLayout = this.f562t) != null) {
            removeView(linearLayout);
            this.f562t = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f558j = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f557i = charSequence;
        d();
        androidx.core.view.t0.k(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f566y) {
            requestLayout();
        }
        this.f566y = z10;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i9) {
        Drawable drawable;
        int resourceId;
        super(context, attributeSet, i9);
        this.f551a = new a(this);
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true) && typedValue.resourceId != 0) {
            this.f552b = new ContextThemeWrapper(context, typedValue.resourceId);
        } else {
            this.f552b = context;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ActionMode, i9, 0);
        int i10 = R$styleable.ActionMode_background;
        if (typedArrayObtainStyledAttributes.hasValue(i10) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i10, 0)) != 0) {
            drawable = hg.c.s(context, resourceId);
        } else {
            drawable = typedArrayObtainStyledAttributes.getDrawable(i10);
        }
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.e0.q(this, drawable);
        this.f565w = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ActionMode_titleTextStyle, 0);
        this.x = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ActionMode_subtitleTextStyle, 0);
        this.f553e = typedArrayObtainStyledAttributes.getLayoutDimension(R$styleable.ActionMode_height, 0);
        this.f567z = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ActionMode_closeItemLayout, R$layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }
}

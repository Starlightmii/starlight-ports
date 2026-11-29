package com.coui.appcompat.searchview;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.support.toolbar.R$attr;
import com.support.toolbar.R$color;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$id;
import com.support.toolbar.R$layout;
import com.support.toolbar.R$string;
import com.support.toolbar.R$style;
import com.support.toolbar.R$styleable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import m2.k;

/* JADX INFO: loaded from: classes.dex */
public class COUISearchViewAnimate extends LinearLayout implements g.b {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final String[] f4629o0 = {"TYPE_INSTANT_SEARCH", "TYPE_NON_INSTANT_SEARCH"};

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final com.coui.appcompat.animation.b f4630p0 = new com.coui.appcompat.animation.b(2);

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final com.coui.appcompat.animation.b f4631q0 = new com.coui.appcompat.animation.b(2);
    public static final com.coui.appcompat.animation.b r0 = new com.coui.appcompat.animation.b(2);
    public static final com.coui.appcompat.animation.b s0 = new com.coui.appcompat.animation.b(0);
    public static final ArgbEvaluator t0 = new ArgbEvaluator();
    public boolean A;
    public final int B;
    public final int C;
    public int D;
    public final int E;
    public final int F;
    public final int G;
    public int H;
    public int I;
    public int J;
    public final int K;
    public final int L;
    public final int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public float R;
    public final RectF S;
    public final RectF T;
    public final Rect U;
    public final Rect V;
    public final Rect W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f4632a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ObjectAnimator f4633a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f4634b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f4635b0;
    public final Paint c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f4636c0;
    public final Paint d;
    public boolean d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f4637e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final AnimatorSet f4638e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f4639f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final ValueAnimator f4640f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArgbEvaluator f4641g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final ValueAnimator f4642g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f4643h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final ValueAnimator f4644h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f4645i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final AnimatorSet f4646i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageView f4647j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final ValueAnimator f4648j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final ValueAnimator f4649k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final ValueAnimator f4650l0;
    public boolean m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f4651n0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final COUISearchView f4652p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final SearchFunctionalButton f4653r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ImageView f4654s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ConstraintLayout f4655t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile h f4656u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AtomicInteger f4657v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public MenuItem f4658w;
    public final ImageView x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ImageView f4659y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ImageView f4660z;

    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new i();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f4661a;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeFloat(this.f4661a);
        }
    }

    public static class SearchFunctionalButton extends AppCompatButton {
        public SearchFunctionalButton(Context context) {
            this(context, null);
        }

        public void setPerformClickCallback(j jVar) {
        }

        public void setPerformClicked(boolean z10) {
        }

        public SearchFunctionalButton(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        public SearchFunctionalButton(Context context, AttributeSet attributeSet, int i9) {
            super(context, attributeSet, i9);
            setMaxLines(1);
            setMaxWidth(context.getResources().getDimensionPixelOffset(R$dimen.coui_search_function_button_max_width));
            setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    public COUISearchViewAnimate(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(COUISearchViewAnimate cOUISearchViewAnimate, ValueAnimator valueAnimator) {
        cOUISearchViewAnimate.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (cOUISearchViewAnimate.Q == 0) {
            cOUISearchViewAnimate.D = (int) (fFloatValue * (cOUISearchViewAnimate.getOriginWidth() - cOUISearchViewAnimate.getShrinkWidth()));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cOUISearchViewAnimate.f4652p.getLayoutParams();
            marginLayoutParams.setMarginEnd(cOUISearchViewAnimate.D);
            cOUISearchViewAnimate.f4652p.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public h getAnimatorHelper() {
        if (this.f4656u == null) {
            synchronized (this) {
                try {
                    if (this.f4656u == null) {
                        h hVar = new h();
                        hVar.f4730a = new AtomicBoolean(false);
                        this.f4656u = hVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f4656u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getOriginWidth() {
        return (((getMeasuredWidth() - getPaddingStart()) - getPaddingEnd()) - this.B) - this.C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getShrinkWidth() {
        int i9 = this.Q;
        if (i9 == 0) {
            return this.f4653r.getPaddingEnd() + ((getOriginWidth() - this.G) - this.f4653r.getMeasuredWidth());
        }
        return i9 == 1 ? (((getOriginWidth() - this.F) - this.C) - this.f4653r.getMeasuredWidth()) - this.f4654s.getMeasuredWidth() : getOriginWidth();
    }

    private void setCurrentBackgroundColor(int i9) {
        this.N = i9;
        invalidate();
    }

    private void setMenuItem(MenuItem menuItem) {
        this.f4658w = menuItem;
        if (menuItem == null || menuItem.getActionView() != this) {
            return;
        }
        this.f4658w.setActionView((View) null);
    }

    private void setToolBarAlpha(float f3) {
    }

    private void setToolBarChildVisibility(int i9) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (e(motionEvent.getX(), motionEvent.getY()) || this.m0) {
                    this.m0 = false;
                    g();
                }
            } else if (!e(motionEvent.getX(), motionEvent.getY()) && this.m0) {
                this.m0 = false;
                g();
            }
        } else {
            if (motionEvent.getY() < this.f4655t.getTop() || motionEvent.getY() > this.f4655t.getBottom()) {
                return false;
            }
            if (e(motionEvent.getX(), motionEvent.getY())) {
                if (!this.f4643h.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.m0 = true;
                    ObjectAnimator objectAnimator = this.f4633a0;
                    if (objectAnimator != null && objectAnimator.isRunning()) {
                        this.f4633a0.cancel();
                    }
                    ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "currentBackgroundColor", this.N, this.P);
                    this.f4633a0 = objectAnimatorOfInt;
                    objectAnimatorOfInt.setDuration(150L);
                    this.f4633a0.setInterpolator(s0);
                    this.f4633a0.setEvaluator(t0);
                    this.f4633a0.start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final boolean e(float f3, float f10) {
        float f11 = (int) f3;
        float f12 = (int) f10;
        return this.S.contains(f11, f12) || this.T.contains(f11, f12);
    }

    public final void f(boolean z10) {
        COUISearchView cOUISearchView = this.f4652p;
        if (cOUISearchView == null || cOUISearchView.getSearchAutoComplete() == null) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        Log.d("COUISearchViewAnimate", "openSoftInput: " + z10);
        if (z10) {
            h();
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(this.f4652p.getSearchAutoComplete(), 0);
                return;
            }
            return;
        }
        if (inputMethodManager == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.f4652p.getSearchAutoComplete().getWindowToken(), 0);
    }

    public final void g() {
        ObjectAnimator objectAnimator = this.f4633a0;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.f4633a0.cancel();
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "currentBackgroundColor", this.N, this.O);
        this.f4633a0 = objectAnimatorOfInt;
        objectAnimatorOfInt.setDuration(150L);
        this.f4633a0.setInterpolator(s0);
        this.f4633a0.setEvaluator(t0);
        this.f4633a0.start();
    }

    public long getAnimatorDuration() {
        return 150L;
    }

    public boolean getCancelIconAnimating() {
        return false;
    }

    public SearchFunctionalButton getFunctionalButton() {
        return this.f4653r;
    }

    @Override // android.widget.LinearLayout
    public int getGravity() {
        return this.f4651n0;
    }

    public boolean getInputMethodAnimationEnabled() {
        return this.A;
    }

    public ImageView getMainIconView() {
        return this.f4659y;
    }

    public int getSearchState() {
        return this.f4657v.get();
    }

    public COUISearchView getSearchView() {
        return this.f4652p;
    }

    public float getSearchViewAnimateHeightPercent() {
        return this.R;
    }

    public ImageView getSubIconView() {
        return this.f4660z;
    }

    public final void h() {
        SearchView.SearchAutoComplete searchAutoComplete;
        COUISearchView cOUISearchView = this.f4652p;
        if (cOUISearchView == null || (searchAutoComplete = cOUISearchView.getSearchAutoComplete()) == null) {
            return;
        }
        searchAutoComplete.setFocusable(true);
        searchAutoComplete.setFocusableInTouchMode(true);
        searchAutoComplete.requestFocus();
    }

    public final void i() {
        COUISearchView cOUISearchView = this.f4652p;
        if (cOUISearchView != null) {
            cOUISearchView.clearFocus();
            this.f4652p.setFocusable(false);
            this.f4652p.onWindowFocusChanged(false);
            SearchView.SearchAutoComplete searchAutoComplete = this.f4652p.getSearchAutoComplete();
            if (searchAutoComplete != null) {
                searchAutoComplete.setFocusable(false);
            }
        }
    }

    public final void j() {
        if (!this.f4635b0) {
            if (getLayoutDirection() == 1) {
                this.S.right = this.f4655t.getRight();
                int i9 = this.Q;
                if (i9 == 0) {
                    this.S.left = getPaddingEnd() + this.f4652p.getLeft();
                } else if (i9 == 1) {
                    this.S.left = this.f4655t.getLeft();
                }
            } else {
                this.S.left = this.f4655t.getLeft();
                int i10 = this.Q;
                if (i10 == 0) {
                    this.S.right = getPaddingStart() + this.f4652p.getRight();
                } else if (i10 == 1) {
                    this.S.right = this.f4655t.getRight();
                }
            }
            this.S.top = this.f4655t.getTop();
            this.S.bottom = this.f4655t.getBottom();
            this.f4636c0 = true;
            return;
        }
        if (getLayoutDirection() == 1) {
            this.S.right = this.f4655t.getRight();
            this.S.left = this.f4655t.getLeft() + this.f4654s.getRight();
        } else {
            this.S.left = this.f4655t.getLeft();
            this.S.right = this.f4654s.getLeft() + this.S.left;
        }
        this.S.top = this.f4655t.getTop();
        this.S.bottom = this.f4655t.getBottom();
        this.f4636c0 = true;
        if (getLayoutDirection() == 1) {
            RectF rectF = this.T;
            rectF.right = this.S.left;
            rectF.left = this.f4655t.getLeft();
        } else {
            RectF rectF2 = this.T;
            rectF2.left = this.S.right;
            rectF2.right = this.f4655t.getRight();
        }
        RectF rectF3 = this.T;
        RectF rectF4 = this.S;
        rectF3.top = rectF4.top;
        rectF3.bottom = rectF4.bottom;
        this.d0 = true;
    }

    @Override // g.b
    public final void onActionViewCollapsed() {
    }

    @Override // g.b
    public final void onActionViewExpanded() {
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z10 = this.d0;
        Path path = this.f4632a;
        Path path2 = this.f4634b;
        if (z10 || this.f4636c0) {
            RectF rectF = this.S;
            float f3 = (rectF.bottom - rectF.top) / 2.0f;
            boolean z11 = getLayoutDirection() == 1;
            if (this.d0) {
                boolean z12 = !z11;
                u4.d.I(path2, this.T, f3, z11, z12, z11, z12);
                this.d0 = false;
            }
            if (this.f4636c0) {
                if (this.f4635b0) {
                    boolean z13 = !z11;
                    u4.d.I(path, this.S, f3, z13, z11, z13, z11);
                } else {
                    u4.d.I(path, this.S, f3, true, true, true, true);
                }
                this.f4636c0 = false;
            }
        }
        Paint paint = this.c;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = this.d;
        paint2.setStyle(style);
        int iSave = canvas.save();
        if (this.f4635b0) {
            paint2.setColor(this.N);
            canvas.drawPath(path2, paint2);
        }
        paint.setColor(this.N);
        canvas.drawPath(path, paint);
        canvas.restoreToCount(iSave);
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        getGlobalVisibleRect(this.U);
        this.f4659y.getGlobalVisibleRect(this.V);
        this.f4660z.getGlobalVisibleRect(this.W);
        this.V.offset(0, -this.U.top);
        this.W.offset(0, -this.U.top);
        int i9 = (int) x;
        int i10 = (int) y6;
        if (this.V.contains(i9, i10) || this.W.contains(i9, i10)) {
            return false;
        }
        if (this.f4657v.get() == 0) {
            if (!this.f4643h.contains(motionEvent.getX(), motionEvent.getY())) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        j();
        SearchFunctionalButton searchFunctionalButton = this.f4653r;
        int[] iArr = this.f4637e;
        searchFunctionalButton.getLocationOnScreen(iArr);
        int[] iArr2 = this.f4639f;
        getLocationOnScreen(iArr2);
        RectF rectF = this.f4643h;
        int i13 = iArr[0];
        rectF.set(i13, iArr[1] - iArr2[1], this.f4653r.getWidth() + i13, this.f4653r.getHeight() + (iArr[1] - iArr2[1]));
        this.f4653r.post(new g(this));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (this.Q == 1) {
            int measuredWidth = this.f4654s.getMeasuredWidth() + this.f4653r.getMeasuredWidth() + (this.C * 2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f4652p.getLayoutParams();
            if (marginLayoutParams.getMarginEnd() != measuredWidth) {
                marginLayoutParams.setMarginEnd(measuredWidth);
                this.f4652p.setLayoutParams(marginLayoutParams);
            }
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof COUISavedState) {
            setSearchViewAnimateHeightPercent(((COUISavedState) parcelable).f4661a);
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        COUISavedState cOUISavedState = new COUISavedState(super.onSaveInstanceState());
        cOUISavedState.f4661a = this.R;
        return cOUISavedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (this.S.contains(motionEvent.getX(), motionEvent.getY())) {
            return true;
        }
        return zOnTouchEvent;
    }

    public void setCancelButtonBackground(Drawable drawable) {
        this.f4653r.setBackground(drawable);
    }

    public void setCancelDividerImageDrawable(Drawable drawable) {
        this.f4654s.setImageDrawable(drawable);
    }

    public void setCloseBtnBackground(Drawable drawable) {
        this.x.setBackground(drawable);
    }

    public void setCloseBtnImageDrawable(Drawable drawable) {
        this.x.setImageDrawable(drawable);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        ImageView imageView = this.f4647j;
        if (imageView != null) {
            imageView.setEnabled(z10);
        }
        COUISearchView cOUISearchView = this.f4652p;
        if (cOUISearchView != null) {
            cOUISearchView.setEnabled(z10);
        }
        SearchFunctionalButton searchFunctionalButton = this.f4653r;
        if (searchFunctionalButton != null) {
            searchFunctionalButton.setEnabled(z10);
        }
    }

    public void setExtraActivateMarginTop(int i9) {
        this.J = i9;
    }

    public void setFunctionalButtonText(String str) {
        this.f4653r.setText(str);
    }

    @Override // android.widget.LinearLayout
    public void setGravity(int i9) {
        if (this.f4651n0 != i9) {
            if ((8388615 & i9) == 0) {
                i9 |= 8388611;
            }
            if ((i9 & 112) == 0) {
                i9 |= 16;
            }
            this.f4651n0 = i9;
        }
    }

    @Deprecated
    public void setHintTextViewHintTextColor(int i9) {
    }

    @Deprecated
    public void setHintTextViewTextColor(int i9) {
    }

    @Deprecated
    public void setHintViewBackground(Drawable drawable) {
    }

    @Deprecated
    public void setHintViewLayoutOnClickListener(View.OnClickListener onClickListener) {
    }

    @Deprecated
    public void setIconCanAnimate(boolean z10) {
    }

    public void setInputHintTextColor(int i9) {
        this.f4652p.getSearchAutoComplete().setHintTextColor(i9);
    }

    public void setInputMethodAnimationEnabled(boolean z10) {
        this.A = z10;
    }

    public void setInputTextColor(int i9) {
        this.f4652p.getSearchAutoComplete().setTextColor(i9);
    }

    public void setMainIconDrawable(Drawable drawable) {
        this.f4659y.setImageDrawable(drawable);
    }

    public void setOnAnimationListener(m2.j jVar) {
    }

    public void setOnDispatchKeyEventPreImeListener(k kVar) {
    }

    public void setQueryHint(CharSequence charSequence) {
        COUISearchView cOUISearchView = this.f4652p;
        if (cOUISearchView != null) {
            cOUISearchView.setQueryHint(charSequence);
        }
    }

    public void setSearchAnimateType(int i9) {
        if (this.f4657v.get() == 1) {
            Log.d("COUISearchViewAnimate", "setSearchAnimateType to " + f4629o0[i9] + " is not allowed in STATE_EDIT");
            return;
        }
        this.Q = i9;
        if (i9 == 0) {
            this.f4654s.setVisibility(8);
            this.f4653r.setVisibility(4);
            this.f4653r.setAlpha(0.0f);
            ((ViewGroup.MarginLayoutParams) this.f4653r.getLayoutParams()).setMarginStart(this.G);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f4652p.getLayoutParams();
            marginLayoutParams.setMarginEnd(0);
            this.f4652p.setLayoutParams(marginLayoutParams);
            return;
        }
        if (i9 == 1) {
            this.f4654s.setVisibility(8);
            this.f4653r.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) this.f4653r.getLayoutParams()).setMarginStart(this.F);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f4652p.getLayoutParams();
            marginLayoutParams2.setMarginEnd(getOriginWidth() - getShrinkWidth());
            this.f4652p.setLayoutParams(marginLayoutParams2);
        }
    }

    public void setSearchBackgroundColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            int i9 = this.O;
            int defaultColor = colorStateList.getDefaultColor();
            this.O = defaultColor;
            this.P = colorStateList.getColorForState(new int[]{R.attr.state_pressed}, defaultColor);
            if (this.N == i9) {
                this.N = this.O;
            }
            invalidate();
        }
    }

    public void setSearchViewAnimateHeightPercent(float f3) {
        this.R = f3;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getChildAt(0).getLayoutParams();
        marginLayoutParams.height = (int) Float.max(this.K, ((f3 / 0.7f) - 0.42857146f) * this.L);
        float f10 = f3 / 0.3f;
        marginLayoutParams.setMarginStart((int) ((1.0f - Math.max(0.0f, Math.min(1.0f, f10))) * getPaddingStart() * (-1.0f)));
        marginLayoutParams.setMarginEnd((int) ((1.0f - Math.max(0.0f, Math.min(1.0f, f10))) * getPaddingEnd() * (-1.0f)));
        getChildAt(0).setLayoutParams(marginLayoutParams);
        setTranslationY((1.0f - f3) * (this.M / 2.0f));
        float f11 = (f3 - 0.5f) * 2.0f;
        this.f4652p.setAlpha(f11);
        this.f4647j.setAlpha(f11);
        this.N = ((Integer) this.f4641g.evaluate(Math.max(0.0f, Math.min(1.0f, f10)), Integer.valueOf(this.E), Integer.valueOf(this.O))).intValue();
    }

    public void setSearchViewBackgroundColor(int i9) {
        this.f4652p.setBackgroundColor(i9);
    }

    public void setSearchViewIcon(Drawable drawable) {
        this.f4647j.setImageDrawable(drawable);
    }

    public void setSubIconDrawable(Drawable drawable) {
        this.f4660z.setImageDrawable(drawable);
    }

    public COUISearchViewAnimate(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSearchViewAnimateStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUISearchViewAnimate(Context context, AttributeSet attributeSet, int i9) {
        Drawable drawable;
        int i10 = 0;
        int i11 = 1;
        int i12 = a8.e.E(context) ? R$style.Widget_COUI_COUISearchViewAnimate_Dark : R$style.Widget_COUI_COUISearchViewAnimate;
        super(context, attributeSet, i9, i12);
        this.f4632a = new Path();
        this.f4634b = new Path();
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.f4637e = new int[2];
        this.f4639f = new int[2];
        this.f4641g = new ArgbEvaluator();
        this.f4643h = new RectF();
        Rect rect = new Rect();
        this.f4645i = rect;
        this.f4657v = new AtomicInteger(0);
        this.A = true;
        this.H = 0;
        this.J = 0;
        this.Q = 1;
        this.R = 1.0f;
        this.f4635b0 = false;
        this.f4636c0 = true;
        this.d0 = true;
        this.m0 = false;
        this.f4651n0 = 16;
        setForceDarkAllowed(false);
        View.inflate(context, R$layout.coui_search_view_animate_layout, this);
        this.f4647j = (ImageView) findViewById(R$id.animated_search_icon);
        this.f4652p = (COUISearchView) findViewById(R$id.animated_search_view);
        this.f4653r = (SearchFunctionalButton) findViewById(R$id.animated_cancel_button);
        this.f4654s = (ImageView) findViewById(R$id.button_divider);
        this.f4655t = (ConstraintLayout) findViewById(R$id.coui_search_view_wrapper);
        if (attributeSet != null) {
            attributeSet.getStyleAttribute();
        }
        this.C = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_background_end_gap);
        this.B = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_background_start_gap);
        this.F = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_cancel_margin_small);
        this.G = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_cancel_margin_large);
        this.K = context.getResources().getDimensionPixelSize(R$dimen.coui_search_view_collapsed_min_height);
        this.L = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_wrapper_height);
        this.M = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_animate_height);
        if (this.S == null) {
            this.S = new RectF();
        }
        if (this.T == null) {
            this.T = new RectF();
        }
        if (this.U == null) {
            this.U = new Rect();
        }
        if (this.V == null) {
            this.V = new Rect();
        }
        if (this.W == null) {
            this.W = new Rect();
        }
        this.O = context.getResources().getColor(R$color.coui_search_view_selector_color_normal);
        this.P = context.getResources().getColor(R$color.coui_search_view_selector_color_pressed);
        this.N = this.O;
        this.E = context.getResources().getColor(com.support.appcompat.R$color.coui_color_divider);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISearchViewAnimate, i9, i12);
        float f3 = context.getResources().getConfiguration().fontScale;
        this.f4652p.getSearchAutoComplete().setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISearchViewAnimate_inputTextSize, getResources().getDimensionPixelSize(R$dimen.coui_search_view_input_text_size)));
        SearchView.SearchAutoComplete searchAutoComplete = this.f4652p.getSearchAutoComplete();
        searchAutoComplete.setPaddingRelative(0, 0, getResources().getDimensionPixelSize(R$dimen.coui_search_view_auto_complete_padding_end), 0);
        searchAutoComplete.setTextColor(typedArrayObtainStyledAttributes.getColor(R$styleable.COUISearchViewAnimate_inputTextColor, 0));
        this.f4647j.setImageDrawable(hg.c.t(context, typedArrayObtainStyledAttributes, R$styleable.COUISearchViewAnimate_couiSearchIcon));
        this.f4652p.getSearchAutoComplete().setHintTextColor(typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUISearchViewAnimate_normalHintColor));
        this.Q = typedArrayObtainStyledAttributes.getInt(R$styleable.COUISearchViewAnimate_couiSearchViewAnimateType, 0);
        int i13 = R$styleable.COUISearchViewAnimate_searchHint;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            setQueryHint(typedArrayObtainStyledAttributes.getString(i13));
        }
        int i14 = R$styleable.COUISearchViewAnimate_functionalButtonTextColor;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            this.f4653r.setTextColor(typedArrayObtainStyledAttributes.getColor(i14, 0));
        }
        int i15 = R$styleable.COUISearchViewAnimate_functionalButtonText;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            this.f4653r.setText(typedArrayObtainStyledAttributes.getString(i15));
        } else {
            this.f4653r.setText(R$string.coui_search_view_cancel);
        }
        this.f4653r.setTextSize(0, v2.a.c(this.f4653r.getTextSize(), f3, 2));
        re.c.h0(this.f4653r);
        int i16 = R$styleable.COUISearchViewAnimate_buttonDivider;
        if (typedArrayObtainStyledAttributes.hasValue(i16) && (drawable = typedArrayObtainStyledAttributes.getDrawable(i16)) != null) {
            this.f4654s.setImageDrawable(drawable);
        }
        this.f4652p.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R$styleable.COUISearchViewAnimate_searchBackground, 0));
        this.f4659y = (ImageView) this.f4652p.findViewById(R$id.search_main_icon_btn);
        this.f4660z = (ImageView) this.f4652p.findViewById(R$id.search_sub_icon_btn);
        this.f4659y.setImageDrawable(hg.c.t(context, typedArrayObtainStyledAttributes, R$styleable.COUISearchViewAnimate_couiSearchViewMainIcon));
        this.f4660z.setImageDrawable(hg.c.t(context, typedArrayObtainStyledAttributes, R$styleable.COUISearchViewAnimate_couiSearchViewSubIcon));
        this.x = (ImageView) this.f4652p.findViewById(R$id.search_close_btn);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUISearchViewAnimate_couiSearchClearSelector, 0);
        ImageView imageView = this.x;
        if (imageView != null) {
            imageView.setImageResource(resourceId);
        }
        int i17 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUISearchViewAnimate_android_gravity, 16);
        Log.i("COUISearchViewAnimate", "gravity " + i17);
        setGravity(i17);
        typedArrayObtainStyledAttributes.recycle();
        setClipToPadding(false);
        setClipChildren(false);
        setWillNotDraw(false);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4640f0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(450L);
        ValueAnimator valueAnimator = this.f4640f0;
        com.coui.appcompat.animation.b bVar = f4630p0;
        valueAnimator.setInterpolator(bVar);
        this.f4640f0.addUpdateListener(new m2.g(this, i10));
        this.f4640f0.addListener(new m2.h(this, 0));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4642g0 = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(450L);
        this.f4642g0.setInterpolator(f4631q0);
        this.f4642g0.addUpdateListener(new m2.g(this, i11));
        this.f4642g0.addListener(new m2.h(this, 1));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4648j0 = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(450L);
        this.f4648j0.setInterpolator(bVar);
        this.f4648j0.addUpdateListener(new m2.i(this, i10));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4649k0 = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(450L);
        this.f4649k0.setInterpolator(bVar);
        this.f4649k0.addUpdateListener(new m2.i(this, i11));
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4644h0 = valueAnimatorOfFloat5;
        valueAnimatorOfFloat5.setDuration(this.Q == 0 ? 350L : 100L);
        ValueAnimator valueAnimator2 = this.f4644h0;
        com.coui.appcompat.animation.b bVar2 = r0;
        valueAnimator2.setInterpolator(bVar2);
        this.f4644h0.setStartDelay(this.Q == 0 ? 100L : 0L);
        this.f4644h0.addUpdateListener(new b(this));
        this.f4644h0.addListener(new c(this));
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4650l0 = valueAnimatorOfFloat6;
        valueAnimatorOfFloat6.setDuration(this.Q != 0 ? 100L : 350L);
        this.f4650l0.setInterpolator(bVar2);
        this.f4650l0.addUpdateListener(new e(this));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f4638e0 = animatorSet;
        animatorSet.addListener(new d(this));
        this.f4638e0.playTogether(this.f4640f0, this.f4642g0, this.f4644h0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f4646i0 = animatorSet2;
        animatorSet2.addListener(new f(this));
        this.f4646i0.playTogether(this.f4648j0, this.f4649k0, this.f4650l0);
        setLayoutDirection(3);
        setSearchAnimateType(this.Q);
        setTouchDelegate(new TouchDelegate(rect, this.f4653r));
        this.f4652p.getSearchAutoComplete().addTextChangedListener(new a2.h(this, 7));
    }
}

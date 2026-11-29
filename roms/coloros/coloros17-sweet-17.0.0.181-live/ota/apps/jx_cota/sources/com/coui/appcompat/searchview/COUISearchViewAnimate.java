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
import com.coui.appcompat.searchview.COUISearchViewAnimate;
import com.support.toolbar.R$attr;
import com.support.toolbar.R$color;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$id;
import com.support.toolbar.R$layout;
import com.support.toolbar.R$string;
import com.support.toolbar.R$style;
import com.support.toolbar.R$styleable;
import f5.k;
import f5.l;
import f5.m;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class COUISearchViewAnimate extends LinearLayout implements g.c {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final String[] f3828i0 = {"TYPE_INSTANT_SEARCH", "TYPE_NON_INSTANT_SEARCH"};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final x3.b f3829j0 = new x3.b(2);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final x3.b f3830k0 = new x3.b(2);

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final x3.b f3831l0 = new x3.b(2);

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final x3.b f3832m0 = new x3.b(0);

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final ArgbEvaluator f3833n0 = new ArgbEvaluator();
    public final int A;
    public int B;
    public int C;
    public int D;
    public final int E;
    public final int F;
    public final int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public float L;
    public final RectF M;
    public final RectF N;
    public final Rect O;
    public final Rect P;
    public final Rect Q;
    public ObjectAnimator R;
    public boolean S;
    public boolean T;
    public boolean U;
    public final AnimatorSet V;
    public final ValueAnimator W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f3834a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ValueAnimator f3835a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f3836b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ValueAnimator f3837b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f3838c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final AnimatorSet f3839c0;
    public final Paint d;
    public final ValueAnimator d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f3840e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final ValueAnimator f3841e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f3842f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final ValueAnimator f3843f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArgbEvaluator f3844g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f3845g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f3846h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f3847h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f3848i;
    public final ImageView j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final COUISearchView f3849k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SearchFunctionalButton f3850l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImageView f3851m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ConstraintLayout f3852n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile h f3853o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AtomicInteger f3854p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public MenuItem f3855q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImageView f3856r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ImageView f3857s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ImageView f3858t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3859u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3860v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f3861w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f3862x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f3863y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f3864z;

    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new i();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3865a;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeFloat(this.f3865a);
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

        public SearchFunctionalButton(Context context, AttributeSet attributeSet, int i7) {
            super(context, attributeSet, i7);
            setMaxLines(1);
            setMaxWidth(context.getResources().getDimensionPixelOffset(R$dimen.coui_search_function_button_max_width));
            setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    public COUISearchViewAnimate(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(COUISearchViewAnimate cOUISearchViewAnimate, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (cOUISearchViewAnimate.K == 0) {
            cOUISearchViewAnimate.f3862x = (int) (fFloatValue * (cOUISearchViewAnimate.getOriginWidth() - cOUISearchViewAnimate.getShrinkWidth()));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cOUISearchViewAnimate.f3849k.getLayoutParams();
            marginLayoutParams.setMarginEnd(cOUISearchViewAnimate.f3862x);
            cOUISearchViewAnimate.f3849k.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public h getAnimatorHelper() {
        if (this.f3853o == null) {
            synchronized (this) {
                try {
                    if (this.f3853o == null) {
                        h hVar = new h();
                        hVar.f3913a = new AtomicBoolean(false);
                        this.f3853o = hVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f3853o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getOriginWidth() {
        return (((getMeasuredWidth() - getPaddingStart()) - getPaddingEnd()) - this.f3860v) - this.f3861w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getShrinkWidth() {
        int i7 = this.K;
        if (i7 == 0) {
            return this.f3850l.getPaddingEnd() + ((getOriginWidth() - this.A) - this.f3850l.getMeasuredWidth());
        }
        return i7 == 1 ? (((getOriginWidth() - this.f3864z) - this.f3861w) - this.f3850l.getMeasuredWidth()) - this.f3851m.getMeasuredWidth() : getOriginWidth();
    }

    private void setCurrentBackgroundColor(int i7) {
        this.H = i7;
        invalidate();
    }

    private void setMenuItem(MenuItem menuItem) {
        this.f3855q = menuItem;
        if (menuItem == null || menuItem.getActionView() != this) {
            return;
        }
        this.f3855q.setActionView((View) null);
    }

    private void setToolBarAlpha(float f2) {
    }

    private void setToolBarChildVisibility(int i7) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (e(motionEvent.getX(), motionEvent.getY()) || this.f3845g0) {
                    this.f3845g0 = false;
                    g();
                }
            } else if (!e(motionEvent.getX(), motionEvent.getY()) && this.f3845g0) {
                this.f3845g0 = false;
                g();
            }
        } else {
            if (motionEvent.getY() < this.f3852n.getTop() || motionEvent.getY() > this.f3852n.getBottom()) {
                return false;
            }
            if (e(motionEvent.getX(), motionEvent.getY())) {
                if (!this.f3846h.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.f3845g0 = true;
                    ObjectAnimator objectAnimator = this.R;
                    if (objectAnimator != null && objectAnimator.isRunning()) {
                        this.R.cancel();
                    }
                    ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "currentBackgroundColor", this.H, this.J);
                    this.R = objectAnimatorOfInt;
                    objectAnimatorOfInt.setDuration(150L);
                    this.R.setInterpolator(f3832m0);
                    this.R.setEvaluator(f3833n0);
                    this.R.start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final boolean e(float f2, float f10) {
        float f11 = (int) f2;
        float f12 = (int) f10;
        return this.M.contains(f11, f12) || this.N.contains(f11, f12);
    }

    public final void f(boolean z10) {
        COUISearchView cOUISearchView = this.f3849k;
        if (cOUISearchView == null || cOUISearchView.getSearchAutoComplete() == null) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        Log.d("COUISearchViewAnimate", "openSoftInput: " + z10);
        if (z10) {
            h();
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(this.f3849k.getSearchAutoComplete(), 0);
                return;
            }
            return;
        }
        if (inputMethodManager == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.f3849k.getSearchAutoComplete().getWindowToken(), 0);
    }

    public final void g() {
        ObjectAnimator objectAnimator = this.R;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.R.cancel();
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "currentBackgroundColor", this.H, this.I);
        this.R = objectAnimatorOfInt;
        objectAnimatorOfInt.setDuration(150L);
        this.R.setInterpolator(f3832m0);
        this.R.setEvaluator(f3833n0);
        this.R.start();
    }

    public long getAnimatorDuration() {
        return 150L;
    }

    public boolean getCancelIconAnimating() {
        return false;
    }

    public SearchFunctionalButton getFunctionalButton() {
        return this.f3850l;
    }

    @Override // android.widget.LinearLayout
    public int getGravity() {
        return this.f3847h0;
    }

    public boolean getInputMethodAnimationEnabled() {
        return this.f3859u;
    }

    public ImageView getMainIconView() {
        return this.f3857s;
    }

    public int getSearchState() {
        return this.f3854p.get();
    }

    public COUISearchView getSearchView() {
        return this.f3849k;
    }

    public float getSearchViewAnimateHeightPercent() {
        return this.L;
    }

    public ImageView getSubIconView() {
        return this.f3858t;
    }

    public final void h() {
        SearchView.SearchAutoComplete searchAutoComplete;
        COUISearchView cOUISearchView = this.f3849k;
        if (cOUISearchView == null || (searchAutoComplete = cOUISearchView.getSearchAutoComplete()) == null) {
            return;
        }
        searchAutoComplete.setFocusable(true);
        searchAutoComplete.setFocusableInTouchMode(true);
        searchAutoComplete.requestFocus();
    }

    public final void i() {
        COUISearchView cOUISearchView = this.f3849k;
        if (cOUISearchView != null) {
            cOUISearchView.clearFocus();
            this.f3849k.setFocusable(false);
            this.f3849k.onWindowFocusChanged(false);
            SearchView.SearchAutoComplete searchAutoComplete = this.f3849k.getSearchAutoComplete();
            if (searchAutoComplete != null) {
                searchAutoComplete.setFocusable(false);
            }
        }
    }

    public final void j() {
        if (!this.S) {
            if (getLayoutDirection() == 1) {
                this.M.right = this.f3852n.getRight();
                int i7 = this.K;
                if (i7 == 0) {
                    this.M.left = getPaddingEnd() + this.f3849k.getLeft();
                } else if (i7 == 1) {
                    this.M.left = this.f3852n.getLeft();
                }
            } else {
                this.M.left = this.f3852n.getLeft();
                int i10 = this.K;
                if (i10 == 0) {
                    this.M.right = getPaddingStart() + this.f3849k.getRight();
                } else if (i10 == 1) {
                    this.M.right = this.f3852n.getRight();
                }
            }
            this.M.top = this.f3852n.getTop();
            this.M.bottom = this.f3852n.getBottom();
            this.T = true;
            return;
        }
        if (getLayoutDirection() == 1) {
            this.M.right = this.f3852n.getRight();
            this.M.left = this.f3852n.getLeft() + this.f3851m.getRight();
        } else {
            this.M.left = this.f3852n.getLeft();
            this.M.right = this.f3851m.getLeft() + this.M.left;
        }
        this.M.top = this.f3852n.getTop();
        this.M.bottom = this.f3852n.getBottom();
        this.T = true;
        if (getLayoutDirection() == 1) {
            RectF rectF = this.N;
            rectF.right = this.M.left;
            rectF.left = this.f3852n.getLeft();
        } else {
            RectF rectF2 = this.N;
            rectF2.left = this.M.right;
            rectF2.right = this.f3852n.getRight();
        }
        RectF rectF3 = this.N;
        RectF rectF4 = this.M;
        rectF3.top = rectF4.top;
        rectF3.bottom = rectF4.bottom;
        this.U = true;
    }

    @Override // g.c
    public final void onActionViewCollapsed() {
    }

    @Override // g.c
    public final void onActionViewExpanded() {
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z10 = this.U;
        Path path = this.f3834a;
        Path path2 = this.f3836b;
        if (z10 || this.T) {
            RectF rectF = this.M;
            float f2 = (rectF.bottom - rectF.top) / 2.0f;
            boolean z11 = getLayoutDirection() == 1;
            if (this.U) {
                boolean z12 = !z11;
                b5.b.b(path2, this.N, f2, z11, z12, z11, z12);
                f2 = f2;
                this.U = false;
            }
            if (this.T) {
                if (this.S) {
                    boolean z13 = !z11;
                    b5.b.b(path, this.M, f2, z13, z11, z13, z11);
                } else {
                    b5.b.b(path, this.M, f2, true, true, true, true);
                }
                this.T = false;
            }
        } else {
            path2 = path2;
        }
        Paint paint = this.f3838c;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = this.d;
        paint2.setStyle(style);
        int iSave = canvas.save();
        if (this.S) {
            paint2.setColor(this.H);
            canvas.drawPath(path2, paint2);
        }
        paint.setColor(this.H);
        canvas.drawPath(path, paint);
        canvas.restoreToCount(iSave);
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        getGlobalVisibleRect(this.O);
        this.f3857s.getGlobalVisibleRect(this.P);
        this.f3858t.getGlobalVisibleRect(this.Q);
        this.P.offset(0, -this.O.top);
        this.Q.offset(0, -this.O.top);
        int i7 = (int) x5;
        int i10 = (int) y5;
        if (this.P.contains(i7, i10) || this.Q.contains(i7, i10)) {
            return false;
        }
        if (this.f3854p.get() == 0) {
            if (!this.f3846h.contains(motionEvent.getX(), motionEvent.getY())) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        j();
        SearchFunctionalButton searchFunctionalButton = this.f3850l;
        int[] iArr = this.f3840e;
        searchFunctionalButton.getLocationOnScreen(iArr);
        int[] iArr2 = this.f3842f;
        getLocationOnScreen(iArr2);
        RectF rectF = this.f3846h;
        int i13 = iArr[0];
        rectF.set(i13, iArr[1] - iArr2[1], this.f3850l.getWidth() + i13, this.f3850l.getHeight() + (iArr[1] - iArr2[1]));
        this.f3850l.post(new g(this));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        if (this.K == 1) {
            int measuredWidth = this.f3851m.getMeasuredWidth() + this.f3850l.getMeasuredWidth() + (this.f3861w * 2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f3849k.getLayoutParams();
            if (marginLayoutParams.getMarginEnd() != measuredWidth) {
                marginLayoutParams.setMarginEnd(measuredWidth);
                this.f3849k.setLayoutParams(marginLayoutParams);
            }
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof COUISavedState) {
            setSearchViewAnimateHeightPercent(((COUISavedState) parcelable).f3865a);
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        COUISavedState cOUISavedState = new COUISavedState(super.onSaveInstanceState());
        cOUISavedState.f3865a = this.L;
        return cOUISavedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (this.M.contains(motionEvent.getX(), motionEvent.getY())) {
            return true;
        }
        return zOnTouchEvent;
    }

    public void setCancelButtonBackground(Drawable drawable) {
        this.f3850l.setBackground(drawable);
    }

    public void setCancelDividerImageDrawable(Drawable drawable) {
        this.f3851m.setImageDrawable(drawable);
    }

    public void setCloseBtnBackground(Drawable drawable) {
        this.f3856r.setBackground(drawable);
    }

    public void setCloseBtnImageDrawable(Drawable drawable) {
        this.f3856r.setImageDrawable(drawable);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        ImageView imageView = this.j;
        if (imageView != null) {
            imageView.setEnabled(z10);
        }
        COUISearchView cOUISearchView = this.f3849k;
        if (cOUISearchView != null) {
            cOUISearchView.setEnabled(z10);
        }
        SearchFunctionalButton searchFunctionalButton = this.f3850l;
        if (searchFunctionalButton != null) {
            searchFunctionalButton.setEnabled(z10);
        }
    }

    public void setExtraActivateMarginTop(int i7) {
        this.D = i7;
    }

    public void setFunctionalButtonText(String str) {
        this.f3850l.setText(str);
    }

    @Override // android.widget.LinearLayout
    public void setGravity(int i7) {
        if (this.f3847h0 != i7) {
            if ((8388615 & i7) == 0) {
                i7 |= 8388611;
            }
            if ((i7 & 112) == 0) {
                i7 |= 16;
            }
            this.f3847h0 = i7;
        }
    }

    @Deprecated
    public void setHintTextViewHintTextColor(int i7) {
    }

    @Deprecated
    public void setHintTextViewTextColor(int i7) {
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

    public void setInputHintTextColor(int i7) {
        this.f3849k.getSearchAutoComplete().setHintTextColor(i7);
    }

    public void setInputMethodAnimationEnabled(boolean z10) {
        this.f3859u = z10;
    }

    public void setInputTextColor(int i7) {
        this.f3849k.getSearchAutoComplete().setTextColor(i7);
    }

    public void setMainIconDrawable(Drawable drawable) {
        this.f3857s.setImageDrawable(drawable);
    }

    public void setOnAnimationListener(l lVar) {
    }

    public void setOnDispatchKeyEventPreImeListener(m mVar) {
    }

    public void setQueryHint(CharSequence charSequence) {
        COUISearchView cOUISearchView = this.f3849k;
        if (cOUISearchView != null) {
            cOUISearchView.setQueryHint(charSequence);
        }
    }

    public void setSearchAnimateType(int i7) {
        if (this.f3854p.get() == 1) {
            Log.d("COUISearchViewAnimate", "setSearchAnimateType to " + f3828i0[i7] + " is not allowed in STATE_EDIT");
            return;
        }
        this.K = i7;
        if (i7 == 0) {
            this.f3851m.setVisibility(8);
            this.f3850l.setVisibility(4);
            this.f3850l.setAlpha(0.0f);
            ((ViewGroup.MarginLayoutParams) this.f3850l.getLayoutParams()).setMarginStart(this.A);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f3849k.getLayoutParams();
            marginLayoutParams.setMarginEnd(0);
            this.f3849k.setLayoutParams(marginLayoutParams);
            return;
        }
        if (i7 == 1) {
            this.f3851m.setVisibility(8);
            this.f3850l.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) this.f3850l.getLayoutParams()).setMarginStart(this.f3864z);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f3849k.getLayoutParams();
            marginLayoutParams2.setMarginEnd(getOriginWidth() - getShrinkWidth());
            this.f3849k.setLayoutParams(marginLayoutParams2);
        }
    }

    public void setSearchBackgroundColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            int i7 = this.I;
            int defaultColor = colorStateList.getDefaultColor();
            this.I = defaultColor;
            this.J = colorStateList.getColorForState(new int[]{R.attr.state_pressed}, defaultColor);
            if (this.H == i7) {
                this.H = this.I;
            }
            invalidate();
        }
    }

    public void setSearchViewAnimateHeightPercent(float f2) {
        this.L = f2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getChildAt(0).getLayoutParams();
        marginLayoutParams.height = (int) Float.max(this.E, ((f2 / 0.7f) - 0.42857146f) * this.F);
        float f10 = f2 / 0.3f;
        marginLayoutParams.setMarginStart((int) ((1.0f - Math.max(0.0f, Math.min(1.0f, f10))) * getPaddingStart() * (-1.0f)));
        marginLayoutParams.setMarginEnd((int) ((1.0f - Math.max(0.0f, Math.min(1.0f, f10))) * getPaddingEnd() * (-1.0f)));
        getChildAt(0).setLayoutParams(marginLayoutParams);
        setTranslationY((1.0f - f2) * (this.G / 2.0f));
        float f11 = (f2 - 0.5f) * 2.0f;
        this.f3849k.setAlpha(f11);
        this.j.setAlpha(f11);
        this.H = ((Integer) this.f3844g.evaluate(Math.max(0.0f, Math.min(1.0f, f10)), Integer.valueOf(this.f3863y), Integer.valueOf(this.I))).intValue();
    }

    public void setSearchViewBackgroundColor(int i7) {
        this.f3849k.setBackgroundColor(i7);
    }

    public void setSearchViewIcon(Drawable drawable) {
        this.j.setImageDrawable(drawable);
    }

    public void setSubIconDrawable(Drawable drawable) {
        this.f3858t.setImageDrawable(drawable);
    }

    public COUISearchViewAnimate(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSearchViewAnimateStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUISearchViewAnimate(Context context, AttributeSet attributeSet, int i7) {
        Drawable drawable;
        final int i10 = 0;
        final int i11 = 1;
        int i12 = 2;
        int i13 = x1.j.j(context) ? R$style.Widget_COUI_COUISearchViewAnimate_Dark : R$style.Widget_COUI_COUISearchViewAnimate;
        super(context, attributeSet, i7, i13);
        this.f3834a = new Path();
        this.f3836b = new Path();
        this.f3838c = new Paint(1);
        this.d = new Paint(1);
        this.f3840e = new int[2];
        this.f3842f = new int[2];
        this.f3844g = new ArgbEvaluator();
        this.f3846h = new RectF();
        Rect rect = new Rect();
        this.f3848i = rect;
        this.f3854p = new AtomicInteger(0);
        this.f3859u = true;
        this.B = 0;
        this.D = 0;
        this.K = 1;
        this.L = 1.0f;
        this.S = false;
        this.T = true;
        this.U = true;
        this.f3845g0 = false;
        this.f3847h0 = 16;
        setForceDarkAllowed(false);
        View.inflate(context, R$layout.coui_search_view_animate_layout, this);
        this.j = (ImageView) findViewById(R$id.animated_search_icon);
        this.f3849k = (COUISearchView) findViewById(R$id.animated_search_view);
        this.f3850l = (SearchFunctionalButton) findViewById(R$id.animated_cancel_button);
        this.f3851m = (ImageView) findViewById(R$id.button_divider);
        this.f3852n = (ConstraintLayout) findViewById(R$id.coui_search_view_wrapper);
        if (attributeSet != null) {
            attributeSet.getStyleAttribute();
        }
        this.f3861w = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_background_end_gap);
        this.f3860v = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_background_start_gap);
        this.f3864z = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_cancel_margin_small);
        this.A = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_cancel_margin_large);
        this.E = context.getResources().getDimensionPixelSize(R$dimen.coui_search_view_collapsed_min_height);
        this.F = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_wrapper_height);
        this.G = context.getResources().getDimensionPixelOffset(R$dimen.coui_search_view_animate_height);
        if (this.M == null) {
            this.M = new RectF();
        }
        if (this.N == null) {
            this.N = new RectF();
        }
        if (this.O == null) {
            this.O = new Rect();
        }
        if (this.P == null) {
            this.P = new Rect();
        }
        if (this.Q == null) {
            this.Q = new Rect();
        }
        this.I = context.getResources().getColor(R$color.coui_search_view_selector_color_normal);
        this.J = context.getResources().getColor(R$color.coui_search_view_selector_color_pressed);
        this.H = this.I;
        this.f3863y = context.getResources().getColor(com.support.appcompat.R$color.coui_color_divider);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISearchViewAnimate, i7, i13);
        float f2 = context.getResources().getConfiguration().fontScale;
        this.f3849k.getSearchAutoComplete().setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISearchViewAnimate_inputTextSize, getResources().getDimensionPixelSize(R$dimen.coui_search_view_input_text_size)));
        SearchView.SearchAutoComplete searchAutoComplete = this.f3849k.getSearchAutoComplete();
        searchAutoComplete.setPaddingRelative(0, 0, getResources().getDimensionPixelSize(R$dimen.coui_search_view_auto_complete_padding_end), 0);
        searchAutoComplete.setTextColor(typedArrayObtainStyledAttributes.getColor(R$styleable.COUISearchViewAnimate_inputTextColor, 0));
        this.j.setImageDrawable(z7.d.i(context, typedArrayObtainStyledAttributes, R$styleable.COUISearchViewAnimate_couiSearchIcon));
        this.f3849k.getSearchAutoComplete().setHintTextColor(typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUISearchViewAnimate_normalHintColor));
        this.K = typedArrayObtainStyledAttributes.getInt(R$styleable.COUISearchViewAnimate_couiSearchViewAnimateType, 0);
        int i14 = R$styleable.COUISearchViewAnimate_searchHint;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            setQueryHint(typedArrayObtainStyledAttributes.getString(i14));
        }
        int i15 = R$styleable.COUISearchViewAnimate_functionalButtonTextColor;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            this.f3850l.setTextColor(typedArrayObtainStyledAttributes.getColor(i15, 0));
        }
        int i16 = R$styleable.COUISearchViewAnimate_functionalButtonText;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            this.f3850l.setText(typedArrayObtainStyledAttributes.getString(i16));
        } else {
            this.f3850l.setText(R$string.coui_search_view_cancel);
        }
        this.f3850l.setTextSize(0, q5.a.c(this.f3850l.getTextSize(), f2, 2));
        x1.j.n(this.f3850l);
        int i17 = R$styleable.COUISearchViewAnimate_buttonDivider;
        if (typedArrayObtainStyledAttributes.hasValue(i17) && (drawable = typedArrayObtainStyledAttributes.getDrawable(i17)) != null) {
            this.f3851m.setImageDrawable(drawable);
        }
        this.f3849k.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R$styleable.COUISearchViewAnimate_searchBackground, 0));
        this.f3857s = (ImageView) this.f3849k.findViewById(R$id.search_main_icon_btn);
        this.f3858t = (ImageView) this.f3849k.findViewById(R$id.search_sub_icon_btn);
        this.f3857s.setImageDrawable(z7.d.i(context, typedArrayObtainStyledAttributes, R$styleable.COUISearchViewAnimate_couiSearchViewMainIcon));
        this.f3858t.setImageDrawable(z7.d.i(context, typedArrayObtainStyledAttributes, R$styleable.COUISearchViewAnimate_couiSearchViewSubIcon));
        this.f3856r = (ImageView) this.f3849k.findViewById(R$id.search_close_btn);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUISearchViewAnimate_couiSearchClearSelector, 0);
        ImageView imageView = this.f3856r;
        if (imageView != null) {
            imageView.setImageResource(resourceId);
        }
        int i18 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUISearchViewAnimate_android_gravity, 16);
        Log.i("COUISearchViewAnimate", "gravity " + i18);
        setGravity(i18);
        typedArrayObtainStyledAttributes.recycle();
        setClipToPadding(false);
        setClipChildren(false);
        setWillNotDraw(false);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.W = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(450L);
        ValueAnimator valueAnimator = this.W;
        x3.b bVar = f3829j0;
        valueAnimator.setInterpolator(bVar);
        this.W.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: f5.i

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchViewAnimate f5683b;

            {
                this.f5683b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUISearchViewAnimate cOUISearchViewAnimate = this.f5683b;
                switch (i10) {
                    case 0:
                        String[] strArr = COUISearchViewAnimate.f3828i0;
                        cOUISearchViewAnimate.getClass();
                        float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                        if (cOUISearchViewAnimate.K == 0) {
                            int i19 = (int) (fFloatValue * (cOUISearchViewAnimate.C - cOUISearchViewAnimate.D));
                            ((ViewGroup.MarginLayoutParams) cOUISearchViewAnimate.getLayoutParams()).topMargin -= i19 - cOUISearchViewAnimate.B;
                            cOUISearchViewAnimate.requestLayout();
                            cOUISearchViewAnimate.B = i19;
                        }
                        break;
                    default:
                        COUISearchViewAnimate.a(cOUISearchViewAnimate, valueAnimator2);
                        break;
                }
            }
        });
        this.W.addListener(new f5.j(this, 0));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f3835a0 = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(450L);
        this.f3835a0.setInterpolator(f3830k0);
        this.f3835a0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: f5.i

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUISearchViewAnimate f5683b;

            {
                this.f5683b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUISearchViewAnimate cOUISearchViewAnimate = this.f5683b;
                switch (i11) {
                    case 0:
                        String[] strArr = COUISearchViewAnimate.f3828i0;
                        cOUISearchViewAnimate.getClass();
                        float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                        if (cOUISearchViewAnimate.K == 0) {
                            int i19 = (int) (fFloatValue * (cOUISearchViewAnimate.C - cOUISearchViewAnimate.D));
                            ((ViewGroup.MarginLayoutParams) cOUISearchViewAnimate.getLayoutParams()).topMargin -= i19 - cOUISearchViewAnimate.B;
                            cOUISearchViewAnimate.requestLayout();
                            cOUISearchViewAnimate.B = i19;
                        }
                        break;
                    default:
                        COUISearchViewAnimate.a(cOUISearchViewAnimate, valueAnimator2);
                        break;
                }
            }
        });
        this.f3835a0.addListener(new f5.j(this, 1));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d0 = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(450L);
        this.d0.setInterpolator(bVar);
        this.d0.addUpdateListener(new k(this, i10));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f3841e0 = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(450L);
        this.f3841e0.setInterpolator(bVar);
        this.f3841e0.addUpdateListener(new k(this, i11));
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f3837b0 = valueAnimatorOfFloat5;
        valueAnimatorOfFloat5.setDuration(this.K == 0 ? 350L : 100L);
        ValueAnimator valueAnimator2 = this.f3837b0;
        x3.b bVar2 = f3831l0;
        valueAnimator2.setInterpolator(bVar2);
        this.f3837b0.setStartDelay(this.K == 0 ? 100L : 0L);
        this.f3837b0.addUpdateListener(new b(this));
        this.f3837b0.addListener(new c(this));
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f3843f0 = valueAnimatorOfFloat6;
        valueAnimatorOfFloat6.setDuration(this.K != 0 ? 100L : 350L);
        this.f3843f0.setInterpolator(bVar2);
        this.f3843f0.addUpdateListener(new e(this));
        AnimatorSet animatorSet = new AnimatorSet();
        this.V = animatorSet;
        animatorSet.addListener(new d(this));
        this.V.playTogether(this.W, this.f3835a0, this.f3837b0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f3839c0 = animatorSet2;
        animatorSet2.addListener(new f(this));
        this.f3839c0.playTogether(this.d0, this.f3841e0, this.f3843f0);
        setLayoutDirection(3);
        setSearchAnimateType(this.K);
        setTouchDelegate(new TouchDelegate(rect, this.f3850l));
        this.f3849k.getSearchAutoComplete().addTextChangedListener(new com.google.android.material.textfield.a(i12, this));
    }
}

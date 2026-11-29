package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.l1;
import androidx.appcompat.widget.n3;
import androidx.core.view.d0;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.h0;
import androidx.core.view.n0;
import androidx.core.view.t0;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {
    public static final int O0 = R$style.Widget_Design_TextInputLayout;
    public ColorStateList A;
    public int A0;
    public int B;
    public ColorStateList B0;
    public androidx.transition.i C;
    public int C0;
    public androidx.transition.i D;
    public int D0;
    public ColorStateList E;
    public int E0;
    public ColorStateList F;
    public int F0;
    public CharSequence G;
    public int G0;
    public final AppCompatTextView H;
    public boolean H0;
    public boolean I;
    public final CollapsingTextHelper I0;
    public CharSequence J;
    public boolean J0;
    public boolean K;
    public boolean K0;
    public i6.h L;
    public ValueAnimator L0;
    public i6.h M;
    public boolean M0;
    public i6.h N;
    public boolean N0;
    public i6.m O;
    public boolean P;
    public final int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f5772a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f5773a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f5774b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Rect f5775b0;
    public final LinearLayout c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Rect f5776c0;
    public final FrameLayout d;
    public final RectF d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EditText f5777e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Typeface f5778e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f5779f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ColorDrawable f5780f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5781g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f5782g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5783h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final LinkedHashSet f5784h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5785i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f5786i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5787j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final SparseArray f5788j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final CheckableImageButton f5789k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final LinkedHashSet f5790l0;
    public ColorStateList m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public PorterDuff.Mode f5791n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public ColorDrawable f5792o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p f5793p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f5794p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public Drawable f5795q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5796r;
    public View.OnLongClickListener r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5797s;
    public View.OnLongClickListener s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f5798t;
    public final CheckableImageButton t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public AppCompatTextView f5799u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public ColorStateList f5800u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5801v;
    public PorterDuff.Mode v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5802w;
    public ColorStateList w0;
    public CharSequence x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public ColorStateList f5803x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f5804y;
    public int y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public AppCompatTextView f5805z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f5806z0;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new u();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CharSequence f5807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5808b;
        public CharSequence c;
        public CharSequence d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CharSequence f5809e;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
            this.f5807a = (CharSequence) creator.createFromParcel(parcel);
            this.f5808b = parcel.readInt() == 1;
            this.c = (CharSequence) creator.createFromParcel(parcel);
            this.d = (CharSequence) creator.createFromParcel(parcel);
            this.f5809e = (CharSequence) creator.createFromParcel(parcel);
        }

        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f5807a) + " hint=" + ((Object) this.c) + " helperText=" + ((Object) this.d) + " placeholderText=" + ((Object) this.f5809e) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            TextUtils.writeToParcel(this.f5807a, parcel, i9);
            parcel.writeInt(this.f5808b ? 1 : 0);
            TextUtils.writeToParcel(this.c, parcel, i9);
            TextUtils.writeToParcel(this.d, parcel, i9);
            TextUtils.writeToParcel(this.f5809e, parcel, i9);
        }
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    private n getEndIconDelegate() {
        SparseArray sparseArray = this.f5788j0;
        n nVar = (n) sparseArray.get(this.f5786i0);
        return nVar != null ? nVar : (n) sparseArray.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        CheckableImageButton checkableImageButton = this.t0;
        if (checkableImageButton.getVisibility() == 0) {
            return checkableImageButton;
        }
        if (this.f5786i0 == 0 || !g()) {
            return null;
        }
        return this.f5789k0;
    }

    public static void j(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = viewGroup.getChildAt(i9);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                j((ViewGroup) childAt, z10);
            }
        }
    }

    public static void k(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = t0.f1408a;
        boolean zA = d0.a(checkableImageButton);
        boolean z10 = onLongClickListener != null;
        boolean z11 = zA || z10;
        checkableImageButton.setFocusable(z11);
        checkableImageButton.setClickable(zA);
        checkableImageButton.setPressable(zA);
        checkableImageButton.setLongClickable(z10);
        e0.s(checkableImageButton, z11 ? 1 : 2);
    }

    private void setEditText(EditText editText) {
        if (this.f5777e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.f5786i0 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f5777e = editText;
        int i9 = this.f5781g;
        if (i9 != -1) {
            setMinEms(i9);
        } else {
            setMinWidth(this.f5785i);
        }
        int i10 = this.f5783h;
        if (i10 != -1) {
            setMaxEms(i10);
        } else {
            setMaxWidth(this.f5787j);
        }
        h();
        setTextInputAccessibilityDelegate(new t(this));
        Typeface typeface = this.f5777e.getTypeface();
        CollapsingTextHelper collapsingTextHelper = this.I0;
        collapsingTextHelper.setTypefaces(typeface);
        collapsingTextHelper.setExpandedTextSize(this.f5777e.getTextSize());
        collapsingTextHelper.setExpandedLetterSpacing(this.f5777e.getLetterSpacing());
        int gravity = this.f5777e.getGravity();
        collapsingTextHelper.setCollapsedTextGravity((gravity & (-113)) | 48);
        collapsingTextHelper.setExpandedTextGravity(gravity);
        this.f5777e.addTextChangedListener(new a2.h(this, 5));
        if (this.w0 == null) {
            this.w0 = this.f5777e.getHintTextColors();
        }
        if (this.I) {
            if (TextUtils.isEmpty(this.J)) {
                CharSequence hint = this.f5777e.getHint();
                this.f5779f = hint;
                setHint(hint);
                this.f5777e.setHint((CharSequence) null);
            }
            this.K = true;
        }
        if (this.f5799u != null) {
            m(this.f5777e.getText().length());
        }
        p();
        this.f5793p.b();
        this.f5774b.bringToFront();
        this.c.bringToFront();
        this.d.bringToFront();
        this.t0.bringToFront();
        Iterator it = this.f5784h0.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(this);
        }
        w();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        t(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.J)) {
            return;
        }
        this.J = charSequence;
        this.I0.setText(charSequence);
        if (this.H0) {
            return;
        }
        i();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.f5804y == z10) {
            return;
        }
        if (z10) {
            AppCompatTextView appCompatTextView = this.f5805z;
            if (appCompatTextView != null) {
                this.f5772a.addView(appCompatTextView);
                this.f5805z.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.f5805z;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setVisibility(8);
            }
            this.f5805z = null;
        }
        this.f5804y = z10;
    }

    public final void a(float f3) {
        CollapsingTextHelper collapsingTextHelper = this.I0;
        if (collapsingTextHelper.getExpansionFraction() == f3) {
            return;
        }
        if (this.L0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.L0 = valueAnimator;
            valueAnimator.setInterpolator(n5.a.f11831b);
            this.L0.setDuration(167L);
            this.L0.addUpdateListener(new a2.d(this, 4));
        }
        this.L0.setFloatValues(collapsingTextHelper.getExpansionFraction(), f3);
        this.L0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i9, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f5772a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        s();
        setEditText((EditText) view);
    }

    public final void b() {
        int i9;
        int i10;
        i6.h hVar = this.L;
        if (hVar == null) {
            return;
        }
        i6.m mVar = hVar.f9808a.f9792a;
        i6.m mVar2 = this.O;
        if (mVar != mVar2) {
            hVar.setShapeAppearanceModel(mVar2);
            if (this.f5786i0 == 3 && this.R == 2) {
                m mVar3 = (m) this.f5788j0.get(3);
                AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) this.f5777e;
                mVar3.getClass();
                if (!m.g(autoCompleteTextView) && mVar3.f5845a.getBoxBackgroundMode() == 2 && (autoCompleteTextView.getBackground() instanceof LayerDrawable)) {
                    mVar3.e(autoCompleteTextView);
                }
            }
        }
        if (this.R == 2 && (i9 = this.T) > -1 && (i10 = this.W) != 0) {
            i6.h hVar2 = this.L;
            hVar2.f9808a.f9799j = i9;
            hVar2.invalidateSelf();
            hVar2.r(ColorStateList.valueOf(i10));
        }
        int iC = this.f5773a0;
        if (this.R == 1) {
            iC = u.a.c(this.f5773a0, e9.a.x(getContext(), R$attr.colorSurface, 0));
        }
        this.f5773a0 = iC;
        this.L.m(ColorStateList.valueOf(iC));
        if (this.f5786i0 == 3) {
            this.f5777e.getBackground().invalidateSelf();
        }
        i6.h hVar3 = this.M;
        if (hVar3 != null && this.N != null) {
            if (this.T > -1 && this.W != 0) {
                hVar3.m(this.f5777e.isFocused() ? ColorStateList.valueOf(this.y0) : ColorStateList.valueOf(this.W));
                this.N.m(ColorStateList.valueOf(this.W));
            }
            invalidate();
        }
        invalidate();
    }

    public final int c() {
        float collapsedTextHeight;
        if (!this.I) {
            return 0;
        }
        int i9 = this.R;
        CollapsingTextHelper collapsingTextHelper = this.I0;
        if (i9 == 0) {
            collapsedTextHeight = collapsingTextHelper.getCollapsedTextHeight();
        } else {
            if (i9 != 2) {
                return 0;
            }
            collapsedTextHeight = collapsingTextHelper.getCollapsedTextHeight() / 2.0f;
        }
        return (int) collapsedTextHeight;
    }

    public final boolean d() {
        return this.I && !TextUtils.isEmpty(this.J) && (this.L instanceof g);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i9) {
        EditText editText = this.f5777e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i9);
            return;
        }
        if (this.f5779f != null) {
            boolean z10 = this.K;
            this.K = false;
            CharSequence hint = editText.getHint();
            this.f5777e.setHint(this.f5779f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i9);
                return;
            } finally {
                this.f5777e.setHint(hint);
                this.K = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i9);
        onProvideAutofillVirtualStructure(viewStructure, i9);
        FrameLayout frameLayout = this.f5772a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i10 = 0; i10 < frameLayout.getChildCount(); i10++) {
            View childAt = frameLayout.getChildAt(i10);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i10);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i9);
            if (childAt == this.f5777e) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.N0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.N0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        i6.h hVar;
        super.draw(canvas);
        boolean z10 = this.I;
        CollapsingTextHelper collapsingTextHelper = this.I0;
        if (z10) {
            collapsingTextHelper.draw(canvas);
        }
        if (this.N == null || (hVar = this.M) == null) {
            return;
        }
        hVar.draw(canvas);
        if (this.f5777e.isFocused()) {
            Rect bounds = this.N.getBounds();
            Rect bounds2 = this.M.getBounds();
            float expansionFraction = collapsingTextHelper.getExpansionFraction();
            int iCenterX = bounds2.centerX();
            bounds.left = n5.a.c(iCenterX, bounds2.left, expansionFraction);
            bounds.right = n5.a.c(iCenterX, bounds2.right, expansionFraction);
            this.N.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.M0) {
            return;
        }
        this.M0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        CollapsingTextHelper collapsingTextHelper = this.I0;
        boolean state = collapsingTextHelper != null ? collapsingTextHelper.setState(drawableState) : false;
        if (this.f5777e != null) {
            WeakHashMap weakHashMap = t0.f1408a;
            t(h0.c(this) && isEnabled(), false);
        }
        p();
        y();
        if (state) {
            invalidate();
        }
        this.M0 = false;
    }

    public final int e(int i9, boolean z10) {
        int compoundPaddingLeft = this.f5777e.getCompoundPaddingLeft() + i9;
        return (getPrefixText() == null || z10) ? compoundPaddingLeft : (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth()) + getPrefixTextView().getPaddingLeft();
    }

    public final int f(int i9, boolean z10) {
        int compoundPaddingRight = i9 - this.f5777e.getCompoundPaddingRight();
        return (getPrefixText() == null || !z10) ? compoundPaddingRight : compoundPaddingRight + (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight());
    }

    public final boolean g() {
        return this.d.getVisibility() == 0 && this.f5789k0.getVisibility() == 0;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f5777e;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public i6.h getBoxBackground() {
        int i9 = this.R;
        if (i9 == 1 || i9 == 2) {
            return this.L;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f5773a0;
    }

    public int getBoxBackgroundMode() {
        return this.R;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.S;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        RectF rectF = this.d0;
        return zIsLayoutRtl ? this.O.f9844h.a(rectF) : this.O.f9843g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        RectF rectF = this.d0;
        return zIsLayoutRtl ? this.O.f9843g.a(rectF) : this.O.f9844h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        RectF rectF = this.d0;
        return zIsLayoutRtl ? this.O.f9841e.a(rectF) : this.O.f9842f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        RectF rectF = this.d0;
        return zIsLayoutRtl ? this.O.f9842f.a(rectF) : this.O.f9841e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.A0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.B0;
    }

    public int getBoxStrokeWidth() {
        return this.U;
    }

    public int getBoxStrokeWidthFocused() {
        return this.V;
    }

    public int getCounterMaxLength() {
        return this.f5797s;
    }

    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.f5796r && this.f5798t && (appCompatTextView = this.f5799u) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.E;
    }

    public ColorStateList getCounterTextColor() {
        return this.E;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.w0;
    }

    public EditText getEditText() {
        return this.f5777e;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f5789k0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f5789k0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f5786i0;
    }

    public CheckableImageButton getEndIconView() {
        return this.f5789k0;
    }

    public CharSequence getError() {
        p pVar = this.f5793p;
        if (pVar.f5858k) {
            return pVar.f5857j;
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.f5793p.f5860m;
    }

    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView = this.f5793p.f5859l;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.t0.getDrawable();
    }

    public final int getErrorTextCurrentColor() {
        AppCompatTextView appCompatTextView = this.f5793p.f5859l;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHelperText() {
        p pVar = this.f5793p;
        if (pVar.f5864q) {
            return pVar.f5863p;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.f5793p.f5865r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.I) {
            return this.J;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.I0.getCollapsedTextHeight();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.I0.getCurrentCollapsedTextColor();
    }

    public ColorStateList getHintTextColor() {
        return this.f5803x0;
    }

    public int getMaxEms() {
        return this.f5783h;
    }

    public int getMaxWidth() {
        return this.f5787j;
    }

    public int getMinEms() {
        return this.f5781g;
    }

    public int getMinWidth() {
        return this.f5785i;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f5789k0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f5789k0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f5804y) {
            return this.x;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.B;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.A;
    }

    public CharSequence getPrefixText() {
        return this.f5774b.c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f5774b.f5873b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f5774b.f5873b;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f5774b.d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f5774b.d.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.G;
    }

    public ColorStateList getSuffixTextColor() {
        return this.H.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.H;
    }

    public Typeface getTypeface() {
        return this.f5778e0;
    }

    public final void h() {
        int i9 = this.R;
        if (i9 == 0) {
            this.L = null;
            this.M = null;
            this.N = null;
        } else if (i9 == 1) {
            this.L = new i6.h(this.O);
            this.M = new i6.h();
            this.N = new i6.h();
        } else {
            if (i9 != 2) {
                throw new IllegalArgumentException(dc.a.h(new StringBuilder(), this.R, " is illegal; only @BoxBackgroundMode constants are supported."));
            }
            if (!this.I || (this.L instanceof g)) {
                this.L = new i6.h(this.O);
            } else {
                this.L = new g(this.O);
            }
            this.M = null;
            this.N = null;
        }
        EditText editText = this.f5777e;
        if (editText != null && this.L != null && editText.getBackground() == null && this.R != 0) {
            EditText editText2 = this.f5777e;
            i6.h hVar = this.L;
            WeakHashMap weakHashMap = t0.f1408a;
            e0.q(editText2, hVar);
        }
        y();
        if (this.R == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.S = getResources().getDimensionPixelSize(R$dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (hg.c.C(getContext())) {
                this.S = getResources().getDimensionPixelSize(R$dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f5777e != null && this.R == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText3 = this.f5777e;
                WeakHashMap weakHashMap2 = t0.f1408a;
                f0.k(editText3, f0.f(editText3), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_top), f0.e(this.f5777e), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (hg.c.C(getContext())) {
                EditText editText4 = this.f5777e;
                WeakHashMap weakHashMap3 = t0.f1408a;
                f0.k(editText4, f0.f(editText4), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_top), f0.e(this.f5777e), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.R != 0) {
            s();
        }
    }

    public final void i() {
        if (d()) {
            int width = this.f5777e.getWidth();
            int gravity = this.f5777e.getGravity();
            CollapsingTextHelper collapsingTextHelper = this.I0;
            RectF rectF = this.d0;
            collapsingTextHelper.getCollapsedTextActualBounds(rectF, width, gravity);
            float f3 = rectF.left;
            float f10 = this.Q;
            rectF.left = f3 - f10;
            rectF.right += f10;
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.T);
            g gVar = (g) this.L;
            gVar.getClass();
            gVar.v(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    public final void l(AppCompatTextView appCompatTextView, int i9) {
        try {
            appCompatTextView.setTextAppearance(i9);
            if (appCompatTextView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        appCompatTextView.setTextAppearance(R$style.TextAppearance_AppCompat_Caption);
        appCompatTextView.setTextColor(r.d.a(getContext(), R$color.design_error));
    }

    public final void m(int i9) {
        boolean z10 = this.f5798t;
        int i10 = this.f5797s;
        String string = null;
        if (i10 == -1) {
            this.f5799u.setText(String.valueOf(i9));
            this.f5799u.setContentDescription(null);
            this.f5798t = false;
        } else {
            this.f5798t = i9 > i10;
            Context context = getContext();
            this.f5799u.setContentDescription(context.getString(this.f5798t ? R$string.character_counter_overflowed_content_description : R$string.character_counter_content_description, Integer.valueOf(i9), Integer.valueOf(this.f5797s)));
            if (z10 != this.f5798t) {
                n();
            }
            String str = z.b.f13694b;
            Locale locale = Locale.getDefault();
            int i11 = z.i.f13702a;
            z.b bVar = z.h.a(locale) == 1 ? z.b.f13695e : z.b.d;
            AppCompatTextView appCompatTextView = this.f5799u;
            String string2 = getContext().getString(R$string.character_counter_pattern, Integer.valueOf(i9), Integer.valueOf(this.f5797s));
            if (string2 == null) {
                bVar.getClass();
            } else {
                bVar.getClass();
                com.oplus.ota.shelf.r rVar = z.g.f13700a;
                string = bVar.c(string2).toString();
            }
            appCompatTextView.setText(string);
        }
        if (this.f5777e == null || z10 == this.f5798t) {
            return;
        }
        t(false, false);
        y();
        p();
    }

    public final void n() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.f5799u;
        if (appCompatTextView != null) {
            l(appCompatTextView, this.f5798t ? this.f5801v : this.f5802w);
            if (!this.f5798t && (colorStateList2 = this.E) != null) {
                this.f5799u.setTextColor(colorStateList2);
            }
            if (!this.f5798t || (colorStateList = this.F) == null) {
                return;
            }
            this.f5799u.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public final boolean o() {
        boolean z10;
        if (this.f5777e == null) {
            return false;
        }
        boolean z11 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            r rVar = this.f5774b;
            if (rVar.getMeasuredWidth() > 0) {
                int measuredWidth = rVar.getMeasuredWidth() - this.f5777e.getPaddingLeft();
                if (this.f5780f0 == null || this.f5782g0 != measuredWidth) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    this.f5780f0 = colorDrawable;
                    this.f5782g0 = measuredWidth;
                    colorDrawable.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] drawableArrA = androidx.core.widget.q.a(this.f5777e);
                Drawable drawable = drawableArrA[0];
                ColorDrawable colorDrawable2 = this.f5780f0;
                if (drawable != colorDrawable2) {
                    androidx.core.widget.q.e(this.f5777e, colorDrawable2, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else if (this.f5780f0 != null) {
                Drawable[] drawableArrA2 = androidx.core.widget.q.a(this.f5777e);
                androidx.core.widget.q.e(this.f5777e, null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
                this.f5780f0 = null;
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.f5780f0 != null) {
            Drawable[] drawableArrA3 = androidx.core.widget.q.a(this.f5777e);
            androidx.core.widget.q.e(this.f5777e, null, drawableArrA3[1], drawableArrA3[2], drawableArrA3[3]);
            this.f5780f0 = null;
            z10 = true;
        } else {
            z10 = false;
        }
        if ((this.t0.getVisibility() == 0 || ((this.f5786i0 != 0 && g()) || this.G != null)) && this.c.getMeasuredWidth() > 0) {
            int measuredWidth2 = this.H.getMeasuredWidth() - this.f5777e.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = androidx.core.view.k.c((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams()) + endIconToUpdateDummyDrawable.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] drawableArrA4 = androidx.core.widget.q.a(this.f5777e);
            ColorDrawable colorDrawable3 = this.f5792o0;
            if (colorDrawable3 == null || this.f5794p0 == measuredWidth2) {
                if (colorDrawable3 == null) {
                    ColorDrawable colorDrawable4 = new ColorDrawable();
                    this.f5792o0 = colorDrawable4;
                    this.f5794p0 = measuredWidth2;
                    colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable2 = drawableArrA4[2];
                ColorDrawable colorDrawable5 = this.f5792o0;
                if (drawable2 != colorDrawable5) {
                    this.f5795q0 = drawable2;
                    androidx.core.widget.q.e(this.f5777e, drawableArrA4[0], drawableArrA4[1], colorDrawable5, drawableArrA4[3]);
                } else {
                    z11 = z10;
                }
            } else {
                this.f5794p0 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                androidx.core.widget.q.e(this.f5777e, drawableArrA4[0], drawableArrA4[1], this.f5792o0, drawableArrA4[3]);
            }
        } else {
            if (this.f5792o0 == null) {
                return z10;
            }
            Drawable[] drawableArrA5 = androidx.core.widget.q.a(this.f5777e);
            if (drawableArrA5[2] == this.f5792o0) {
                androidx.core.widget.q.e(this.f5777e, drawableArrA5[0], drawableArrA5[1], this.f5795q0, drawableArrA5[3]);
            } else {
                z11 = z10;
            }
            this.f5792o0 = null;
        }
        return z11;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.I0.maybeUpdateFontWeightAdjustment(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        EditText editText = this.f5777e;
        if (editText != null) {
            Rect rect = this.f5775b0;
            DescendantOffsetUtils.getDescendantRect(this, editText, rect);
            i6.h hVar = this.M;
            if (hVar != null) {
                int i13 = rect.bottom;
                hVar.setBounds(rect.left, i13 - this.U, rect.right, i13);
            }
            i6.h hVar2 = this.N;
            if (hVar2 != null) {
                int i14 = rect.bottom;
                hVar2.setBounds(rect.left, i14 - this.V, rect.right, i14);
            }
            if (this.I) {
                float textSize = this.f5777e.getTextSize();
                CollapsingTextHelper collapsingTextHelper = this.I0;
                collapsingTextHelper.setExpandedTextSize(textSize);
                int gravity = this.f5777e.getGravity();
                collapsingTextHelper.setCollapsedTextGravity((gravity & (-113)) | 48);
                collapsingTextHelper.setExpandedTextGravity(gravity);
                if (this.f5777e == null) {
                    throw new IllegalStateException();
                }
                boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
                int i15 = rect.bottom;
                Rect rect2 = this.f5776c0;
                rect2.bottom = i15;
                int i16 = this.R;
                if (i16 == 1) {
                    rect2.left = e(rect.left, zIsLayoutRtl);
                    rect2.top = rect.top + this.S;
                    rect2.right = f(rect.right, zIsLayoutRtl);
                } else if (i16 != 2) {
                    rect2.left = e(rect.left, zIsLayoutRtl);
                    rect2.top = getPaddingTop();
                    rect2.right = f(rect.right, zIsLayoutRtl);
                } else {
                    rect2.left = this.f5777e.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.f5777e.getPaddingRight();
                }
                collapsingTextHelper.setCollapsedBounds(rect2);
                if (this.f5777e == null) {
                    throw new IllegalStateException();
                }
                float expandedTextHeight = collapsingTextHelper.getExpandedTextHeight();
                rect2.left = this.f5777e.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.R != 1 || this.f5777e.getMinLines() > 1) ? rect.top + this.f5777e.getCompoundPaddingTop() : (int) (rect.centerY() - (expandedTextHeight / 2.0f));
                rect2.right = rect.right - this.f5777e.getCompoundPaddingRight();
                rect2.bottom = (this.R != 1 || this.f5777e.getMinLines() > 1) ? rect.bottom - this.f5777e.getCompoundPaddingBottom() : (int) (rect2.top + expandedTextHeight);
                collapsingTextHelper.setExpandedBounds(rect2);
                collapsingTextHelper.recalculate();
                if (!d() || this.H0) {
                    return;
                }
                i();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        EditText editText;
        int iMax;
        super.onMeasure(i9, i10);
        boolean z10 = false;
        if (this.f5777e != null && this.f5777e.getMeasuredHeight() < (iMax = Math.max(this.c.getMeasuredHeight(), this.f5774b.getMeasuredHeight()))) {
            this.f5777e.setMinimumHeight(iMax);
            z10 = true;
        }
        boolean zO = o();
        if (z10 || zO) {
            this.f5777e.post(new s(this, 1));
        }
        if (this.f5805z != null && (editText = this.f5777e) != null) {
            this.f5805z.setGravity(editText.getGravity());
            this.f5805z.setPadding(this.f5777e.getCompoundPaddingLeft(), this.f5777e.getCompoundPaddingTop(), this.f5777e.getCompoundPaddingRight(), this.f5777e.getCompoundPaddingBottom());
        }
        w();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setError(savedState.f5807a);
        if (savedState.f5808b) {
            this.f5789k0.post(new s(this, 0));
        }
        setHint(savedState.c);
        setHelperText(savedState.d);
        setPlaceholderText(savedState.f5809e);
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i9) {
        super.onRtlPropertiesChanged(i9);
        boolean z10 = false;
        boolean z11 = i9 == 1;
        boolean z12 = this.P;
        if (z11 != z12) {
            if (z11 && !z12) {
                z10 = true;
            }
            i6.c cVar = this.O.f9841e;
            RectF rectF = this.d0;
            float fA = cVar.a(rectF);
            float fA2 = this.O.f9842f.a(rectF);
            float fA3 = this.O.f9844h.a(rectF);
            float fA4 = this.O.f9843g.a(rectF);
            float f3 = z10 ? fA : fA2;
            if (z10) {
                fA = fA2;
            }
            float f10 = z10 ? fA3 : fA4;
            if (z10) {
                fA3 = fA4;
            }
            boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
            this.P = zIsLayoutRtl;
            float f11 = zIsLayoutRtl ? fA : f3;
            if (!zIsLayoutRtl) {
                f3 = fA;
            }
            float f12 = zIsLayoutRtl ? fA3 : f10;
            if (!zIsLayoutRtl) {
                f10 = fA3;
            }
            i6.h hVar = this.L;
            if (hVar != null && hVar.h() == f11) {
                i6.h hVar2 = this.L;
                if (hVar2.f9808a.f9792a.f9842f.a(hVar2.f()) == f3) {
                    i6.h hVar3 = this.L;
                    if (hVar3.f9808a.f9792a.f9844h.a(hVar3.f()) == f12) {
                        i6.h hVar4 = this.L;
                        if (hVar4.f9808a.f9792a.f9843g.a(hVar4.f()) == f10) {
                            return;
                        }
                    }
                }
            }
            i6.l lVarF = this.O.f();
            lVarF.f9830e = new i6.a(f11);
            lVarF.f9831f = new i6.a(f3);
            lVarF.f9833h = new i6.a(f12);
            lVarF.f9832g = new i6.a(f10);
            this.O = lVarF.a();
            b();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.f5793p.e()) {
            savedState.f5807a = getError();
        }
        savedState.f5808b = this.f5786i0 != 0 && this.f5789k0.isChecked();
        savedState.c = getHint();
        savedState.d = getHelperText();
        savedState.f5809e = getPlaceholderText();
        return savedState;
    }

    public final void p() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        EditText editText = this.f5777e;
        if (editText == null || this.R != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        Rect rect = l1.f806a;
        Drawable drawableMutate = background.mutate();
        p pVar = this.f5793p;
        if (pVar.e()) {
            AppCompatTextView appCompatTextView2 = pVar.f5859l;
            drawableMutate.setColorFilter(androidx.appcompat.widget.d0.c(appCompatTextView2 != null ? appCompatTextView2.getCurrentTextColor() : -1, PorterDuff.Mode.SRC_IN));
        } else if (this.f5798t && (appCompatTextView = this.f5799u) != null) {
            drawableMutate.setColorFilter(androidx.appcompat.widget.d0.c(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.f5777e.refreshDrawableState();
        }
    }

    public final void q() {
        int visibility = this.f5789k0.getVisibility();
        CheckableImageButton checkableImageButton = this.t0;
        this.d.setVisibility((visibility != 0 || checkableImageButton.getVisibility() == 0) ? 8 : 0);
        this.c.setVisibility((g() || checkableImageButton.getVisibility() == 0 || ((this.G == null || this.H0) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    public final void r() {
        int i9;
        if (getErrorIconDrawable() != null) {
            p pVar = this.f5793p;
            if (pVar.f5858k && pVar.e()) {
                i9 = 0;
            } else {
                i9 = 8;
            }
        } else {
            i9 = 8;
        }
        this.t0.setVisibility(i9);
        q();
        w();
        if (this.f5786i0 != 0) {
            return;
        }
        o();
    }

    public final void s() {
        if (this.R != 1) {
            FrameLayout frameLayout = this.f5772a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public void setBoxBackgroundColor(int i9) {
        if (this.f5773a0 != i9) {
            this.f5773a0 = i9;
            this.C0 = i9;
            this.E0 = i9;
            this.F0 = i9;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i9) {
        setBoxBackgroundColor(r.d.a(getContext(), i9));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.C0 = defaultColor;
        this.f5773a0 = defaultColor;
        this.D0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.E0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.F0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i9) {
        if (i9 == this.R) {
            return;
        }
        this.R = i9;
        if (this.f5777e != null) {
            h();
        }
    }

    public void setBoxCollapsedPaddingTop(int i9) {
        this.S = i9;
    }

    public void setBoxStrokeColor(int i9) {
        if (this.A0 != i9) {
            this.A0 = i9;
            y();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.y0 = colorStateList.getDefaultColor();
            this.G0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f5806z0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.A0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.A0 != colorStateList.getDefaultColor()) {
            this.A0 = colorStateList.getDefaultColor();
        }
        y();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.B0 != colorStateList) {
            this.B0 = colorStateList;
            y();
        }
    }

    public void setBoxStrokeWidth(int i9) {
        this.U = i9;
        y();
    }

    public void setBoxStrokeWidthFocused(int i9) {
        this.V = i9;
        y();
    }

    public void setBoxStrokeWidthFocusedResource(int i9) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i9));
    }

    public void setBoxStrokeWidthResource(int i9) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i9));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f5796r != z10) {
            p pVar = this.f5793p;
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f5799u = appCompatTextView;
                appCompatTextView.setId(R$id.textinput_counter);
                Typeface typeface = this.f5778e0;
                if (typeface != null) {
                    this.f5799u.setTypeface(typeface);
                }
                this.f5799u.setMaxLines(1);
                pVar.a(this.f5799u, 2);
                androidx.core.view.k.h((ViewGroup.MarginLayoutParams) this.f5799u.getLayoutParams(), getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_counter_margin_start));
                n();
                if (this.f5799u != null) {
                    EditText editText = this.f5777e;
                    m(editText == null ? 0 : editText.getText().length());
                }
            } else {
                pVar.h(this.f5799u, 2);
                this.f5799u = null;
            }
            this.f5796r = z10;
        }
    }

    public void setCounterMaxLength(int i9) {
        if (this.f5797s != i9) {
            if (i9 > 0) {
                this.f5797s = i9;
            } else {
                this.f5797s = -1;
            }
            if (!this.f5796r || this.f5799u == null) {
                return;
            }
            EditText editText = this.f5777e;
            m(editText == null ? 0 : editText.getText().length());
        }
    }

    public void setCounterOverflowTextAppearance(int i9) {
        if (this.f5801v != i9) {
            this.f5801v = i9;
            n();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.F != colorStateList) {
            this.F = colorStateList;
            n();
        }
    }

    public void setCounterTextAppearance(int i9) {
        if (this.f5802w != i9) {
            this.f5802w = i9;
            n();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            n();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.w0 = colorStateList;
        this.f5803x0 = colorStateList;
        if (this.f5777e != null) {
            t(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        j(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f5789k0.setActivated(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f5789k0.setCheckable(z10);
    }

    public void setEndIconContentDescription(int i9) {
        setEndIconContentDescription(i9 != 0 ? getResources().getText(i9) : null);
    }

    public void setEndIconDrawable(int i9) {
        setEndIconDrawable(i9 != 0 ? hg.c.s(getContext(), i9) : null);
    }

    public void setEndIconMode(int i9) {
        int i10 = this.f5786i0;
        if (i10 == i9) {
            return;
        }
        this.f5786i0 = i9;
        for (b bVar : this.f5790l0) {
            switch (bVar.f5812a) {
                case 0:
                    EditText editText = getEditText();
                    if (editText != null && i10 == 2) {
                        editText.post(new a5.e(5, bVar, editText));
                        View.OnFocusChangeListener onFocusChangeListener = editText.getOnFocusChangeListener();
                        e eVar = (e) bVar.f5813b;
                        if (onFocusChangeListener == eVar.f5819f) {
                            editText.setOnFocusChangeListener(null);
                        }
                        if (eVar.c.getOnFocusChangeListener() == eVar.f5819f) {
                            eVar.c.setOnFocusChangeListener(null);
                        }
                    }
                    break;
                case 1:
                    AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) getEditText();
                    if (autoCompleteTextView != null && i10 == 3) {
                        autoCompleteTextView.post(new a5.e(7, bVar, autoCompleteTextView));
                        if (autoCompleteTextView.getOnFocusChangeListener() == ((m) bVar.f5813b).f5833f) {
                            autoCompleteTextView.setOnFocusChangeListener(null);
                        }
                        autoCompleteTextView.setOnTouchListener(null);
                        autoCompleteTextView.setOnDismissListener(null);
                    }
                    break;
                default:
                    EditText editText2 = getEditText();
                    if (editText2 != null && i10 == 1) {
                        editText2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        editText2.post(new a5.e(8, bVar, editText2));
                    }
                    break;
            }
        }
        setEndIconVisible(i9 != 0);
        if (!getEndIconDelegate().b(this.R)) {
            throw new IllegalStateException("The current box background mode " + this.R + " is not supported by the end icon mode " + i9);
        }
        getEndIconDelegate().a();
        o9.e.e(this, this.f5789k0, this.m0, this.f5791n0);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.r0;
        CheckableImageButton checkableImageButton = this.f5789k0;
        checkableImageButton.setOnClickListener(onClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.r0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f5789k0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.m0 != colorStateList) {
            this.m0 = colorStateList;
            o9.e.e(this, this.f5789k0, colorStateList, this.f5791n0);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f5791n0 != mode) {
            this.f5791n0 = mode;
            o9.e.e(this, this.f5789k0, this.m0, mode);
        }
    }

    public void setEndIconVisible(boolean z10) {
        if (g() != z10) {
            this.f5789k0.setVisibility(z10 ? 0 : 8);
            q();
            w();
            o();
        }
    }

    public void setError(CharSequence charSequence) {
        p pVar = this.f5793p;
        if (!pVar.f5858k) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            pVar.g();
            return;
        }
        pVar.c();
        pVar.f5857j = charSequence;
        pVar.f5859l.setText(charSequence);
        int i9 = pVar.f5855h;
        if (i9 != 1) {
            pVar.f5856i = 1;
        }
        pVar.j(i9, pVar.f5856i, pVar.i(pVar.f5859l, charSequence));
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        p pVar = this.f5793p;
        pVar.f5860m = charSequence;
        AppCompatTextView appCompatTextView = pVar.f5859l;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z10) {
        p pVar = this.f5793p;
        if (pVar.f5858k == z10) {
            return;
        }
        pVar.c();
        TextInputLayout textInputLayout = pVar.f5851b;
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(pVar.f5850a);
            pVar.f5859l = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_error);
            pVar.f5859l.setTextAlignment(5);
            Typeface typeface = pVar.f5868u;
            if (typeface != null) {
                pVar.f5859l.setTypeface(typeface);
            }
            int i9 = pVar.f5861n;
            pVar.f5861n = i9;
            AppCompatTextView appCompatTextView2 = pVar.f5859l;
            if (appCompatTextView2 != null) {
                textInputLayout.l(appCompatTextView2, i9);
            }
            ColorStateList colorStateList = pVar.f5862o;
            pVar.f5862o = colorStateList;
            AppCompatTextView appCompatTextView3 = pVar.f5859l;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            CharSequence charSequence = pVar.f5860m;
            pVar.f5860m = charSequence;
            AppCompatTextView appCompatTextView4 = pVar.f5859l;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setContentDescription(charSequence);
            }
            pVar.f5859l.setVisibility(4);
            AppCompatTextView appCompatTextView5 = pVar.f5859l;
            WeakHashMap weakHashMap = t0.f1408a;
            h0.f(appCompatTextView5, 1);
            pVar.a(pVar.f5859l, 0);
        } else {
            pVar.g();
            pVar.h(pVar.f5859l, 0);
            pVar.f5859l = null;
            textInputLayout.p();
            textInputLayout.y();
        }
        pVar.f5858k = z10;
    }

    public void setErrorIconDrawable(int i9) {
        setErrorIconDrawable(i9 != 0 ? hg.c.s(getContext(), i9) : null);
        o9.e.X(this, this.t0, this.f5800u0);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.s0;
        CheckableImageButton checkableImageButton = this.t0;
        checkableImageButton.setOnClickListener(onClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.s0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.t0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        if (this.f5800u0 != colorStateList) {
            this.f5800u0 = colorStateList;
            o9.e.e(this, this.t0, colorStateList, this.v0);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        if (this.v0 != mode) {
            this.v0 = mode;
            o9.e.e(this, this.t0, this.f5800u0, mode);
        }
    }

    public void setErrorTextAppearance(int i9) {
        p pVar = this.f5793p;
        pVar.f5861n = i9;
        AppCompatTextView appCompatTextView = pVar.f5859l;
        if (appCompatTextView != null) {
            pVar.f5851b.l(appCompatTextView, i9);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        p pVar = this.f5793p;
        pVar.f5862o = colorStateList;
        AppCompatTextView appCompatTextView = pVar.f5859l;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.J0 != z10) {
            this.J0 = z10;
            t(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        p pVar = this.f5793p;
        if (zIsEmpty) {
            if (pVar.f5864q) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!pVar.f5864q) {
            setHelperTextEnabled(true);
        }
        pVar.c();
        pVar.f5863p = charSequence;
        pVar.f5865r.setText(charSequence);
        int i9 = pVar.f5855h;
        if (i9 != 2) {
            pVar.f5856i = 2;
        }
        pVar.j(i9, pVar.f5856i, pVar.i(pVar.f5865r, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        p pVar = this.f5793p;
        pVar.f5867t = colorStateList;
        AppCompatTextView appCompatTextView = pVar.f5865r;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        int i9 = 1;
        p pVar = this.f5793p;
        if (pVar.f5864q == z10) {
            return;
        }
        pVar.c();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(pVar.f5850a);
            pVar.f5865r = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_helper_text);
            pVar.f5865r.setTextAlignment(5);
            Typeface typeface = pVar.f5868u;
            if (typeface != null) {
                pVar.f5865r.setTypeface(typeface);
            }
            pVar.f5865r.setVisibility(4);
            AppCompatTextView appCompatTextView2 = pVar.f5865r;
            WeakHashMap weakHashMap = t0.f1408a;
            h0.f(appCompatTextView2, 1);
            int i10 = pVar.f5866s;
            pVar.f5866s = i10;
            AppCompatTextView appCompatTextView3 = pVar.f5865r;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextAppearance(i10);
            }
            ColorStateList colorStateList = pVar.f5867t;
            pVar.f5867t = colorStateList;
            AppCompatTextView appCompatTextView4 = pVar.f5865r;
            if (appCompatTextView4 != null && colorStateList != null) {
                appCompatTextView4.setTextColor(colorStateList);
            }
            pVar.a(pVar.f5865r, 1);
            pVar.f5865r.setAccessibilityDelegate(new com.coui.appcompat.preference.f(pVar, i9));
        } else {
            pVar.c();
            int i11 = pVar.f5855h;
            if (i11 == 2) {
                pVar.f5856i = 0;
            }
            pVar.j(i11, pVar.f5856i, pVar.i(pVar.f5865r, ""));
            pVar.h(pVar.f5865r, 1);
            pVar.f5865r = null;
            TextInputLayout textInputLayout = pVar.f5851b;
            textInputLayout.p();
            textInputLayout.y();
        }
        pVar.f5864q = z10;
    }

    public void setHelperTextTextAppearance(int i9) {
        p pVar = this.f5793p;
        pVar.f5866s = i9;
        AppCompatTextView appCompatTextView = pVar.f5865r;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i9);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.I) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.K0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.I) {
            this.I = z10;
            if (z10) {
                CharSequence hint = this.f5777e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.J)) {
                        setHint(hint);
                    }
                    this.f5777e.setHint((CharSequence) null);
                }
                this.K = true;
            } else {
                this.K = false;
                if (!TextUtils.isEmpty(this.J) && TextUtils.isEmpty(this.f5777e.getHint())) {
                    this.f5777e.setHint(this.J);
                }
                setHintInternal(null);
            }
            if (this.f5777e != null) {
                s();
            }
        }
    }

    public void setHintTextAppearance(int i9) {
        CollapsingTextHelper collapsingTextHelper = this.I0;
        collapsingTextHelper.setCollapsedTextAppearance(i9);
        this.f5803x0 = collapsingTextHelper.getCollapsedTextColor();
        if (this.f5777e != null) {
            t(false, false);
            s();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f5803x0 != colorStateList) {
            if (this.w0 == null) {
                this.I0.setCollapsedTextColor(colorStateList);
            }
            this.f5803x0 = colorStateList;
            if (this.f5777e != null) {
                t(false, false);
            }
        }
    }

    public void setMaxEms(int i9) {
        this.f5783h = i9;
        EditText editText = this.f5777e;
        if (editText == null || i9 == -1) {
            return;
        }
        editText.setMaxEms(i9);
    }

    public void setMaxWidth(int i9) {
        this.f5787j = i9;
        EditText editText = this.f5777e;
        if (editText == null || i9 == -1) {
            return;
        }
        editText.setMaxWidth(i9);
    }

    public void setMaxWidthResource(int i9) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i9));
    }

    public void setMinEms(int i9) {
        this.f5781g = i9;
        EditText editText = this.f5777e;
        if (editText == null || i9 == -1) {
            return;
        }
        editText.setMinEms(i9);
    }

    public void setMinWidth(int i9) {
        this.f5785i = i9;
        EditText editText = this.f5777e;
        if (editText == null || i9 == -1) {
            return;
        }
        editText.setMinWidth(i9);
    }

    public void setMinWidthResource(int i9) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i9));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i9) {
        setPasswordVisibilityToggleContentDescription(i9 != 0 ? getResources().getText(i9) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i9) {
        setPasswordVisibilityToggleDrawable(i9 != 0 ? hg.c.s(getContext(), i9) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        if (z10 && this.f5786i0 != 1) {
            setEndIconMode(1);
        } else {
            if (z10) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.m0 = colorStateList;
        o9.e.e(this, this.f5789k0, colorStateList, this.f5791n0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f5791n0 = mode;
        o9.e.e(this, this.f5789k0, this.m0, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f5805z == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f5805z = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_placeholder);
            AppCompatTextView appCompatTextView2 = this.f5805z;
            WeakHashMap weakHashMap = t0.f1408a;
            e0.s(appCompatTextView2, 2);
            androidx.transition.i iVar = new androidx.transition.i();
            iVar.setDuration(87L);
            LinearInterpolator linearInterpolator = n5.a.f11830a;
            iVar.setInterpolator(linearInterpolator);
            this.C = iVar;
            iVar.setStartDelay(67L);
            androidx.transition.i iVar2 = new androidx.transition.i();
            iVar2.setDuration(87L);
            iVar2.setInterpolator(linearInterpolator);
            this.D = iVar2;
            setPlaceholderTextAppearance(this.B);
            setPlaceholderTextColor(this.A);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f5804y) {
                setPlaceholderTextEnabled(true);
            }
            this.x = charSequence;
        }
        EditText editText = this.f5777e;
        u(editText != null ? editText.getText().length() : 0);
    }

    public void setPlaceholderTextAppearance(int i9) {
        this.B = i9;
        AppCompatTextView appCompatTextView = this.f5805z;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i9);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.A != colorStateList) {
            this.A = colorStateList;
            AppCompatTextView appCompatTextView = this.f5805z;
            if (appCompatTextView == null || colorStateList == null) {
                return;
            }
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        r rVar = this.f5774b;
        rVar.getClass();
        rVar.c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        rVar.f5873b.setText(charSequence);
        rVar.d();
    }

    public void setPrefixTextAppearance(int i9) {
        this.f5774b.f5873b.setTextAppearance(i9);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f5774b.f5873b.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z10) {
        this.f5774b.d.setCheckable(z10);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f5774b.d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i9) {
        setStartIconDrawable(i9 != 0 ? hg.c.s(getContext(), i9) : null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        r rVar = this.f5774b;
        View.OnLongClickListener onLongClickListener = rVar.f5876g;
        CheckableImageButton checkableImageButton = rVar.d;
        checkableImageButton.setOnClickListener(onClickListener);
        o9.e.e0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        r rVar = this.f5774b;
        rVar.f5876g = onLongClickListener;
        CheckableImageButton checkableImageButton = rVar.d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        o9.e.e0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        r rVar = this.f5774b;
        if (rVar.f5874e != colorStateList) {
            rVar.f5874e = colorStateList;
            o9.e.e(rVar.f5872a, rVar.d, colorStateList, rVar.f5875f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        r rVar = this.f5774b;
        if (rVar.f5875f != mode) {
            rVar.f5875f = mode;
            o9.e.e(rVar.f5872a, rVar.d, rVar.f5874e, mode);
        }
    }

    public void setStartIconVisible(boolean z10) {
        this.f5774b.b(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.G = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.H.setText(charSequence);
        x();
    }

    public void setSuffixTextAppearance(int i9) {
        this.H.setTextAppearance(i9);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.H.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(t tVar) {
        EditText editText = this.f5777e;
        if (editText != null) {
            t0.j(editText, tVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f5778e0) {
            this.f5778e0 = typeface;
            this.I0.setTypefaces(typeface);
            p pVar = this.f5793p;
            if (typeface != pVar.f5868u) {
                pVar.f5868u = typeface;
                AppCompatTextView appCompatTextView = pVar.f5859l;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = pVar.f5865r;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.f5799u;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    public final void t(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f5777e;
        boolean z12 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f5777e;
        boolean z13 = editText2 != null && editText2.hasFocus();
        p pVar = this.f5793p;
        boolean zE = pVar.e();
        ColorStateList colorStateList2 = this.w0;
        CollapsingTextHelper collapsingTextHelper = this.I0;
        if (colorStateList2 != null) {
            collapsingTextHelper.setCollapsedTextColor(colorStateList2);
            collapsingTextHelper.setExpandedTextColor(this.w0);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.w0;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.G0) : this.G0;
            collapsingTextHelper.setCollapsedTextColor(ColorStateList.valueOf(colorForState));
            collapsingTextHelper.setExpandedTextColor(ColorStateList.valueOf(colorForState));
        } else if (zE) {
            AppCompatTextView appCompatTextView2 = pVar.f5859l;
            collapsingTextHelper.setCollapsedTextColor(appCompatTextView2 != null ? appCompatTextView2.getTextColors() : null);
        } else if (this.f5798t && (appCompatTextView = this.f5799u) != null) {
            collapsingTextHelper.setCollapsedTextColor(appCompatTextView.getTextColors());
        } else if (z13 && (colorStateList = this.f5803x0) != null) {
            collapsingTextHelper.setCollapsedTextColor(colorStateList);
        }
        r rVar = this.f5774b;
        if (z12 || !this.J0 || (isEnabled() && z13)) {
            if (z11 || this.H0) {
                ValueAnimator valueAnimator = this.L0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.L0.cancel();
                }
                if (z10 && this.K0) {
                    a(1.0f);
                } else {
                    collapsingTextHelper.setExpansionFraction(1.0f);
                }
                this.H0 = false;
                if (d()) {
                    i();
                }
                EditText editText3 = this.f5777e;
                u(editText3 == null ? 0 : editText3.getText().length());
                rVar.f5877h = false;
                rVar.d();
                x();
                return;
            }
            return;
        }
        if (z11 || !this.H0) {
            ValueAnimator valueAnimator2 = this.L0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.L0.cancel();
            }
            if (z10 && this.K0) {
                a(0.0f);
            } else {
                collapsingTextHelper.setExpansionFraction(0.0f);
            }
            if (d() && !((g) this.L).E.isEmpty() && d()) {
                ((g) this.L).v(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.H0 = true;
            AppCompatTextView appCompatTextView3 = this.f5805z;
            if (appCompatTextView3 != null && this.f5804y) {
                appCompatTextView3.setText((CharSequence) null);
                androidx.transition.t.a(this.f5772a, this.D);
                this.f5805z.setVisibility(4);
            }
            rVar.f5877h = true;
            rVar.d();
            x();
        }
    }

    public final void u(int i9) {
        FrameLayout frameLayout = this.f5772a;
        if (i9 != 0 || this.H0) {
            AppCompatTextView appCompatTextView = this.f5805z;
            if (appCompatTextView == null || !this.f5804y) {
                return;
            }
            appCompatTextView.setText((CharSequence) null);
            androidx.transition.t.a(frameLayout, this.D);
            this.f5805z.setVisibility(4);
            return;
        }
        if (this.f5805z == null || !this.f5804y || TextUtils.isEmpty(this.x)) {
            return;
        }
        this.f5805z.setText(this.x);
        androidx.transition.t.a(frameLayout, this.C);
        this.f5805z.setVisibility(0);
        this.f5805z.bringToFront();
        announceForAccessibility(this.x);
    }

    public final void v(boolean z10, boolean z11) {
        int defaultColor = this.B0.getDefaultColor();
        int colorForState = this.B0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.B0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.W = colorForState2;
        } else if (z11) {
            this.W = colorForState;
        } else {
            this.W = defaultColor;
        }
    }

    public final void w() {
        int iE;
        if (this.f5777e == null) {
            return;
        }
        if (g() || this.t0.getVisibility() == 0) {
            iE = 0;
        } else {
            EditText editText = this.f5777e;
            WeakHashMap weakHashMap = t0.f1408a;
            iE = f0.e(editText);
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = this.f5777e.getPaddingTop();
        int paddingBottom = this.f5777e.getPaddingBottom();
        WeakHashMap weakHashMap2 = t0.f1408a;
        f0.k(this.H, dimensionPixelSize, paddingTop, iE, paddingBottom);
    }

    public final void x() {
        AppCompatTextView appCompatTextView = this.H;
        int visibility = appCompatTextView.getVisibility();
        int i9 = (this.G == null || this.H0) ? 8 : 0;
        if (visibility != i9) {
            getEndIconDelegate().c(i9 == 0);
        }
        q();
        appCompatTextView.setVisibility(i9);
        o();
    }

    public final void y() {
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        if (this.L == null || this.R == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.f5777e) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f5777e) != null && editText.isHovered())) {
            z10 = true;
        }
        boolean zIsEnabled = isEnabled();
        p pVar = this.f5793p;
        if (!zIsEnabled) {
            this.W = this.G0;
        } else if (pVar.e()) {
            if (this.B0 != null) {
                v(z11, z10);
            } else {
                AppCompatTextView appCompatTextView2 = pVar.f5859l;
                this.W = appCompatTextView2 != null ? appCompatTextView2.getCurrentTextColor() : -1;
            }
        } else if (!this.f5798t || (appCompatTextView = this.f5799u) == null) {
            if (z11) {
                this.W = this.A0;
            } else if (z10) {
                this.W = this.f5806z0;
            } else {
                this.W = this.y0;
            }
        } else if (this.B0 != null) {
            v(z11, z10);
        } else {
            this.W = appCompatTextView.getCurrentTextColor();
        }
        r();
        o9.e.X(this, this.t0, this.f5800u0);
        r rVar = this.f5774b;
        o9.e.X(rVar.f5872a, rVar.d, rVar.f5874e);
        ColorStateList colorStateList = this.m0;
        CheckableImageButton checkableImageButton = this.f5789k0;
        o9.e.X(this, checkableImageButton, colorStateList);
        n endIconDelegate = getEndIconDelegate();
        endIconDelegate.getClass();
        if (endIconDelegate instanceof m) {
            if (!pVar.e() || getEndIconDrawable() == null) {
                o9.e.e(this, checkableImageButton, this.m0, this.f5791n0);
            } else {
                Drawable drawableMutate = getEndIconDrawable().mutate();
                AppCompatTextView appCompatTextView3 = pVar.f5859l;
                v.b.g(drawableMutate, appCompatTextView3 != null ? appCompatTextView3.getCurrentTextColor() : -1);
                checkableImageButton.setImageDrawable(drawableMutate);
            }
        }
        if (this.R == 2) {
            int i9 = this.T;
            if (z11 && isEnabled()) {
                this.T = this.V;
            } else {
                this.T = this.U;
            }
            if (this.T != i9 && d() && !this.H0) {
                if (d()) {
                    ((g) this.L).v(0.0f, 0.0f, 0.0f, 0.0f);
                }
                i();
            }
        }
        if (this.R == 1) {
            if (!isEnabled()) {
                this.f5773a0 = this.D0;
            } else if (z10 && !z11) {
                this.f5773a0 = this.F0;
            } else if (z11) {
                this.f5773a0 = this.E0;
            } else {
                this.f5773a0 = this.C0;
            }
        }
        b();
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.textInputStyle);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f5789k0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f5789k0;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            o9.e.e(this, checkableImageButton, this.m0, this.f5791n0);
            o9.e.X(this, checkableImageButton, this.m0);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f5774b.a(drawable);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i9) {
        int i10 = O0;
        super(m6.a.a(context, attributeSet, i9, i10), attributeSet, i9);
        this.f5781g = -1;
        this.f5783h = -1;
        this.f5785i = -1;
        this.f5787j = -1;
        this.f5793p = new p(this);
        this.f5775b0 = new Rect();
        this.f5776c0 = new Rect();
        this.d0 = new RectF();
        this.f5784h0 = new LinkedHashSet();
        this.f5786i0 = 0;
        this.f5788j0 = new SparseArray();
        this.f5790l0 = new LinkedHashSet();
        CollapsingTextHelper collapsingTextHelper = new CollapsingTextHelper(this);
        this.I0 = collapsingTextHelper;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f5772a = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.d = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context2);
        this.c = linearLayout;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context2);
        this.H = appCompatTextView;
        linearLayout.setVisibility(8);
        frameLayout2.setVisibility(8);
        appCompatTextView.setVisibility(8);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
        int i11 = R$layout.design_text_input_end_icon;
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflaterFrom.inflate(i11, (ViewGroup) linearLayout, false);
        this.t0 = checkableImageButton;
        this.f5789k0 = (CheckableImageButton) layoutInflaterFrom.inflate(i11, (ViewGroup) frameLayout2, false);
        frameLayout.setAddStatesFromChildren(true);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        LinearInterpolator linearInterpolator = n5.a.f11830a;
        collapsingTextHelper.setTextSizeInterpolator(linearInterpolator);
        collapsingTextHelper.setPositionInterpolator(linearInterpolator);
        collapsingTextHelper.setCollapsedTextGravity(8388659);
        int[] iArr = R$styleable.TextInputLayout;
        int i12 = R$styleable.TextInputLayout_counterTextAppearance;
        int i13 = R$styleable.TextInputLayout_counterOverflowTextAppearance;
        int i14 = R$styleable.TextInputLayout_errorTextAppearance;
        int i15 = R$styleable.TextInputLayout_helperTextTextAppearance;
        int i16 = R$styleable.TextInputLayout_hintTextAppearance;
        n3 n3VarObtainTintedStyledAttributes = ThemeEnforcement.obtainTintedStyledAttributes(context2, attributeSet, iArr, i9, i10, i12, i13, i14, i15, i16);
        this.f5774b = new r(this, n3VarObtainTintedStyledAttributes);
        int i17 = R$styleable.TextInputLayout_hintEnabled;
        TypedArray typedArray = n3VarObtainTintedStyledAttributes.f820b;
        this.I = typedArray.getBoolean(i17, true);
        setHint(typedArray.getText(R$styleable.TextInputLayout_android_hint));
        this.K0 = typedArray.getBoolean(R$styleable.TextInputLayout_hintAnimationEnabled, true);
        this.J0 = typedArray.getBoolean(R$styleable.TextInputLayout_expandedHintEnabled, true);
        int i18 = R$styleable.TextInputLayout_android_minEms;
        if (typedArray.hasValue(i18)) {
            setMinEms(typedArray.getInt(i18, -1));
        } else {
            int i19 = R$styleable.TextInputLayout_android_minWidth;
            if (typedArray.hasValue(i19)) {
                setMinWidth(typedArray.getDimensionPixelSize(i19, -1));
            }
        }
        int i20 = R$styleable.TextInputLayout_android_maxEms;
        if (typedArray.hasValue(i20)) {
            setMaxEms(typedArray.getInt(i20, -1));
        } else {
            int i21 = R$styleable.TextInputLayout_android_maxWidth;
            if (typedArray.hasValue(i21)) {
                setMaxWidth(typedArray.getDimensionPixelSize(i21, -1));
            }
        }
        this.O = i6.m.b(context2, attributeSet, i9, i10).a();
        this.Q = context2.getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_box_label_cutout_padding);
        this.S = typedArray.getDimensionPixelOffset(R$styleable.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.U = typedArray.getDimensionPixelSize(R$styleable.TextInputLayout_boxStrokeWidth, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_default));
        this.V = typedArray.getDimensionPixelSize(R$styleable.TextInputLayout_boxStrokeWidthFocused, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_focused));
        this.T = this.U;
        float dimension = typedArray.getDimension(R$styleable.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float dimension2 = typedArray.getDimension(R$styleable.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float dimension3 = typedArray.getDimension(R$styleable.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float dimension4 = typedArray.getDimension(R$styleable.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        i6.l lVarF = this.O.f();
        if (dimension >= 0.0f) {
            lVarF.f9830e = new i6.a(dimension);
        }
        if (dimension2 >= 0.0f) {
            lVarF.f9831f = new i6.a(dimension2);
        }
        if (dimension3 >= 0.0f) {
            lVarF.f9832g = new i6.a(dimension3);
        }
        if (dimension4 >= 0.0f) {
            lVarF.f9833h = new i6.a(dimension4);
        }
        this.O = lVarF.a();
        ColorStateList colorStateListQ = hg.c.q(context2, n3VarObtainTintedStyledAttributes, R$styleable.TextInputLayout_boxBackgroundColor);
        if (colorStateListQ != null) {
            int defaultColor = colorStateListQ.getDefaultColor();
            this.C0 = defaultColor;
            this.f5773a0 = defaultColor;
            if (colorStateListQ.isStateful()) {
                this.D0 = colorStateListQ.getColorForState(new int[]{-16842910}, -1);
                this.E0 = colorStateListQ.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.F0 = colorStateListQ.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.E0 = this.C0;
                ColorStateList colorStateListC = r.g.c(R$color.mtrl_filled_background_color, context2);
                this.D0 = colorStateListC.getColorForState(new int[]{-16842910}, -1);
                this.F0 = colorStateListC.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f5773a0 = 0;
            this.C0 = 0;
            this.D0 = 0;
            this.E0 = 0;
            this.F0 = 0;
        }
        int i22 = R$styleable.TextInputLayout_android_textColorHint;
        if (typedArray.hasValue(i22)) {
            ColorStateList colorStateListA = n3VarObtainTintedStyledAttributes.a(i22);
            this.f5803x0 = colorStateListA;
            this.w0 = colorStateListA;
        }
        int i23 = R$styleable.TextInputLayout_boxStrokeColor;
        ColorStateList colorStateListQ2 = hg.c.q(context2, n3VarObtainTintedStyledAttributes, i23);
        this.A0 = typedArray.getColor(i23, 0);
        this.y0 = r.d.a(context2, R$color.mtrl_textinput_default_box_stroke_color);
        this.G0 = r.d.a(context2, R$color.mtrl_textinput_disabled_color);
        this.f5806z0 = r.d.a(context2, R$color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListQ2 != null) {
            setBoxStrokeColorStateList(colorStateListQ2);
        }
        int i24 = R$styleable.TextInputLayout_boxStrokeErrorColor;
        if (typedArray.hasValue(i24)) {
            setBoxStrokeErrorColor(hg.c.q(context2, n3VarObtainTintedStyledAttributes, i24));
        }
        if (typedArray.getResourceId(i16, -1) != -1) {
            setHintTextAppearance(typedArray.getResourceId(i16, 0));
        }
        int resourceId = typedArray.getResourceId(i14, 0);
        CharSequence text = typedArray.getText(R$styleable.TextInputLayout_errorContentDescription);
        boolean z10 = typedArray.getBoolean(R$styleable.TextInputLayout_errorEnabled, false);
        checkableImageButton.setId(R$id.text_input_error_icon);
        if (hg.c.C(context2)) {
            androidx.core.view.k.h((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        int i25 = R$styleable.TextInputLayout_errorIconTint;
        if (typedArray.hasValue(i25)) {
            this.f5800u0 = hg.c.q(context2, n3VarObtainTintedStyledAttributes, i25);
        }
        int i26 = R$styleable.TextInputLayout_errorIconTintMode;
        if (typedArray.hasValue(i26)) {
            this.v0 = ViewUtils.parseTintMode(typedArray.getInt(i26, -1), null);
        }
        int i27 = R$styleable.TextInputLayout_errorIconDrawable;
        if (typedArray.hasValue(i27)) {
            setErrorIconDrawable(n3VarObtainTintedStyledAttributes.b(i27));
        }
        checkableImageButton.setContentDescription(getResources().getText(R$string.error_icon_content_description));
        WeakHashMap weakHashMap = t0.f1408a;
        e0.s(checkableImageButton, 2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int resourceId2 = typedArray.getResourceId(i15, 0);
        boolean z11 = typedArray.getBoolean(R$styleable.TextInputLayout_helperTextEnabled, false);
        CharSequence text2 = typedArray.getText(R$styleable.TextInputLayout_helperText);
        int resourceId3 = typedArray.getResourceId(R$styleable.TextInputLayout_placeholderTextAppearance, 0);
        CharSequence text3 = typedArray.getText(R$styleable.TextInputLayout_placeholderText);
        int resourceId4 = typedArray.getResourceId(R$styleable.TextInputLayout_suffixTextAppearance, 0);
        CharSequence text4 = typedArray.getText(R$styleable.TextInputLayout_suffixText);
        boolean z12 = typedArray.getBoolean(R$styleable.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(typedArray.getInt(R$styleable.TextInputLayout_counterMaxLength, -1));
        this.f5802w = typedArray.getResourceId(i12, 0);
        this.f5801v = typedArray.getResourceId(i13, 0);
        setBoxBackgroundMode(typedArray.getInt(R$styleable.TextInputLayout_boxBackgroundMode, 0));
        if (hg.c.C(context2)) {
            androidx.core.view.k.h((ViewGroup.MarginLayoutParams) this.f5789k0.getLayoutParams(), 0);
        }
        int resourceId5 = typedArray.getResourceId(R$styleable.TextInputLayout_endIconDrawable, 0);
        this.f5788j0.append(-1, new f(this, resourceId5, 0));
        this.f5788j0.append(0, new f(this, 0, 1));
        this.f5788j0.append(1, new q(this, resourceId5 == 0 ? typedArray.getResourceId(R$styleable.TextInputLayout_passwordToggleDrawable, 0) : resourceId5));
        this.f5788j0.append(2, new e(this, resourceId5));
        this.f5788j0.append(3, new m(this, resourceId5));
        int i28 = R$styleable.TextInputLayout_passwordToggleEnabled;
        if (!typedArray.hasValue(i28)) {
            int i29 = R$styleable.TextInputLayout_endIconTint;
            if (typedArray.hasValue(i29)) {
                this.m0 = hg.c.q(context2, n3VarObtainTintedStyledAttributes, i29);
            }
            int i30 = R$styleable.TextInputLayout_endIconTintMode;
            if (typedArray.hasValue(i30)) {
                this.f5791n0 = ViewUtils.parseTintMode(typedArray.getInt(i30, -1), null);
            }
        }
        int i31 = R$styleable.TextInputLayout_endIconMode;
        if (typedArray.hasValue(i31)) {
            setEndIconMode(typedArray.getInt(i31, 0));
            int i32 = R$styleable.TextInputLayout_endIconContentDescription;
            if (typedArray.hasValue(i32)) {
                setEndIconContentDescription(typedArray.getText(i32));
            }
            setEndIconCheckable(typedArray.getBoolean(R$styleable.TextInputLayout_endIconCheckable, true));
        } else if (typedArray.hasValue(i28)) {
            int i33 = R$styleable.TextInputLayout_passwordToggleTint;
            if (typedArray.hasValue(i33)) {
                this.m0 = hg.c.q(context2, n3VarObtainTintedStyledAttributes, i33);
            }
            int i34 = R$styleable.TextInputLayout_passwordToggleTintMode;
            if (typedArray.hasValue(i34)) {
                this.f5791n0 = ViewUtils.parseTintMode(typedArray.getInt(i34, -1), null);
            }
            setEndIconMode(typedArray.getBoolean(i28, false) ? 1 : 0);
            setEndIconContentDescription(typedArray.getText(R$styleable.TextInputLayout_passwordToggleContentDescription));
        }
        this.H.setId(R$id.textinput_suffix_text);
        this.H.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        h0.f(this.H, 1);
        setErrorContentDescription(text);
        setCounterOverflowTextAppearance(this.f5801v);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f5802w);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        setSuffixTextAppearance(resourceId4);
        int i35 = R$styleable.TextInputLayout_errorTextColor;
        if (typedArray.hasValue(i35)) {
            setErrorTextColor(n3VarObtainTintedStyledAttributes.a(i35));
        }
        int i36 = R$styleable.TextInputLayout_helperTextTextColor;
        if (typedArray.hasValue(i36)) {
            setHelperTextColor(n3VarObtainTintedStyledAttributes.a(i36));
        }
        int i37 = R$styleable.TextInputLayout_hintTextColor;
        if (typedArray.hasValue(i37)) {
            setHintTextColor(n3VarObtainTintedStyledAttributes.a(i37));
        }
        int i38 = R$styleable.TextInputLayout_counterTextColor;
        if (typedArray.hasValue(i38)) {
            setCounterTextColor(n3VarObtainTintedStyledAttributes.a(i38));
        }
        int i39 = R$styleable.TextInputLayout_counterOverflowTextColor;
        if (typedArray.hasValue(i39)) {
            setCounterOverflowTextColor(n3VarObtainTintedStyledAttributes.a(i39));
        }
        int i40 = R$styleable.TextInputLayout_placeholderTextColor;
        if (typedArray.hasValue(i40)) {
            setPlaceholderTextColor(n3VarObtainTintedStyledAttributes.a(i40));
        }
        int i41 = R$styleable.TextInputLayout_suffixTextColor;
        if (typedArray.hasValue(i41)) {
            setSuffixTextColor(n3VarObtainTintedStyledAttributes.a(i41));
        }
        setEnabled(typedArray.getBoolean(R$styleable.TextInputLayout_android_enabled, true));
        n3VarObtainTintedStyledAttributes.g();
        e0.s(this, 2);
        n0.l(this, 1);
        this.d.addView(this.f5789k0);
        this.c.addView(this.H);
        this.c.addView(this.t0);
        this.c.addView(this.d);
        this.f5772a.addView(this.f5774b);
        this.f5772a.addView(this.c);
        addView(this.f5772a);
        setHelperTextEnabled(z11);
        setErrorEnabled(z10);
        setCounterEnabled(z12);
        setHelperText(text2);
        setSuffixText(text4);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.t0;
        checkableImageButton.setImageDrawable(drawable);
        r();
        o9.e.e(this, checkableImageButton, this.f5800u0, this.v0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f5789k0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f5789k0.setImageDrawable(drawable);
    }

    public void setHint(int i9) {
        setHint(i9 != 0 ? getResources().getText(i9) : null);
    }

    public void setStartIconContentDescription(int i9) {
        setStartIconContentDescription(i9 != 0 ? getResources().getText(i9) : null);
    }
}

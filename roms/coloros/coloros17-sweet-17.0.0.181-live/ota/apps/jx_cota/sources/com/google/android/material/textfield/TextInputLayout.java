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
import androidx.appcompat.widget.f0;
import androidx.appcompat.widget.l1;
import androidx.appcompat.widget.l3;
import androidx.customview.view.AbsSavedState;
import androidx.transition.y;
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
import i0.i0;
import i0.o0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {
    public static final int I0 = R$style.Widget_Design_TextInputLayout;
    public CharSequence A;
    public int A0;
    public final AppCompatTextView B;
    public boolean B0;
    public boolean C;
    public final CollapsingTextHelper C0;
    public CharSequence D;
    public boolean D0;
    public boolean E;
    public boolean E0;
    public w6.h F;
    public ValueAnimator F0;
    public w6.h G;
    public boolean G0;
    public w6.h H;
    public boolean H0;
    public w6.m I;
    public boolean J;
    public final int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public final Rect S;
    public final Rect T;
    public final RectF U;
    public Typeface V;
    public ColorDrawable W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f4766a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f4767a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f4768b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final LinkedHashSet f4769b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f4770c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f4771c0;
    public final FrameLayout d;
    public final SparseArray d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EditText f4772e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CheckableImageButton f4773e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f4774f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final LinkedHashSet f4775f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4776g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ColorStateList f4777g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4778h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public PorterDuff.Mode f4779h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4780i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ColorDrawable f4781i0;
    public int j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f4782j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s f4783k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Drawable f4784k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4785l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public View.OnLongClickListener f4786l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4787m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public View.OnLongClickListener f4788m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4789n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final CheckableImageButton f4790n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AppCompatTextView f4791o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public ColorStateList f4792o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4793p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public PorterDuff.Mode f4794p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4795q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public ColorStateList f4796q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f4797r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public ColorStateList f4798r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4799s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f4800s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public AppCompatTextView f4801t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f4802t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f4803u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f4804u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4805v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public ColorStateList f4806v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public androidx.transition.i f4807w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f4808w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.transition.i f4809x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f4810x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f4811y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f4812y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f4813z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f4814z0;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new x();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CharSequence f4815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f4816b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f4817c;
        public CharSequence d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CharSequence f4818e;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
            this.f4815a = (CharSequence) creator.createFromParcel(parcel);
            this.f4816b = parcel.readInt() == 1;
            this.f4817c = (CharSequence) creator.createFromParcel(parcel);
            this.d = (CharSequence) creator.createFromParcel(parcel);
            this.f4818e = (CharSequence) creator.createFromParcel(parcel);
        }

        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f4815a) + " hint=" + ((Object) this.f4817c) + " helperText=" + ((Object) this.d) + " placeholderText=" + ((Object) this.f4818e) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            TextUtils.writeToParcel(this.f4815a, parcel, i7);
            parcel.writeInt(this.f4816b ? 1 : 0);
            TextUtils.writeToParcel(this.f4817c, parcel, i7);
            TextUtils.writeToParcel(this.d, parcel, i7);
            TextUtils.writeToParcel(this.f4818e, parcel, i7);
        }
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    private p getEndIconDelegate() {
        SparseArray sparseArray = this.d0;
        p pVar = (p) sparseArray.get(this.f4771c0);
        return pVar != null ? pVar : (p) sparseArray.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        CheckableImageButton checkableImageButton = this.f4790n0;
        if (checkableImageButton.getVisibility() == 0) {
            return checkableImageButton;
        }
        if (this.f4771c0 == 0 || !g()) {
            return null;
        }
        return this.f4773e0;
    }

    public static void j(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = viewGroup.getChildAt(i7);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                j((ViewGroup) childAt, z10);
            }
        }
    }

    public static void k(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = o0.f6329a;
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z10 = onLongClickListener != null;
        boolean z11 = zHasOnClickListeners || z10;
        checkableImageButton.setFocusable(z11);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z10);
        checkableImageButton.setImportantForAccessibility(z11 ? 1 : 2);
    }

    private void setEditText(EditText editText) {
        if (this.f4772e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.f4771c0 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f4772e = editText;
        int i7 = this.f4776g;
        if (i7 != -1) {
            setMinEms(i7);
        } else {
            setMinWidth(this.f4780i);
        }
        int i10 = this.f4778h;
        if (i10 != -1) {
            setMaxEms(i10);
        } else {
            setMaxWidth(this.j);
        }
        h();
        setTextInputAccessibilityDelegate(new w(this));
        Typeface typeface = this.f4772e.getTypeface();
        CollapsingTextHelper collapsingTextHelper = this.C0;
        collapsingTextHelper.setTypefaces(typeface);
        collapsingTextHelper.setExpandedTextSize(this.f4772e.getTextSize());
        collapsingTextHelper.setExpandedLetterSpacing(this.f4772e.getLetterSpacing());
        int gravity = this.f4772e.getGravity();
        collapsingTextHelper.setCollapsedTextGravity((gravity & (-113)) | 48);
        collapsingTextHelper.setExpandedTextGravity(gravity);
        this.f4772e.addTextChangedListener(new a(1, this));
        if (this.f4796q0 == null) {
            this.f4796q0 = this.f4772e.getHintTextColors();
        }
        if (this.C) {
            if (TextUtils.isEmpty(this.D)) {
                CharSequence hint = this.f4772e.getHint();
                this.f4774f = hint;
                setHint(hint);
                this.f4772e.setHint((CharSequence) null);
            }
            this.E = true;
        }
        if (this.f4791o != null) {
            m(this.f4772e.getText().length());
        }
        p();
        this.f4783k.b();
        this.f4768b.bringToFront();
        this.f4770c.bringToFront();
        this.d.bringToFront();
        this.f4790n0.bringToFront();
        Iterator it = this.f4769b0.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(this);
        }
        w();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        t(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.D)) {
            return;
        }
        this.D = charSequence;
        this.C0.setText(charSequence);
        if (this.B0) {
            return;
        }
        i();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.f4799s == z10) {
            return;
        }
        if (z10) {
            AppCompatTextView appCompatTextView = this.f4801t;
            if (appCompatTextView != null) {
                this.f4766a.addView(appCompatTextView);
                this.f4801t.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.f4801t;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setVisibility(8);
            }
            this.f4801t = null;
        }
        this.f4799s = z10;
    }

    public final void a(float f2) {
        CollapsingTextHelper collapsingTextHelper = this.C0;
        if (collapsingTextHelper.getExpansionFraction() == f2) {
            return;
        }
        if (this.F0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.F0 = valueAnimator;
            valueAnimator.setInterpolator(c6.a.f2693b);
            this.F0.setDuration(167L);
            this.F0.addUpdateListener(new c7.c(4, this));
        }
        this.F0.setFloatValues(collapsingTextHelper.getExpansionFraction(), f2);
        this.F0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i7, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f4766a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        s();
        setEditText((EditText) view);
    }

    public final void b() {
        int i7;
        int i10;
        w6.h hVar = this.F;
        if (hVar == null) {
            return;
        }
        w6.m mVar = hVar.f10065a.f10048a;
        w6.m mVar2 = this.I;
        if (mVar != mVar2) {
            hVar.setShapeAppearanceModel(mVar2);
            if (this.f4771c0 == 3 && this.L == 2) {
                o oVar = (o) this.d0.get(3);
                AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) this.f4772e;
                oVar.getClass();
                if (!o.g(autoCompleteTextView) && oVar.f4857a.getBoxBackgroundMode() == 2 && (autoCompleteTextView.getBackground() instanceof LayerDrawable)) {
                    oVar.e(autoCompleteTextView);
                }
            }
        }
        if (this.L == 2 && (i7 = this.N) > -1 && (i10 = this.Q) != 0) {
            w6.h hVar2 = this.F;
            hVar2.f10065a.j = i7;
            hVar2.invalidateSelf();
            hVar2.q(ColorStateList.valueOf(i10));
        }
        int iC = this.R;
        if (this.L == 1) {
            iC = a0.d.c(this.R, pa.e.j(getContext(), R$attr.colorSurface, 0));
        }
        this.R = iC;
        this.F.l(ColorStateList.valueOf(iC));
        if (this.f4771c0 == 3) {
            this.f4772e.getBackground().invalidateSelf();
        }
        w6.h hVar3 = this.G;
        if (hVar3 != null && this.H != null) {
            if (this.N > -1 && this.Q != 0) {
                hVar3.l(this.f4772e.isFocused() ? ColorStateList.valueOf(this.f4800s0) : ColorStateList.valueOf(this.Q));
                this.H.l(ColorStateList.valueOf(this.Q));
            }
            invalidate();
        }
        invalidate();
    }

    public final int c() {
        float collapsedTextHeight;
        if (!this.C) {
            return 0;
        }
        int i7 = this.L;
        CollapsingTextHelper collapsingTextHelper = this.C0;
        if (i7 == 0) {
            collapsedTextHeight = collapsingTextHelper.getCollapsedTextHeight();
        } else {
            if (i7 != 2) {
                return 0;
            }
            collapsedTextHeight = collapsingTextHelper.getCollapsedTextHeight() / 2.0f;
        }
        return (int) collapsedTextHeight;
    }

    public final boolean d() {
        return this.C && !TextUtils.isEmpty(this.D) && (this.F instanceof i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i7) {
        EditText editText = this.f4772e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i7);
            return;
        }
        if (this.f4774f != null) {
            boolean z10 = this.E;
            this.E = false;
            CharSequence hint = editText.getHint();
            this.f4772e.setHint(this.f4774f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i7);
                return;
            } finally {
                this.f4772e.setHint(hint);
                this.E = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i7);
        onProvideAutofillVirtualStructure(viewStructure, i7);
        FrameLayout frameLayout = this.f4766a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i10 = 0; i10 < frameLayout.getChildCount(); i10++) {
            View childAt = frameLayout.getChildAt(i10);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i10);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i7);
            if (childAt == this.f4772e) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.H0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.H0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        w6.h hVar;
        super.draw(canvas);
        boolean z10 = this.C;
        CollapsingTextHelper collapsingTextHelper = this.C0;
        if (z10) {
            collapsingTextHelper.draw(canvas);
        }
        if (this.H == null || (hVar = this.G) == null) {
            return;
        }
        hVar.draw(canvas);
        if (this.f4772e.isFocused()) {
            Rect bounds = this.H.getBounds();
            Rect bounds2 = this.G.getBounds();
            float expansionFraction = collapsingTextHelper.getExpansionFraction();
            int iCenterX = bounds2.centerX();
            bounds.left = c6.a.c(iCenterX, bounds2.left, expansionFraction);
            bounds.right = c6.a.c(iCenterX, bounds2.right, expansionFraction);
            this.H.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.G0) {
            return;
        }
        this.G0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        CollapsingTextHelper collapsingTextHelper = this.C0;
        boolean state = collapsingTextHelper != null ? collapsingTextHelper.setState(drawableState) : false;
        if (this.f4772e != null) {
            WeakHashMap weakHashMap = o0.f6329a;
            t(isLaidOut() && isEnabled(), false);
        }
        p();
        y();
        if (state) {
            invalidate();
        }
        this.G0 = false;
    }

    public final int e(int i7, boolean z10) {
        int compoundPaddingLeft = this.f4772e.getCompoundPaddingLeft() + i7;
        if (getPrefixText() == null || z10) {
            return compoundPaddingLeft;
        }
        return getPrefixTextView().getPaddingLeft() + (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth());
    }

    public final int f(int i7, boolean z10) {
        int compoundPaddingRight = i7 - this.f4772e.getCompoundPaddingRight();
        return (getPrefixText() == null || !z10) ? compoundPaddingRight : (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight()) + compoundPaddingRight;
    }

    public final boolean g() {
        return this.d.getVisibility() == 0 && this.f4773e0.getVisibility() == 0;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f4772e;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public w6.h getBoxBackground() {
        int i7 = this.L;
        if (i7 == 1 || i7 == 2) {
            return this.F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.R;
    }

    public int getBoxBackgroundMode() {
        return this.L;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.M;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        RectF rectF = this.U;
        return zIsLayoutRtl ? this.I.f10105h.a(rectF) : this.I.f10104g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        RectF rectF = this.U;
        return zIsLayoutRtl ? this.I.f10104g.a(rectF) : this.I.f10105h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        RectF rectF = this.U;
        return zIsLayoutRtl ? this.I.f10102e.a(rectF) : this.I.f10103f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
        RectF rectF = this.U;
        return zIsLayoutRtl ? this.I.f10103f.a(rectF) : this.I.f10102e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f4804u0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f4806v0;
    }

    public int getBoxStrokeWidth() {
        return this.O;
    }

    public int getBoxStrokeWidthFocused() {
        return this.P;
    }

    public int getCounterMaxLength() {
        return this.f4787m;
    }

    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.f4785l && this.f4789n && (appCompatTextView = this.f4791o) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f4811y;
    }

    public ColorStateList getCounterTextColor() {
        return this.f4811y;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f4796q0;
    }

    public EditText getEditText() {
        return this.f4772e;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f4773e0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f4773e0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f4771c0;
    }

    public CheckableImageButton getEndIconView() {
        return this.f4773e0;
    }

    public CharSequence getError() {
        s sVar = this.f4783k;
        if (sVar.f4873k) {
            return sVar.j;
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.f4783k.f4875m;
    }

    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView = this.f4783k.f4874l;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f4790n0.getDrawable();
    }

    public final int getErrorTextCurrentColor() {
        AppCompatTextView appCompatTextView = this.f4783k.f4874l;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHelperText() {
        s sVar = this.f4783k;
        if (sVar.f4879q) {
            return sVar.f4878p;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.f4783k.f4880r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.C) {
            return this.D;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.C0.getCollapsedTextHeight();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.C0.getCurrentCollapsedTextColor();
    }

    public ColorStateList getHintTextColor() {
        return this.f4798r0;
    }

    public int getMaxEms() {
        return this.f4778h;
    }

    public int getMaxWidth() {
        return this.j;
    }

    public int getMinEms() {
        return this.f4776g;
    }

    public int getMinWidth() {
        return this.f4780i;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f4773e0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f4773e0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f4799s) {
            return this.f4797r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f4805v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f4803u;
    }

    public CharSequence getPrefixText() {
        return this.f4768b.f4889c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f4768b.f4888b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f4768b.f4888b;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f4768b.d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f4768b.d.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.A;
    }

    public ColorStateList getSuffixTextColor() {
        return this.B.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.B;
    }

    public Typeface getTypeface() {
        return this.V;
    }

    public final void h() {
        int i7 = this.L;
        if (i7 == 0) {
            this.F = null;
            this.G = null;
            this.H = null;
        } else if (i7 == 1) {
            this.F = new w6.h(this.I);
            this.G = new w6.h();
            this.H = new w6.h();
        } else {
            if (i7 != 2) {
                throw new IllegalArgumentException(okio.a.l(new StringBuilder(), this.L, " is illegal; only @BoxBackgroundMode constants are supported."));
            }
            if (!this.C || (this.F instanceof i)) {
                this.F = new w6.h(this.I);
            } else {
                this.F = new i(this.I);
            }
            this.G = null;
            this.H = null;
        }
        EditText editText = this.f4772e;
        if (editText != null && this.F != null && editText.getBackground() == null && this.L != 0) {
            EditText editText2 = this.f4772e;
            w6.h hVar = this.F;
            WeakHashMap weakHashMap = o0.f6329a;
            editText2.setBackground(hVar);
        }
        y();
        if (this.L == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.M = getResources().getDimensionPixelSize(R$dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (z7.d.l(getContext())) {
                this.M = getResources().getDimensionPixelSize(R$dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f4772e != null && this.L == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText3 = this.f4772e;
                WeakHashMap weakHashMap2 = o0.f6329a;
                editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_top), this.f4772e.getPaddingEnd(), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (z7.d.l(getContext())) {
                EditText editText4 = this.f4772e;
                WeakHashMap weakHashMap3 = o0.f6329a;
                editText4.setPaddingRelative(editText4.getPaddingStart(), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_top), this.f4772e.getPaddingEnd(), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.L != 0) {
            s();
        }
    }

    public final void i() {
        if (d()) {
            int width = this.f4772e.getWidth();
            int gravity = this.f4772e.getGravity();
            CollapsingTextHelper collapsingTextHelper = this.C0;
            RectF rectF = this.U;
            collapsingTextHelper.getCollapsedTextActualBounds(rectF, width, gravity);
            float f2 = rectF.left;
            float f10 = this.K;
            rectF.left = f2 - f10;
            rectF.right += f10;
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.N);
            i iVar = (i) this.F;
            iVar.getClass();
            iVar.u(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    public final void l(AppCompatTextView appCompatTextView, int i7) {
        try {
            appCompatTextView.setTextAppearance(i7);
            if (appCompatTextView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        appCompatTextView.setTextAppearance(R$style.TextAppearance_AppCompat_Caption);
        appCompatTextView.setTextColor(y.b.a(getContext(), R$color.design_error));
    }

    public final void m(int i7) {
        boolean z10 = this.f4789n;
        int i10 = this.f4787m;
        String string = null;
        if (i10 == -1) {
            this.f4791o.setText(String.valueOf(i7));
            this.f4791o.setContentDescription(null);
            this.f4789n = false;
        } else {
            this.f4789n = i7 > i10;
            Context context = getContext();
            this.f4791o.setContentDescription(context.getString(this.f4789n ? R$string.character_counter_overflowed_content_description : R$string.character_counter_content_description, Integer.valueOf(i7), Integer.valueOf(this.f4787m)));
            if (z10 != this.f4789n) {
                n();
            }
            String str = g0.b.f5843b;
            g0.b bVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? g0.b.f5845e : g0.b.d;
            AppCompatTextView appCompatTextView = this.f4791o;
            String string2 = getContext().getString(R$string.character_counter_pattern, Integer.valueOf(i7), Integer.valueOf(this.f4787m));
            if (string2 == null) {
                bVar.getClass();
            } else {
                bVar.getClass();
                g0.g gVar = g0.h.f5853a;
                string = bVar.c(string2).toString();
            }
            appCompatTextView.setText(string);
        }
        if (this.f4772e == null || z10 == this.f4789n) {
            return;
        }
        t(false, false);
        y();
        p();
    }

    public final void n() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.f4791o;
        if (appCompatTextView != null) {
            l(appCompatTextView, this.f4789n ? this.f4793p : this.f4795q);
            if (!this.f4789n && (colorStateList2 = this.f4811y) != null) {
                this.f4791o.setTextColor(colorStateList2);
            }
            if (!this.f4789n || (colorStateList = this.f4813z) == null) {
                return;
            }
            this.f4791o.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public final boolean o() {
        boolean z10;
        if (this.f4772e == null) {
            return false;
        }
        boolean z11 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            u uVar = this.f4768b;
            if (uVar.getMeasuredWidth() > 0) {
                int measuredWidth = uVar.getMeasuredWidth() - this.f4772e.getPaddingLeft();
                if (this.W == null || this.f4767a0 != measuredWidth) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    this.W = colorDrawable;
                    this.f4767a0 = measuredWidth;
                    colorDrawable.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] compoundDrawablesRelative = this.f4772e.getCompoundDrawablesRelative();
                Drawable drawable = compoundDrawablesRelative[0];
                ColorDrawable colorDrawable2 = this.W;
                if (drawable != colorDrawable2) {
                    this.f4772e.setCompoundDrawablesRelative(colorDrawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else if (this.W != null) {
                Drawable[] compoundDrawablesRelative2 = this.f4772e.getCompoundDrawablesRelative();
                this.f4772e.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.W = null;
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.W != null) {
            Drawable[] compoundDrawablesRelative3 = this.f4772e.getCompoundDrawablesRelative();
            this.f4772e.setCompoundDrawablesRelative(null, compoundDrawablesRelative3[1], compoundDrawablesRelative3[2], compoundDrawablesRelative3[3]);
            this.W = null;
            z10 = true;
        } else {
            z10 = false;
        }
        if ((this.f4790n0.getVisibility() == 0 || ((this.f4771c0 != 0 && g()) || this.A != null)) && this.f4770c.getMeasuredWidth() > 0) {
            int measuredWidth2 = this.B.getMeasuredWidth() - this.f4772e.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams()).getMarginStart() + endIconToUpdateDummyDrawable.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative4 = this.f4772e.getCompoundDrawablesRelative();
            ColorDrawable colorDrawable3 = this.f4781i0;
            if (colorDrawable3 != null && this.f4782j0 != measuredWidth2) {
                this.f4782j0 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                this.f4772e.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f4781i0, compoundDrawablesRelative4[3]);
                return true;
            }
            if (colorDrawable3 == null) {
                ColorDrawable colorDrawable4 = new ColorDrawable();
                this.f4781i0 = colorDrawable4;
                this.f4782j0 = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable2 = compoundDrawablesRelative4[2];
            ColorDrawable colorDrawable5 = this.f4781i0;
            if (drawable2 != colorDrawable5) {
                this.f4784k0 = drawable2;
                this.f4772e.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], colorDrawable5, compoundDrawablesRelative4[3]);
                return true;
            }
        } else if (this.f4781i0 != null) {
            Drawable[] compoundDrawablesRelative5 = this.f4772e.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative5[2] == this.f4781i0) {
                this.f4772e.setCompoundDrawablesRelative(compoundDrawablesRelative5[0], compoundDrawablesRelative5[1], this.f4784k0, compoundDrawablesRelative5[3]);
            } else {
                z11 = z10;
            }
            this.f4781i0 = null;
            return z11;
        }
        return z10;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.C0.maybeUpdateFontWeightAdjustment(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        EditText editText = this.f4772e;
        if (editText != null) {
            Rect rect = this.S;
            DescendantOffsetUtils.getDescendantRect(this, editText, rect);
            w6.h hVar = this.G;
            if (hVar != null) {
                int i13 = rect.bottom;
                hVar.setBounds(rect.left, i13 - this.O, rect.right, i13);
            }
            w6.h hVar2 = this.H;
            if (hVar2 != null) {
                int i14 = rect.bottom;
                hVar2.setBounds(rect.left, i14 - this.P, rect.right, i14);
            }
            if (this.C) {
                float textSize = this.f4772e.getTextSize();
                CollapsingTextHelper collapsingTextHelper = this.C0;
                collapsingTextHelper.setExpandedTextSize(textSize);
                int gravity = this.f4772e.getGravity();
                collapsingTextHelper.setCollapsedTextGravity((gravity & (-113)) | 48);
                collapsingTextHelper.setExpandedTextGravity(gravity);
                if (this.f4772e == null) {
                    throw new IllegalStateException();
                }
                boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
                int i15 = rect.bottom;
                Rect rect2 = this.T;
                rect2.bottom = i15;
                int i16 = this.L;
                if (i16 == 1) {
                    rect2.left = e(rect.left, zIsLayoutRtl);
                    rect2.top = rect.top + this.M;
                    rect2.right = f(rect.right, zIsLayoutRtl);
                } else if (i16 != 2) {
                    rect2.left = e(rect.left, zIsLayoutRtl);
                    rect2.top = getPaddingTop();
                    rect2.right = f(rect.right, zIsLayoutRtl);
                } else {
                    rect2.left = this.f4772e.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.f4772e.getPaddingRight();
                }
                collapsingTextHelper.setCollapsedBounds(rect2);
                if (this.f4772e == null) {
                    throw new IllegalStateException();
                }
                float expandedTextHeight = collapsingTextHelper.getExpandedTextHeight();
                rect2.left = this.f4772e.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.L != 1 || this.f4772e.getMinLines() > 1) ? rect.top + this.f4772e.getCompoundPaddingTop() : (int) (rect.centerY() - (expandedTextHeight / 2.0f));
                rect2.right = rect.right - this.f4772e.getCompoundPaddingRight();
                rect2.bottom = (this.L != 1 || this.f4772e.getMinLines() > 1) ? rect.bottom - this.f4772e.getCompoundPaddingBottom() : (int) (rect2.top + expandedTextHeight);
                collapsingTextHelper.setExpandedBounds(rect2);
                collapsingTextHelper.recalculate();
                if (!d() || this.B0) {
                    return;
                }
                i();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        EditText editText;
        int iMax;
        super.onMeasure(i7, i10);
        boolean z10 = false;
        if (this.f4772e != null && this.f4772e.getMeasuredHeight() < (iMax = Math.max(this.f4770c.getMeasuredHeight(), this.f4768b.getMeasuredHeight()))) {
            this.f4772e.setMinimumHeight(iMax);
            z10 = true;
        }
        boolean zO = o();
        if (z10 || zO) {
            this.f4772e.post(new v(this, 1));
        }
        if (this.f4801t != null && (editText = this.f4772e) != null) {
            this.f4801t.setGravity(editText.getGravity());
            this.f4801t.setPadding(this.f4772e.getCompoundPaddingLeft(), this.f4772e.getCompoundPaddingTop(), this.f4772e.getCompoundPaddingRight(), this.f4772e.getCompoundPaddingBottom());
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
        setError(savedState.f4815a);
        if (savedState.f4816b) {
            this.f4773e0.post(new v(this, 0));
        }
        setHint(savedState.f4817c);
        setHelperText(savedState.d);
        setPlaceholderText(savedState.f4818e);
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i7) {
        super.onRtlPropertiesChanged(i7);
        boolean z10 = false;
        boolean z11 = i7 == 1;
        boolean z12 = this.J;
        if (z11 != z12) {
            if (z11 && !z12) {
                z10 = true;
            }
            w6.c cVar = this.I.f10102e;
            RectF rectF = this.U;
            float fA = cVar.a(rectF);
            float fA2 = this.I.f10103f.a(rectF);
            float fA3 = this.I.f10105h.a(rectF);
            float fA4 = this.I.f10104g.a(rectF);
            float f2 = z10 ? fA : fA2;
            if (z10) {
                fA = fA2;
            }
            float f10 = z10 ? fA3 : fA4;
            if (z10) {
                fA3 = fA4;
            }
            boolean zIsLayoutRtl = ViewUtils.isLayoutRtl(this);
            this.J = zIsLayoutRtl;
            float f11 = zIsLayoutRtl ? fA : f2;
            if (!zIsLayoutRtl) {
                f2 = fA;
            }
            float f12 = zIsLayoutRtl ? fA3 : f10;
            if (!zIsLayoutRtl) {
                f10 = fA3;
            }
            w6.h hVar = this.F;
            if (hVar != null && hVar.h() == f11) {
                w6.h hVar2 = this.F;
                if (hVar2.f10065a.f10048a.f10103f.a(hVar2.f()) == f2) {
                    w6.h hVar3 = this.F;
                    if (hVar3.f10065a.f10048a.f10105h.a(hVar3.f()) == f12) {
                        w6.h hVar4 = this.F;
                        if (hVar4.f10065a.f10048a.f10104g.a(hVar4.f()) == f10) {
                            return;
                        }
                    }
                }
            }
            w6.l lVarF = this.I.f();
            lVarF.f10091e = new w6.a(f11);
            lVarF.f10092f = new w6.a(f2);
            lVarF.f10094h = new w6.a(f12);
            lVarF.f10093g = new w6.a(f10);
            this.I = lVarF.a();
            b();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.f4783k.e()) {
            savedState.f4815a = getError();
        }
        savedState.f4816b = this.f4771c0 != 0 && this.f4773e0.isChecked();
        savedState.f4817c = getHint();
        savedState.d = getHelperText();
        savedState.f4818e = getPlaceholderText();
        return savedState;
    }

    public final void p() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        EditText editText = this.f4772e;
        if (editText == null || this.L != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        Rect rect = l1.f787a;
        Drawable drawableMutate = background.mutate();
        s sVar = this.f4783k;
        if (sVar.e()) {
            AppCompatTextView appCompatTextView2 = sVar.f4874l;
            drawableMutate.setColorFilter(f0.c(appCompatTextView2 != null ? appCompatTextView2.getCurrentTextColor() : -1, PorterDuff.Mode.SRC_IN));
        } else if (this.f4789n && (appCompatTextView = this.f4791o) != null) {
            drawableMutate.setColorFilter(f0.c(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.f4772e.refreshDrawableState();
        }
    }

    public final void q() {
        int visibility = this.f4773e0.getVisibility();
        CheckableImageButton checkableImageButton = this.f4790n0;
        this.d.setVisibility((visibility != 0 || checkableImageButton.getVisibility() == 0) ? 8 : 0);
        this.f4770c.setVisibility((g() || checkableImageButton.getVisibility() == 0 || ((this.A == null || this.B0) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    public final void r() {
        int i7;
        if (getErrorIconDrawable() != null) {
            s sVar = this.f4783k;
            if (sVar.f4873k && sVar.e()) {
                i7 = 0;
            } else {
                i7 = 8;
            }
        } else {
            i7 = 8;
        }
        this.f4790n0.setVisibility(i7);
        q();
        w();
        if (this.f4771c0 != 0) {
            return;
        }
        o();
    }

    public final void s() {
        if (this.L != 1) {
            FrameLayout frameLayout = this.f4766a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public void setBoxBackgroundColor(int i7) {
        if (this.R != i7) {
            this.R = i7;
            this.f4808w0 = i7;
            this.f4812y0 = i7;
            this.f4814z0 = i7;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i7) {
        setBoxBackgroundColor(y.b.a(getContext(), i7));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f4808w0 = defaultColor;
        this.R = defaultColor;
        this.f4810x0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f4812y0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f4814z0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i7) {
        if (i7 == this.L) {
            return;
        }
        this.L = i7;
        if (this.f4772e != null) {
            h();
        }
    }

    public void setBoxCollapsedPaddingTop(int i7) {
        this.M = i7;
    }

    public void setBoxStrokeColor(int i7) {
        if (this.f4804u0 != i7) {
            this.f4804u0 = i7;
            y();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f4800s0 = colorStateList.getDefaultColor();
            this.A0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f4802t0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f4804u0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f4804u0 != colorStateList.getDefaultColor()) {
            this.f4804u0 = colorStateList.getDefaultColor();
        }
        y();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f4806v0 != colorStateList) {
            this.f4806v0 = colorStateList;
            y();
        }
    }

    public void setBoxStrokeWidth(int i7) {
        this.O = i7;
        y();
    }

    public void setBoxStrokeWidthFocused(int i7) {
        this.P = i7;
        y();
    }

    public void setBoxStrokeWidthFocusedResource(int i7) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i7));
    }

    public void setBoxStrokeWidthResource(int i7) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i7));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f4785l != z10) {
            s sVar = this.f4783k;
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f4791o = appCompatTextView;
                appCompatTextView.setId(R$id.textinput_counter);
                Typeface typeface = this.V;
                if (typeface != null) {
                    this.f4791o.setTypeface(typeface);
                }
                this.f4791o.setMaxLines(1);
                sVar.a(this.f4791o, 2);
                ((ViewGroup.MarginLayoutParams) this.f4791o.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_counter_margin_start));
                n();
                if (this.f4791o != null) {
                    EditText editText = this.f4772e;
                    m(editText == null ? 0 : editText.getText().length());
                }
            } else {
                sVar.h(this.f4791o, 2);
                this.f4791o = null;
            }
            this.f4785l = z10;
        }
    }

    public void setCounterMaxLength(int i7) {
        if (this.f4787m != i7) {
            if (i7 > 0) {
                this.f4787m = i7;
            } else {
                this.f4787m = -1;
            }
            if (!this.f4785l || this.f4791o == null) {
                return;
            }
            EditText editText = this.f4772e;
            m(editText == null ? 0 : editText.getText().length());
        }
    }

    public void setCounterOverflowTextAppearance(int i7) {
        if (this.f4793p != i7) {
            this.f4793p = i7;
            n();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f4813z != colorStateList) {
            this.f4813z = colorStateList;
            n();
        }
    }

    public void setCounterTextAppearance(int i7) {
        if (this.f4795q != i7) {
            this.f4795q = i7;
            n();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f4811y != colorStateList) {
            this.f4811y = colorStateList;
            n();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f4796q0 = colorStateList;
        this.f4798r0 = colorStateList;
        if (this.f4772e != null) {
            t(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        j(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f4773e0.setActivated(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f4773e0.setCheckable(z10);
    }

    public void setEndIconContentDescription(int i7) {
        setEndIconContentDescription(i7 != 0 ? getResources().getText(i7) : null);
    }

    public void setEndIconDrawable(int i7) {
        setEndIconDrawable(i7 != 0 ? pa.e.n(getContext(), i7) : null);
    }

    public void setEndIconMode(int i7) {
        int i10 = this.f4771c0;
        if (i10 == i7) {
            return;
        }
        this.f4771c0 = i7;
        for (d dVar : this.f4775f0) {
            switch (dVar.f4825a) {
                case 0:
                    EditText editText = getEditText();
                    if (editText != null && i10 == 2) {
                        editText.post(new a8.k(2, dVar, editText));
                        View.OnFocusChangeListener onFocusChangeListener = editText.getOnFocusChangeListener();
                        g gVar = (g) dVar.f4826b;
                        if (onFocusChangeListener == gVar.f4832f) {
                            editText.setOnFocusChangeListener(null);
                        }
                        if (gVar.f4859c.getOnFocusChangeListener() == gVar.f4832f) {
                            gVar.f4859c.setOnFocusChangeListener(null);
                        }
                    }
                    break;
                case 1:
                    AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) getEditText();
                    if (autoCompleteTextView != null && i10 == 3) {
                        autoCompleteTextView.post(new a8.k(4, dVar, autoCompleteTextView));
                        if (autoCompleteTextView.getOnFocusChangeListener() == ((o) dVar.f4826b).f4846f) {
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
                        editText2.post(new a8.k(5, dVar, editText2));
                    }
                    break;
            }
        }
        setEndIconVisible(i7 != 0);
        if (!getEndIconDelegate().b(this.L)) {
            throw new IllegalStateException("The current box background mode " + this.L + " is not supported by the end icon mode " + i7);
        }
        getEndIconDelegate().a();
        com.bumptech.glide.d.d(this, this.f4773e0, this.f4777g0, this.f4779h0);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.f4786l0;
        CheckableImageButton checkableImageButton = this.f4773e0;
        checkableImageButton.setOnClickListener(onClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f4786l0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f4773e0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.f4777g0 != colorStateList) {
            this.f4777g0 = colorStateList;
            com.bumptech.glide.d.d(this, this.f4773e0, colorStateList, this.f4779h0);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f4779h0 != mode) {
            this.f4779h0 = mode;
            com.bumptech.glide.d.d(this, this.f4773e0, this.f4777g0, mode);
        }
    }

    public void setEndIconVisible(boolean z10) {
        if (g() != z10) {
            this.f4773e0.setVisibility(z10 ? 0 : 8);
            q();
            w();
            o();
        }
    }

    public void setError(CharSequence charSequence) {
        s sVar = this.f4783k;
        if (!sVar.f4873k) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            sVar.g();
            return;
        }
        sVar.c();
        sVar.j = charSequence;
        sVar.f4874l.setText(charSequence);
        int i7 = sVar.f4871h;
        if (i7 != 1) {
            sVar.f4872i = 1;
        }
        sVar.j(i7, sVar.f4872i, sVar.i(sVar.f4874l, charSequence));
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        s sVar = this.f4783k;
        sVar.f4875m = charSequence;
        AppCompatTextView appCompatTextView = sVar.f4874l;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z10) {
        s sVar = this.f4783k;
        if (sVar.f4873k == z10) {
            return;
        }
        sVar.c();
        TextInputLayout textInputLayout = sVar.f4866b;
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(sVar.f4865a);
            sVar.f4874l = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_error);
            sVar.f4874l.setTextAlignment(5);
            Typeface typeface = sVar.f4883u;
            if (typeface != null) {
                sVar.f4874l.setTypeface(typeface);
            }
            int i7 = sVar.f4876n;
            sVar.f4876n = i7;
            AppCompatTextView appCompatTextView2 = sVar.f4874l;
            if (appCompatTextView2 != null) {
                textInputLayout.l(appCompatTextView2, i7);
            }
            ColorStateList colorStateList = sVar.f4877o;
            sVar.f4877o = colorStateList;
            AppCompatTextView appCompatTextView3 = sVar.f4874l;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            CharSequence charSequence = sVar.f4875m;
            sVar.f4875m = charSequence;
            AppCompatTextView appCompatTextView4 = sVar.f4874l;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setContentDescription(charSequence);
            }
            sVar.f4874l.setVisibility(4);
            AppCompatTextView appCompatTextView5 = sVar.f4874l;
            WeakHashMap weakHashMap = o0.f6329a;
            appCompatTextView5.setAccessibilityLiveRegion(1);
            sVar.a(sVar.f4874l, 0);
        } else {
            sVar.g();
            sVar.h(sVar.f4874l, 0);
            sVar.f4874l = null;
            textInputLayout.p();
            textInputLayout.y();
        }
        sVar.f4873k = z10;
    }

    public void setErrorIconDrawable(int i7) {
        setErrorIconDrawable(i7 != 0 ? pa.e.n(getContext(), i7) : null);
        com.bumptech.glide.d.q(this, this.f4790n0, this.f4792o0);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.f4788m0;
        CheckableImageButton checkableImageButton = this.f4790n0;
        checkableImageButton.setOnClickListener(onClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f4788m0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f4790n0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        if (this.f4792o0 != colorStateList) {
            this.f4792o0 = colorStateList;
            com.bumptech.glide.d.d(this, this.f4790n0, colorStateList, this.f4794p0);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        if (this.f4794p0 != mode) {
            this.f4794p0 = mode;
            com.bumptech.glide.d.d(this, this.f4790n0, this.f4792o0, mode);
        }
    }

    public void setErrorTextAppearance(int i7) {
        s sVar = this.f4783k;
        sVar.f4876n = i7;
        AppCompatTextView appCompatTextView = sVar.f4874l;
        if (appCompatTextView != null) {
            sVar.f4866b.l(appCompatTextView, i7);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        s sVar = this.f4783k;
        sVar.f4877o = colorStateList;
        AppCompatTextView appCompatTextView = sVar.f4874l;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.D0 != z10) {
            this.D0 = z10;
            t(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        s sVar = this.f4783k;
        if (zIsEmpty) {
            if (sVar.f4879q) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!sVar.f4879q) {
            setHelperTextEnabled(true);
        }
        sVar.c();
        sVar.f4878p = charSequence;
        sVar.f4880r.setText(charSequence);
        int i7 = sVar.f4871h;
        if (i7 != 2) {
            sVar.f4872i = 2;
        }
        sVar.j(i7, sVar.f4872i, sVar.i(sVar.f4880r, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        s sVar = this.f4783k;
        sVar.f4882t = colorStateList;
        AppCompatTextView appCompatTextView = sVar.f4880r;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        s sVar = this.f4783k;
        if (sVar.f4879q == z10) {
            return;
        }
        sVar.c();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(sVar.f4865a);
            sVar.f4880r = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_helper_text);
            sVar.f4880r.setTextAlignment(5);
            Typeface typeface = sVar.f4883u;
            if (typeface != null) {
                sVar.f4880r.setTypeface(typeface);
            }
            sVar.f4880r.setVisibility(4);
            AppCompatTextView appCompatTextView2 = sVar.f4880r;
            WeakHashMap weakHashMap = o0.f6329a;
            appCompatTextView2.setAccessibilityLiveRegion(1);
            int i7 = sVar.f4881s;
            sVar.f4881s = i7;
            AppCompatTextView appCompatTextView3 = sVar.f4880r;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextAppearance(i7);
            }
            ColorStateList colorStateList = sVar.f4882t;
            sVar.f4882t = colorStateList;
            AppCompatTextView appCompatTextView4 = sVar.f4880r;
            if (appCompatTextView4 != null && colorStateList != null) {
                appCompatTextView4.setTextColor(colorStateList);
            }
            sVar.a(sVar.f4880r, 1);
            sVar.f4880r.setAccessibilityDelegate(new r(sVar));
        } else {
            sVar.c();
            int i10 = sVar.f4871h;
            if (i10 == 2) {
                sVar.f4872i = 0;
            }
            sVar.j(i10, sVar.f4872i, sVar.i(sVar.f4880r, ""));
            sVar.h(sVar.f4880r, 1);
            sVar.f4880r = null;
            TextInputLayout textInputLayout = sVar.f4866b;
            textInputLayout.p();
            textInputLayout.y();
        }
        sVar.f4879q = z10;
    }

    public void setHelperTextTextAppearance(int i7) {
        s sVar = this.f4783k;
        sVar.f4881s = i7;
        AppCompatTextView appCompatTextView = sVar.f4880r;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i7);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.E0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.C) {
            this.C = z10;
            if (z10) {
                CharSequence hint = this.f4772e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.D)) {
                        setHint(hint);
                    }
                    this.f4772e.setHint((CharSequence) null);
                }
                this.E = true;
            } else {
                this.E = false;
                if (!TextUtils.isEmpty(this.D) && TextUtils.isEmpty(this.f4772e.getHint())) {
                    this.f4772e.setHint(this.D);
                }
                setHintInternal(null);
            }
            if (this.f4772e != null) {
                s();
            }
        }
    }

    public void setHintTextAppearance(int i7) {
        CollapsingTextHelper collapsingTextHelper = this.C0;
        collapsingTextHelper.setCollapsedTextAppearance(i7);
        this.f4798r0 = collapsingTextHelper.getCollapsedTextColor();
        if (this.f4772e != null) {
            t(false, false);
            s();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f4798r0 != colorStateList) {
            if (this.f4796q0 == null) {
                this.C0.setCollapsedTextColor(colorStateList);
            }
            this.f4798r0 = colorStateList;
            if (this.f4772e != null) {
                t(false, false);
            }
        }
    }

    public void setMaxEms(int i7) {
        this.f4778h = i7;
        EditText editText = this.f4772e;
        if (editText == null || i7 == -1) {
            return;
        }
        editText.setMaxEms(i7);
    }

    public void setMaxWidth(int i7) {
        this.j = i7;
        EditText editText = this.f4772e;
        if (editText == null || i7 == -1) {
            return;
        }
        editText.setMaxWidth(i7);
    }

    public void setMaxWidthResource(int i7) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i7));
    }

    public void setMinEms(int i7) {
        this.f4776g = i7;
        EditText editText = this.f4772e;
        if (editText == null || i7 == -1) {
            return;
        }
        editText.setMinEms(i7);
    }

    public void setMinWidth(int i7) {
        this.f4780i = i7;
        EditText editText = this.f4772e;
        if (editText == null || i7 == -1) {
            return;
        }
        editText.setMinWidth(i7);
    }

    public void setMinWidthResource(int i7) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i7));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i7) {
        setPasswordVisibilityToggleContentDescription(i7 != 0 ? getResources().getText(i7) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i7) {
        setPasswordVisibilityToggleDrawable(i7 != 0 ? pa.e.n(getContext(), i7) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        if (z10 && this.f4771c0 != 1) {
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
        this.f4777g0 = colorStateList;
        com.bumptech.glide.d.d(this, this.f4773e0, colorStateList, this.f4779h0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f4779h0 = mode;
        com.bumptech.glide.d.d(this, this.f4773e0, this.f4777g0, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f4801t == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f4801t = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_placeholder);
            AppCompatTextView appCompatTextView2 = this.f4801t;
            WeakHashMap weakHashMap = o0.f6329a;
            appCompatTextView2.setImportantForAccessibility(2);
            androidx.transition.i iVar = new androidx.transition.i();
            iVar.setDuration(87L);
            LinearInterpolator linearInterpolator = c6.a.f2692a;
            iVar.setInterpolator(linearInterpolator);
            this.f4807w = iVar;
            iVar.setStartDelay(67L);
            androidx.transition.i iVar2 = new androidx.transition.i();
            iVar2.setDuration(87L);
            iVar2.setInterpolator(linearInterpolator);
            this.f4809x = iVar2;
            setPlaceholderTextAppearance(this.f4805v);
            setPlaceholderTextColor(this.f4803u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f4799s) {
                setPlaceholderTextEnabled(true);
            }
            this.f4797r = charSequence;
        }
        EditText editText = this.f4772e;
        u(editText != null ? editText.getText().length() : 0);
    }

    public void setPlaceholderTextAppearance(int i7) {
        this.f4805v = i7;
        AppCompatTextView appCompatTextView = this.f4801t;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i7);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f4803u != colorStateList) {
            this.f4803u = colorStateList;
            AppCompatTextView appCompatTextView = this.f4801t;
            if (appCompatTextView == null || colorStateList == null) {
                return;
            }
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        u uVar = this.f4768b;
        uVar.getClass();
        uVar.f4889c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        uVar.f4888b.setText(charSequence);
        uVar.d();
    }

    public void setPrefixTextAppearance(int i7) {
        this.f4768b.f4888b.setTextAppearance(i7);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f4768b.f4888b.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z10) {
        this.f4768b.d.setCheckable(z10);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f4768b.d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i7) {
        setStartIconDrawable(i7 != 0 ? pa.e.n(getContext(), i7) : null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        u uVar = this.f4768b;
        View.OnLongClickListener onLongClickListener = uVar.f4892g;
        CheckableImageButton checkableImageButton = uVar.d;
        checkableImageButton.setOnClickListener(onClickListener);
        com.bumptech.glide.d.v(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        u uVar = this.f4768b;
        uVar.f4892g = onLongClickListener;
        CheckableImageButton checkableImageButton = uVar.d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        com.bumptech.glide.d.v(checkableImageButton, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        u uVar = this.f4768b;
        if (uVar.f4890e != colorStateList) {
            uVar.f4890e = colorStateList;
            com.bumptech.glide.d.d(uVar.f4887a, uVar.d, colorStateList, uVar.f4891f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        u uVar = this.f4768b;
        if (uVar.f4891f != mode) {
            uVar.f4891f = mode;
            com.bumptech.glide.d.d(uVar.f4887a, uVar.d, uVar.f4890e, mode);
        }
    }

    public void setStartIconVisible(boolean z10) {
        this.f4768b.b(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.A = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.B.setText(charSequence);
        x();
    }

    public void setSuffixTextAppearance(int i7) {
        this.B.setTextAppearance(i7);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.B.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(w wVar) {
        EditText editText = this.f4772e;
        if (editText != null) {
            o0.j(editText, wVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.V) {
            this.V = typeface;
            this.C0.setTypefaces(typeface);
            s sVar = this.f4783k;
            if (typeface != sVar.f4883u) {
                sVar.f4883u = typeface;
                AppCompatTextView appCompatTextView = sVar.f4874l;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = sVar.f4880r;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.f4791o;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    public final void t(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f4772e;
        boolean z12 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f4772e;
        boolean z13 = editText2 != null && editText2.hasFocus();
        s sVar = this.f4783k;
        boolean zE = sVar.e();
        ColorStateList colorStateList2 = this.f4796q0;
        CollapsingTextHelper collapsingTextHelper = this.C0;
        if (colorStateList2 != null) {
            collapsingTextHelper.setCollapsedTextColor(colorStateList2);
            collapsingTextHelper.setExpandedTextColor(this.f4796q0);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f4796q0;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.A0) : this.A0;
            collapsingTextHelper.setCollapsedTextColor(ColorStateList.valueOf(colorForState));
            collapsingTextHelper.setExpandedTextColor(ColorStateList.valueOf(colorForState));
        } else if (zE) {
            AppCompatTextView appCompatTextView2 = sVar.f4874l;
            collapsingTextHelper.setCollapsedTextColor(appCompatTextView2 != null ? appCompatTextView2.getTextColors() : null);
        } else if (this.f4789n && (appCompatTextView = this.f4791o) != null) {
            collapsingTextHelper.setCollapsedTextColor(appCompatTextView.getTextColors());
        } else if (z13 && (colorStateList = this.f4798r0) != null) {
            collapsingTextHelper.setCollapsedTextColor(colorStateList);
        }
        u uVar = this.f4768b;
        if (z12 || !this.D0 || (isEnabled() && z13)) {
            if (z11 || this.B0) {
                ValueAnimator valueAnimator = this.F0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.F0.cancel();
                }
                if (z10 && this.E0) {
                    a(1.0f);
                } else {
                    collapsingTextHelper.setExpansionFraction(1.0f);
                }
                this.B0 = false;
                if (d()) {
                    i();
                }
                EditText editText3 = this.f4772e;
                u(editText3 == null ? 0 : editText3.getText().length());
                uVar.f4893h = false;
                uVar.d();
                x();
                return;
            }
            return;
        }
        if (z11 || !this.B0) {
            ValueAnimator valueAnimator2 = this.F0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.F0.cancel();
            }
            if (z10 && this.E0) {
                a(0.0f);
            } else {
                collapsingTextHelper.setExpansionFraction(0.0f);
            }
            if (d() && !((i) this.F).f4837y.isEmpty() && d()) {
                ((i) this.F).u(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.B0 = true;
            AppCompatTextView appCompatTextView3 = this.f4801t;
            if (appCompatTextView3 != null && this.f4799s) {
                appCompatTextView3.setText((CharSequence) null);
                y.a(this.f4766a, this.f4809x);
                this.f4801t.setVisibility(4);
            }
            uVar.f4893h = true;
            uVar.d();
            x();
        }
    }

    public final void u(int i7) {
        FrameLayout frameLayout = this.f4766a;
        if (i7 != 0 || this.B0) {
            AppCompatTextView appCompatTextView = this.f4801t;
            if (appCompatTextView == null || !this.f4799s) {
                return;
            }
            appCompatTextView.setText((CharSequence) null);
            y.a(frameLayout, this.f4809x);
            this.f4801t.setVisibility(4);
            return;
        }
        if (this.f4801t == null || !this.f4799s || TextUtils.isEmpty(this.f4797r)) {
            return;
        }
        this.f4801t.setText(this.f4797r);
        y.a(frameLayout, this.f4807w);
        this.f4801t.setVisibility(0);
        this.f4801t.bringToFront();
        announceForAccessibility(this.f4797r);
    }

    public final void v(boolean z10, boolean z11) {
        int defaultColor = this.f4806v0.getDefaultColor();
        int colorForState = this.f4806v0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f4806v0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.Q = colorForState2;
        } else if (z11) {
            this.Q = colorForState;
        } else {
            this.Q = defaultColor;
        }
    }

    public final void w() {
        int paddingEnd;
        if (this.f4772e == null) {
            return;
        }
        if (g() || this.f4790n0.getVisibility() == 0) {
            paddingEnd = 0;
        } else {
            EditText editText = this.f4772e;
            WeakHashMap weakHashMap = o0.f6329a;
            paddingEnd = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = this.f4772e.getPaddingTop();
        int paddingBottom = this.f4772e.getPaddingBottom();
        WeakHashMap weakHashMap2 = o0.f6329a;
        this.B.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void x() {
        AppCompatTextView appCompatTextView = this.B;
        int visibility = appCompatTextView.getVisibility();
        int i7 = (this.A == null || this.B0) ? 8 : 0;
        if (visibility != i7) {
            getEndIconDelegate().c(i7 == 0);
        }
        q();
        appCompatTextView.setVisibility(i7);
        o();
    }

    public final void y() {
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        if (this.F == null || this.L == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.f4772e) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f4772e) != null && editText.isHovered())) {
            z10 = true;
        }
        boolean zIsEnabled = isEnabled();
        s sVar = this.f4783k;
        if (!zIsEnabled) {
            this.Q = this.A0;
        } else if (sVar.e()) {
            if (this.f4806v0 != null) {
                v(z11, z10);
            } else {
                AppCompatTextView appCompatTextView2 = sVar.f4874l;
                this.Q = appCompatTextView2 != null ? appCompatTextView2.getCurrentTextColor() : -1;
            }
        } else if (!this.f4789n || (appCompatTextView = this.f4791o) == null) {
            if (z11) {
                this.Q = this.f4804u0;
            } else if (z10) {
                this.Q = this.f4802t0;
            } else {
                this.Q = this.f4800s0;
            }
        } else if (this.f4806v0 != null) {
            v(z11, z10);
        } else {
            this.Q = appCompatTextView.getCurrentTextColor();
        }
        r();
        com.bumptech.glide.d.q(this, this.f4790n0, this.f4792o0);
        u uVar = this.f4768b;
        com.bumptech.glide.d.q(uVar.f4887a, uVar.d, uVar.f4890e);
        ColorStateList colorStateList = this.f4777g0;
        CheckableImageButton checkableImageButton = this.f4773e0;
        com.bumptech.glide.d.q(this, checkableImageButton, colorStateList);
        p endIconDelegate = getEndIconDelegate();
        endIconDelegate.getClass();
        if (endIconDelegate instanceof o) {
            if (!sVar.e() || getEndIconDrawable() == null) {
                com.bumptech.glide.d.d(this, checkableImageButton, this.f4777g0, this.f4779h0);
            } else {
                Drawable drawableMutate = getEndIconDrawable().mutate();
                AppCompatTextView appCompatTextView3 = sVar.f4874l;
                b0.a.g(drawableMutate, appCompatTextView3 != null ? appCompatTextView3.getCurrentTextColor() : -1);
                checkableImageButton.setImageDrawable(drawableMutate);
            }
        }
        if (this.L == 2) {
            int i7 = this.N;
            if (z11 && isEnabled()) {
                this.N = this.P;
            } else {
                this.N = this.O;
            }
            if (this.N != i7 && d() && !this.B0) {
                if (d()) {
                    ((i) this.F).u(0.0f, 0.0f, 0.0f, 0.0f);
                }
                i();
            }
        }
        if (this.L == 1) {
            if (!isEnabled()) {
                this.R = this.f4810x0;
            } else if (z10 && !z11) {
                this.R = this.f4814z0;
            } else if (z11) {
                this.R = this.f4812y0;
            } else {
                this.R = this.f4808w0;
            }
        }
        b();
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.textInputStyle);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f4773e0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f4773e0;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            com.bumptech.glide.d.d(this, checkableImageButton, this.f4777g0, this.f4779h0);
            com.bumptech.glide.d.q(this, checkableImageButton, this.f4777g0);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f4768b.a(drawable);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i7) {
        int i10 = I0;
        super(a7.a.a(context, attributeSet, i7, i10), attributeSet, i7);
        this.f4776g = -1;
        this.f4778h = -1;
        this.f4780i = -1;
        this.j = -1;
        this.f4783k = new s(this);
        this.S = new Rect();
        this.T = new Rect();
        this.U = new RectF();
        this.f4769b0 = new LinkedHashSet();
        this.f4771c0 = 0;
        this.d0 = new SparseArray();
        this.f4775f0 = new LinkedHashSet();
        CollapsingTextHelper collapsingTextHelper = new CollapsingTextHelper(this);
        this.C0 = collapsingTextHelper;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f4766a = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.d = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f4770c = linearLayout;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context2);
        this.B = appCompatTextView;
        linearLayout.setVisibility(8);
        frameLayout2.setVisibility(8);
        appCompatTextView.setVisibility(8);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
        int i11 = R$layout.design_text_input_end_icon;
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflaterFrom.inflate(i11, (ViewGroup) linearLayout, false);
        this.f4790n0 = checkableImageButton;
        this.f4773e0 = (CheckableImageButton) layoutInflaterFrom.inflate(i11, (ViewGroup) frameLayout2, false);
        frameLayout.setAddStatesFromChildren(true);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        LinearInterpolator linearInterpolator = c6.a.f2692a;
        collapsingTextHelper.setTextSizeInterpolator(linearInterpolator);
        collapsingTextHelper.setPositionInterpolator(linearInterpolator);
        collapsingTextHelper.setCollapsedTextGravity(8388659);
        int[] iArr = R$styleable.TextInputLayout;
        int i12 = R$styleable.TextInputLayout_counterTextAppearance;
        int i13 = R$styleable.TextInputLayout_counterOverflowTextAppearance;
        int i14 = R$styleable.TextInputLayout_errorTextAppearance;
        int i15 = R$styleable.TextInputLayout_helperTextTextAppearance;
        int i16 = R$styleable.TextInputLayout_hintTextAppearance;
        l3 l3VarObtainTintedStyledAttributes = ThemeEnforcement.obtainTintedStyledAttributes(context2, attributeSet, iArr, i7, i10, i12, i13, i14, i15, i16);
        this.f4768b = new u(this, l3VarObtainTintedStyledAttributes);
        int i17 = R$styleable.TextInputLayout_hintEnabled;
        TypedArray typedArray = l3VarObtainTintedStyledAttributes.f796b;
        this.C = typedArray.getBoolean(i17, true);
        setHint(typedArray.getText(R$styleable.TextInputLayout_android_hint));
        this.E0 = typedArray.getBoolean(R$styleable.TextInputLayout_hintAnimationEnabled, true);
        this.D0 = typedArray.getBoolean(R$styleable.TextInputLayout_expandedHintEnabled, true);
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
        this.I = w6.m.b(context2, attributeSet, i7, i10).a();
        this.K = context2.getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_box_label_cutout_padding);
        this.M = typedArray.getDimensionPixelOffset(R$styleable.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.O = typedArray.getDimensionPixelSize(R$styleable.TextInputLayout_boxStrokeWidth, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_default));
        this.P = typedArray.getDimensionPixelSize(R$styleable.TextInputLayout_boxStrokeWidthFocused, context2.getResources().getDimensionPixelSize(R$dimen.mtrl_textinput_box_stroke_width_focused));
        this.N = this.O;
        float dimension = typedArray.getDimension(R$styleable.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float dimension2 = typedArray.getDimension(R$styleable.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float dimension3 = typedArray.getDimension(R$styleable.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float dimension4 = typedArray.getDimension(R$styleable.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        w6.l lVarF = this.I.f();
        if (dimension >= 0.0f) {
            lVarF.f10091e = new w6.a(dimension);
        }
        if (dimension2 >= 0.0f) {
            lVarF.f10092f = new w6.a(dimension2);
        }
        if (dimension3 >= 0.0f) {
            lVarF.f10093g = new w6.a(dimension3);
        }
        if (dimension4 >= 0.0f) {
            lVarF.f10094h = new w6.a(dimension4);
        }
        this.I = lVarF.a();
        ColorStateList colorStateListF = z7.d.f(context2, l3VarObtainTintedStyledAttributes, R$styleable.TextInputLayout_boxBackgroundColor);
        if (colorStateListF != null) {
            int defaultColor = colorStateListF.getDefaultColor();
            this.f4808w0 = defaultColor;
            this.R = defaultColor;
            if (colorStateListF.isStateful()) {
                this.f4810x0 = colorStateListF.getColorForState(new int[]{-16842910}, -1);
                this.f4812y0 = colorStateListF.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f4814z0 = colorStateListF.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f4812y0 = this.f4808w0;
                ColorStateList colorStateListQ = x1.d.q(context2, R$color.mtrl_filled_background_color);
                this.f4810x0 = colorStateListQ.getColorForState(new int[]{-16842910}, -1);
                this.f4814z0 = colorStateListQ.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.R = 0;
            this.f4808w0 = 0;
            this.f4810x0 = 0;
            this.f4812y0 = 0;
            this.f4814z0 = 0;
        }
        int i22 = R$styleable.TextInputLayout_android_textColorHint;
        if (typedArray.hasValue(i22)) {
            ColorStateList colorStateListA = l3VarObtainTintedStyledAttributes.a(i22);
            this.f4798r0 = colorStateListA;
            this.f4796q0 = colorStateListA;
        }
        int i23 = R$styleable.TextInputLayout_boxStrokeColor;
        ColorStateList colorStateListF2 = z7.d.f(context2, l3VarObtainTintedStyledAttributes, i23);
        this.f4804u0 = typedArray.getColor(i23, 0);
        this.f4800s0 = y.b.a(context2, R$color.mtrl_textinput_default_box_stroke_color);
        this.A0 = y.b.a(context2, R$color.mtrl_textinput_disabled_color);
        this.f4802t0 = y.b.a(context2, R$color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListF2 != null) {
            setBoxStrokeColorStateList(colorStateListF2);
        }
        int i24 = R$styleable.TextInputLayout_boxStrokeErrorColor;
        if (typedArray.hasValue(i24)) {
            setBoxStrokeErrorColor(z7.d.f(context2, l3VarObtainTintedStyledAttributes, i24));
        }
        if (typedArray.getResourceId(i16, -1) != -1) {
            setHintTextAppearance(typedArray.getResourceId(i16, 0));
        }
        int resourceId = typedArray.getResourceId(i14, 0);
        CharSequence text = typedArray.getText(R$styleable.TextInputLayout_errorContentDescription);
        boolean z10 = typedArray.getBoolean(R$styleable.TextInputLayout_errorEnabled, false);
        checkableImageButton.setId(R$id.text_input_error_icon);
        if (z7.d.l(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        int i25 = R$styleable.TextInputLayout_errorIconTint;
        if (typedArray.hasValue(i25)) {
            this.f4792o0 = z7.d.f(context2, l3VarObtainTintedStyledAttributes, i25);
        }
        int i26 = R$styleable.TextInputLayout_errorIconTintMode;
        if (typedArray.hasValue(i26)) {
            this.f4794p0 = ViewUtils.parseTintMode(typedArray.getInt(i26, -1), null);
        }
        int i27 = R$styleable.TextInputLayout_errorIconDrawable;
        if (typedArray.hasValue(i27)) {
            setErrorIconDrawable(l3VarObtainTintedStyledAttributes.b(i27));
        }
        checkableImageButton.setContentDescription(getResources().getText(R$string.error_icon_content_description));
        WeakHashMap weakHashMap = o0.f6329a;
        checkableImageButton.setImportantForAccessibility(2);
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
        this.f4795q = typedArray.getResourceId(i12, 0);
        this.f4793p = typedArray.getResourceId(i13, 0);
        setBoxBackgroundMode(typedArray.getInt(R$styleable.TextInputLayout_boxBackgroundMode, 0));
        if (z7.d.l(context2)) {
            ((ViewGroup.MarginLayoutParams) this.f4773e0.getLayoutParams()).setMarginStart(0);
        }
        int resourceId5 = typedArray.getResourceId(R$styleable.TextInputLayout_endIconDrawable, 0);
        this.d0.append(-1, new h(this, resourceId5, 0));
        this.d0.append(0, new h(this, 0, 1));
        this.d0.append(1, new t(this, resourceId5 == 0 ? typedArray.getResourceId(R$styleable.TextInputLayout_passwordToggleDrawable, 0) : resourceId5));
        this.d0.append(2, new g(this, resourceId5));
        this.d0.append(3, new o(this, resourceId5));
        int i28 = R$styleable.TextInputLayout_passwordToggleEnabled;
        if (!typedArray.hasValue(i28)) {
            int i29 = R$styleable.TextInputLayout_endIconTint;
            if (typedArray.hasValue(i29)) {
                this.f4777g0 = z7.d.f(context2, l3VarObtainTintedStyledAttributes, i29);
            }
            int i30 = R$styleable.TextInputLayout_endIconTintMode;
            if (typedArray.hasValue(i30)) {
                this.f4779h0 = ViewUtils.parseTintMode(typedArray.getInt(i30, -1), null);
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
                this.f4777g0 = z7.d.f(context2, l3VarObtainTintedStyledAttributes, i33);
            }
            int i34 = R$styleable.TextInputLayout_passwordToggleTintMode;
            if (typedArray.hasValue(i34)) {
                this.f4779h0 = ViewUtils.parseTintMode(typedArray.getInt(i34, -1), null);
            }
            setEndIconMode(typedArray.getBoolean(i28, false) ? 1 : 0);
            setEndIconContentDescription(typedArray.getText(R$styleable.TextInputLayout_passwordToggleContentDescription));
        }
        this.B.setId(R$id.textinput_suffix_text);
        this.B.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        this.B.setAccessibilityLiveRegion(1);
        setErrorContentDescription(text);
        setCounterOverflowTextAppearance(this.f4793p);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f4795q);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        setSuffixTextAppearance(resourceId4);
        int i35 = R$styleable.TextInputLayout_errorTextColor;
        if (typedArray.hasValue(i35)) {
            setErrorTextColor(l3VarObtainTintedStyledAttributes.a(i35));
        }
        int i36 = R$styleable.TextInputLayout_helperTextTextColor;
        if (typedArray.hasValue(i36)) {
            setHelperTextColor(l3VarObtainTintedStyledAttributes.a(i36));
        }
        int i37 = R$styleable.TextInputLayout_hintTextColor;
        if (typedArray.hasValue(i37)) {
            setHintTextColor(l3VarObtainTintedStyledAttributes.a(i37));
        }
        int i38 = R$styleable.TextInputLayout_counterTextColor;
        if (typedArray.hasValue(i38)) {
            setCounterTextColor(l3VarObtainTintedStyledAttributes.a(i38));
        }
        int i39 = R$styleable.TextInputLayout_counterOverflowTextColor;
        if (typedArray.hasValue(i39)) {
            setCounterOverflowTextColor(l3VarObtainTintedStyledAttributes.a(i39));
        }
        int i40 = R$styleable.TextInputLayout_placeholderTextColor;
        if (typedArray.hasValue(i40)) {
            setPlaceholderTextColor(l3VarObtainTintedStyledAttributes.a(i40));
        }
        int i41 = R$styleable.TextInputLayout_suffixTextColor;
        if (typedArray.hasValue(i41)) {
            setSuffixTextColor(l3VarObtainTintedStyledAttributes.a(i41));
        }
        setEnabled(typedArray.getBoolean(R$styleable.TextInputLayout_android_enabled, true));
        l3VarObtainTintedStyledAttributes.g();
        setImportantForAccessibility(2);
        i0.m(this, 1);
        this.d.addView(this.f4773e0);
        this.f4770c.addView(this.B);
        this.f4770c.addView(this.f4790n0);
        this.f4770c.addView(this.d);
        this.f4766a.addView(this.f4768b);
        this.f4766a.addView(this.f4770c);
        addView(this.f4766a);
        setHelperTextEnabled(z11);
        setErrorEnabled(z10);
        setCounterEnabled(z12);
        setHelperText(text2);
        setSuffixText(text4);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f4790n0;
        checkableImageButton.setImageDrawable(drawable);
        r();
        com.bumptech.glide.d.d(this, checkableImageButton, this.f4792o0, this.f4794p0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f4773e0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f4773e0.setImageDrawable(drawable);
    }

    public void setHint(int i7) {
        setHint(i7 != 0 ? getResources().getText(i7) : null);
    }

    public void setStartIconContentDescription(int i7) {
        setStartIconContentDescription(i7 != 0 ? getResources().getText(i7) : null);
    }
}

package com.oplus.systemui.plugins.r8;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class P1 extends Spinner {
    public static final int[] j = {R.attr.spinnerMode};
    public final U0 b;
    public final Context c;
    public final C1 d;
    public SpinnerAdapter e;
    public final boolean f;
    public final O1 g;
    public int h;
    public final Rect i;

    /* JADX WARN: Code duplicated, block: B:26:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
    public P1(Context context, AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, com.oplus.systemui.plugins.R.attr.spinnerStyle);
        this.i = new Rect();
        AbstractC0689xn.a(getContext(), this);
        int[] iArr = AbstractC0239hj.v;
        C0222h2 c0222h2L = C0222h2.l(context, attributeSet, iArr, com.oplus.systemui.plugins.R.attr.spinnerStyle);
        this.b = new U0(this);
        TypedArray typedArray = (TypedArray) c0222h2L.b;
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            this.c = new X7(context, resourceId);
        } else {
            this.c = context;
        }
        int i = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j, com.oplus.systemui.plugins.R.attr.spinnerStyle, 0);
            try {
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e) {
                    e = e;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i != 0) {
                        H1 h1 = new H1(this);
                        this.g = h1;
                        h1.d = typedArray.getString(2);
                    } else if (i == 1) {
                        L1 l1 = new L1(this, this.c, attributeSet);
                        C0222h2 c0222h2L2 = C0222h2.l(this.c, attributeSet, iArr, com.oplus.systemui.plugins.R.attr.spinnerStyle);
                        this.h = ((TypedArray) c0222h2L2.b).getLayoutDimension(3, -2);
                        l1.h(c0222h2L2.g(1));
                        l1.A = typedArray.getString(2);
                        c0222h2L2.n();
                        this.g = l1;
                        this.d = new C1(this, this, l1);
                    }
                    textArray = typedArray.getTextArray(0);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(com.oplus.systemui.plugins.R.layout.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    c0222h2L.n();
                    this.f = true;
                    spinnerAdapter = this.e;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.e = null;
                    }
                    this.b.d(attributeSet, com.oplus.systemui.plugins.R.attr.spinnerStyle);
                }
            } catch (Throwable th) {
                th = th;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray2 != null) {
                typedArray2.recycle();
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i != 0) {
            H1 h2 = new H1(this);
            this.g = h2;
            h2.d = typedArray.getString(2);
        } else if (i == 1) {
            L1 l2 = new L1(this, this.c, attributeSet);
            C0222h2 c0222h2L3 = C0222h2.l(this.c, attributeSet, iArr, com.oplus.systemui.plugins.R.attr.spinnerStyle);
            this.h = ((TypedArray) c0222h2L3.b).getLayoutDimension(3, -2);
            l2.h(c0222h2L3.g(1));
            l2.A = typedArray.getString(2);
            c0222h2L3.n();
            this.g = l2;
            this.d = new C1(this, this, l2);
        }
        textArray = typedArray.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(com.oplus.systemui.plugins.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        c0222h2L.n();
        this.f = true;
        spinnerAdapter = this.e;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.e = null;
        }
        this.b.d(attributeSet, com.oplus.systemui.plugins.R.attr.spinnerStyle);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.i;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        U0 u0 = this.b;
        if (u0 != null) {
            u0.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        O1 o1 = this.g;
        return o1 != null ? o1.c() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        O1 o1 = this.g;
        return o1 != null ? o1.m() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.g != null ? this.h : super.getDropDownWidth();
    }

    public final O1 getInternalPopup() {
        return this.g;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        O1 o1 = this.g;
        return o1 != null ? o1.e() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.c;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        O1 o1 = this.g;
        return o1 != null ? o1.p() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        U0 u0 = this.b;
        if (u0 != null) {
            return u0.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        U0 u0 = this.b;
        if (u0 != null) {
            return u0.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        O1 o1 = this.g;
        if (o1 == null || !o1.b()) {
            return;
        }
        o1.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.g == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        N1 n1 = (N1) parcelable;
        super.onRestoreInstanceState(n1.getSuperState());
        if (!n1.a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new D1(0, this));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        N1 n1 = new N1(super.onSaveInstanceState());
        O1 o1 = this.g;
        n1.a = o1 != null && o1.b();
        return n1;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C1 c1 = this.d;
        if (c1 == null || !c1.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        O1 o1 = this.g;
        if (o1 == null) {
            return super.performClick();
        }
        if (o1.b()) {
            return true;
        }
        this.g.l(F1.b(this), F1.a(this));
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        U0 u0 = this.b;
        if (u0 != null) {
            u0.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        U0 u0 = this.b;
        if (u0 != null) {
            u0.f(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        O1 o1 = this.g;
        if (o1 == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            o1.j(i);
            o1.k(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        O1 o1 = this.g;
        if (o1 != null) {
            o1.i(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.g != null) {
            this.h = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        O1 o1 = this.g;
        if (o1 != null) {
            o1.h(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(fr.u(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        O1 o1 = this.g;
        if (o1 != null) {
            o1.g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        U0 u0 = this.b;
        if (u0 != null) {
            u0.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        U0 u0 = this.b;
        if (u0 != null) {
            u0.i(mode);
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f) {
            this.e = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        O1 o1 = this.g;
        if (o1 != null) {
            Context context = this.c;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            I1 i1 = new I1();
            i1.b = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                i1.c = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                G1.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            o1.q(i1);
        }
    }
}

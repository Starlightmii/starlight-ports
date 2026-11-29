package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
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
import androidx.appcompat.R$attr;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatSpinner extends Spinner {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f614i = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f616b;
    public final k0 c;
    public SpinnerAdapter d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u0 f618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f620h;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new t0();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f621a;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeByte(this.f621a ? (byte) 1 : (byte) 0);
        }
    }

    public AppCompatSpinner(Context context) {
        this(context, null);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i9 = 0;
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
            if (itemViewType != i9) {
                view = null;
                i9 = itemViewType;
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
        Rect rect = this.f620h;
        drawable.getPadding(rect);
        return iMax2 + rect.left + rect.right;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        a0 a0Var = this.f615a;
        if (a0Var != null) {
            a0Var.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        u0 u0Var = this.f618f;
        return u0Var != null ? u0Var.a() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        u0 u0Var = this.f618f;
        return u0Var != null ? u0Var.i() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f618f != null ? this.f619g : super.getDropDownWidth();
    }

    public final u0 getInternalPopup() {
        return this.f618f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        u0 u0Var = this.f618f;
        return u0Var != null ? u0Var.b() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f616b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        u0 u0Var = this.f618f;
        return u0Var != null ? u0Var.j() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        a0 a0Var = this.f615a;
        if (a0Var != null) {
            return a0Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        a0 a0Var = this.f615a;
        if (a0Var != null) {
            return a0Var.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u0 u0Var = this.f618f;
        if (u0Var == null || !u0Var.isShowing()) {
            return;
        }
        u0Var.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (this.f618f == null || View.MeasureSpec.getMode(i9) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i9)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.f621a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new w(this, 1));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        u0 u0Var = this.f618f;
        savedState.f621a = u0Var != null && u0Var.isShowing();
        return savedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        k0 k0Var = this.c;
        if (k0Var == null || !k0Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        u0 u0Var = this.f618f;
        if (u0Var == null) {
            return super.performClick();
        }
        if (u0Var.isShowing()) {
            return true;
        }
        this.f618f.h(m0.b(this), m0.a(this));
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        a0 a0Var = this.f615a;
        if (a0Var != null) {
            a0Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        a0 a0Var = this.f615a;
        if (a0Var != null) {
            a0Var.f(i9);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i9) {
        u0 u0Var = this.f618f;
        if (u0Var == null) {
            super.setDropDownHorizontalOffset(i9);
        } else {
            u0Var.f(i9);
            u0Var.g(i9);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i9) {
        u0 u0Var = this.f618f;
        if (u0Var != null) {
            u0Var.e(i9);
        } else {
            super.setDropDownVerticalOffset(i9);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i9) {
        if (this.f618f != null) {
            this.f619g = i9;
        } else {
            super.setDropDownWidth(i9);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        u0 u0Var = this.f618f;
        if (u0Var != null) {
            u0Var.d(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i9) {
        setPopupBackgroundDrawable(hg.c.s(getPopupContext(), i9));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        u0 u0Var = this.f618f;
        if (u0Var != null) {
            u0Var.c(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        a0 a0Var = this.f615a;
        if (a0Var != null) {
            a0Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        a0 a0Var = this.f615a;
        if (a0Var != null) {
            a0Var.i(mode);
        }
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.spinnerStyle);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f617e) {
            this.d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        u0 u0Var = this.f618f;
        if (u0Var != null) {
            Context context = this.f616b;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            p0 p0Var = new p0();
            p0Var.f840a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                p0Var.f841b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                n0.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            u0Var.k(p0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00da  */
    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i9) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i9);
        this.f620h = new Rect();
        j3.a(getContext(), this);
        n3 n3VarF = n3.f(context, attributeSet, R$styleable.Spinner, i9, 0);
        this.f615a = new a0(this);
        int i10 = R$styleable.Spinner_popupTheme;
        TypedArray typedArray = n3VarF.f820b;
        int resourceId = typedArray.getResourceId(i10, 0);
        if (resourceId != 0) {
            this.f616b = new g.d(context, resourceId);
        } else {
            this.f616b = context;
        }
        int i11 = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f614i, i9, 0);
            try {
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e3) {
                    e = e3;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i11 != 0) {
                        o0 o0Var = new o0(this);
                        this.f618f = o0Var;
                        o0Var.c = typedArray.getString(R$styleable.Spinner_android_prompt);
                    } else if (i11 == 1) {
                        s0 s0Var = new s0(this, this.f616b, attributeSet, i9);
                        n3 n3VarF2 = n3.f(this.f616b, attributeSet, R$styleable.Spinner, i9, 0);
                        this.f619g = n3VarF2.f820b.getLayoutDimension(R$styleable.Spinner_android_dropDownWidth, -2);
                        s0Var.d(n3VarF2.b(R$styleable.Spinner_android_popupBackground));
                        s0Var.F = typedArray.getString(R$styleable.Spinner_android_prompt);
                        n3VarF2.g();
                        this.f618f = s0Var;
                        this.c = new k0(this, this, s0Var);
                    }
                    textArray = typedArray.getTextArray(R$styleable.Spinner_android_entries);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(R$layout.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    n3VarF.g();
                    this.f617e = true;
                    spinnerAdapter = this.d;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.d = null;
                    }
                    this.f615a.d(attributeSet, i9);
                }
            } catch (Throwable th) {
                th = th;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray2 != null) {
                typedArray2.recycle();
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i11 != 0) {
            o0 o0Var2 = new o0(this);
            this.f618f = o0Var2;
            o0Var2.c = typedArray.getString(R$styleable.Spinner_android_prompt);
        } else if (i11 == 1) {
            s0 s0Var2 = new s0(this, this.f616b, attributeSet, i9);
            n3 n3VarF3 = n3.f(this.f616b, attributeSet, R$styleable.Spinner, i9, 0);
            this.f619g = n3VarF3.f820b.getLayoutDimension(R$styleable.Spinner_android_dropDownWidth, -2);
            s0Var2.d(n3VarF3.b(R$styleable.Spinner_android_popupBackground));
            s0Var2.F = typedArray.getString(R$styleable.Spinner_android_prompt);
            n3VarF3.g();
            this.f618f = s0Var2;
            this.c = new k0(this, this, s0Var2);
        }
        textArray = typedArray.getTextArray(R$styleable.Spinner_android_entries);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(R$layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        n3VarF.g();
        this.f617e = true;
        spinnerAdapter = this.d;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.d = null;
        }
        this.f615a.d(attributeSet, i9);
    }
}

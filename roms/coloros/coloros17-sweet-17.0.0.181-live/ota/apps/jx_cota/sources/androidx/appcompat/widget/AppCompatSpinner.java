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
    public static final int[] f549i = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m0 f552c;
    public SpinnerAdapter d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u0 f554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f556h;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new t0();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f557a;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeByte(this.f557a ? (byte) 1 : (byte) 0);
        }
    }

    public AppCompatSpinner(Context context) {
        this(context, null);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i7 = 0;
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
            if (itemViewType != i7) {
                view = null;
                i7 = itemViewType;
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
        Rect rect = this.f556h;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        c0 c0Var = this.f550a;
        if (c0Var != null) {
            c0Var.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        u0 u0Var = this.f554f;
        return u0Var != null ? u0Var.a() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        u0 u0Var = this.f554f;
        return u0Var != null ? u0Var.i() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f554f != null ? this.f555g : super.getDropDownWidth();
    }

    public final u0 getInternalPopup() {
        return this.f554f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        u0 u0Var = this.f554f;
        return u0Var != null ? u0Var.b() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f551b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        u0 u0Var = this.f554f;
        return u0Var != null ? u0Var.j() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        c0 c0Var = this.f550a;
        if (c0Var != null) {
            return c0Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        c0 c0Var = this.f550a;
        if (c0Var != null) {
            return c0Var.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u0 u0Var = this.f554f;
        if (u0Var == null || !u0Var.isShowing()) {
            return;
        }
        u0Var.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        if (this.f554f == null || View.MeasureSpec.getMode(i7) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i7)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.f557a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new y(1, this));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        u0 u0Var = this.f554f;
        savedState.f557a = u0Var != null && u0Var.isShowing();
        return savedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        m0 m0Var = this.f552c;
        if (m0Var == null || !m0Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        u0 u0Var = this.f554f;
        if (u0Var == null) {
            return super.performClick();
        }
        if (u0Var.isShowing()) {
            return true;
        }
        this.f554f.h(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        c0 c0Var = this.f550a;
        if (c0Var != null) {
            c0Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        c0 c0Var = this.f550a;
        if (c0Var != null) {
            c0Var.f(i7);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i7) {
        u0 u0Var = this.f554f;
        if (u0Var == null) {
            super.setDropDownHorizontalOffset(i7);
        } else {
            u0Var.f(i7);
            u0Var.g(i7);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i7) {
        u0 u0Var = this.f554f;
        if (u0Var != null) {
            u0Var.e(i7);
        } else {
            super.setDropDownVerticalOffset(i7);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i7) {
        if (this.f554f != null) {
            this.f555g = i7;
        } else {
            super.setDropDownWidth(i7);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        u0 u0Var = this.f554f;
        if (u0Var != null) {
            u0Var.d(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i7) {
        setPopupBackgroundDrawable(pa.e.n(getPopupContext(), i7));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        u0 u0Var = this.f554f;
        if (u0Var != null) {
            u0Var.c(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        c0 c0Var = this.f550a;
        if (c0Var != null) {
            c0Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        c0 c0Var = this.f550a;
        if (c0Var != null) {
            c0Var.i(mode);
        }
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.spinnerStyle);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f553e) {
            this.d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        u0 u0Var = this.f554f;
        if (u0Var != null) {
            Context context = this.f551b;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            p0 p0Var = new p0();
            p0Var.f817a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                p0Var.f818b = (ListAdapter) spinnerAdapter;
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
    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i7) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i7);
        this.f556h = new Rect();
        h3.a(getContext(), this);
        l3 l3VarF = l3.f(context, attributeSet, R$styleable.Spinner, i7, 0);
        this.f550a = new c0(this);
        int i10 = R$styleable.Spinner_popupTheme;
        TypedArray typedArray = l3VarF.f796b;
        int resourceId = typedArray.getResourceId(i10, 0);
        if (resourceId != 0) {
            this.f551b = new g.d(context, resourceId);
        } else {
            this.f551b = context;
        }
        int i11 = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f549i, i7, 0);
            try {
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e10) {
                    e = e10;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i11 != 0) {
                        o0 o0Var = new o0(this);
                        this.f554f = o0Var;
                        o0Var.f812c = typedArray.getString(R$styleable.Spinner_android_prompt);
                    } else if (i11 == 1) {
                        s0 s0Var = new s0(this, this.f551b, attributeSet, i7);
                        l3 l3VarF2 = l3.f(this.f551b, attributeSet, R$styleable.Spinner, i7, 0);
                        this.f555g = l3VarF2.f796b.getLayoutDimension(R$styleable.Spinner_android_dropDownWidth, -2);
                        s0Var.d(l3VarF2.b(R$styleable.Spinner_android_popupBackground));
                        s0Var.f858z = typedArray.getString(R$styleable.Spinner_android_prompt);
                        l3VarF2.g();
                        this.f554f = s0Var;
                        this.f552c = new m0(this, this, s0Var);
                    }
                    textArray = typedArray.getTextArray(R$styleable.Spinner_android_entries);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(R$layout.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    l3VarF.g();
                    this.f553e = true;
                    spinnerAdapter = this.d;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.d = null;
                    }
                    this.f550a.d(attributeSet, i7);
                }
            } catch (Throwable th) {
                th = th;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception e11) {
            e = e11;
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
            this.f554f = o0Var2;
            o0Var2.f812c = typedArray.getString(R$styleable.Spinner_android_prompt);
        } else if (i11 == 1) {
            s0 s0Var2 = new s0(this, this.f551b, attributeSet, i7);
            l3 l3VarF3 = l3.f(this.f551b, attributeSet, R$styleable.Spinner, i7, 0);
            this.f555g = l3VarF3.f796b.getLayoutDimension(R$styleable.Spinner_android_dropDownWidth, -2);
            s0Var2.d(l3VarF3.b(R$styleable.Spinner_android_popupBackground));
            s0Var2.f858z = typedArray.getString(R$styleable.Spinner_android_prompt);
            l3VarF3.g();
            this.f554f = s0Var2;
            this.f552c = new m0(this, this, s0Var2);
        }
        textArray = typedArray.getTextArray(R$styleable.Spinner_android_entries);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(R$layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        l3VarF.g();
        this.f553e = true;
        spinnerAdapter = this.d;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.d = null;
        }
        this.f550a.d(attributeSet, i7);
    }
}

package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.preference.Preference;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.preference.c0;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.edittext.COUIScrolledEditText;
import com.support.input.R$attr;
import com.support.input.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIInputPreference extends COUIPreference {
    public final COUIEditText w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final COUICardListItemInputView f4190x0;
    public CharSequence y0;

    public static class COUICardListItemInputView extends COUIInputView {
        public boolean K;

        public COUICardListItemInputView(Context context) {
            this(context, null);
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public int getEdittextPaddingBottom() {
            return !TextUtils.isEmpty(this.f3586i) ? getResources().getDimensionPixelSize(R$dimen.coui_input_edit_error_text_has_title_padding_bottom) : (int) getResources().getDimension(R$dimen.coui_input_edit_text_no_title_padding_bottom_inPreference);
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public int getEdittextPaddingTop() {
            return !TextUtils.isEmpty(this.f3586i) ? getResources().getDimensionPixelSize(R$dimen.coui_input_edit_text_has_title_padding_top) : (int) getResources().getDimension(R$dimen.coui_input_edit_text_no_title_padding_top_inPreference);
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public final COUIEditText n(Context context, AttributeSet attributeSet) {
            context.getTheme().applyStyle(R$style.COUIInputPreferenceTheme, true);
            COUIScrolledEditText cOUIScrolledEditText = new COUIScrolledEditText(context, attributeSet, R$attr.couiInputPreferenceEditTextStyle);
            cOUIScrolledEditText.setTextDirection(5);
            cOUIScrolledEditText.setShowDeleteIcon(false);
            cOUIScrolledEditText.setVerticalScrollBarEnabled(false);
            return cOUIScrolledEditText;
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public final boolean o() {
            return true;
        }

        public void setJustShowFocusLine(boolean z10) {
            if (this.K != z10) {
                this.K = z10;
                COUIEditText cOUIEditText = this.f3583f;
                if (cOUIEditText != null) {
                    cOUIEditText.setJustShowFocusLine(z10);
                }
            }
        }

        public COUICardListItemInputView(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        public COUICardListItemInputView(Context context, AttributeSet attributeSet, int i9) {
            super(context, attributeSet, i9);
            this.K = false;
        }
    }

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new j();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4191a;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeString(this.f4191a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIInputPreference(Context context, AttributeSet attributeSet) {
        int i9 = com.support.preference.R$attr.couiInputPreferenceStyle;
        int i10 = R$style.Preference_COUI_COUIInputPreference;
        super(context, attributeSet, i9, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInputPreference, i9, i10);
        this.y0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIInputPreference_couiContent);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputPreference_couiJustShowFocusLine, true);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, androidx.preference.R$styleable.Preference, i9, i10);
        CharSequence text = typedArrayObtainStyledAttributes2.getText(androidx.preference.R$styleable.Preference_android_title);
        typedArrayObtainStyledAttributes2.recycle();
        COUICardListItemInputView cOUICardListItemInputView = new COUICardListItemInputView(context, attributeSet);
        this.f4190x0 = cOUICardListItemInputView;
        cOUICardListItemInputView.setId(R.id.input);
        cOUICardListItemInputView.setTitle(text);
        this.w0 = cOUICardListItemInputView.getEditText();
        cOUICardListItemInputView.setJustShowFocusLine(z10);
    }

    @Override // androidx.preference.Preference
    public final boolean D() {
        return TextUtils.isEmpty(this.y0) || super.D();
    }

    public final void H(String str) {
        COUIEditText cOUIEditText = this.w0;
        if (cOUIEditText != null) {
            cOUIEditText.setCouiEditTexttNoEllipsisText(str);
            this.y0 = str;
            return;
        }
        if (!TextUtils.equals(this.y0, str)) {
            n();
        }
        boolean zD = D();
        this.y0 = str;
        if (str != null) {
            B(str.toString());
        }
        boolean zD2 = D();
        if (zD2 != zD) {
            o(zD2);
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.recyclerview.widget.j
    public final boolean d() {
        if (this.w0.f3574u0.f124l) {
            return false;
        }
        return super.d();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0134  */
    /* JADX WARN: Code duplicated, block: B:47:0x014b  */
    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void r(c0 c0Var) {
        TypedArray typedArrayObtainStyledAttributes;
        ViewParent parent;
        int iC;
        Drawable drawable;
        super.r(c0Var);
        View view = c0Var.itemView;
        if (view instanceof COUICardListSelectedItemLayout) {
            ((COUICardListSelectedItemLayout) view).c = true;
        }
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R$id.edittext_container);
        COUICardListItemInputView cOUICardListItemInputView = this.f4190x0;
        if (viewGroup != null && !cOUICardListItemInputView.equals((COUICardListItemInputView) viewGroup.findViewById(R.id.input))) {
            COUIEditText editText = cOUICardListItemInputView.getEditText();
            Resources resources = editText.getResources();
            int i9 = editText.f3557h;
            String resourceTypeName = resources.getResourceTypeName(i9);
            if ("attr".equals(resourceTypeName)) {
                typedArrayObtainStyledAttributes = editText.getContext().getTheme().obtainStyledAttributes(null, com.support.appcompat.R$styleable.COUIEditText, i9, 0);
            } else if ("style".equals(resourceTypeName)) {
                typedArrayObtainStyledAttributes = editText.getContext().getTheme().obtainStyledAttributes(null, com.support.appcompat.R$styleable.COUIEditText, 0, i9);
            } else {
                parent = cOUICardListItemInputView.getParent();
                if (parent != null) {
                    ((ViewGroup) parent).removeView(cOUICardListItemInputView);
                }
                viewGroup.removeAllViews();
                viewGroup.addView(cOUICardListItemInputView, -1, -2);
                iC = a8.e.C(this);
                if (iC != 3 || iC == 4) {
                    cOUICardListItemInputView.getEditText().setBoxBackgroundMode(3);
                }
            }
            int i10 = com.support.appcompat.R$styleable.COUIEditText_android_textColorHint;
            if (typedArrayObtainStyledAttributes.hasValue(i10)) {
                ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(i10);
                editText.J = colorStateList;
                editText.K = colorStateList;
                if (colorStateList == null) {
                    editText.J = editText.getHintTextColors();
                }
            }
            editText.O = typedArrayObtainStyledAttributes.getColor(com.support.appcompat.R$styleable.COUIEditText_couiEditTextErrorColor, a8.e.v(com.support.appcompat.R$attr.couiColorErrorTextBg, editText.getContext()));
            editText.M = typedArrayObtainStyledAttributes.getColor(com.support.appcompat.R$styleable.COUIEditText_couiStrokeColor, a8.e.w(editText.getContext(), com.support.appcompat.R$attr.couiColorPrimary, 0));
            editText.L = typedArrayObtainStyledAttributes.getColor(com.support.appcompat.R$styleable.COUIEditText_couiDefaultStrokeColor, 0);
            editText.N = typedArrayObtainStyledAttributes.getColor(com.support.appcompat.R$styleable.COUIEditText_couiDisabledStrokeColor, 0);
            editText.f3574u0.f117e = editText.O;
            editText.f3549b0.setColor(editText.L);
            editText.f3550c0.setColor(editText.N);
            editText.f3548a0.setColor(editText.M);
            editText.f3559i = typedArrayObtainStyledAttributes.getDrawable(com.support.appcompat.R$styleable.COUIEditText_couiEditTextDeleteIconNormal);
            editText.f3561j = typedArrayObtainStyledAttributes.getDrawable(com.support.appcompat.R$styleable.COUIEditText_couiEditTextDeleteIconPressed);
            Drawable drawable2 = editText.f3559i;
            if (drawable2 != null) {
                editText.f3563k0 = drawable2.getIntrinsicWidth();
                int intrinsicHeight = editText.f3559i.getIntrinsicHeight();
                editText.f3564l0 = intrinsicHeight;
                editText.f3559i.setBounds(0, 0, editText.f3563k0, intrinsicHeight);
            }
            Drawable drawable3 = editText.f3561j;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, editText.f3563k0, editText.f3564l0);
            }
            if (editText.f3570r && editText.s0 && !TextUtils.isEmpty(editText.getText()) && editText.hasFocus() && editText.f3571s && (drawable = editText.f3559i) != null) {
                editText.setCompoundDrawables(null, null, drawable, null);
            }
            editText.k();
            typedArrayObtainStyledAttributes.recycle();
            editText.invalidate();
            parent = cOUICardListItemInputView.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(cOUICardListItemInputView);
            }
            viewGroup.removeAllViews();
            viewGroup.addView(cOUICardListItemInputView, -1, -2);
            iC = a8.e.C(this);
            if (iC != 3) {
                cOUICardListItemInputView.getEditText().setBoxBackgroundMode(3);
            } else {
                cOUICardListItemInputView.getEditText().setBoxBackgroundMode(3);
            }
        }
        cOUICardListItemInputView.setEnabled(m());
    }

    @Override // androidx.preference.Preference
    public final Object u(TypedArray typedArray, int i9) {
        return typedArray.getString(i9);
    }

    @Override // androidx.preference.Preference
    public final void v(Parcelable parcelable) {
        if (!parcelable.getClass().equals(SavedState.class)) {
            super.v(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.v(savedState.getSuperState());
        H(savedState.f4191a);
    }

    @Override // androidx.preference.Preference
    public final Parcelable w() {
        this.P = true;
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.x) {
            return absSavedState;
        }
        SavedState savedState = new SavedState(absSavedState);
        CharSequence charSequence = this.y0;
        if (charSequence != null) {
            savedState.f4191a = charSequence.toString();
        }
        return savedState;
    }

    @Override // androidx.preference.Preference
    public final void y(Object obj, boolean z10) {
        if (TextUtils.isEmpty(this.y0)) {
            return;
        }
        H(z10 ? k(this.y0.toString()) : (String) obj);
    }
}

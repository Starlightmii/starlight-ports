package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.preference.Preference;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.edittext.COUIScrolledEditText;
import com.support.input.R$attr;
import com.support.input.R$dimen;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class COUIInputPreference extends COUIPreference {

    public static class COUICardListItemInputView extends COUIInputView {
        public boolean E;

        public COUICardListItemInputView(Context context) {
            this(context, null);
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public int getEdittextPaddingBottom() {
            return !TextUtils.isEmpty(this.f3286i) ? getResources().getDimensionPixelSize(R$dimen.coui_input_edit_error_text_has_title_padding_bottom) : (int) getResources().getDimension(R$dimen.coui_input_edit_text_no_title_padding_bottom_inPreference);
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public int getEdittextPaddingTop() {
            return !TextUtils.isEmpty(this.f3286i) ? getResources().getDimensionPixelSize(R$dimen.coui_input_edit_text_has_title_padding_top) : (int) getResources().getDimension(R$dimen.coui_input_edit_text_no_title_padding_top_inPreference);
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public final COUIEditText o(Context context, AttributeSet attributeSet) {
            context.getTheme().applyStyle(R$style.COUIInputPreferenceTheme, true);
            COUIScrolledEditText cOUIScrolledEditText = new COUIScrolledEditText(context, attributeSet, R$attr.couiInputPreferenceEditTextStyle);
            cOUIScrolledEditText.setTextDirection(5);
            cOUIScrolledEditText.setShowDeleteIcon(false);
            cOUIScrolledEditText.setVerticalScrollBarEnabled(false);
            return cOUIScrolledEditText;
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public final boolean p() {
            return true;
        }

        public void setJustShowFocusLine(boolean z10) {
            if (this.E != z10) {
                this.E = z10;
                COUIEditText cOUIEditText = this.f3283f;
                if (cOUIEditText != null) {
                    cOUIEditText.setJustShowFocusLine(z10);
                }
            }
        }

        public COUICardListItemInputView(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        public COUICardListItemInputView(Context context, AttributeSet attributeSet, int i7) {
            super(context, attributeSet, i7);
            this.E = false;
        }
    }

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3492a;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeString(this.f3492a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIInputPreference(Context context, AttributeSet attributeSet) {
        int i7 = com.support.preference.R$attr.couiInputPreferenceStyle;
        int i10 = R$style.Preference_COUI_COUIInputPreference;
        super(context, attributeSet, i7, i10);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInputPreference, i7, i10);
        typedArrayObtainStyledAttributes.getText(R$styleable.COUIInputPreference_couiContent);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputPreference_couiJustShowFocusLine, true);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, androidx.preference.R$styleable.Preference, i7, i10);
        CharSequence text = typedArrayObtainStyledAttributes2.getText(androidx.preference.R$styleable.Preference_android_title);
        typedArrayObtainStyledAttributes2.recycle();
        COUICardListItemInputView cOUICardListItemInputView = new COUICardListItemInputView(context, attributeSet);
        cOUICardListItemInputView.setId(R.id.input);
        cOUICardListItemInputView.setTitle(text);
        cOUICardListItemInputView.getEditText();
        cOUICardListItemInputView.setJustShowFocusLine(z10);
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i7) {
        return typedArray.getString(i7);
    }
}

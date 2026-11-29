package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;

/* JADX INFO: loaded from: classes.dex */
public class ListPreference extends DialogPreference {
    public final CharSequence[] Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CharSequence[] f1872a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String f1873b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final String f1874c0;
    public boolean d0;

    public ListPreference(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ListPreference, i9, 0);
        int i10 = R$styleable.ListPreference_entries;
        int i11 = R$styleable.ListPreference_android_entries;
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(i10);
        this.Z = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(i11) : textArray;
        int i12 = R$styleable.ListPreference_entryValues;
        int i13 = R$styleable.ListPreference_android_entryValues;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(i12);
        this.f1872a0 = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(i13) : textArray2;
        int i14 = R$styleable.ListPreference_useSimpleSummaryProvider;
        if (typedArrayObtainStyledAttributes.getBoolean(i14, typedArrayObtainStyledAttributes.getBoolean(i14, false))) {
            if (k9.a.c == null) {
                k9.a.c = new k9.a(3);
            }
            this.R = k9.a.c;
            n();
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.Preference, i9, 0);
        int i15 = R$styleable.Preference_summary;
        int i16 = R$styleable.Preference_android_summary;
        String string = typedArrayObtainStyledAttributes2.getString(i15);
        this.f1874c0 = string == null ? typedArrayObtainStyledAttributes2.getString(i16) : string;
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final int G(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.f1872a0) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (charSequenceArr[length].equals(str)) {
                return length;
            }
        }
        return -1;
    }

    public final CharSequence H() {
        CharSequence[] charSequenceArr;
        int iG = G(this.f1873b0);
        if (iG < 0 || (charSequenceArr = this.Z) == null) {
            return null;
        }
        return charSequenceArr[iG];
    }

    public final void I(String str) {
        boolean zEquals = TextUtils.equals(this.f1873b0, str);
        if (zEquals && this.d0) {
            return;
        }
        this.f1873b0 = str;
        this.d0 = true;
        B(str);
        if (zEquals) {
            return;
        }
        n();
    }

    @Override // androidx.preference.Preference
    public final CharSequence l() {
        o oVar = this.R;
        if (oVar != null) {
            return oVar.e(this);
        }
        CharSequence charSequenceH = H();
        CharSequence charSequenceL = super.l();
        String str = this.f1874c0;
        if (str == null) {
            return charSequenceL;
        }
        if (charSequenceH == null) {
            charSequenceH = "";
        }
        String str2 = String.format(str, charSequenceH);
        if (TextUtils.equals(str2, charSequenceL)) {
            return charSequenceL;
        }
        Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
        return str2;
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
        I(savedState.f1875a);
    }

    @Override // androidx.preference.Preference
    public final Parcelable w() {
        this.P = true;
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.x) {
            return absSavedState;
        }
        SavedState savedState = new SavedState(absSavedState);
        savedState.f1875a = this.f1873b0;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public final void x(Object obj) {
        I(k((String) obj));
    }

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new f();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f1875a;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f1875a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeString(this.f1875a);
        }

        public SavedState(AbsSavedState absSavedState) {
            super(absSavedState);
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, t.a.b(context, R$attr.dialogPreferenceStyle, R.attr.dialogPreferenceStyle));
    }
}

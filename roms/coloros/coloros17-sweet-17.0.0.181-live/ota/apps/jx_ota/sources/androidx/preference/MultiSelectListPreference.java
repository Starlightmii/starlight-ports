package androidx.preference;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class MultiSelectListPreference extends DialogPreference {
    public final CharSequence[] Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final CharSequence[] f1879a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final HashSet f1880b0;

    /* JADX WARN: Illegal instructions before constructor call */
    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        int iB = t.a.b(context, R$attr.dialogPreferenceStyle, R.attr.dialogPreferenceStyle);
        super(context, attributeSet, iB);
        this.f1880b0 = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MultiSelectListPreference, iB, 0);
        int i9 = R$styleable.MultiSelectListPreference_entries;
        int i10 = R$styleable.MultiSelectListPreference_android_entries;
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(i9);
        this.Z = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(i10) : textArray;
        int i11 = R$styleable.MultiSelectListPreference_entryValues;
        int i12 = R$styleable.MultiSelectListPreference_android_entryValues;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(i11);
        this.f1879a0 = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(i12) : textArray2;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void G(Set set) {
        HashSet hashSet = this.f1880b0;
        hashSet.clear();
        hashSet.addAll(set);
        if (E()) {
            if (!set.equals(E() ? this.f1887b.b().getStringSet(this.f1895r, null) : null)) {
                SharedPreferences.Editor editorA = this.f1887b.a();
                editorA.putStringSet(this.f1895r, set);
                if (!this.f1887b.f1971e) {
                    editorA.apply();
                }
            }
        }
        n();
    }

    @Override // androidx.preference.Preference
    public final Object u(TypedArray typedArray, int i9) {
        CharSequence[] textArray = typedArray.getTextArray(i9);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    @Override // androidx.preference.Preference
    public final void v(Parcelable parcelable) {
        if (!parcelable.getClass().equals(SavedState.class)) {
            super.v(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.v(savedState.getSuperState());
        G(savedState.f1881a);
    }

    @Override // androidx.preference.Preference
    public final Parcelable w() {
        this.P = true;
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.x) {
            return absSavedState;
        }
        SavedState savedState = new SavedState(absSavedState);
        savedState.f1881a = this.f1880b0;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public final void x(Object obj) {
        Set<String> stringSet = (Set) obj;
        if (E()) {
            stringSet = this.f1887b.b().getStringSet(this.f1895r, stringSet);
        }
        G(stringSet);
    }

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new i();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashSet f1881a;

        public SavedState(Parcel parcel) {
            super(parcel);
            int i9 = parcel.readInt();
            this.f1881a = new HashSet();
            String[] strArr = new String[i9];
            parcel.readStringArray(strArr);
            Collections.addAll(this.f1881a, strArr);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f1881a.size());
            HashSet hashSet = this.f1881a;
            parcel.writeStringArray((String[]) hashSet.toArray(new String[hashSet.size()]));
        }

        public SavedState(AbsSavedState absSavedState) {
            super(absSavedState);
        }
    }
}

package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class MultiSelectListPreference extends DialogPreference {

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashSet f1770a;

        public SavedState(Parcel parcel) {
            super(parcel);
            int i7 = parcel.readInt();
            HashSet hashSet = new HashSet();
            this.f1770a = hashSet;
            String[] strArr = new String[i7];
            parcel.readStringArray(strArr);
            Collections.addAll(hashSet, strArr);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            HashSet hashSet = this.f1770a;
            parcel.writeInt(hashSet.size());
            parcel.writeStringArray((String[]) hashSet.toArray(new String[hashSet.size()]));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        int iB = z.a.b(context, R$attr.dialogPreferenceStyle, R.attr.dialogPreferenceStyle);
        super(context, attributeSet, iB);
        new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MultiSelectListPreference, iB, 0);
        int i7 = R$styleable.MultiSelectListPreference_entries;
        int i10 = R$styleable.MultiSelectListPreference_android_entries;
        if (typedArrayObtainStyledAttributes.getTextArray(i7) == null) {
            typedArrayObtainStyledAttributes.getTextArray(i10);
        }
        int i11 = R$styleable.MultiSelectListPreference_entryValues;
        int i12 = R$styleable.MultiSelectListPreference_android_entryValues;
        if (typedArrayObtainStyledAttributes.getTextArray(i11) == null) {
            typedArrayObtainStyledAttributes.getTextArray(i12);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i7) {
        CharSequence[] textArray = typedArray.getTextArray(i7);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }
}

package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class ListPreference extends DialogPreference {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence[] f1767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f1768i;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1769a;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f1769a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeString(this.f1769a);
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ListPreference, i7, 0);
        int i10 = R$styleable.ListPreference_entries;
        int i11 = R$styleable.ListPreference_android_entries;
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(i10);
        this.f1767h = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(i11) : textArray;
        int i12 = R$styleable.ListPreference_entryValues;
        int i13 = R$styleable.ListPreference_android_entryValues;
        if (typedArrayObtainStyledAttributes.getTextArray(i12) == null) {
            typedArrayObtainStyledAttributes.getTextArray(i13);
        }
        int i14 = R$styleable.ListPreference_useSimpleSummaryProvider;
        if (typedArrayObtainStyledAttributes.getBoolean(i14, typedArrayObtainStyledAttributes.getBoolean(i14, false))) {
            if (r2.b.f8501c == null) {
                r2.b.f8501c = new r2.b(4);
            }
            this.f1776g = r2.b.f8501c;
            b();
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.Preference, i7, 0);
        int i15 = R$styleable.Preference_summary;
        int i16 = R$styleable.Preference_android_summary;
        String string = typedArrayObtainStyledAttributes2.getString(i15);
        this.f1768i = string == null ? typedArrayObtainStyledAttributes2.getString(i16) : string;
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public final CharSequence a() {
        e eVar = this.f1776g;
        if (eVar != null) {
            return eVar.k(this);
        }
        CharSequence charSequenceA = super.a();
        String str = this.f1768i;
        if (str != null) {
            String str2 = String.format(str, "");
            if (!TextUtils.equals(str2, charSequenceA)) {
                Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return str2;
            }
        }
        return charSequenceA;
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i7) {
        return typedArray.getString(i7);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, z.a.b(context, R$attr.dialogPreferenceStyle, R.attr.dialogPreferenceStyle));
    }
}

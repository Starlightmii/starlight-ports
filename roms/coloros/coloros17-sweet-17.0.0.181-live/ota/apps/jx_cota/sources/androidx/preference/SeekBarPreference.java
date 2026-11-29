package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends Preference {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1779i;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new g();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1782c;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f1780a = parcel.readInt();
            this.f1781b = parcel.readInt();
            this.f1782c = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f1780a);
            parcel.writeInt(this.f1781b);
            parcel.writeInt(this.f1782c);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        int i7 = R$attr.seekBarPreferenceStyle;
        super(context, attributeSet, i7, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SeekBarPreference, i7, 0);
        int i10 = typedArrayObtainStyledAttributes.getInt(R$styleable.SeekBarPreference_min, 0);
        int i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.SeekBarPreference_android_max, 100);
        i11 = i11 < i10 ? i10 : i11;
        if (i11 != this.f1778h) {
            this.f1778h = i11;
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.SeekBarPreference_seekBarIncrement, 0);
        if (i12 != this.f1779i) {
            this.f1779i = Math.min(this.f1778h - i10, Math.abs(i12));
        }
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.SeekBarPreference_adjustable, true);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.SeekBarPreference_showSeekBarValue, false);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.SeekBarPreference_updatesContinuously, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i7) {
        return Integer.valueOf(typedArray.getInt(i7, 0));
    }
}

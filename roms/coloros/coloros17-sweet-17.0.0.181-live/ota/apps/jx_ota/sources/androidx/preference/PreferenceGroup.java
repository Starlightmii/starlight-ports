package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceGroup extends Preference {
    public final k.j T;
    public final Handler U;
    public final ArrayList V;
    public boolean W;
    public int X;
    public boolean Y;
    public int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final a2.k f1914a0;

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9, 0);
        this.T = new k.j();
        this.U = new Handler();
        this.W = true;
        this.X = 0;
        this.Y = false;
        this.Z = CborTagType.MAX_VALUE;
        this.f1914a0 = new a2.k(this, 10);
        this.V = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PreferenceGroup, i9, 0);
        int i10 = R$styleable.PreferenceGroup_orderingFromXml;
        this.W = typedArrayObtainStyledAttributes.getBoolean(i10, typedArrayObtainStyledAttributes.getBoolean(i10, true));
        int i11 = R$styleable.PreferenceGroup_initialExpandedChildrenCount;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            int i12 = typedArrayObtainStyledAttributes.getInt(i11, typedArrayObtainStyledAttributes.getInt(i11, CborTagType.MAX_VALUE));
            if (i12 != Integer.MAX_VALUE && TextUtils.isEmpty(this.f1895r)) {
                Log.e("PreferenceGroup", getClass().getSimpleName().concat(" should have a key defined if it contains an expandable preference"));
            }
            this.Z = i12;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final Preference G(String str) {
        Preference preferenceG;
        if (str == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        if (TextUtils.equals(this.f1895r, str)) {
            return this;
        }
        int size = this.V.size();
        for (int i9 = 0; i9 < size; i9++) {
            Preference preferenceH = H(i9);
            if (TextUtils.equals(preferenceH.f1895r, str)) {
                return preferenceH;
            }
            if ((preferenceH instanceof PreferenceGroup) && (preferenceG = ((PreferenceGroup) preferenceH).G(str)) != null) {
                return preferenceG;
            }
        }
        return null;
    }

    public final Preference H(int i9) {
        return (Preference) this.V.get(i9);
    }

    public final void I(Preference preference) {
        synchronized (this) {
            try {
                preference.F();
                if (preference.O == this) {
                    preference.O = null;
                }
                if (this.V.remove(preference)) {
                    String str = preference.f1895r;
                    if (str != null) {
                        this.T.put(str, Long.valueOf(preference.i()));
                        this.U.removeCallbacks(this.f1914a0);
                        this.U.post(this.f1914a0);
                    }
                    if (this.Y) {
                        preference.t();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        u uVar = this.M;
        if (uVar != null) {
            Handler handler = uVar.f1963e;
            a2.k kVar = uVar.f1964f;
            handler.removeCallbacks(kVar);
            handler.post(kVar);
        }
    }

    @Override // androidx.preference.Preference
    public final void g(Bundle bundle) {
        super.g(bundle);
        int size = this.V.size();
        for (int i9 = 0; i9 < size; i9++) {
            H(i9).g(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public final void h(Bundle bundle) {
        super.h(bundle);
        int size = this.V.size();
        for (int i9 = 0; i9 < size; i9++) {
            H(i9).h(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public final void o(boolean z10) {
        super.o(z10);
        int size = this.V.size();
        for (int i9 = 0; i9 < size; i9++) {
            Preference preferenceH = H(i9);
            if (preferenceH.B == z10) {
                preferenceH.B = !z10;
                preferenceH.o(preferenceH.D());
                preferenceH.n();
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void p() {
        super.p();
        this.Y = true;
        int size = this.V.size();
        for (int i9 = 0; i9 < size; i9++) {
            H(i9).p();
        }
    }

    @Override // androidx.preference.Preference
    public final void t() {
        F();
        this.Y = false;
        int size = this.V.size();
        for (int i9 = 0; i9 < size; i9++) {
            H(i9).t();
        }
    }

    @Override // androidx.preference.Preference
    public final void v(Parcelable parcelable) {
        if (!parcelable.getClass().equals(SavedState.class)) {
            super.v(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.Z = savedState.f1915a;
        super.v(savedState.getSuperState());
    }

    @Override // androidx.preference.Preference
    public final Parcelable w() {
        this.P = true;
        return new SavedState(AbsSavedState.EMPTY_STATE, this.Z);
    }

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new s();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1915a;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f1915a = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f1915a);
        }

        public SavedState(AbsSavedState absSavedState, int i9) {
            super(absSavedState);
            this.f1915a = i9;
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}

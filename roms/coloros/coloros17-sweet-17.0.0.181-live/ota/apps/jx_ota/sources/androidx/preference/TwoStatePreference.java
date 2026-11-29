package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class TwoStatePreference extends Preference {
    public boolean T;
    public String U;
    public String V;
    public boolean W;
    public boolean X;

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
    }

    @Override // androidx.preference.Preference
    public final boolean D() {
        boolean z10;
        if (this.X) {
            z10 = this.T;
        } else {
            z10 = !this.T;
        }
        return z10 || super.D();
    }

    public final void G(boolean z10) {
        boolean z11 = this.T != z10;
        if (z11 || !this.W) {
            this.T = z10;
            this.W = true;
            if (E()) {
                boolean z12 = !z10;
                if (E()) {
                    z12 = this.f1887b.b().getBoolean(this.f1895r, z12);
                }
                if (z10 != z12) {
                    SharedPreferences.Editor editorA = this.f1887b.a();
                    editorA.putBoolean(this.f1895r, z10);
                    if (!this.f1887b.f1971e) {
                        editorA.apply();
                    }
                }
            }
            if (z11) {
                o(D());
                n();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    public final void H(View view) {
        boolean z10;
        int i9;
        CharSequence charSequenceL;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (!this.T || TextUtils.isEmpty(this.U)) {
                if (this.T || TextUtils.isEmpty(this.V)) {
                    z10 = true;
                } else {
                    textView.setText(this.V);
                }
                if (z10) {
                    charSequenceL = l();
                    if (!TextUtils.isEmpty(charSequenceL)) {
                        textView.setText(charSequenceL);
                        z10 = false;
                    }
                }
                i9 = z10 ? 8 : 0;
                if (i9 != textView.getVisibility()) {
                    textView.setVisibility(i9);
                }
            }
            textView.setText(this.U);
            z10 = false;
            if (z10) {
                charSequenceL = l();
                if (!TextUtils.isEmpty(charSequenceL)) {
                    textView.setText(charSequenceL);
                    z10 = false;
                }
            }
            if (z10) {
            }
            if (i9 != textView.getVisibility()) {
                textView.setVisibility(i9);
            }
        }
    }

    @Override // androidx.preference.Preference
    public void s() {
        boolean z10 = !this.T;
        if (f(Boolean.valueOf(z10))) {
            G(z10);
        }
    }

    @Override // androidx.preference.Preference
    public final Object u(TypedArray typedArray, int i9) {
        return Boolean.valueOf(typedArray.getBoolean(i9, false));
    }

    @Override // androidx.preference.Preference
    public final void v(Parcelable parcelable) {
        if (!parcelable.getClass().equals(SavedState.class)) {
            super.v(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.v(savedState.getSuperState());
        G(savedState.f1925a);
    }

    @Override // androidx.preference.Preference
    public final Parcelable w() {
        this.P = true;
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.x) {
            return absSavedState;
        }
        SavedState savedState = new SavedState(absSavedState);
        savedState.f1925a = this.T;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public final void x(Object obj) {
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (E()) {
            zBooleanValue = this.f1887b.b().getBoolean(this.f1895r, zBooleanValue);
        }
        G(zBooleanValue);
    }

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new f0();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1925a;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f1925a = parcel.readInt() == 1;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f1925a ? 1 : 0);
        }

        public SavedState(AbsSavedState absSavedState) {
            super(absSavedState);
        }
    }
}

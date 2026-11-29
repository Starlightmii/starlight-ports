package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import android.widget.SeekBar;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends Preference {
    public int T;
    public int U;
    public int V;
    public int W;
    public boolean X;
    public SeekBar Y;
    public TextView Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final boolean f1917a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final boolean f1918b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final boolean f1919c0;
    public final d0 d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final a2.i f1920e0;

    /* JADX WARN: Illegal instructions before constructor call */
    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        int i9 = R$attr.seekBarPreferenceStyle;
        super(context, attributeSet, i9, 0);
        this.d0 = new d0(this, 0);
        this.f1920e0 = new a2.i(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SeekBarPreference, i9, 0);
        this.U = typedArrayObtainStyledAttributes.getInt(R$styleable.SeekBarPreference_min, 0);
        int i10 = typedArrayObtainStyledAttributes.getInt(R$styleable.SeekBarPreference_android_max, 100);
        int i11 = this.U;
        i10 = i10 < i11 ? i11 : i10;
        if (i10 != this.V) {
            this.V = i10;
            n();
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.SeekBarPreference_seekBarIncrement, 0);
        if (i12 != this.W) {
            this.W = Math.min(this.V - this.U, Math.abs(i12));
            n();
        }
        this.f1917a0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SeekBarPreference_adjustable, true);
        this.f1918b0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SeekBarPreference_showSeekBarValue, false);
        this.f1919c0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SeekBarPreference_updatesContinuously, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void G(int i9, boolean z10) {
        int i10 = this.U;
        if (i9 < i10) {
            i9 = i10;
        }
        int i11 = this.V;
        if (i9 > i11) {
            i9 = i11;
        }
        if (i9 != this.T) {
            this.T = i9;
            TextView textView = this.Z;
            if (textView != null) {
                textView.setText(String.valueOf(i9));
            }
            A(i9);
            if (z10) {
                n();
            }
        }
    }

    public final void H(SeekBar seekBar) {
        int progress = seekBar.getProgress() + this.U;
        if (progress != this.T) {
            if (f(Integer.valueOf(progress))) {
                G(progress, false);
                return;
            }
            seekBar.setProgress(this.T - this.U);
            int i9 = this.T;
            TextView textView = this.Z;
            if (textView != null) {
                textView.setText(String.valueOf(i9));
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void r(c0 c0Var) {
        super.r(c0Var);
        c0Var.itemView.setOnKeyListener(this.f1920e0);
        this.Y = (SeekBar) c0Var.c(R$id.seekbar);
        TextView textView = (TextView) c0Var.c(R$id.seekbar_value);
        this.Z = textView;
        if (this.f1918b0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.Z = null;
        }
        SeekBar seekBar = this.Y;
        if (seekBar == null) {
            Log.e("SeekBarPreference", "SeekBar view is null in onBindViewHolder.");
            return;
        }
        seekBar.setOnSeekBarChangeListener(this.d0);
        this.Y.setMax(this.V - this.U);
        int i9 = this.W;
        if (i9 != 0) {
            this.Y.setKeyProgressIncrement(i9);
        } else {
            this.W = this.Y.getKeyProgressIncrement();
        }
        this.Y.setProgress(this.T - this.U);
        int i10 = this.T;
        TextView textView2 = this.Z;
        if (textView2 != null) {
            textView2.setText(String.valueOf(i10));
        }
        this.Y.setEnabled(m());
    }

    @Override // androidx.preference.Preference
    public final Object u(TypedArray typedArray, int i9) {
        return Integer.valueOf(typedArray.getInt(i9, 0));
    }

    @Override // androidx.preference.Preference
    public final void v(Parcelable parcelable) {
        if (!parcelable.getClass().equals(SavedState.class)) {
            super.v(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.v(savedState.getSuperState());
        this.T = savedState.f1921a;
        this.U = savedState.f1922b;
        this.V = savedState.c;
        n();
    }

    @Override // androidx.preference.Preference
    public final Parcelable w() {
        this.P = true;
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.x) {
            return absSavedState;
        }
        SavedState savedState = new SavedState(absSavedState);
        savedState.f1921a = this.T;
        savedState.f1922b = this.U;
        savedState.c = this.V;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public final void x(Object obj) {
        if (obj == null) {
            obj = 0;
        }
        G(j(((Integer) obj).intValue()), true);
    }

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new e0();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1922b;
        public int c;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f1921a = parcel.readInt();
            this.f1922b = parcel.readInt();
            this.c = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f1921a);
            parcel.writeInt(this.f1922b);
            parcel.writeInt(this.c);
        }

        public SavedState(AbsSavedState absSavedState) {
            super(absSavedState);
        }
    }
}

package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.c0;
import com.coui.appcompat.poplist.c1;
import com.coui.appcompat.poplist.o0;
import com.coui.appcompat.uiutil.AnimLevel;
import com.support.preference.R$attr;
import com.support.preference.R$styleable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class COUIMenuPreference extends COUIPreference {
    public String A0;
    public boolean B0;
    public final ArrayList C0;
    public com.coui.appcompat.poplist.d D0;
    public final boolean E0;
    public boolean F0;
    public final AnimLevel G0;
    public final int H0;
    public final o w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public CharSequence[] f4221x0;
    public final CharSequence[] y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final int[] f4222z0;

    public COUIMenuPreference(Context context, AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    public final int H(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.f4221x0) == null) {
            return 0;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (!TextUtils.isEmpty(this.f4221x0[length]) && this.f4221x0[length].equals(str)) {
                return length;
            }
        }
        return 0;
    }

    public final void I(CharSequence[] charSequenceArr) {
        this.f4221x0 = charSequenceArr;
        this.B0 = false;
        if (this.y0 != null || charSequenceArr == null || charSequenceArr.length <= 0) {
            return;
        }
        ArrayList arrayList = this.C0;
        arrayList.clear();
        for (int i9 = 0; i9 < charSequenceArr.length; i9++) {
            String str = (String) charSequenceArr[i9];
            int[] iArr = this.f4222z0;
            int i10 = iArr != null ? iArr[i9] : -1;
            o0 o0Var = new o0();
            o0Var.f4098b = 0;
            o0Var.d = 0;
            o0Var.f4105k = true;
            o0Var.f4097a = -1;
            o0Var.f4101g = null;
            o0Var.f4104j = true;
            o0Var.f4102h = str;
            o0Var.f4103i = false;
            o0Var.c = -1;
            o0Var.f4100f = -1;
            o0Var.f4099e = 7;
            o0Var.f4098b = i10;
            o0Var.f4105k = true;
            arrayList.add(o0Var);
        }
    }

    public final void J(String str) {
        if (TextUtils.equals(this.A0, str) && this.B0) {
            return;
        }
        this.A0 = str;
        this.B0 = true;
        ArrayList arrayList = this.C0;
        if (arrayList.size() > 0 && !TextUtils.isEmpty(str)) {
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                o0 o0Var = (o0) arrayList.get(i9);
                String str2 = o0Var.f4102h;
                CharSequence[] charSequenceArr = this.y0;
                if (TextUtils.equals(str2, charSequenceArr != null ? charSequenceArr[H(str)] : str)) {
                    o0Var.f4103i = true;
                } else {
                    o0Var.f4103i = false;
                }
            }
        }
        B(str);
        n();
    }

    @Override // androidx.preference.Preference
    public final CharSequence l() {
        androidx.preference.o oVar = this.R;
        return oVar != null ? oVar.e(this) : super.l();
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void r(c0 c0Var) {
        super.r(c0Var);
        if (this.D0 == null) {
            this.D0 = new com.coui.appcompat.poplist.d(this.f1886a, c0Var.itemView);
        }
        com.coui.appcompat.poplist.d dVar = this.D0;
        if (dVar != null) {
            ((com.coui.appcompat.poplist.m) dVar.c).P = false;
        }
        com.coui.appcompat.poplist.m mVar = (com.coui.appcompat.poplist.m) dVar.c;
        boolean z10 = this.F0;
        AnimLevel animLevel = this.G0;
        mVar.f4053n.f3887t.d(z10, animLevel);
        mVar.f4052m.f3887t.d(z10, animLevel);
        ((com.coui.appcompat.poplist.m) this.D0.c).setInputMethodMode(this.H0);
        com.coui.appcompat.poplist.d dVar2 = this.D0;
        View view = c0Var.itemView;
        ArrayList arrayList = this.C0;
        dVar2.getClass();
        if (arrayList.size() > 0) {
            com.coui.appcompat.poplist.m mVar2 = (com.coui.appcompat.poplist.m) dVar2.c;
            mVar2.r(arrayList);
            view.setClickable(true);
            view.setLongClickable(true);
            mVar2.f4050k = view;
            com.oplus.ota.enterprise.download.b bVar = (com.oplus.ota.enterprise.download.b) dVar2.d;
            if (bVar == null || ((View) bVar.f8018b) != view) {
                ra.a aVar = new ra.a(dVar2);
                com.oplus.ota.enterprise.download.b bVar2 = new com.oplus.ota.enterprise.download.b(1);
                bVar2.d = new float[2];
                bVar2.f8019e = new c1(bVar2, 0);
                bVar2.f8020f = new a2.a0(bVar2, 3);
                bVar2.f8018b = view;
                bVar2.c = aVar;
                dVar2.d = bVar2;
            } else {
                Log.w("COUIClickSelectMenu", "ItemView is same, no need to create PreciseClickHelper");
            }
        }
        com.coui.appcompat.poplist.d dVar3 = this.D0;
        boolean z11 = dVar3.f3967b;
        com.oplus.ota.enterprise.download.b bVar3 = (com.oplus.ota.enterprise.download.b) dVar3.d;
        if (bVar3 != null) {
            boolean z12 = this.E0;
            dVar3.f3967b = z12;
            if (z12) {
                c1 c1Var = (c1) bVar3.f8019e;
                View view2 = (View) bVar3.f8018b;
                view2.setOnTouchListener(c1Var);
                view2.setOnClickListener((a2.a0) bVar3.f8020f);
            } else {
                View view3 = (View) bVar3.f8018b;
                view3.setOnClickListener(null);
                view3.setOnTouchListener(null);
            }
        }
        ((com.coui.appcompat.poplist.m) this.D0.c).u(this.w0);
        Object obj = this.D0.c;
        c0Var.itemView.addOnAttachStateChangeListener(new p(this, c0Var));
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
        if (this.B0) {
            return;
        }
        J(savedState.f4223a);
    }

    @Override // androidx.preference.Preference
    public final Parcelable w() {
        this.P = true;
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.x) {
            return absSavedState;
        }
        SavedState savedState = new SavedState(absSavedState);
        savedState.f4223a = this.A0;
        return savedState;
    }

    @Override // androidx.preference.Preference
    public final void x(Object obj) {
        J(k((String) obj));
    }

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new q();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4223a;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f4223a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeString(this.f4223a);
        }

        public SavedState(AbsSavedState absSavedState) {
            super(absSavedState);
        }
    }

    public COUIMenuPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiMenuPreferenceStyle);
    }

    public COUIMenuPreference(Context context) {
        this(context, null);
    }

    public COUIMenuPreference(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, 0);
        this.w0 = new o(this, 0);
        ArrayList arrayList = new ArrayList();
        this.C0 = arrayList;
        this.E0 = true;
        this.F0 = false;
        this.G0 = b3.d.f2616a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIMenuPreference, i9, 0);
        int i11 = R$styleable.COUIMenuPreference_android_entryValues;
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(i11);
        this.f4221x0 = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(i11) : textArray;
        int i12 = R$styleable.COUIMenuPreference_android_entries;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(i12);
        this.y0 = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(i12) : textArray2;
        typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIMenuPreference_maxShowItemCount, -1);
        this.H0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIMenuPreference_popInputMethod, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIMenuPreference_groupIds, 0);
        if (resourceId != 0) {
            this.f4222z0 = context.getResources().getIntArray(resourceId);
        }
        this.A0 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIMenuPreference_android_value);
        typedArrayObtainStyledAttributes.recycle();
        I(this.f4221x0);
        CharSequence[] charSequenceArr = this.y0;
        this.y0 = charSequenceArr;
        this.B0 = false;
        if (charSequenceArr != null && charSequenceArr.length > 0) {
            arrayList.clear();
            for (int i13 = 0; i13 < charSequenceArr.length; i13++) {
                String str = (String) charSequenceArr[i13];
                int[] iArr = this.f4222z0;
                int i14 = iArr != null ? iArr[i13] : -1;
                o0 o0Var = new o0();
                o0Var.f4098b = 0;
                o0Var.d = 0;
                o0Var.f4105k = true;
                o0Var.f4097a = -1;
                o0Var.f4101g = null;
                o0Var.f4104j = true;
                o0Var.f4102h = str;
                o0Var.f4103i = false;
                o0Var.c = -1;
                o0Var.f4100f = -1;
                o0Var.f4099e = 7;
                o0Var.f4098b = i14;
                o0Var.f4105k = true;
                arrayList.add(o0Var);
            }
        }
        J(this.A0);
    }
}

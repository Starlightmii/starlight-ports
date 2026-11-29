package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.preference.Preference;
import androidx.preference.e;
import com.support.preference.R$attr;
import com.support.preference.R$styleable;
import java.util.ArrayList;
import x4.f0;

/* JADX INFO: loaded from: classes.dex */
public class COUIMenuPreference extends COUIPreference {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence[] f3493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence[] f3494i;
    public final int[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f3495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f3496l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f3497m;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3498a;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f3498a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeString(this.f3498a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIMenuPreference(Context context, AttributeSet attributeSet) {
        CharSequence charSequence;
        int length;
        CharSequence[] charSequenceArr;
        int i7 = R$attr.couiMenuPreferenceStyle;
        super(context, attributeSet, i7, 0);
        ArrayList arrayList = new ArrayList();
        this.f3497m = arrayList;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIMenuPreference, i7, 0);
        int i10 = R$styleable.COUIMenuPreference_android_entryValues;
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(i10);
        this.f3493h = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(i10) : textArray;
        int i11 = R$styleable.COUIMenuPreference_android_entries;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(i11);
        this.f3494i = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(i11) : textArray2;
        typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIMenuPreference_maxShowItemCount, -1);
        typedArrayObtainStyledAttributes.getInt(R$styleable.COUIMenuPreference_popInputMethod, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIMenuPreference_groupIds, 0);
        if (resourceId != 0) {
            this.j = context.getResources().getIntArray(resourceId);
        }
        this.f3495k = typedArrayObtainStyledAttributes.getString(R$styleable.COUIMenuPreference_android_value);
        typedArrayObtainStyledAttributes.recycle();
        CharSequence[] charSequenceArr2 = this.f3493h;
        this.f3493h = charSequenceArr2;
        this.f3496l = false;
        if (this.f3494i == null && charSequenceArr2 != null && charSequenceArr2.length > 0) {
            arrayList.clear();
            for (int i12 = 0; i12 < charSequenceArr2.length; i12++) {
                String str = (String) charSequenceArr2[i12];
                int[] iArr = this.j;
                int i13 = iArr != null ? iArr[i12] : -1;
                f0 f0Var = new f0();
                f0Var.d = 0;
                f0Var.f10528a = -1;
                f0Var.f10533g = null;
                f0Var.j = true;
                f0Var.f10534h = str;
                f0Var.f10535i = false;
                f0Var.f10530c = -1;
                f0Var.f10532f = -1;
                f0Var.f10531e = 7;
                f0Var.f10529b = i13;
                arrayList.add(f0Var);
            }
        }
        CharSequence[] charSequenceArr3 = this.f3494i;
        this.f3494i = charSequenceArr3;
        this.f3496l = false;
        if (charSequenceArr3 != null && charSequenceArr3.length > 0) {
            ArrayList arrayList2 = this.f3497m;
            arrayList2.clear();
            for (int i14 = 0; i14 < charSequenceArr3.length; i14++) {
                String str2 = (String) charSequenceArr3[i14];
                int[] iArr2 = this.j;
                int i15 = iArr2 != null ? iArr2[i14] : -1;
                f0 f0Var2 = new f0();
                f0Var2.d = 0;
                f0Var2.f10528a = -1;
                f0Var2.f10533g = null;
                f0Var2.j = true;
                f0Var2.f10534h = str2;
                f0Var2.f10535i = false;
                f0Var2.f10530c = -1;
                f0Var2.f10532f = -1;
                f0Var2.f10531e = 7;
                f0Var2.f10529b = i15;
                arrayList2.add(f0Var2);
            }
        }
        String str3 = this.f3495k;
        if (TextUtils.equals(str3, str3) && this.f3496l) {
            return;
        }
        this.f3495k = str3;
        this.f3496l = true;
        ArrayList arrayList3 = this.f3497m;
        if (arrayList3.size() <= 0 || TextUtils.isEmpty(str3)) {
            return;
        }
        for (int i16 = 0; i16 < arrayList3.size(); i16++) {
            f0 f0Var3 = (f0) arrayList3.get(i16);
            String str4 = f0Var3.f10534h;
            CharSequence[] charSequenceArr4 = this.f3494i;
            if (charSequenceArr4 != null) {
                if (str3 == null || (charSequenceArr = this.f3493h) == null) {
                    length = 0;
                    break;
                }
                length = charSequenceArr.length - 1;
                while (true) {
                    if (length < 0) {
                        length = 0;
                        break;
                    } else if (!TextUtils.isEmpty(this.f3493h[length]) && this.f3493h[length].equals(str3)) {
                        break;
                    } else {
                        length--;
                    }
                }
                charSequence = charSequenceArr4[length];
            } else {
                charSequence = str3;
            }
            if (TextUtils.equals(str4, charSequence)) {
                f0Var3.f10535i = true;
            } else {
                f0Var3.f10535i = false;
            }
        }
    }

    @Override // androidx.preference.Preference
    public final CharSequence a() {
        e eVar = this.f1776g;
        return eVar != null ? eVar.k(this) : super.a();
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i7) {
        return typedArray.getString(i7);
    }
}

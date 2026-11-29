package com.google.android.material.stateful;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;
import androidx.customview.view.a;
import l.d;
import l.l;

/* JADX INFO: loaded from: classes.dex */
public class ExtendableSavedState extends AbsSavedState {
    public static final Parcelable.Creator<ExtendableSavedState> CREATOR = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f4712a;

    public ExtendableSavedState(Parcelable parcelable) {
        super(parcelable);
        this.f4712a = new l();
    }

    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f4712a + "}";
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        l lVar = this.f4712a;
        int i10 = lVar.f6872c;
        parcel.writeInt(i10);
        String[] strArr = new String[i10];
        Bundle[] bundleArr = new Bundle[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = (String) lVar.h(i11);
            bundleArr[i11] = (Bundle) lVar.l(i11);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public ExtendableSavedState(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i7 = parcel.readInt();
        String[] strArr = new String[i7];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i7];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        l lVar = new l();
        if (i7 == 0) {
            lVar.f6870a = d.f6843a;
            lVar.f6871b = d.f6845c;
        } else {
            lVar.a(i7);
        }
        lVar.f6872c = 0;
        this.f4712a = lVar;
        for (int i10 = 0; i10 < i7; i10++) {
            this.f4712a.put(strArr[i10], bundleArr[i10]);
        }
    }
}

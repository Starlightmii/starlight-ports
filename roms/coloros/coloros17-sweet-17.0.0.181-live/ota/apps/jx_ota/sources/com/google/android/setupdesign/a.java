package com.google.android.setupdesign;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        SetupWizardLayout.SavedState savedState = new SetupWizardLayout.SavedState(parcel);
        savedState.f5967a = false;
        savedState.f5967a = parcel.readInt() != 0;
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        return new SetupWizardLayout.SavedState[i9];
    }
}

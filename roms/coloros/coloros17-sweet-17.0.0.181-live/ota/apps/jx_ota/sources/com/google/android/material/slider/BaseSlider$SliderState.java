package com.google.android.material.slider;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class BaseSlider$SliderState extends View.BaseSavedState {
    public static final Parcelable.Creator<BaseSlider$SliderState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f5682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f5683b;
    public ArrayList c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5684e;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeFloat(this.f5682a);
        parcel.writeFloat(this.f5683b);
        parcel.writeList(this.c);
        parcel.writeFloat(this.d);
        parcel.writeBooleanArray(new boolean[]{this.f5684e});
    }
}

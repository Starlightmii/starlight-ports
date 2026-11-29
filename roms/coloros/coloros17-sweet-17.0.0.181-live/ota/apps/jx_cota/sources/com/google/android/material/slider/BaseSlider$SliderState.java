package com.google.android.material.slider;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class BaseSlider$SliderState extends View.BaseSavedState {
    public static final Parcelable.Creator<BaseSlider$SliderState> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f4663c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4664e;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeFloat(this.f4661a);
        parcel.writeFloat(this.f4662b);
        parcel.writeList(this.f4663c);
        parcel.writeFloat(this.d);
        parcel.writeBooleanArray(new boolean[]{this.f4664e});
    }
}

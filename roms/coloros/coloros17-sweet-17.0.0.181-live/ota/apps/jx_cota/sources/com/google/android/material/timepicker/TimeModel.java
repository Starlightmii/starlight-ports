package com.google.android.material.timepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4921c;
    public final int d;

    public TimeModel(Parcel parcel) {
        int i7 = parcel.readInt();
        int i10 = parcel.readInt();
        int i11 = parcel.readInt();
        int i12 = parcel.readInt();
        this.f4920b = i7;
        this.f4921c = i10;
        this.d = i11;
        this.f4919a = i12;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.f4920b == timeModel.f4920b && this.f4921c == timeModel.f4921c && this.f4919a == timeModel.f4919a && this.d == timeModel.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4919a), Integer.valueOf(this.f4920b), Integer.valueOf(this.f4921c), Integer.valueOf(this.d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f4920b);
        parcel.writeInt(this.f4921c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.f4919a);
    }
}

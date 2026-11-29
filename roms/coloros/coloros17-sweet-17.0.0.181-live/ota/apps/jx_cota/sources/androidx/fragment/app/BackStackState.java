package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new b(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1442b;

    public BackStackState(Parcel parcel) {
        this.f1441a = parcel.createStringArrayList();
        this.f1442b = parcel.createTypedArrayList(BackStackRecordState.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeStringList(this.f1441a);
        parcel.writeTypedList(this.f1442b);
    }
}

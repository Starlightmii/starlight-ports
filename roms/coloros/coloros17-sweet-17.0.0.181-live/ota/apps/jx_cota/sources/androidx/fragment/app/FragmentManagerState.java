package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new b(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f1456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f1457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BackStackRecordState[] f1458c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f1460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f1461g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f1462h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeStringList(this.f1456a);
        parcel.writeStringList(this.f1457b);
        parcel.writeTypedArray(this.f1458c, i7);
        parcel.writeInt(this.d);
        parcel.writeString(this.f1459e);
        parcel.writeStringList(this.f1460f);
        parcel.writeTypedList(this.f1461g);
        parcel.writeTypedList(this.f1462h);
    }
}

package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
class FragmentManager$LaunchedFragmentInfo implements Parcelable {
    public static final Parcelable.Creator<FragmentManager$LaunchedFragmentInfo> CREATOR = new b(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1455b;

    public FragmentManager$LaunchedFragmentInfo(String str, int i7) {
        this.f1454a = str;
        this.f1455b = i7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f1454a);
        parcel.writeInt(this.f1455b);
    }
}

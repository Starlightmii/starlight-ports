package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new b(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f1612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f1613b;
    public BackStackState[] c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1614e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f1615f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f1616g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f1617h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeTypedList(this.f1612a);
        parcel.writeStringList(this.f1613b);
        parcel.writeTypedArray(this.c, i9);
        parcel.writeInt(this.d);
        parcel.writeString(this.f1614e);
        parcel.writeStringList(this.f1615f);
        parcel.writeTypedList(this.f1616g);
        parcel.writeTypedList(this.f1617h);
    }
}

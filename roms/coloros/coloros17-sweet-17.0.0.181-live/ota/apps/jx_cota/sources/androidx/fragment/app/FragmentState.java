package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new b(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1465c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1470i;
    public final Bundle j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f1471k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f1472l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bundle f1473m;

    public FragmentState(Fragment fragment) {
        this.f1463a = fragment.getClass().getName();
        this.f1464b = fragment.mWho;
        this.f1465c = fragment.mFromLayout;
        this.d = fragment.mFragmentId;
        this.f1466e = fragment.mContainerId;
        this.f1467f = fragment.mTag;
        this.f1468g = fragment.mRetainInstance;
        this.f1469h = fragment.mRemoving;
        this.f1470i = fragment.mDetached;
        this.j = fragment.mArguments;
        this.f1471k = fragment.mHidden;
        this.f1472l = fragment.mMaxState.ordinal();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f1463a);
        sb.append(" (");
        sb.append(this.f1464b);
        sb.append(")}:");
        if (this.f1465c) {
            sb.append(" fromLayout");
        }
        int i7 = this.f1466e;
        if (i7 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i7));
        }
        String str = this.f1467f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f1468g) {
            sb.append(" retainInstance");
        }
        if (this.f1469h) {
            sb.append(" removing");
        }
        if (this.f1470i) {
            sb.append(" detached");
        }
        if (this.f1471k) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f1463a);
        parcel.writeString(this.f1464b);
        parcel.writeInt(this.f1465c ? 1 : 0);
        parcel.writeInt(this.d);
        parcel.writeInt(this.f1466e);
        parcel.writeString(this.f1467f);
        parcel.writeInt(this.f1468g ? 1 : 0);
        parcel.writeInt(this.f1469h ? 1 : 0);
        parcel.writeInt(this.f1470i ? 1 : 0);
        parcel.writeBundle(this.j);
        parcel.writeInt(this.f1471k ? 1 : 0);
        parcel.writeBundle(this.f1473m);
        parcel.writeInt(this.f1472l);
    }

    public FragmentState(Parcel parcel) {
        this.f1463a = parcel.readString();
        this.f1464b = parcel.readString();
        this.f1465c = parcel.readInt() != 0;
        this.d = parcel.readInt();
        this.f1466e = parcel.readInt();
        this.f1467f = parcel.readString();
        this.f1468g = parcel.readInt() != 0;
        this.f1469h = parcel.readInt() != 0;
        this.f1470i = parcel.readInt() != 0;
        this.j = parcel.readBundle();
        this.f1471k = parcel.readInt() != 0;
        this.f1473m = parcel.readBundle();
        this.f1472l = parcel.readInt();
    }
}

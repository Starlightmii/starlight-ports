package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new b(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1619b;
    public final boolean c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1623h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1624i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Bundle f1625j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f1626p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f1627r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Bundle f1628s;

    public FragmentState(u uVar) {
        this.f1618a = uVar.getClass().getName();
        this.f1619b = uVar.f1757e;
        this.c = uVar.f1765s;
        this.d = uVar.B;
        this.f1620e = uVar.C;
        this.f1621f = uVar.D;
        this.f1622g = uVar.G;
        this.f1623h = uVar.f1764r;
        this.f1624i = uVar.F;
        this.f1625j = uVar.f1758f;
        this.f1626p = uVar.E;
        this.f1627r = uVar.R.ordinal();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f1618a);
        sb2.append(" (");
        sb2.append(this.f1619b);
        sb2.append(")}:");
        if (this.c) {
            sb2.append(" fromLayout");
        }
        int i9 = this.f1620e;
        if (i9 != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(i9));
        }
        String str = this.f1621f;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(str);
        }
        if (this.f1622g) {
            sb2.append(" retainInstance");
        }
        if (this.f1623h) {
            sb2.append(" removing");
        }
        if (this.f1624i) {
            sb2.append(" detached");
        }
        if (this.f1626p) {
            sb2.append(" hidden");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f1618a);
        parcel.writeString(this.f1619b);
        parcel.writeInt(this.c ? 1 : 0);
        parcel.writeInt(this.d);
        parcel.writeInt(this.f1620e);
        parcel.writeString(this.f1621f);
        parcel.writeInt(this.f1622g ? 1 : 0);
        parcel.writeInt(this.f1623h ? 1 : 0);
        parcel.writeInt(this.f1624i ? 1 : 0);
        parcel.writeBundle(this.f1625j);
        parcel.writeInt(this.f1626p ? 1 : 0);
        parcel.writeBundle(this.f1628s);
        parcel.writeInt(this.f1627r);
    }

    public FragmentState(Parcel parcel) {
        this.f1618a = parcel.readString();
        this.f1619b = parcel.readString();
        this.c = parcel.readInt() != 0;
        this.d = parcel.readInt();
        this.f1620e = parcel.readInt();
        this.f1621f = parcel.readString();
        this.f1622g = parcel.readInt() != 0;
        this.f1623h = parcel.readInt() != 0;
        this.f1624i = parcel.readInt() != 0;
        this.f1625j = parcel.readBundle();
        this.f1626p = parcel.readInt() != 0;
        this.f1628s = parcel.readBundle();
        this.f1627r = parcel.readInt();
    }
}

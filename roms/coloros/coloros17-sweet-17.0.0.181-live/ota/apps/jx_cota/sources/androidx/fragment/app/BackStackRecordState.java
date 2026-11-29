package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f1429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f1431c;
    public final int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f1436i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CharSequence f1437k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f1438l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f1439m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f1440n;

    public BackStackRecordState(a aVar) {
        int size = aVar.f1638a.size();
        this.f1429a = new int[size * 6];
        if (!aVar.f1643g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f1430b = new ArrayList(size);
        this.f1431c = new int[size];
        this.d = new int[size];
        int i7 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            x0 x0Var = (x0) aVar.f1638a.get(i10);
            int i11 = i7 + 1;
            this.f1429a[i7] = x0Var.f1630a;
            ArrayList arrayList = this.f1430b;
            Fragment fragment = x0Var.f1631b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f1429a;
            iArr[i11] = x0Var.f1632c ? 1 : 0;
            iArr[i7 + 2] = x0Var.d;
            iArr[i7 + 3] = x0Var.f1633e;
            int i12 = i7 + 5;
            iArr[i7 + 4] = x0Var.f1634f;
            i7 += 6;
            iArr[i12] = x0Var.f1635g;
            this.f1431c[i10] = x0Var.f1636h.ordinal();
            this.d[i10] = x0Var.f1637i.ordinal();
        }
        this.f1432e = aVar.f1642f;
        this.f1433f = aVar.f1645i;
        this.f1434g = aVar.f1480s;
        this.f1435h = aVar.j;
        this.f1436i = aVar.f1646k;
        this.j = aVar.f1647l;
        this.f1437k = aVar.f1648m;
        this.f1438l = aVar.f1649n;
        this.f1439m = aVar.f1650o;
        this.f1440n = aVar.f1651p;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeIntArray(this.f1429a);
        parcel.writeStringList(this.f1430b);
        parcel.writeIntArray(this.f1431c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.f1432e);
        parcel.writeString(this.f1433f);
        parcel.writeInt(this.f1434g);
        parcel.writeInt(this.f1435h);
        TextUtils.writeToParcel(this.f1436i, parcel, 0);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.f1437k, parcel, 0);
        parcel.writeStringList(this.f1438l);
        parcel.writeStringList(this.f1439m);
        parcel.writeInt(this.f1440n ? 1 : 0);
    }

    public BackStackRecordState(Parcel parcel) {
        this.f1429a = parcel.createIntArray();
        this.f1430b = parcel.createStringArrayList();
        this.f1431c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.f1432e = parcel.readInt();
        this.f1433f = parcel.readString();
        this.f1434g = parcel.readInt();
        this.f1435h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f1436i = (CharSequence) creator.createFromParcel(parcel);
        this.j = parcel.readInt();
        this.f1437k = (CharSequence) creator.createFromParcel(parcel);
        this.f1438l = parcel.createStringArrayList();
        this.f1439m = parcel.createStringArrayList();
        this.f1440n = parcel.readInt() != 0;
    }
}

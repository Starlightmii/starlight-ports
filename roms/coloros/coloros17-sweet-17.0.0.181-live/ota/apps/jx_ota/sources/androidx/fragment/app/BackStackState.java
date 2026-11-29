package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f1592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1593b;
    public final int[] c;
    public final int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1596g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1597h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f1598i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1599j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CharSequence f1600p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f1601r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f1602s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f1603t;

    public BackStackState(a aVar) {
        int size = aVar.f1634a.size();
        this.f1592a = new int[size * 5];
        if (!aVar.f1638g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f1593b = new ArrayList(size);
        this.c = new int[size];
        this.d = new int[size];
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            r0 r0Var = (r0) aVar.f1634a.get(i10);
            int i11 = i9 + 1;
            this.f1592a[i9] = r0Var.f1736a;
            ArrayList arrayList = this.f1593b;
            u uVar = r0Var.f1737b;
            arrayList.add(uVar != null ? uVar.f1757e : null);
            int[] iArr = this.f1592a;
            iArr[i11] = r0Var.c;
            iArr[i9 + 2] = r0Var.d;
            int i12 = i9 + 4;
            iArr[i9 + 3] = r0Var.f1738e;
            i9 += 5;
            iArr[i12] = r0Var.f1739f;
            this.c[i10] = r0Var.f1740g.ordinal();
            this.d[i10] = r0Var.f1741h.ordinal();
        }
        this.f1594e = aVar.f1637f;
        this.f1595f = aVar.f1640i;
        this.f1596g = aVar.f1650s;
        this.f1597h = aVar.f1641j;
        this.f1598i = aVar.f1642k;
        this.f1599j = aVar.f1643l;
        this.f1600p = aVar.f1644m;
        this.f1601r = aVar.f1645n;
        this.f1602s = aVar.f1646o;
        this.f1603t = aVar.f1647p;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeIntArray(this.f1592a);
        parcel.writeStringList(this.f1593b);
        parcel.writeIntArray(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.f1594e);
        parcel.writeString(this.f1595f);
        parcel.writeInt(this.f1596g);
        parcel.writeInt(this.f1597h);
        TextUtils.writeToParcel(this.f1598i, parcel, 0);
        parcel.writeInt(this.f1599j);
        TextUtils.writeToParcel(this.f1600p, parcel, 0);
        parcel.writeStringList(this.f1601r);
        parcel.writeStringList(this.f1602s);
        parcel.writeInt(this.f1603t ? 1 : 0);
    }

    public BackStackState(Parcel parcel) {
        this.f1592a = parcel.createIntArray();
        this.f1593b = parcel.createStringArrayList();
        this.c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.f1594e = parcel.readInt();
        this.f1595f = parcel.readString();
        this.f1596g = parcel.readInt();
        this.f1597h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f1598i = (CharSequence) creator.createFromParcel(parcel);
        this.f1599j = parcel.readInt();
        this.f1600p = (CharSequence) creator.createFromParcel(parcel);
        this.f1601r = parcel.createStringArrayList();
        this.f1602s = parcel.createStringArrayList();
        this.f1603t = parcel.readInt() != 0;
    }
}

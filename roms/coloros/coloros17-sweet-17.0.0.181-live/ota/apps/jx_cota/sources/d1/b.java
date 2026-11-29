package d1;

import android.os.Parcel;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    public final SparseIntArray d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f5348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5352i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5353k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new l.b(), new l.b(), new l.b());
    }

    @Override // d1.a
    public final b a() {
        Parcel parcel = this.f5348e;
        int iDataPosition = parcel.dataPosition();
        int i7 = this.j;
        if (i7 == this.f5349f) {
            i7 = this.f5350g;
        }
        return new b(parcel, iDataPosition, i7, a0.c.q(new StringBuilder(), this.f5351h, "  "), this.f5345a, this.f5346b, this.f5347c);
    }

    @Override // d1.a
    public final boolean e(int i7) {
        while (this.j < this.f5350g) {
            int i10 = this.f5353k;
            if (i10 == i7) {
                return true;
            }
            if (String.valueOf(i10).compareTo(String.valueOf(i7)) > 0) {
                return false;
            }
            int i11 = this.j;
            Parcel parcel = this.f5348e;
            parcel.setDataPosition(i11);
            int i12 = parcel.readInt();
            this.f5353k = parcel.readInt();
            this.j += i12;
        }
        return this.f5353k == i7;
    }

    @Override // d1.a
    public final void h(int i7) {
        int i10 = this.f5352i;
        SparseIntArray sparseIntArray = this.d;
        Parcel parcel = this.f5348e;
        if (i10 >= 0) {
            int i11 = sparseIntArray.get(i10);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i11);
            parcel.writeInt(iDataPosition - i11);
            parcel.setDataPosition(iDataPosition);
        }
        this.f5352i = i7;
        sparseIntArray.put(i7, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i7);
    }

    public b(Parcel parcel, int i7, int i10, String str, l.b bVar, l.b bVar2, l.b bVar3) {
        super(bVar, bVar2, bVar3);
        this.d = new SparseIntArray();
        this.f5352i = -1;
        this.f5353k = -1;
        this.f5348e = parcel;
        this.f5349f = i7;
        this.f5350g = i10;
        this.j = i7;
        this.f5351h = str;
    }
}

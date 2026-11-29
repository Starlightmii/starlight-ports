package o0;

import android.os.Parcel;
import android.util.SparseIntArray;
import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    public final SparseIntArray d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f11933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f11935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f11936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11937i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11939k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new k.b(), new k.b(), new k.b());
    }

    @Override // o0.a
    public final b a() {
        Parcel parcel = this.f11933e;
        int iDataPosition = parcel.dataPosition();
        int i9 = this.f11938j;
        if (i9 == this.f11934f) {
            i9 = this.f11935g;
        }
        return new b(parcel, iDataPosition, i9, e.p(new StringBuilder(), this.f11936h, "  "), this.f11931a, this.f11932b, this.c);
    }

    @Override // o0.a
    public final boolean e(int i9) {
        while (this.f11938j < this.f11935g) {
            int i10 = this.f11939k;
            if (i10 == i9) {
                return true;
            }
            if (String.valueOf(i10).compareTo(String.valueOf(i9)) > 0) {
                return false;
            }
            int i11 = this.f11938j;
            Parcel parcel = this.f11933e;
            parcel.setDataPosition(i11);
            int i12 = parcel.readInt();
            this.f11939k = parcel.readInt();
            this.f11938j += i12;
        }
        return this.f11939k == i9;
    }

    @Override // o0.a
    public final void h(int i9) {
        int i10 = this.f11937i;
        SparseIntArray sparseIntArray = this.d;
        Parcel parcel = this.f11933e;
        if (i10 >= 0) {
            int i11 = sparseIntArray.get(i10);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i11);
            parcel.writeInt(iDataPosition - i11);
            parcel.setDataPosition(iDataPosition);
        }
        this.f11937i = i9;
        sparseIntArray.put(i9, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i9);
    }

    public b(Parcel parcel, int i9, int i10, String str, k.b bVar, k.b bVar2, k.b bVar3) {
        super(bVar, bVar2, bVar3);
        this.d = new SparseIntArray();
        this.f11937i = -1;
        this.f11939k = -1;
        this.f11933e = parcel;
        this.f11934f = i9;
        this.f11935g = i10;
        this.f11938j = i9;
        this.f11936h = str;
    }
}

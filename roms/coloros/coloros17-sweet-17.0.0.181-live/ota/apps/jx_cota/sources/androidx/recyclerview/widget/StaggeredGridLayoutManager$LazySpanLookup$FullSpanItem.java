package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
class StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem implements Parcelable {
    public static final Parcelable.Creator<StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> CREATOR = new y1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f1827c;
    public boolean d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f1825a + ", mGapDir=" + this.f1826b + ", mHasUnwantedGapAfter=" + this.d + ", mGapPerSpan=" + Arrays.toString(this.f1827c) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f1825a);
        parcel.writeInt(this.f1826b);
        parcel.writeInt(this.d ? 1 : 0);
        int[] iArr = this.f1827c;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f1827c);
        }
    }
}

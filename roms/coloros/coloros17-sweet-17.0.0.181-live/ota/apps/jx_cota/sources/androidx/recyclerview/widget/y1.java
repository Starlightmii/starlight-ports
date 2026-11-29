package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class y1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem();
        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f1825a = parcel.readInt();
        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f1826b = parcel.readInt();
        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.d = parcel.readInt() == 1;
        int i7 = parcel.readInt();
        if (i7 > 0) {
            int[] iArr = new int[i7];
            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f1827c = iArr;
            parcel.readIntArray(iArr);
        }
        return staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        return new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem[i7];
    }
}

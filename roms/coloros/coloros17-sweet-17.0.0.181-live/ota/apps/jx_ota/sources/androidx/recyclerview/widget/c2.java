package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class c2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem();
        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2014a = parcel.readInt();
        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2015b = parcel.readInt();
        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.d = parcel.readInt() == 1;
        int i9 = parcel.readInt();
        if (i9 > 0) {
            int[] iArr = new int[i9];
            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.c = iArr;
            parcel.readIntArray(iArr);
        }
        return staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        return new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem[i9];
    }
}

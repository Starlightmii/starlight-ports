package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class e2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        StaggeredGridLayoutManager.SavedState savedState = new StaggeredGridLayoutManager.SavedState();
        savedState.f2016a = parcel.readInt();
        savedState.f2017b = parcel.readInt();
        int i9 = parcel.readInt();
        savedState.c = i9;
        if (i9 > 0) {
            int[] iArr = new int[i9];
            savedState.d = iArr;
            parcel.readIntArray(iArr);
        }
        int i10 = parcel.readInt();
        savedState.f2018e = i10;
        if (i10 > 0) {
            int[] iArr2 = new int[i10];
            savedState.f2019f = iArr2;
            parcel.readIntArray(iArr2);
        }
        savedState.f2021h = parcel.readInt() == 1;
        savedState.f2022i = parcel.readInt() == 1;
        savedState.f2023j = parcel.readInt() == 1;
        savedState.f2020g = parcel.readArrayList(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class.getClassLoader());
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        return new StaggeredGridLayoutManager.SavedState[i9];
    }
}

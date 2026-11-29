package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        StaggeredGridLayoutManager.SavedState savedState = new StaggeredGridLayoutManager.SavedState();
        savedState.f1828a = parcel.readInt();
        savedState.f1829b = parcel.readInt();
        int i7 = parcel.readInt();
        savedState.f1830c = i7;
        if (i7 > 0) {
            int[] iArr = new int[i7];
            savedState.d = iArr;
            parcel.readIntArray(iArr);
        }
        int i10 = parcel.readInt();
        savedState.f1831e = i10;
        if (i10 > 0) {
            int[] iArr2 = new int[i10];
            savedState.f1832f = iArr2;
            parcel.readIntArray(iArr2);
        }
        savedState.f1834h = parcel.readInt() == 1;
        savedState.f1835i = parcel.readInt() == 1;
        savedState.j = parcel.readInt() == 1;
        savedState.f1833g = parcel.readArrayList(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class.getClassLoader());
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        return new StaggeredGridLayoutManager.SavedState[i7];
    }
}

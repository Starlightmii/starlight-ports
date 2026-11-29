package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1484a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f1484a) {
            case 0:
                return new BackStackRecordState(parcel);
            case 1:
                return new BackStackState(parcel);
            case 2:
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = new FragmentManager$LaunchedFragmentInfo();
                fragmentManager$LaunchedFragmentInfo.f1454a = parcel.readString();
                fragmentManager$LaunchedFragmentInfo.f1455b = parcel.readInt();
                return fragmentManager$LaunchedFragmentInfo;
            case 3:
                FragmentManagerState fragmentManagerState = new FragmentManagerState();
                fragmentManagerState.f1459e = null;
                fragmentManagerState.f1460f = new ArrayList();
                fragmentManagerState.f1461g = new ArrayList();
                fragmentManagerState.f1456a = parcel.createStringArrayList();
                fragmentManagerState.f1457b = parcel.createStringArrayList();
                fragmentManagerState.f1458c = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
                fragmentManagerState.d = parcel.readInt();
                fragmentManagerState.f1459e = parcel.readString();
                fragmentManagerState.f1460f = parcel.createStringArrayList();
                fragmentManagerState.f1461g = parcel.createTypedArrayList(BackStackState.CREATOR);
                fragmentManagerState.f1462h = parcel.createTypedArrayList(FragmentManager$LaunchedFragmentInfo.CREATOR);
                return fragmentManagerState;
            default:
                return new FragmentState(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        switch (this.f1484a) {
            case 0:
                return new BackStackRecordState[i7];
            case 1:
                return new BackStackState[i7];
            case 2:
                return new FragmentManager$LaunchedFragmentInfo[i7];
            case 3:
                return new FragmentManagerState[i7];
            default:
                return new FragmentState[i7];
        }
    }
}

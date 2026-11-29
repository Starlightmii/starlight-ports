package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1653a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f1653a) {
            case 0:
                return new BackStackState(parcel);
            case 1:
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = new FragmentManager$LaunchedFragmentInfo();
                fragmentManager$LaunchedFragmentInfo.f1610a = parcel.readString();
                fragmentManager$LaunchedFragmentInfo.f1611b = parcel.readInt();
                return fragmentManager$LaunchedFragmentInfo;
            case 2:
                FragmentManagerState fragmentManagerState = new FragmentManagerState();
                fragmentManagerState.f1614e = null;
                fragmentManagerState.f1615f = new ArrayList();
                fragmentManagerState.f1616g = new ArrayList();
                fragmentManagerState.f1612a = parcel.createTypedArrayList(FragmentState.CREATOR);
                fragmentManagerState.f1613b = parcel.createStringArrayList();
                fragmentManagerState.c = (BackStackState[]) parcel.createTypedArray(BackStackState.CREATOR);
                fragmentManagerState.d = parcel.readInt();
                fragmentManagerState.f1614e = parcel.readString();
                fragmentManagerState.f1615f = parcel.createStringArrayList();
                fragmentManagerState.f1616g = parcel.createTypedArrayList(Bundle.CREATOR);
                fragmentManagerState.f1617h = parcel.createTypedArrayList(FragmentManager$LaunchedFragmentInfo.CREATOR);
                return fragmentManagerState;
            default:
                return new FragmentState(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        switch (this.f1653a) {
            case 0:
                return new BackStackState[i9];
            case 1:
                return new FragmentManager$LaunchedFragmentInfo[i9];
            case 2:
                return new FragmentManagerState[i9];
            default:
                return new FragmentState[i9];
        }
    }
}

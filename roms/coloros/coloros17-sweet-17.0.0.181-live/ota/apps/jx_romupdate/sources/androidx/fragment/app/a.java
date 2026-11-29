package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                BackStackState backStackState = new BackStackState();
                backStackState.a = parcel.createIntArray();
                backStackState.b = parcel.createStringArrayList();
                backStackState.c = parcel.createIntArray();
                backStackState.d = parcel.createIntArray();
                backStackState.e = parcel.readInt();
                backStackState.f = parcel.readInt();
                backStackState.g = parcel.readString();
                backStackState.h = parcel.readInt();
                backStackState.i = parcel.readInt();
                Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
                backStackState.j = (CharSequence) creator.createFromParcel(parcel);
                backStackState.k = parcel.readInt();
                backStackState.l = (CharSequence) creator.createFromParcel(parcel);
                backStackState.m = parcel.createStringArrayList();
                backStackState.n = parcel.createStringArrayList();
                backStackState.o = parcel.readInt() != 0;
                VarHandle.storeStoreFence();
                return backStackState;
            case 1:
                FragmentManagerState fragmentManagerState = new FragmentManagerState();
                fragmentManagerState.d = null;
                fragmentManagerState.a = parcel.createTypedArrayList(FragmentState.CREATOR);
                fragmentManagerState.b = parcel.createStringArrayList();
                fragmentManagerState.c = (BackStackState[]) parcel.createTypedArray(BackStackState.CREATOR);
                fragmentManagerState.d = parcel.readString();
                fragmentManagerState.e = parcel.readInt();
                return fragmentManagerState;
            default:
                FragmentState fragmentState = new FragmentState();
                fragmentState.a = parcel.readString();
                fragmentState.b = parcel.readString();
                fragmentState.c = parcel.readInt() != 0;
                fragmentState.d = parcel.readInt();
                fragmentState.e = parcel.readInt();
                fragmentState.f = parcel.readString();
                fragmentState.g = parcel.readInt() != 0;
                fragmentState.h = parcel.readInt() != 0;
                fragmentState.i = parcel.readInt() != 0;
                fragmentState.j = parcel.readBundle();
                fragmentState.k = parcel.readInt() != 0;
                fragmentState.m = parcel.readBundle();
                fragmentState.l = parcel.readInt();
                VarHandle.storeStoreFence();
                return fragmentState;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new BackStackState[i];
            case 1:
                return new FragmentManagerState[i];
            default:
                return new FragmentState[i];
        }
    }
}

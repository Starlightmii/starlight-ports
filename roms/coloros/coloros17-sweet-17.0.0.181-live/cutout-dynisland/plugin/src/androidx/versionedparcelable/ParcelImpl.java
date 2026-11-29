package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.systemui.plugins.r8.Ip;
import com.oplus.systemui.plugins.r8.Jp;
import com.oplus.systemui.plugins.r8.M1;

/* JADX INFO: loaded from: classes2.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new M1(5);
    public final Jp a;

    public ParcelImpl(Parcel parcel) {
        this.a = new Ip(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new Ip(parcel).i(this.a);
    }
}

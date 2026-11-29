package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public class ObservableByte extends b0 implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableByte> CREATOR = new b(4);
    static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f1335a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeByte(this.f1335a);
    }
}

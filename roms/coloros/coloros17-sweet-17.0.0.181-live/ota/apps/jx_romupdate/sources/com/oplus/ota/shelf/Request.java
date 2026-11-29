package com.oplus.ota.shelf;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.sb;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class Request implements Parcelable {
    public static final Parcelable.Creator<Request> CREATOR = new sb(2);
    public String a;
    public Bundle b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("methodName=");
        sb.append(this.a);
        sb.append(",bundle=");
        Bundle bundle = this.b;
        sb.append(bundle != null ? bundle.toString() : null);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeBundle(this.b);
    }
}

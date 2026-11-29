package com.oplus.epona;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class Response implements Parcelable {
    public static final Parcelable.Creator<Response> CREATOR = new androidx.databinding.b(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f5309c;

    public Response(String str) {
        this.f5307a = -1;
        this.f5308b = str;
        this.f5309c = new Bundle();
    }

    public static Response a() {
        return new Response("somethings not yet...");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Successful=");
        sb.append(this.f5307a == 1);
        sb.append(", Message=");
        sb.append(this.f5308b);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f5307a);
        parcel.writeString(this.f5308b);
        parcel.writeBundle(this.f5309c);
    }

    public Response(Parcel parcel) {
        this.f5307a = parcel.readInt();
        this.f5308b = parcel.readString();
        this.f5309c = parcel.readBundle(getClass().getClassLoader());
    }
}

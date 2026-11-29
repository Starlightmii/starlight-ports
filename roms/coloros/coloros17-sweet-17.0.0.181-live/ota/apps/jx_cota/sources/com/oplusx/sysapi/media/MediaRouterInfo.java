package com.oplusx.sysapi.media;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.b;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class MediaRouterInfo implements Parcelable {
    public static final Parcelable.Creator<MediaRouterInfo> CREATOR = new b(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5339c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f5342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f5343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5344i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MediaRouterInfo mediaRouterInfo = (MediaRouterInfo) obj;
        String str = this.f5337a;
        if (str != null && !str.equals(mediaRouterInfo.f5337a)) {
            return false;
        }
        String str2 = this.f5342g;
        if (str2 != null && !str2.equals(mediaRouterInfo.f5342g)) {
            return false;
        }
        String str3 = this.f5343h;
        return str3 == null || str3.equals(mediaRouterInfo.f5343h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5337a, this.f5342g, this.f5343h, Integer.valueOf(this.f5340e)});
    }

    public final String toString() {
        return "MediaRouterInfo{mName='" + this.f5337a + "', mNameResId=" + this.f5338b + ", mDescription='" + this.f5339c + "', mSupportedTypes=" + this.d + ", mDeviceType=" + this.f5340e + ", mPresentationDisplayId=" + this.f5341f + ", mDeviceAddress='" + this.f5342g + "', mGlobalRouteId='" + this.f5343h + "', mResolvedStatusCode=" + this.f5344i + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f5337a);
        parcel.writeInt(this.f5338b);
        parcel.writeString(this.f5339c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.f5340e);
        parcel.writeInt(this.f5341f);
        parcel.writeString(this.f5342g);
        parcel.writeString(this.f5343h);
        parcel.writeInt(this.f5344i);
    }
}

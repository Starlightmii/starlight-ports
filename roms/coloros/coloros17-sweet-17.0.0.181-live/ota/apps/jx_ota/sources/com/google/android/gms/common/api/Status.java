package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.thirdkit.sdk.util.Constants;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements l, ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Status f5029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Status f5030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Status f5031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Status f5032h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5034b;
    public final PendingIntent c;
    public final ConnectionResult d;

    static {
        new Status(-1, null, null, null);
        f5029e = new Status(0, null, null, null);
        f5030f = new Status(14, null, null, null);
        new Status(8, null, null, null);
        f5031g = new Status(15, null, null, null);
        f5032h = new Status(16, null, null, null);
        new Status(17, null, null, null);
        new Status(18, null, null, null);
        CREATOR = new m(3);
    }

    public Status(int i9, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.f5033a = i9;
        this.f5034b = str;
        this.c = pendingIntent;
        this.d = connectionResult;
    }

    @Override // com.google.android.gms.common.api.l
    public final Status a() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f5033a == status.f5033a && i4.l.g(this.f5034b, status.f5034b) && i4.l.g(this.c, status.c) && i4.l.g(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5033a), this.f5034b, this.c, this.d});
    }

    public final String toString() {
        aa.g gVar = new aa.g(this);
        String string = this.f5034b;
        if (string == null) {
            int i9 = this.f5033a;
            switch (i9) {
                case -1:
                    string = "SUCCESS_CACHE";
                    break;
                case 0:
                    string = Constants.REPAIR_RESULT_SUCCESS;
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i9).length() + 21);
                    sb2.append("unknown status code: ");
                    sb2.append(i9);
                    string = sb2.toString();
                    break;
                case 2:
                    string = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    string = "SERVICE_DISABLED";
                    break;
                case 4:
                    string = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    string = "INVALID_ACCOUNT";
                    break;
                case 6:
                    string = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    string = "NETWORK_ERROR";
                    break;
                case 8:
                    string = "INTERNAL_ERROR";
                    break;
                case 10:
                    string = "DEVELOPER_ERROR";
                    break;
                case 13:
                    string = "ERROR";
                    break;
                case 14:
                    string = "INTERRUPTED";
                    break;
                case 15:
                    string = "TIMEOUT";
                    break;
                case 16:
                    string = "CANCELED";
                    break;
                case 17:
                    string = "API_NOT_CONNECTED";
                    break;
                case 18:
                    string = "DEAD_CLIENT";
                    break;
                case 19:
                    string = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    string = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    string = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    string = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        gVar.a(string, "statusCode");
        gVar.a(this.c, "resolution");
        return gVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5033a);
        s4.a.d0(parcel, 2, this.f5034b, false);
        s4.a.c0(parcel, 3, this.c, i9, false);
        s4.a.c0(parcel, 4, this.d, i9, false);
        s4.a.j0(parcel, iI0);
    }
}

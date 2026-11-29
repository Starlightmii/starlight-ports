package com.google.android.gms.common;

import aa.g;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.heytap.mcssdk.mode.Message;
import com.oplus.thirdkit.sdk.util.Constants;
import e4.b;
import i4.l;
import java.util.Arrays;
import s4.a;

/* JADX INFO: loaded from: classes.dex */
public final class ConnectionResult extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5013b;
    public final PendingIntent c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f5014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ConnectionResult f5011f = new ConnectionResult(0, null, null);
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new b(3);

    public ConnectionResult(int i9, int i10, PendingIntent pendingIntent, String str, Integer num) {
        this.f5012a = i9;
        this.f5013b = i10;
        this.c = pendingIntent;
        this.d = str;
        this.f5014e = num;
    }

    public static String l(int i9) {
        if (i9 == 99) {
            return "UNFINISHED";
        }
        if (i9 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i9) {
            case -1:
                return "UNKNOWN";
            case 0:
                return Constants.REPAIR_RESULT_SUCCESS;
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i9) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i9).length() + 20);
                        sb2.append("UNKNOWN_ERROR_CODE(");
                        sb2.append(i9);
                        sb2.append(")");
                        return sb2.toString();
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionResult)) {
            return false;
        }
        ConnectionResult connectionResult = (ConnectionResult) obj;
        return this.f5013b == connectionResult.f5013b && l.g(this.c, connectionResult.c) && l.g(this.d, connectionResult.d) && l.g(this.f5014e, connectionResult.f5014e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5013b), this.c, this.d, this.f5014e});
    }

    public final boolean k() {
        return this.f5013b == 0;
    }

    public final String toString() {
        g gVar = new g(this);
        gVar.a(l(this.f5013b), "statusCode");
        gVar.a(this.c, "resolution");
        gVar.a(this.d, Message.MESSAGE);
        gVar.a(this.f5014e, "clientMethodKey");
        return gVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = a.i0(20293, parcel);
        a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5012a);
        a.h0(parcel, 2, 4);
        parcel.writeInt(this.f5013b);
        a.c0(parcel, 3, this.c, i9, false);
        a.d0(parcel, 4, this.d, false);
        Integer num = this.f5014e;
        if (num != null) {
            a.h0(parcel, 5, 4);
            parcel.writeInt(num.intValue());
        }
        a.j0(parcel, iI0);
    }

    public ConnectionResult(int i9, PendingIntent pendingIntent, String str) {
        this(1, i9, pendingIntent, str, null);
    }
}

package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Parcelable.Creator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f5058b = new m(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5059a;

    public /* synthetic */ m(int i9) {
        this.f5059a = i9;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f5059a) {
            case 0:
                int iDataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(iDataPosition - 4);
                    return ApiMetadata.d;
                }
                int iJ0 = re.c.j0(parcel);
                boolean zP = false;
                ComplianceOptions complianceOptions = null;
                while (parcel.dataPosition() < iJ0) {
                    int i9 = parcel.readInt();
                    char c = (char) i9;
                    if (c == 1) {
                        complianceOptions = (ComplianceOptions) re.c.s(parcel, i9, ComplianceOptions.CREATOR);
                    } else if (c != 2) {
                        re.c.i0(i9, parcel);
                    } else {
                        zP = re.c.P(i9, parcel);
                    }
                }
                re.c.y(iJ0, parcel);
                return new ApiMetadata(complianceOptions, zP);
            case 1:
                int iJ1 = re.c.j0(parcel);
                int iR = 0;
                boolean zP2 = true;
                int iR2 = 0;
                int iR3 = 0;
                while (parcel.dataPosition() < iJ1) {
                    int i10 = parcel.readInt();
                    char c4 = (char) i10;
                    if (c4 == 1) {
                        iR = re.c.R(i10, parcel);
                    } else if (c4 == 2) {
                        iR2 = re.c.R(i10, parcel);
                    } else if (c4 == 3) {
                        iR3 = re.c.R(i10, parcel);
                    } else if (c4 != 4) {
                        re.c.i0(i10, parcel);
                    } else {
                        zP2 = re.c.P(i10, parcel);
                    }
                }
                re.c.y(iJ1, parcel);
                return new ComplianceOptions(iR, iR2, iR3, zP2);
            case 2:
                int iJ2 = re.c.j0(parcel);
                String strT = null;
                int iR4 = 0;
                while (parcel.dataPosition() < iJ2) {
                    int i11 = parcel.readInt();
                    char c6 = (char) i11;
                    if (c6 == 1) {
                        iR4 = re.c.R(i11, parcel);
                    } else if (c6 != 2) {
                        re.c.i0(i11, parcel);
                    } else {
                        strT = re.c.t(i11, parcel);
                    }
                }
                re.c.y(iJ2, parcel);
                return new Scope(iR4, strT);
            default:
                int iJ3 = re.c.j0(parcel);
                String strT2 = null;
                ConnectionResult connectionResult = null;
                int iR5 = 0;
                PendingIntent pendingIntent = null;
                while (parcel.dataPosition() < iJ3) {
                    int i12 = parcel.readInt();
                    char c10 = (char) i12;
                    if (c10 == 1) {
                        iR5 = re.c.R(i12, parcel);
                    } else if (c10 == 2) {
                        strT2 = re.c.t(i12, parcel);
                    } else if (c10 == 3) {
                        pendingIntent = (PendingIntent) re.c.s(parcel, i12, PendingIntent.CREATOR);
                    } else if (c10 != 4) {
                        re.c.i0(i12, parcel);
                    } else {
                        connectionResult = (ConnectionResult) re.c.s(parcel, i12, ConnectionResult.CREATOR);
                    }
                }
                re.c.y(iJ3, parcel);
                return new Status(iR5, strT2, pendingIntent, connectionResult);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i9) {
        switch (this.f5059a) {
            case 0:
                return new ApiMetadata[i9];
            case 1:
                return new ComplianceOptions[i9];
            case 2:
                return new Scope[i9];
            default:
                return new Status[i9];
        }
    }
}

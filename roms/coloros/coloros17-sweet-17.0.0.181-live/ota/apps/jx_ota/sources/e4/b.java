package e4;

import android.accounts.Account;
import android.app.PendingIntent;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.managed.deviceposture.PrepareEnvironmentRequest;
import com.google.android.gms.auth.managed.deviceposture.PrepareEnvironmentResponse;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.GetServiceRequest;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.common.internal.zax;
import com.google.android.gms.common.internal.zzai;
import com.google.android.gms.common.internal.zzj;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import com.google.android.gms.common.server.FavaDiagnosticsEntity;
import com.google.android.gms.common.zzp;
import com.google.android.gms.common.zzr;
import com.google.android.gms.common.zzt;
import com.oplus.ota.db.PackageListInfo;
import com.opos.process.bridge.annotation.NullBridgeTargetIdentify;
import java.util.ArrayList;
import re.c;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8633a;

    public /* synthetic */ b(int i9) {
        this.f8633a = i9;
    }

    public static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        int i10 = getServiceRequest.f5081a;
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(i10);
        s4.a.h0(parcel, 2, 4);
        parcel.writeInt(getServiceRequest.f5082b);
        s4.a.h0(parcel, 3, 4);
        parcel.writeInt(getServiceRequest.c);
        s4.a.d0(parcel, 4, getServiceRequest.d, false);
        s4.a.a0(parcel, 5, getServiceRequest.f5083e);
        s4.a.f0(parcel, 6, getServiceRequest.f5084f, i9);
        s4.a.Y(parcel, 7, getServiceRequest.f5085g);
        s4.a.c0(parcel, 8, getServiceRequest.f5086h, i9, false);
        s4.a.f0(parcel, 10, getServiceRequest.f5087i, i9);
        s4.a.f0(parcel, 11, getServiceRequest.f5088j, i9);
        s4.a.h0(parcel, 12, 4);
        parcel.writeInt(getServiceRequest.f5089p ? 1 : 0);
        s4.a.h0(parcel, 13, 4);
        parcel.writeInt(getServiceRequest.f5090r);
        boolean z10 = getServiceRequest.f5091s;
        s4.a.h0(parcel, 14, 4);
        parcel.writeInt(z10 ? 1 : 0);
        s4.a.d0(parcel, 15, getServiceRequest.f5092t, false);
        s4.a.j0(parcel, iI0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f8633a) {
            case 0:
                int iJ0 = c.j0(parcel);
                int iR = 0;
                while (parcel.dataPosition() < iJ0) {
                    int i9 = parcel.readInt();
                    if (((char) i9) != 1) {
                        c.i0(i9, parcel);
                    } else {
                        iR = c.R(i9, parcel);
                    }
                }
                c.y(iJ0, parcel);
                return new PrepareEnvironmentRequest(iR);
            case 1:
                int iJ1 = c.j0(parcel);
                int iR2 = 0;
                while (parcel.dataPosition() < iJ1) {
                    int i10 = parcel.readInt();
                    if (((char) i10) != 1) {
                        c.i0(i10, parcel);
                    } else {
                        iR2 = c.R(i10, parcel);
                    }
                }
                c.y(iJ1, parcel);
                return new PrepareEnvironmentResponse(iR2);
            case 2:
                return new NullBridgeTargetIdentify();
            case 3:
                int iJ2 = c.j0(parcel);
                PendingIntent pendingIntent = null;
                String strT = null;
                Integer numValueOf = null;
                int iR3 = 0;
                int iR4 = 0;
                while (parcel.dataPosition() < iJ2) {
                    int i11 = parcel.readInt();
                    char c = (char) i11;
                    if (c == 1) {
                        iR3 = c.R(i11, parcel);
                    } else if (c == 2) {
                        iR4 = c.R(i11, parcel);
                    } else if (c == 3) {
                        pendingIntent = (PendingIntent) c.s(parcel, i11, PendingIntent.CREATOR);
                    } else if (c == 4) {
                        strT = c.t(i11, parcel);
                    } else if (c != 5) {
                        c.i0(i11, parcel);
                    } else {
                        int iU = c.U(i11, parcel);
                        if (iU == 0) {
                            numValueOf = null;
                        } else {
                            c.m0(parcel, iU, 4);
                            numValueOf = Integer.valueOf(parcel.readInt());
                        }
                    }
                }
                c.y(iJ2, parcel);
                return new ConnectionResult(iR3, iR4, pendingIntent, strT, numValueOf);
            case 4:
                int iJ3 = c.j0(parcel);
                int iR5 = 0;
                boolean zP = false;
                long jS = -1;
                String strT2 = null;
                while (parcel.dataPosition() < iJ3) {
                    int i12 = parcel.readInt();
                    char c4 = (char) i12;
                    if (c4 == 1) {
                        strT2 = c.t(i12, parcel);
                    } else if (c4 == 2) {
                        iR5 = c.R(i12, parcel);
                    } else if (c4 == 3) {
                        jS = c.S(i12, parcel);
                    } else if (c4 != 4) {
                        c.i0(i12, parcel);
                    } else {
                        zP = c.P(i12, parcel);
                    }
                }
                c.y(iJ3, parcel);
                return new Feature(strT2, iR5, jS, zP);
            case 5:
                int iJ4 = c.j0(parcel);
                boolean zP2 = false;
                boolean zP3 = false;
                boolean zP4 = false;
                boolean zP5 = false;
                boolean zP6 = false;
                String strT3 = null;
                IBinder iBinderQ = null;
                while (parcel.dataPosition() < iJ4) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 1:
                            strT3 = c.t(i13, parcel);
                            break;
                        case 2:
                            zP2 = c.P(i13, parcel);
                            break;
                        case 3:
                            zP3 = c.P(i13, parcel);
                            break;
                        case 4:
                            iBinderQ = c.Q(i13, parcel);
                            break;
                        case 5:
                            zP4 = c.P(i13, parcel);
                            break;
                        case 6:
                            zP5 = c.P(i13, parcel);
                            break;
                        case 7:
                        default:
                            c.i0(i13, parcel);
                            break;
                        case '\b':
                            zP6 = c.P(i13, parcel);
                            break;
                    }
                }
                c.y(iJ4, parcel);
                return new zzp(strT3, zP2, zP3, iBinderQ, zP4, zP5, zP6);
            case 6:
                int iJ5 = c.j0(parcel);
                long jS2 = -1;
                boolean zP7 = false;
                int iR6 = 0;
                int iR7 = 0;
                String strT4 = null;
                while (parcel.dataPosition() < iJ5) {
                    int i14 = parcel.readInt();
                    char c6 = (char) i14;
                    if (c6 == 1) {
                        zP7 = c.P(i14, parcel);
                    } else if (c6 == 2) {
                        strT4 = c.t(i14, parcel);
                    } else if (c6 == 3) {
                        iR6 = c.R(i14, parcel);
                    } else if (c6 == 4) {
                        iR7 = c.R(i14, parcel);
                    } else if (c6 != 5) {
                        c.i0(i14, parcel);
                    } else {
                        jS2 = c.S(i14, parcel);
                    }
                }
                c.y(iJ5, parcel);
                return new zzr(zP7, strT4, iR6, iR7, jS2);
            case 7:
                int iJ6 = c.j0(parcel);
                boolean zP8 = false;
                String strT5 = null;
                IBinder iBinderQ2 = null;
                boolean zP9 = false;
                while (parcel.dataPosition() < iJ6) {
                    int i15 = parcel.readInt();
                    char c10 = (char) i15;
                    if (c10 == 1) {
                        strT5 = c.t(i15, parcel);
                    } else if (c10 == 2) {
                        iBinderQ2 = c.Q(i15, parcel);
                    } else if (c10 == 3) {
                        zP8 = c.P(i15, parcel);
                    } else if (c10 != 4) {
                        c.i0(i15, parcel);
                    } else {
                        zP9 = c.P(i15, parcel);
                    }
                }
                c.y(iJ6, parcel);
                return new zzt(strT5, iBinderQ2, zP8, zP9);
            case 8:
                int iJ7 = c.j0(parcel);
                int iR8 = 0;
                ParcelFileDescriptor parcelFileDescriptor = null;
                int iR9 = 0;
                while (parcel.dataPosition() < iJ7) {
                    int i16 = parcel.readInt();
                    char c11 = (char) i16;
                    if (c11 == 1) {
                        iR8 = c.R(i16, parcel);
                    } else if (c11 == 2) {
                        parcelFileDescriptor = (ParcelFileDescriptor) c.s(parcel, i16, ParcelFileDescriptor.CREATOR);
                    } else if (c11 != 3) {
                        c.i0(i16, parcel);
                    } else {
                        iR9 = c.R(i16, parcel);
                    }
                }
                c.y(iJ7, parcel);
                return new BitmapTeleporter(iR8, parcelFileDescriptor, iR9);
            case 9:
                int iJ8 = c.j0(parcel);
                String[] strArr = null;
                CursorWindow[] cursorWindowArr = null;
                Bundle bundleO = null;
                int iR10 = 0;
                int iR11 = 0;
                while (parcel.dataPosition() < iJ8) {
                    int i17 = parcel.readInt();
                    char c12 = (char) i17;
                    if (c12 == 1) {
                        int iU2 = c.U(i17, parcel);
                        int iDataPosition = parcel.dataPosition();
                        if (iU2 == 0) {
                            strArr = null;
                        } else {
                            String[] strArrCreateStringArray = parcel.createStringArray();
                            parcel.setDataPosition(iDataPosition + iU2);
                            strArr = strArrCreateStringArray;
                        }
                    } else if (c12 == 2) {
                        cursorWindowArr = (CursorWindow[]) c.v(parcel, i17, CursorWindow.CREATOR);
                    } else if (c12 == 3) {
                        iR11 = c.R(i17, parcel);
                    } else if (c12 == 4) {
                        bundleO = c.o(i17, parcel);
                    } else if (c12 != 1000) {
                        c.i0(i17, parcel);
                    } else {
                        iR10 = c.R(i17, parcel);
                    }
                }
                c.y(iJ8, parcel);
                DataHolder dataHolder = new DataHolder(iR10, strArr, cursorWindowArr, iR11, bundleO);
                dataHolder.c = new Bundle();
                int i18 = 0;
                while (true) {
                    String[] strArr2 = dataHolder.f5063b;
                    if (i18 >= strArr2.length) {
                        CursorWindow[] cursorWindowArr2 = dataHolder.d;
                        dataHolder.f5066g = new int[cursorWindowArr2.length];
                        int numRows = 0;
                        for (int i19 = 0; i19 < cursorWindowArr2.length; i19++) {
                            dataHolder.f5066g[i19] = numRows;
                            numRows += cursorWindowArr2[i19].getNumRows() - (numRows - cursorWindowArr2[i19].getStartPosition());
                        }
                        return dataHolder;
                    }
                    dataHolder.c.putInt(strArr2[i18], i18);
                    i18++;
                }
                break;
            case 10:
                int iJ9 = c.j0(parcel);
                String strT6 = null;
                int iR12 = 0;
                while (parcel.dataPosition() < iJ9) {
                    int i20 = parcel.readInt();
                    char c13 = (char) i20;
                    if (c13 == 1) {
                        iR12 = c.R(i20, parcel);
                    } else if (c13 != 2) {
                        c.i0(i20, parcel);
                    } else {
                        strT6 = c.t(i20, parcel);
                    }
                }
                c.y(iJ9, parcel);
                return new ClientIdentity(iR12, strT6);
            case 11:
                int iJ10 = c.j0(parcel);
                ArrayList arrayListW = null;
                int iR13 = 0;
                while (parcel.dataPosition() < iJ10) {
                    int i21 = parcel.readInt();
                    char c14 = (char) i21;
                    if (c14 == 1) {
                        iR13 = c.R(i21, parcel);
                    } else if (c14 != 2) {
                        c.i0(i21, parcel);
                    } else {
                        arrayListW = c.w(parcel, i21, MethodInvocation.CREATOR);
                    }
                }
                c.y(iJ10, parcel);
                return new TelemetryData(iR13, arrayListW);
            case 12:
                int iJ11 = c.j0(parcel);
                int iR14 = -1;
                int iR15 = 0;
                int iR16 = 0;
                int iR17 = 0;
                int iR18 = 0;
                String strT7 = null;
                String strT8 = null;
                long jS3 = 0;
                long jS4 = 0;
                while (parcel.dataPosition() < iJ11) {
                    int i22 = parcel.readInt();
                    switch ((char) i22) {
                        case 1:
                            iR15 = c.R(i22, parcel);
                            break;
                        case 2:
                            iR16 = c.R(i22, parcel);
                            break;
                        case 3:
                            iR17 = c.R(i22, parcel);
                            break;
                        case 4:
                            jS3 = c.S(i22, parcel);
                            break;
                        case 5:
                            jS4 = c.S(i22, parcel);
                            break;
                        case 6:
                            strT7 = c.t(i22, parcel);
                            break;
                        case 7:
                            strT8 = c.t(i22, parcel);
                            break;
                        case '\b':
                            iR18 = c.R(i22, parcel);
                            break;
                        case '\t':
                            iR14 = c.R(i22, parcel);
                            break;
                        default:
                            c.i0(i22, parcel);
                            break;
                    }
                }
                c.y(iJ11, parcel);
                return new MethodInvocation(iR15, iR16, iR17, jS3, jS4, strT7, strT8, iR18, iR14);
            case 13:
                int iJ12 = c.j0(parcel);
                Account account = null;
                int iR19 = 0;
                int iR20 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (parcel.dataPosition() < iJ12) {
                    int i23 = parcel.readInt();
                    char c15 = (char) i23;
                    if (c15 == 1) {
                        iR19 = c.R(i23, parcel);
                    } else if (c15 == 2) {
                        account = (Account) c.s(parcel, i23, Account.CREATOR);
                    } else if (c15 == 3) {
                        iR20 = c.R(i23, parcel);
                    } else if (c15 != 4) {
                        c.i0(i23, parcel);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) c.s(parcel, i23, GoogleSignInAccount.CREATOR);
                    }
                }
                c.y(iJ12, parcel);
                return new zat(iR19, account, iR20, googleSignInAccount);
            case 14:
                int iJ13 = c.j0(parcel);
                int iR21 = 0;
                boolean zP10 = false;
                boolean zP11 = false;
                IBinder iBinderQ3 = null;
                ConnectionResult connectionResult = null;
                while (parcel.dataPosition() < iJ13) {
                    int i24 = parcel.readInt();
                    char c16 = (char) i24;
                    if (c16 == 1) {
                        iR21 = c.R(i24, parcel);
                    } else if (c16 == 2) {
                        iBinderQ3 = c.Q(i24, parcel);
                    } else if (c16 == 3) {
                        connectionResult = (ConnectionResult) c.s(parcel, i24, ConnectionResult.CREATOR);
                    } else if (c16 == 4) {
                        zP10 = c.P(i24, parcel);
                    } else if (c16 != 5) {
                        c.i0(i24, parcel);
                    } else {
                        zP11 = c.P(i24, parcel);
                    }
                }
                c.y(iJ13, parcel);
                return new zav(iR21, iBinderQ3, connectionResult, zP10, zP11);
            case 15:
                int iJ14 = c.j0(parcel);
                Scope[] scopeArr = null;
                int iR22 = 0;
                int iR23 = 0;
                int iR24 = 0;
                while (parcel.dataPosition() < iJ14) {
                    int i25 = parcel.readInt();
                    char c17 = (char) i25;
                    if (c17 == 1) {
                        iR22 = c.R(i25, parcel);
                    } else if (c17 == 2) {
                        iR23 = c.R(i25, parcel);
                    } else if (c17 == 3) {
                        iR24 = c.R(i25, parcel);
                    } else if (c17 != 4) {
                        c.i0(i25, parcel);
                    } else {
                        scopeArr = (Scope[]) c.v(parcel, i25, Scope.CREATOR);
                    }
                }
                c.y(iJ14, parcel);
                return new zax(iR22, iR23, iR24, scopeArr);
            case 16:
                int iJ15 = c.j0(parcel);
                int iR25 = 0;
                boolean zP12 = false;
                boolean zP13 = false;
                int iR26 = 0;
                int iR27 = 0;
                while (parcel.dataPosition() < iJ15) {
                    int i26 = parcel.readInt();
                    char c18 = (char) i26;
                    if (c18 == 1) {
                        iR25 = c.R(i26, parcel);
                    } else if (c18 == 2) {
                        zP12 = c.P(i26, parcel);
                    } else if (c18 == 3) {
                        zP13 = c.P(i26, parcel);
                    } else if (c18 == 4) {
                        iR26 = c.R(i26, parcel);
                    } else if (c18 != 5) {
                        c.i0(i26, parcel);
                    } else {
                        iR27 = c.R(i26, parcel);
                    }
                }
                c.y(iJ15, parcel);
                return new RootTelemetryConfiguration(iR25, zP12, zP13, iR26, iR27);
            case 17:
                int iJ16 = c.j0(parcel);
                int iR28 = 0;
                while (parcel.dataPosition() < iJ16) {
                    int i27 = parcel.readInt();
                    if (((char) i27) != 1) {
                        c.i0(i27, parcel);
                    } else {
                        iR28 = c.R(i27, parcel);
                    }
                }
                c.y(iJ16, parcel);
                return new zzai(iR28);
            case 18:
                return new BinderWrapper(parcel);
            case 19:
                int iJ17 = c.j0(parcel);
                Bundle bundleO2 = null;
                ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
                int iR29 = 0;
                Feature[] featureArr = null;
                while (parcel.dataPosition() < iJ17) {
                    int i28 = parcel.readInt();
                    char c19 = (char) i28;
                    if (c19 == 1) {
                        bundleO2 = c.o(i28, parcel);
                    } else if (c19 == 2) {
                        featureArr = (Feature[]) c.v(parcel, i28, Feature.CREATOR);
                    } else if (c19 == 3) {
                        iR29 = c.R(i28, parcel);
                    } else if (c19 != 4) {
                        c.i0(i28, parcel);
                    } else {
                        connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) c.s(parcel, i28, ConnectionTelemetryConfiguration.CREATOR);
                    }
                }
                c.y(iJ17, parcel);
                zzj zzjVar = new zzj();
                zzjVar.f5138a = bundleO2;
                zzjVar.f5139b = featureArr;
                zzjVar.c = iR29;
                zzjVar.d = connectionTelemetryConfiguration;
                return zzjVar;
            case 20:
                int iJ18 = c.j0(parcel);
                RootTelemetryConfiguration rootTelemetryConfiguration = null;
                int[] iArrQ = null;
                int[] iArrQ2 = null;
                boolean zP14 = false;
                boolean zP15 = false;
                int iR30 = 0;
                while (parcel.dataPosition() < iJ18) {
                    int i29 = parcel.readInt();
                    switch ((char) i29) {
                        case 1:
                            rootTelemetryConfiguration = (RootTelemetryConfiguration) c.s(parcel, i29, RootTelemetryConfiguration.CREATOR);
                            break;
                        case 2:
                            zP14 = c.P(i29, parcel);
                            break;
                        case 3:
                            zP15 = c.P(i29, parcel);
                            break;
                        case 4:
                            iArrQ = c.q(i29, parcel);
                            break;
                        case 5:
                            iR30 = c.R(i29, parcel);
                            break;
                        case 6:
                            iArrQ2 = c.q(i29, parcel);
                            break;
                        default:
                            c.i0(i29, parcel);
                            break;
                    }
                }
                c.y(iJ18, parcel);
                return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, zP14, zP15, iArrQ, iR30, iArrQ2);
            case 21:
                int iJ19 = c.j0(parcel);
                Scope[] scopeArr2 = GetServiceRequest.f5079u;
                Bundle bundle = new Bundle();
                Feature[] featureArr2 = GetServiceRequest.f5080v;
                Feature[] featureArr3 = featureArr2;
                String strT9 = null;
                IBinder iBinderQ4 = null;
                Account account2 = null;
                String strT10 = null;
                int iR31 = 0;
                int iR32 = 0;
                int iR33 = 0;
                boolean zP16 = false;
                int iR34 = 0;
                boolean zP17 = false;
                while (parcel.dataPosition() < iJ19) {
                    int i30 = parcel.readInt();
                    switch ((char) i30) {
                        case 1:
                            iR31 = c.R(i30, parcel);
                            break;
                        case 2:
                            iR32 = c.R(i30, parcel);
                            break;
                        case 3:
                            iR33 = c.R(i30, parcel);
                            break;
                        case 4:
                            strT9 = c.t(i30, parcel);
                            break;
                        case 5:
                            iBinderQ4 = c.Q(i30, parcel);
                            break;
                        case 6:
                            scopeArr2 = (Scope[]) c.v(parcel, i30, Scope.CREATOR);
                            break;
                        case 7:
                            bundle = c.o(i30, parcel);
                            break;
                        case '\b':
                            account2 = (Account) c.s(parcel, i30, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            c.i0(i30, parcel);
                            break;
                        case '\n':
                            featureArr2 = (Feature[]) c.v(parcel, i30, Feature.CREATOR);
                            break;
                        case 11:
                            featureArr3 = (Feature[]) c.v(parcel, i30, Feature.CREATOR);
                            break;
                        case '\f':
                            zP16 = c.P(i30, parcel);
                            break;
                        case '\r':
                            iR34 = c.R(i30, parcel);
                            break;
                        case 14:
                            zP17 = c.P(i30, parcel);
                            break;
                        case 15:
                            strT10 = c.t(i30, parcel);
                            break;
                    }
                }
                c.y(iJ19, parcel);
                return new GetServiceRequest(iR31, iR32, iR33, strT9, iBinderQ4, scopeArr2, bundle, account2, featureArr2, featureArr3, zP16, iR34, zP17, strT10);
            case 22:
                PackageListInfo packageListInfo = new PackageListInfo();
                packageListInfo.f7943a = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.f7944b = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.c = parcel.readArrayList(Integer.class.getClassLoader());
                packageListInfo.d = parcel.readArrayList(Long.class.getClassLoader());
                packageListInfo.f7945e = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.f7946f = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.f7947g = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.f7948h = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.f7949i = parcel.readArrayList(Integer.class.getClassLoader());
                packageListInfo.f7950j = parcel.readArrayList(Long.class.getClassLoader());
                packageListInfo.f7951p = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.f7952r = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.f7953s = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.f7954t = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.f7955u = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.f7956v = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.f7957w = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.x = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.f7958y = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.f7959z = parcel.readArrayList(Long.class.getClassLoader());
                packageListInfo.A = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.B = parcel.readArrayList(Integer.class.getClassLoader());
                packageListInfo.C = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.D = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.E = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.F = parcel.readArrayList(Integer.class.getClassLoader());
                packageListInfo.G = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.H = parcel.readArrayList(Long.class.getClassLoader());
                packageListInfo.I = parcel.readArrayList(String.class.getClassLoader());
                packageListInfo.J = parcel.readInt();
                packageListInfo.K = parcel.readInt();
                packageListInfo.L = parcel.readInt();
                packageListInfo.M = parcel.readInt();
                packageListInfo.N = parcel.readBoolean();
                return packageListInfo;
            case 23:
                int iJ20 = c.j0(parcel);
                boolean zP18 = false;
                int iR35 = 0;
                while (parcel.dataPosition() < iJ20) {
                    int i31 = parcel.readInt();
                    char c20 = (char) i31;
                    if (c20 == 1) {
                        zP18 = c.P(i31, parcel);
                    } else if (c20 != 2) {
                        c.i0(i31, parcel);
                    } else {
                        iR35 = c.R(i31, parcel);
                    }
                }
                c.y(iJ20, parcel);
                return new ModuleAvailabilityResponse(iR35, zP18);
            case 24:
                int iJ21 = c.j0(parcel);
                PendingIntent pendingIntent2 = null;
                while (parcel.dataPosition() < iJ21) {
                    int i32 = parcel.readInt();
                    if (((char) i32) != 1) {
                        c.i0(i32, parcel);
                    } else {
                        pendingIntent2 = (PendingIntent) c.s(parcel, i32, PendingIntent.CREATOR);
                    }
                }
                c.y(iJ21, parcel);
                return new ModuleInstallIntentResponse(pendingIntent2);
            case 25:
                int iJ22 = c.j0(parcel);
                int iR36 = 0;
                boolean zP19 = false;
                while (parcel.dataPosition() < iJ22) {
                    int i33 = parcel.readInt();
                    char c21 = (char) i33;
                    if (c21 == 1) {
                        iR36 = c.R(i33, parcel);
                    } else if (c21 != 2) {
                        c.i0(i33, parcel);
                    } else {
                        zP19 = c.P(i33, parcel);
                    }
                }
                c.y(iJ22, parcel);
                return new ModuleInstallResponse(iR36, zP19);
            case 26:
                int iJ23 = c.j0(parcel);
                int iR37 = 0;
                int iR38 = 0;
                int iR39 = 0;
                Long lT = null;
                Long lT2 = null;
                while (parcel.dataPosition() < iJ23) {
                    int i34 = parcel.readInt();
                    char c22 = (char) i34;
                    if (c22 == 1) {
                        iR37 = c.R(i34, parcel);
                    } else if (c22 == 2) {
                        iR38 = c.R(i34, parcel);
                    } else if (c22 == 3) {
                        lT = c.T(i34, parcel);
                    } else if (c22 == 4) {
                        lT2 = c.T(i34, parcel);
                    } else if (c22 != 5) {
                        c.i0(i34, parcel);
                    } else {
                        iR39 = c.R(i34, parcel);
                    }
                }
                c.y(iJ23, parcel);
                return new ModuleInstallStatusUpdate(iR37, iR38, lT, lT2, iR39);
            case 27:
                int iJ24 = c.j0(parcel);
                ArrayList arrayListW2 = null;
                String strT11 = null;
                boolean zP20 = false;
                String strT12 = null;
                while (parcel.dataPosition() < iJ24) {
                    int i35 = parcel.readInt();
                    char c23 = (char) i35;
                    if (c23 == 1) {
                        arrayListW2 = c.w(parcel, i35, Feature.CREATOR);
                    } else if (c23 == 2) {
                        zP20 = c.P(i35, parcel);
                    } else if (c23 == 3) {
                        strT12 = c.t(i35, parcel);
                    } else if (c23 != 4) {
                        c.i0(i35, parcel);
                    } else {
                        strT11 = c.t(i35, parcel);
                    }
                }
                c.y(iJ24, parcel);
                return new ApiFeatureRequest(arrayListW2, zP20, strT12, strT11);
            case 28:
                int iJ25 = c.j0(parcel);
                int iR40 = 0;
                String strT13 = null;
                int iR41 = 0;
                while (parcel.dataPosition() < iJ25) {
                    int i36 = parcel.readInt();
                    char c24 = (char) i36;
                    if (c24 == 1) {
                        iR40 = c.R(i36, parcel);
                    } else if (c24 == 2) {
                        strT13 = c.t(i36, parcel);
                    } else if (c24 != 3) {
                        c.i0(i36, parcel);
                    } else {
                        iR41 = c.R(i36, parcel);
                    }
                }
                c.y(iJ25, parcel);
                return new FavaDiagnosticsEntity(iR40, strT13, iR41);
            default:
                return new ParcelImpl(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        switch (this.f8633a) {
            case 0:
                return new PrepareEnvironmentRequest[i9];
            case 1:
                return new PrepareEnvironmentResponse[i9];
            case 2:
                return new NullBridgeTargetIdentify[i9];
            case 3:
                return new ConnectionResult[i9];
            case 4:
                return new Feature[i9];
            case 5:
                return new zzp[i9];
            case 6:
                return new zzr[i9];
            case 7:
                return new zzt[i9];
            case 8:
                return new BitmapTeleporter[i9];
            case 9:
                return new DataHolder[i9];
            case 10:
                return new ClientIdentity[i9];
            case 11:
                return new TelemetryData[i9];
            case 12:
                return new MethodInvocation[i9];
            case 13:
                return new zat[i9];
            case 14:
                return new zav[i9];
            case 15:
                return new zax[i9];
            case 16:
                return new RootTelemetryConfiguration[i9];
            case 17:
                return new zzai[i9];
            case 18:
                return new BinderWrapper[i9];
            case 19:
                return new zzj[i9];
            case 20:
                return new ConnectionTelemetryConfiguration[i9];
            case 21:
                return new GetServiceRequest[i9];
            case 22:
                return new PackageListInfo[i9];
            case 23:
                return new ModuleAvailabilityResponse[i9];
            case 24:
                return new ModuleInstallIntentResponse[i9];
            case 25:
                return new ModuleInstallResponse[i9];
            case 26:
                return new ModuleInstallStatusUpdate[i9];
            case 27:
                return new ApiFeatureRequest[i9];
            case 28:
                return new FavaDiagnosticsEntity[i9];
            default:
                return new ParcelImpl[i9];
        }
    }
}

package a4;

import android.accounts.Account;
import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.view.e;
import androidx.view.result.ActivityResult;
import androidx.view.result.IntentSenderRequest;
import com.google.android.gms.auth.AccountChangeEvent;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.auth.AccountChangeEventsResponse;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.api.accounttransfer.DeviceMetaData;
import com.google.android.gms.auth.api.accounttransfer.zzo;
import com.google.android.gms.auth.api.accounttransfer.zzs;
import com.google.android.gms.auth.api.accounttransfer.zzu;
import com.google.android.gms.auth.api.accounttransfer.zzw;
import com.google.android.gms.auth.api.proxy.ProxyRequest;
import com.google.android.gms.auth.api.proxy.ProxyResponse;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import com.google.android.gms.internal.auth.zzaq;
import com.google.android.gms.internal.auth.zzav;
import com.google.android.gms.internal.auth.zzax;
import com.google.android.gms.internal.auth.zzaz;
import com.google.android.gms.internal.auth.zzbb;
import com.google.android.gms.internal.auth.zzbw;
import com.oplus.ota.enterprise.download.EnterpriseDownloadInfo;
import com.oplus.ota.shelf.RUSShelfInfo;
import com.oplus.ota.shelf.Request;
import com.oplus.ota.shelf.Response;
import com.oplus.ota.shelf.ShelfInfo;
import com.oplusos.sau.aidl.AppUpdateInfo;
import com.oplusos.sau.aidl.DataresUpdateInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import re.c;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f141a;

    public /* synthetic */ a(int i9) {
        this.f141a = i9;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f141a) {
            case 0:
                int iJ0 = c.j0(parcel);
                HashSet hashSet = new HashSet();
                zzs zzsVar = null;
                int iR = 0;
                int iR2 = 0;
                ArrayList arrayListW = null;
                while (parcel.dataPosition() < iJ0) {
                    int i9 = parcel.readInt();
                    char c = (char) i9;
                    if (c == 1) {
                        iR2 = c.R(i9, parcel);
                        hashSet.add(1);
                    } else if (c == 2) {
                        arrayListW = c.w(parcel, i9, zzu.CREATOR);
                        hashSet.add(2);
                    } else if (c == 3) {
                        iR = c.R(i9, parcel);
                        hashSet.add(3);
                    } else if (c != 4) {
                        c.i0(i9, parcel);
                    } else {
                        zzsVar = (zzs) c.s(parcel, i9, zzs.CREATOR);
                        hashSet.add(4);
                    }
                }
                if (parcel.dataPosition() == iJ0) {
                    return new zzo(hashSet, iR2, arrayListW, iR, zzsVar);
                }
                throw new SafeParcelReader$ParseException(e.f(iJ0, "Overread allowed size end="), parcel);
            case 1:
                int iJ1 = c.j0(parcel);
                ArrayList arrayListU = null;
                ArrayList arrayListU2 = null;
                ArrayList arrayListU3 = null;
                ArrayList arrayListU4 = null;
                ArrayList arrayListU5 = null;
                int iR3 = 0;
                while (parcel.dataPosition() < iJ1) {
                    int i10 = parcel.readInt();
                    switch ((char) i10) {
                        case 1:
                            iR3 = c.R(i10, parcel);
                            break;
                        case 2:
                            arrayListU = c.u(i10, parcel);
                            break;
                        case 3:
                            arrayListU2 = c.u(i10, parcel);
                            break;
                        case 4:
                            arrayListU3 = c.u(i10, parcel);
                            break;
                        case 5:
                            arrayListU4 = c.u(i10, parcel);
                            break;
                        case 6:
                            arrayListU5 = c.u(i10, parcel);
                            break;
                        default:
                            c.i0(i10, parcel);
                            break;
                    }
                }
                c.y(iJ1, parcel);
                return new zzs(iR3, arrayListU, arrayListU2, arrayListU3, arrayListU4, arrayListU5);
            case 2:
                int iJ2 = c.j0(parcel);
                HashSet hashSet2 = new HashSet();
                String strT = null;
                String strT2 = null;
                String strT3 = null;
                int iR4 = 0;
                zzw zzwVar = null;
                while (parcel.dataPosition() < iJ2) {
                    int i11 = parcel.readInt();
                    char c4 = (char) i11;
                    if (c4 == 1) {
                        iR4 = c.R(i11, parcel);
                        hashSet2.add(1);
                    } else if (c4 == 2) {
                        zzwVar = (zzw) c.s(parcel, i11, zzw.CREATOR);
                        hashSet2.add(2);
                    } else if (c4 == 3) {
                        strT = c.t(i11, parcel);
                        hashSet2.add(3);
                    } else if (c4 == 4) {
                        strT2 = c.t(i11, parcel);
                        hashSet2.add(4);
                    } else if (c4 != 5) {
                        c.i0(i11, parcel);
                    } else {
                        strT3 = c.t(i11, parcel);
                        hashSet2.add(5);
                    }
                }
                if (parcel.dataPosition() == iJ2) {
                    return new zzu(hashSet2, iR4, zzwVar, strT, strT2, strT3);
                }
                throw new SafeParcelReader$ParseException(e.f(iJ2, "Overread allowed size end="), parcel);
            case 3:
                int iJ3 = c.j0(parcel);
                HashSet hashSet3 = new HashSet();
                byte[] bArrP = null;
                PendingIntent pendingIntent = null;
                DeviceMetaData deviceMetaData = null;
                int iR5 = 0;
                int iR6 = 0;
                String strT4 = null;
                while (parcel.dataPosition() < iJ3) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 1:
                            iR6 = c.R(i12, parcel);
                            hashSet3.add(1);
                            break;
                        case 2:
                            strT4 = c.t(i12, parcel);
                            hashSet3.add(2);
                            break;
                        case 3:
                            iR5 = c.R(i12, parcel);
                            hashSet3.add(3);
                            break;
                        case 4:
                            bArrP = c.p(i12, parcel);
                            hashSet3.add(4);
                            break;
                        case 5:
                            pendingIntent = (PendingIntent) c.s(parcel, i12, PendingIntent.CREATOR);
                            hashSet3.add(5);
                            break;
                        case 6:
                            deviceMetaData = (DeviceMetaData) c.s(parcel, i12, DeviceMetaData.CREATOR);
                            hashSet3.add(6);
                            break;
                        default:
                            c.i0(i12, parcel);
                            break;
                    }
                }
                if (parcel.dataPosition() == iJ3) {
                    return new zzw(hashSet3, iR6, strT4, iR5, bArrP, pendingIntent, deviceMetaData);
                }
                throw new SafeParcelReader$ParseException(e.f(iJ3, "Overread allowed size end="), parcel);
            case 4:
                int iJ4 = c.j0(parcel);
                int iR7 = 0;
                boolean zP = false;
                boolean zP2 = false;
                long jS = 0;
                while (parcel.dataPosition() < iJ4) {
                    int i13 = parcel.readInt();
                    char c6 = (char) i13;
                    if (c6 == 1) {
                        iR7 = c.R(i13, parcel);
                    } else if (c6 == 2) {
                        zP = c.P(i13, parcel);
                    } else if (c6 == 3) {
                        jS = c.S(i13, parcel);
                    } else if (c6 != 4) {
                        c.i0(i13, parcel);
                    } else {
                        zP2 = c.P(i13, parcel);
                    }
                }
                c.y(iJ4, parcel);
                return new DeviceMetaData(iR7, zP, jS, zP2);
            case 5:
                return new ActivityResult(parcel);
            case 6:
                return new IntentSenderRequest(parcel);
            case 7:
                int iJ5 = c.j0(parcel);
                String strT5 = null;
                byte[] bArrP2 = null;
                Bundle bundleO = null;
                long jS2 = 0;
                int iR8 = 0;
                int iR9 = 0;
                while (parcel.dataPosition() < iJ5) {
                    int i14 = parcel.readInt();
                    char c10 = (char) i14;
                    if (c10 == 1) {
                        strT5 = c.t(i14, parcel);
                    } else if (c10 == 2) {
                        iR9 = c.R(i14, parcel);
                    } else if (c10 == 3) {
                        jS2 = c.S(i14, parcel);
                    } else if (c10 == 4) {
                        bArrP2 = c.p(i14, parcel);
                    } else if (c10 == 5) {
                        bundleO = c.o(i14, parcel);
                    } else if (c10 != 1000) {
                        c.i0(i14, parcel);
                    } else {
                        iR8 = c.R(i14, parcel);
                    }
                }
                c.y(iJ5, parcel);
                return new ProxyRequest(iR8, strT5, iR9, jS2, bArrP2, bundleO);
            case 8:
                int iJ6 = c.j0(parcel);
                PendingIntent pendingIntent2 = null;
                Bundle bundleO2 = null;
                byte[] bArrP3 = null;
                int iR10 = 0;
                int iR11 = 0;
                int iR12 = 0;
                while (parcel.dataPosition() < iJ6) {
                    int i15 = parcel.readInt();
                    char c11 = (char) i15;
                    if (c11 == 1) {
                        iR11 = c.R(i15, parcel);
                    } else if (c11 == 2) {
                        pendingIntent2 = (PendingIntent) c.s(parcel, i15, PendingIntent.CREATOR);
                    } else if (c11 == 3) {
                        iR12 = c.R(i15, parcel);
                    } else if (c11 == 4) {
                        bundleO2 = c.o(i15, parcel);
                    } else if (c11 == 5) {
                        bArrP3 = c.p(i15, parcel);
                    } else if (c11 != 1000) {
                        c.i0(i15, parcel);
                    } else {
                        iR10 = c.R(i15, parcel);
                    }
                }
                c.y(iJ6, parcel);
                return new ProxyResponse(iR10, iR11, pendingIntent2, iR12, bundleO2, bArrP3);
            case 9:
                int iJ7 = c.j0(parcel);
                String strT6 = null;
                String strT7 = null;
                String strT8 = null;
                String strT9 = null;
                Uri uri = null;
                String strT10 = null;
                String strT11 = null;
                ArrayList arrayListW2 = null;
                String strT12 = null;
                String strT13 = null;
                long jS3 = 0;
                int iR13 = 0;
                while (parcel.dataPosition() < iJ7) {
                    int i16 = parcel.readInt();
                    switch ((char) i16) {
                        case 1:
                            iR13 = c.R(i16, parcel);
                            break;
                        case 2:
                            strT6 = c.t(i16, parcel);
                            break;
                        case 3:
                            strT7 = c.t(i16, parcel);
                            break;
                        case 4:
                            strT8 = c.t(i16, parcel);
                            break;
                        case 5:
                            strT9 = c.t(i16, parcel);
                            break;
                        case 6:
                            uri = (Uri) c.s(parcel, i16, Uri.CREATOR);
                            break;
                        case 7:
                            strT10 = c.t(i16, parcel);
                            break;
                        case '\b':
                            jS3 = c.S(i16, parcel);
                            break;
                        case '\t':
                            strT11 = c.t(i16, parcel);
                            break;
                        case '\n':
                            arrayListW2 = c.w(parcel, i16, Scope.CREATOR);
                            break;
                        case 11:
                            strT12 = c.t(i16, parcel);
                            break;
                        case '\f':
                            strT13 = c.t(i16, parcel);
                            break;
                        default:
                            c.i0(i16, parcel);
                            break;
                    }
                }
                c.y(iJ7, parcel);
                return new GoogleSignInAccount(iR13, strT6, strT7, strT8, strT9, uri, strT10, jS3, strT11, arrayListW2, strT12, strT13);
            case 10:
                int iJ8 = c.j0(parcel);
                ArrayList<GoogleSignInOptionsExtensionParcelable> arrayListW3 = null;
                ArrayList arrayListW4 = null;
                Account account = null;
                String strT14 = null;
                String strT15 = null;
                String strT16 = null;
                int iR14 = 0;
                boolean zP3 = false;
                boolean zP4 = false;
                boolean zP5 = false;
                while (parcel.dataPosition() < iJ8) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 1:
                            iR14 = c.R(i17, parcel);
                            break;
                        case 2:
                            arrayListW4 = c.w(parcel, i17, Scope.CREATOR);
                            break;
                        case 3:
                            account = (Account) c.s(parcel, i17, Account.CREATOR);
                            break;
                        case 4:
                            zP3 = c.P(i17, parcel);
                            break;
                        case 5:
                            zP4 = c.P(i17, parcel);
                            break;
                        case 6:
                            zP5 = c.P(i17, parcel);
                            break;
                        case 7:
                            strT14 = c.t(i17, parcel);
                            break;
                        case '\b':
                            strT15 = c.t(i17, parcel);
                            break;
                        case '\t':
                            arrayListW3 = c.w(parcel, i17, GoogleSignInOptionsExtensionParcelable.CREATOR);
                            break;
                        case '\n':
                            strT16 = c.t(i17, parcel);
                            break;
                        default:
                            c.i0(i17, parcel);
                            break;
                    }
                }
                c.y(iJ8, parcel);
                HashMap map = new HashMap();
                if (arrayListW3 != null) {
                    for (GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable : arrayListW3) {
                        map.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.f5007b), googleSignInOptionsExtensionParcelable);
                    }
                }
                return new GoogleSignInOptions(iR14, arrayListW4, account, zP3, zP4, zP5, strT14, strT15, map, strT16);
            case 11:
                int iJ9 = c.j0(parcel);
                String strT17 = null;
                String strT18 = null;
                int iR15 = 0;
                int iR16 = 0;
                int iR17 = 0;
                long jS4 = 0;
                while (parcel.dataPosition() < iJ9) {
                    int i18 = parcel.readInt();
                    switch ((char) i18) {
                        case 1:
                            iR15 = c.R(i18, parcel);
                            break;
                        case 2:
                            jS4 = c.S(i18, parcel);
                            break;
                        case 3:
                            strT17 = c.t(i18, parcel);
                            break;
                        case 4:
                            iR16 = c.R(i18, parcel);
                            break;
                        case 5:
                            iR17 = c.R(i18, parcel);
                            break;
                        case 6:
                            strT18 = c.t(i18, parcel);
                            break;
                        default:
                            c.i0(i18, parcel);
                            break;
                    }
                }
                c.y(iJ9, parcel);
                return new AccountChangeEvent(iR15, jS4, strT17, iR16, iR17, strT18);
            case 12:
                int iJ10 = c.j0(parcel);
                String strT19 = null;
                int iR18 = 0;
                int iR19 = 0;
                Account account2 = null;
                while (parcel.dataPosition() < iJ10) {
                    int i19 = parcel.readInt();
                    char c12 = (char) i19;
                    if (c12 == 1) {
                        iR18 = c.R(i19, parcel);
                    } else if (c12 == 2) {
                        iR19 = c.R(i19, parcel);
                    } else if (c12 == 3) {
                        strT19 = c.t(i19, parcel);
                    } else if (c12 != 4) {
                        c.i0(i19, parcel);
                    } else {
                        account2 = (Account) c.s(parcel, i19, Account.CREATOR);
                    }
                }
                c.y(iJ10, parcel);
                return new AccountChangeEventsRequest(iR18, iR19, strT19, account2);
            case 13:
                int iJ11 = c.j0(parcel);
                ArrayList arrayListW5 = null;
                int iR20 = 0;
                while (parcel.dataPosition() < iJ11) {
                    int i20 = parcel.readInt();
                    char c13 = (char) i20;
                    if (c13 == 1) {
                        iR20 = c.R(i20, parcel);
                    } else if (c13 != 2) {
                        c.i0(i20, parcel);
                    } else {
                        arrayListW5 = c.w(parcel, i20, AccountChangeEvent.CREATOR);
                    }
                }
                c.y(iJ11, parcel);
                return new AccountChangeEventsResponse(arrayListW5, iR20);
            case 14:
                int iJ12 = c.j0(parcel);
                String strT20 = null;
                Long lT = null;
                ArrayList arrayListU6 = null;
                String strT21 = null;
                int iR21 = 0;
                boolean zP6 = false;
                boolean zP7 = false;
                while (parcel.dataPosition() < iJ12) {
                    int i21 = parcel.readInt();
                    switch ((char) i21) {
                        case 1:
                            iR21 = c.R(i21, parcel);
                            break;
                        case 2:
                            strT20 = c.t(i21, parcel);
                            break;
                        case 3:
                            lT = c.T(i21, parcel);
                            break;
                        case 4:
                            zP6 = c.P(i21, parcel);
                            break;
                        case 5:
                            zP7 = c.P(i21, parcel);
                            break;
                        case 6:
                            arrayListU6 = c.u(i21, parcel);
                            break;
                        case 7:
                            strT21 = c.t(i21, parcel);
                            break;
                        default:
                            c.i0(i21, parcel);
                            break;
                    }
                }
                c.y(iJ12, parcel);
                return new TokenData(iR21, strT20, lT, zP6, zP7, arrayListU6, strT21);
            case 15:
                int iJ13 = c.j0(parcel);
                int iR22 = 0;
                int iR23 = 0;
                Uri uri2 = null;
                int iR24 = 0;
                while (parcel.dataPosition() < iJ13) {
                    int i22 = parcel.readInt();
                    char c14 = (char) i22;
                    if (c14 == 1) {
                        iR22 = c.R(i22, parcel);
                    } else if (c14 == 2) {
                        uri2 = (Uri) c.s(parcel, i22, Uri.CREATOR);
                    } else if (c14 == 3) {
                        iR24 = c.R(i22, parcel);
                    } else if (c14 != 4) {
                        c.i0(i22, parcel);
                    } else {
                        iR23 = c.R(i22, parcel);
                    }
                }
                c.y(iJ13, parcel);
                return new WebImage(iR22, uri2, iR24, iR23);
            case 16:
                int iJ14 = c.j0(parcel);
                String strT22 = null;
                while (parcel.dataPosition() < iJ14) {
                    int i23 = parcel.readInt();
                    char c15 = (char) i23;
                    if (c15 == 1) {
                        c.R(i23, parcel);
                    } else if (c15 != 2) {
                        c.i0(i23, parcel);
                    } else {
                        strT22 = c.t(i23, parcel);
                    }
                }
                c.y(iJ14, parcel);
                return new zzaq(strT22);
            case 17:
                int iJ15 = c.j0(parcel);
                int iR25 = 0;
                String strT23 = null;
                while (parcel.dataPosition() < iJ15) {
                    int i24 = parcel.readInt();
                    char c16 = (char) i24;
                    if (c16 == 1) {
                        c.R(i24, parcel);
                    } else if (c16 == 2) {
                        strT23 = c.t(i24, parcel);
                    } else if (c16 != 3) {
                        c.i0(i24, parcel);
                    } else {
                        iR25 = c.R(i24, parcel);
                    }
                }
                c.y(iJ15, parcel);
                return new zzav(strT23, iR25);
            case 18:
                int iJ16 = c.j0(parcel);
                String strT24 = null;
                while (parcel.dataPosition() < iJ16) {
                    int i25 = parcel.readInt();
                    char c17 = (char) i25;
                    if (c17 == 1) {
                        c.R(i25, parcel);
                    } else if (c17 != 2) {
                        c.i0(i25, parcel);
                    } else {
                        strT24 = c.t(i25, parcel);
                    }
                }
                c.y(iJ16, parcel);
                return new zzax(strT24);
            case 19:
                int iJ17 = c.j0(parcel);
                String strT25 = null;
                byte[] bArrP4 = null;
                while (parcel.dataPosition() < iJ17) {
                    int i26 = parcel.readInt();
                    char c18 = (char) i26;
                    if (c18 == 1) {
                        c.R(i26, parcel);
                    } else if (c18 == 2) {
                        strT25 = c.t(i26, parcel);
                    } else if (c18 != 3) {
                        c.i0(i26, parcel);
                    } else {
                        bArrP4 = c.p(i26, parcel);
                    }
                }
                c.y(iJ17, parcel);
                return new zzaz(strT25, bArrP4);
            case 20:
                int iJ18 = c.j0(parcel);
                String strT26 = null;
                PendingIntent pendingIntent3 = null;
                while (parcel.dataPosition() < iJ18) {
                    int i27 = parcel.readInt();
                    char c19 = (char) i27;
                    if (c19 == 1) {
                        c.R(i27, parcel);
                    } else if (c19 == 2) {
                        strT26 = c.t(i27, parcel);
                    } else if (c19 != 3) {
                        c.i0(i27, parcel);
                    } else {
                        pendingIntent3 = (PendingIntent) c.s(parcel, i27, PendingIntent.CREATOR);
                    }
                }
                c.y(iJ18, parcel);
                return new zzbb(strT26, pendingIntent3);
            case 21:
                int iJ19 = c.j0(parcel);
                String strT27 = null;
                int iR26 = 0;
                while (parcel.dataPosition() < iJ19) {
                    int i28 = parcel.readInt();
                    char c20 = (char) i28;
                    if (c20 == 1) {
                        iR26 = c.R(i28, parcel);
                    } else if (c20 != 2) {
                        c.i0(i28, parcel);
                    } else {
                        strT27 = c.t(i28, parcel);
                    }
                }
                c.y(iJ19, parcel);
                return new zzbw(iR26, strT27);
            case 22:
                EnterpriseDownloadInfo enterpriseDownloadInfo = new EnterpriseDownloadInfo();
                enterpriseDownloadInfo.f7999a = parcel.readString();
                enterpriseDownloadInfo.f8000b = parcel.readString();
                enterpriseDownloadInfo.c = parcel.readLong();
                enterpriseDownloadInfo.d = parcel.readLong();
                enterpriseDownloadInfo.f8001e = parcel.readInt();
                enterpriseDownloadInfo.f8002f = parcel.readString();
                enterpriseDownloadInfo.f8003g = parcel.readInt();
                enterpriseDownloadInfo.f8004h = parcel.readInt();
                return enterpriseDownloadInfo;
            case 23:
                RUSShelfInfo rUSShelfInfo = new RUSShelfInfo();
                rUSShelfInfo.f8118a = parcel.readString();
                rUSShelfInfo.f8119b = parcel.readString();
                rUSShelfInfo.c = parcel.readString();
                rUSShelfInfo.d = parcel.readString();
                rUSShelfInfo.f8120e = parcel.readString();
                rUSShelfInfo.f8121f = parcel.readString();
                rUSShelfInfo.f8123h = parcel.readString();
                rUSShelfInfo.f8122g = parcel.readArrayList(String.class.getClassLoader(), String.class);
                rUSShelfInfo.f8124i = parcel.readInt();
                rUSShelfInfo.f8125j = parcel.readInt();
                rUSShelfInfo.f8126p = parcel.readString();
                return rUSShelfInfo;
            case 24:
                Request request = new Request();
                request.f8127a = parcel.readString();
                request.f8128b = parcel.readBundle(Request.class.getClassLoader());
                return request;
            case 25:
                Response response = new Response();
                response.f8129a = parcel.readString();
                response.f8130b = parcel.readInt();
                response.c = parcel.readBundle(Response.class.getClassLoader());
                return response;
            case 26:
                ShelfInfo shelfInfo = new ShelfInfo();
                shelfInfo.f8131a = parcel.readString();
                shelfInfo.f8132b = parcel.readInt();
                shelfInfo.c = parcel.readString();
                shelfInfo.d = parcel.readInt();
                shelfInfo.f8133e = parcel.readString();
                shelfInfo.f8134f = parcel.readInt();
                shelfInfo.f8135g = parcel.readInt();
                shelfInfo.f8136h = parcel.readString();
                shelfInfo.f8137i = parcel.readString();
                return shelfInfo;
            case 27:
                AppUpdateInfo appUpdateInfo = new AppUpdateInfo();
                appUpdateInfo.f8356e = -1;
                appUpdateInfo.f8362p = parcel.readString();
                appUpdateInfo.f8354a = parcel.readInt();
                appUpdateInfo.f8363r = parcel.readString();
                appUpdateInfo.f8364s = parcel.readString();
                appUpdateInfo.f8359h = parcel.readLong();
                appUpdateInfo.f8360i = parcel.readLong();
                appUpdateInfo.f8361j = parcel.readLong();
                appUpdateInfo.f8355b = parcel.readInt();
                appUpdateInfo.c = parcel.readInt();
                appUpdateInfo.d = parcel.readInt();
                appUpdateInfo.f8356e = parcel.readInt();
                appUpdateInfo.f8357f = parcel.readInt();
                appUpdateInfo.f8358g = parcel.readInt();
                return appUpdateInfo;
            case 28:
                DataresUpdateInfo dataresUpdateInfo = new DataresUpdateInfo();
                dataresUpdateInfo.f8369g = -1;
                dataresUpdateInfo.f8365a = parcel.readString();
                dataresUpdateInfo.f8366b = parcel.readInt();
                dataresUpdateInfo.c = parcel.readInt();
                dataresUpdateInfo.d = parcel.readLong();
                dataresUpdateInfo.f8367e = parcel.readLong();
                dataresUpdateInfo.f8368f = parcel.readLong();
                dataresUpdateInfo.f8369g = parcel.readInt();
                dataresUpdateInfo.f8370h = parcel.readInt();
                return dataresUpdateInfo;
            default:
                int iJ20 = c.j0(parcel);
                Bundle bundleO3 = null;
                int iR27 = 0;
                int iR28 = 0;
                while (parcel.dataPosition() < iJ20) {
                    int i29 = parcel.readInt();
                    char c21 = (char) i29;
                    if (c21 == 1) {
                        iR27 = c.R(i29, parcel);
                    } else if (c21 == 2) {
                        iR28 = c.R(i29, parcel);
                    } else if (c21 != 3) {
                        c.i0(i29, parcel);
                    } else {
                        bundleO3 = c.o(i29, parcel);
                    }
                }
                c.y(iJ20, parcel);
                return new GoogleSignInOptionsExtensionParcelable(iR27, iR28, bundleO3);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        switch (this.f141a) {
            case 0:
                return new zzo[i9];
            case 1:
                return new zzs[i9];
            case 2:
                return new zzu[i9];
            case 3:
                return new zzw[i9];
            case 4:
                return new DeviceMetaData[i9];
            case 5:
                return new ActivityResult[i9];
            case 6:
                return new IntentSenderRequest[i9];
            case 7:
                return new ProxyRequest[i9];
            case 8:
                return new ProxyResponse[i9];
            case 9:
                return new GoogleSignInAccount[i9];
            case 10:
                return new GoogleSignInOptions[i9];
            case 11:
                return new AccountChangeEvent[i9];
            case 12:
                return new AccountChangeEventsRequest[i9];
            case 13:
                return new AccountChangeEventsResponse[i9];
            case 14:
                return new TokenData[i9];
            case 15:
                return new WebImage[i9];
            case 16:
                return new zzaq[i9];
            case 17:
                return new zzav[i9];
            case 18:
                return new zzax[i9];
            case 19:
                return new zzaz[i9];
            case 20:
                return new zzbb[i9];
            case 21:
                return new zzbw[i9];
            case 22:
                return new EnterpriseDownloadInfo[i9];
            case 23:
                return new RUSShelfInfo[i9];
            case 24:
                return new Request[i9];
            case 25:
                return new Response[i9];
            case 26:
                return new ShelfInfo[i9];
            case 27:
                return new AppUpdateInfo[i9];
            case 28:
                return new DataresUpdateInfo[i9];
            default:
                return new GoogleSignInOptionsExtensionParcelable[i9];
        }
    }
}

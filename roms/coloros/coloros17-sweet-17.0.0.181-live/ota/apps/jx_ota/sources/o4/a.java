package o4;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.appaac.haptic.sync.b;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.server.converter.zac;
import com.google.android.gms.common.server.response.FastJsonResponse$Field;
import com.google.android.gms.common.server.response.SafeParcelResponse;
import com.google.android.gms.common.server.response.zal;
import com.google.android.gms.common.server.response.zam;
import com.google.android.gms.common.server.response.zan;
import com.google.android.gms.signin.internal.zag;
import com.google.android.gms.signin.internal.zai;
import com.google.android.gms.signin.internal.zak;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.setupcompat.logging.CustomEvent;
import com.google.android.setupcompat.logging.MetricKey;
import java.util.ArrayList;
import java.util.Locale;
import re.c;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11994a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f11994a) {
            case 0:
                int iJ0 = c.j0(parcel);
                StringToIntConverter stringToIntConverter = null;
                int iR = 0;
                while (parcel.dataPosition() < iJ0) {
                    int i9 = parcel.readInt();
                    char c = (char) i9;
                    if (c == 1) {
                        iR = c.R(i9, parcel);
                    } else if (c != 2) {
                        c.i0(i9, parcel);
                    } else {
                        stringToIntConverter = (StringToIntConverter) c.s(parcel, i9, StringToIntConverter.CREATOR);
                    }
                }
                c.y(iJ0, parcel);
                return new zaa(iR, stringToIntConverter);
            case 1:
                int iJ1 = c.j0(parcel);
                ArrayList arrayListW = null;
                int iR2 = 0;
                while (parcel.dataPosition() < iJ1) {
                    int i10 = parcel.readInt();
                    char c4 = (char) i10;
                    if (c4 == 1) {
                        iR2 = c.R(i10, parcel);
                    } else if (c4 != 2) {
                        c.i0(i10, parcel);
                    } else {
                        arrayListW = c.w(parcel, i10, zac.CREATOR);
                    }
                }
                c.y(iJ1, parcel);
                return new StringToIntConverter(arrayListW, iR2);
            case 2:
                int iJ2 = c.j0(parcel);
                int iR3 = 0;
                String strT = null;
                int iR4 = 0;
                while (parcel.dataPosition() < iJ2) {
                    int i11 = parcel.readInt();
                    char c6 = (char) i11;
                    if (c6 == 1) {
                        iR3 = c.R(i11, parcel);
                    } else if (c6 == 2) {
                        strT = c.t(i11, parcel);
                    } else if (c6 != 3) {
                        c.i0(i11, parcel);
                    } else {
                        iR4 = c.R(i11, parcel);
                    }
                }
                c.y(iJ2, parcel);
                return new zac(iR3, strT, iR4);
            case 3:
                BadgeState$State badgeState$State = new BadgeState$State();
                badgeState$State.d = 255;
                badgeState$State.f5298e = -2;
                badgeState$State.f5299f = -2;
                badgeState$State.f5305r = Boolean.TRUE;
                badgeState$State.f5296a = parcel.readInt();
                badgeState$State.f5297b = (Integer) parcel.readSerializable();
                badgeState$State.c = (Integer) parcel.readSerializable();
                badgeState$State.d = parcel.readInt();
                badgeState$State.f5298e = parcel.readInt();
                badgeState$State.f5299f = parcel.readInt();
                badgeState$State.f5301h = parcel.readString();
                badgeState$State.f5302i = parcel.readInt();
                badgeState$State.f5304p = (Integer) parcel.readSerializable();
                badgeState$State.f5306s = (Integer) parcel.readSerializable();
                badgeState$State.f5307t = (Integer) parcel.readSerializable();
                badgeState$State.f5308u = (Integer) parcel.readSerializable();
                badgeState$State.f5309v = (Integer) parcel.readSerializable();
                badgeState$State.f5310w = (Integer) parcel.readSerializable();
                badgeState$State.x = (Integer) parcel.readSerializable();
                badgeState$State.f5305r = (Boolean) parcel.readSerializable();
                badgeState$State.f5300g = (Locale) parcel.readSerializable();
                return badgeState$State;
            case 4:
                int iJ3 = c.j0(parcel);
                String strT2 = null;
                int iR5 = 0;
                FastJsonResponse$Field fastJsonResponse$Field = null;
                while (parcel.dataPosition() < iJ3) {
                    int i12 = parcel.readInt();
                    char c10 = (char) i12;
                    if (c10 == 1) {
                        iR5 = c.R(i12, parcel);
                    } else if (c10 == 2) {
                        strT2 = c.t(i12, parcel);
                    } else if (c10 != 3) {
                        c.i0(i12, parcel);
                    } else {
                        fastJsonResponse$Field = (FastJsonResponse$Field) c.s(parcel, i12, FastJsonResponse$Field.CREATOR);
                    }
                }
                c.y(iJ3, parcel);
                return new zam(iR5, strT2, fastJsonResponse$Field);
            case 5:
                int iJ4 = c.j0(parcel);
                ArrayList arrayListW2 = null;
                int iR6 = 0;
                String strT3 = null;
                while (parcel.dataPosition() < iJ4) {
                    int i13 = parcel.readInt();
                    char c11 = (char) i13;
                    if (c11 == 1) {
                        iR6 = c.R(i13, parcel);
                    } else if (c11 == 2) {
                        arrayListW2 = c.w(parcel, i13, zal.CREATOR);
                    } else if (c11 != 3) {
                        c.i0(i13, parcel);
                    } else {
                        strT3 = c.t(i13, parcel);
                    }
                }
                c.y(iJ4, parcel);
                return new zan(iR6, strT3, arrayListW2);
            case 6:
                int iJ5 = c.j0(parcel);
                String strT4 = null;
                int iR7 = 0;
                ArrayList arrayListW3 = null;
                while (parcel.dataPosition() < iJ5) {
                    int i14 = parcel.readInt();
                    char c12 = (char) i14;
                    if (c12 == 1) {
                        iR7 = c.R(i14, parcel);
                    } else if (c12 == 2) {
                        strT4 = c.t(i14, parcel);
                    } else if (c12 != 3) {
                        c.i0(i14, parcel);
                    } else {
                        arrayListW3 = c.w(parcel, i14, zam.CREATOR);
                    }
                }
                c.y(iJ5, parcel);
                return new zal(iR7, strT4, arrayListW3);
            case 7:
                int iJ6 = c.j0(parcel);
                int iR8 = 0;
                Parcel parcel2 = null;
                zan zanVar = null;
                while (parcel.dataPosition() < iJ6) {
                    int i15 = parcel.readInt();
                    char c13 = (char) i15;
                    if (c13 == 1) {
                        iR8 = c.R(i15, parcel);
                    } else if (c13 == 2) {
                        int iU = c.U(i15, parcel);
                        int iDataPosition = parcel.dataPosition();
                        if (iU == 0) {
                            parcel2 = null;
                        } else {
                            Parcel parcelObtain = Parcel.obtain();
                            parcelObtain.appendFrom(parcel, iDataPosition, iU);
                            parcel.setDataPosition(iDataPosition + iU);
                            parcel2 = parcelObtain;
                        }
                    } else if (c13 != 3) {
                        c.i0(i15, parcel);
                    } else {
                        zanVar = (zan) c.s(parcel, i15, zan.CREATOR);
                    }
                }
                c.y(iJ6, parcel);
                return new SafeParcelResponse(iR8, parcel2, zanVar);
            case 8:
                return new CustomEvent(parcel.readLong(), (MetricKey) parcel.readParcelable(MetricKey.class.getClassLoader()), parcel.readPersistableBundle(MetricKey.class.getClassLoader()), parcel.readPersistableBundle(MetricKey.class.getClassLoader()));
            case 9:
                return new MetricKey(parcel.readString(), parcel.readString());
            case 10:
                b bVar = new b();
                bVar.f3076a = parcel.readString();
                bVar.f3077b = parcel.readInt();
                bVar.c = parcel.readInt();
                return bVar;
            case 11:
                int iJ7 = c.j0(parcel);
                Intent intent = null;
                int iR9 = 0;
                int iR10 = 0;
                while (parcel.dataPosition() < iJ7) {
                    int i16 = parcel.readInt();
                    char c14 = (char) i16;
                    if (c14 == 1) {
                        iR9 = c.R(i16, parcel);
                    } else if (c14 == 2) {
                        iR10 = c.R(i16, parcel);
                    } else if (c14 != 3) {
                        c.i0(i16, parcel);
                    } else {
                        intent = (Intent) c.s(parcel, i16, Intent.CREATOR);
                    }
                }
                c.y(iJ7, parcel);
                return new com.google.android.gms.signin.internal.zaa(iR9, iR10, intent);
            case 12:
                int iJ8 = c.j0(parcel);
                ArrayList arrayListU = null;
                String strT5 = null;
                while (parcel.dataPosition() < iJ8) {
                    int i17 = parcel.readInt();
                    char c15 = (char) i17;
                    if (c15 == 1) {
                        arrayListU = c.u(i17, parcel);
                    } else if (c15 != 2) {
                        c.i0(i17, parcel);
                    } else {
                        strT5 = c.t(i17, parcel);
                    }
                }
                c.y(iJ8, parcel);
                return new zag(strT5, arrayListU);
            case 13:
                int iJ9 = c.j0(parcel);
                zat zatVar = null;
                int iR11 = 0;
                while (parcel.dataPosition() < iJ9) {
                    int i18 = parcel.readInt();
                    char c16 = (char) i18;
                    if (c16 == 1) {
                        iR11 = c.R(i18, parcel);
                    } else if (c16 != 2) {
                        c.i0(i18, parcel);
                    } else {
                        zatVar = (zat) c.s(parcel, i18, zat.CREATOR);
                    }
                }
                c.y(iJ9, parcel);
                return new zai(iR11, zatVar);
            default:
                int iJ10 = c.j0(parcel);
                ConnectionResult connectionResult = null;
                int iR12 = 0;
                zav zavVar = null;
                while (parcel.dataPosition() < iJ10) {
                    int i19 = parcel.readInt();
                    char c17 = (char) i19;
                    if (c17 == 1) {
                        iR12 = c.R(i19, parcel);
                    } else if (c17 == 2) {
                        connectionResult = (ConnectionResult) c.s(parcel, i19, ConnectionResult.CREATOR);
                    } else if (c17 != 3) {
                        c.i0(i19, parcel);
                    } else {
                        zavVar = (zav) c.s(parcel, i19, zav.CREATOR);
                    }
                }
                c.y(iJ10, parcel);
                return new zak(iR12, connectionResult, zavVar);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        switch (this.f11994a) {
            case 0:
                return new zaa[i9];
            case 1:
                return new StringToIntConverter[i9];
            case 2:
                return new zac[i9];
            case 3:
                return new BadgeState$State[i9];
            case 4:
                return new zam[i9];
            case 5:
                return new zan[i9];
            case 6:
                return new zal[i9];
            case 7:
                return new SafeParcelResponse[i9];
            case 8:
                return new CustomEvent[i9];
            case 9:
                return new MetricKey[i9];
            case 10:
                return new b[i9];
            case 11:
                return new com.google.android.gms.signin.internal.zaa[i9];
            case 12:
                return new zag[i9];
            case 13:
                return new zai[i9];
            default:
                return new zak[i9];
        }
    }
}

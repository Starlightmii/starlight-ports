package p4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.server.response.FastJsonResponse$Field;
import re.c;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iJ0 = c.j0(parcel);
        String strT = null;
        String strT2 = null;
        zaa zaaVar = null;
        int iR = 0;
        int iR2 = 0;
        boolean zP = false;
        int iR3 = 0;
        boolean zP2 = false;
        int iR4 = 0;
        while (parcel.dataPosition() < iJ0) {
            int i9 = parcel.readInt();
            switch ((char) i9) {
                case 1:
                    iR = c.R(i9, parcel);
                    break;
                case 2:
                    iR2 = c.R(i9, parcel);
                    break;
                case 3:
                    zP = c.P(i9, parcel);
                    break;
                case 4:
                    iR3 = c.R(i9, parcel);
                    break;
                case 5:
                    zP2 = c.P(i9, parcel);
                    break;
                case 6:
                    strT = c.t(i9, parcel);
                    break;
                case 7:
                    iR4 = c.R(i9, parcel);
                    break;
                case '\b':
                    strT2 = c.t(i9, parcel);
                    break;
                case '\t':
                    zaaVar = (zaa) c.s(parcel, i9, zaa.CREATOR);
                    break;
                default:
                    c.i0(i9, parcel);
                    break;
            }
        }
        c.y(iJ0, parcel);
        return new FastJsonResponse$Field(iR, iR2, zP, iR3, zP2, strT, iR4, strT2, zaaVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i9) {
        return new FastJsonResponse$Field[i9];
    }
}

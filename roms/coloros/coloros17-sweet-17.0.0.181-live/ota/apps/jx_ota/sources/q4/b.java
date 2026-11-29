package q4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.stats.WakeLockEvent;
import java.util.ArrayList;
import re.c;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iJ0 = c.j0(parcel);
        int iR = 0;
        int iR2 = 0;
        int iR3 = 0;
        int iR4 = 0;
        boolean zP = false;
        String strT = null;
        ArrayList arrayListU = null;
        String strT2 = null;
        String strT3 = null;
        String strT4 = null;
        String strT5 = null;
        long jS = 0;
        long jS2 = 0;
        long jS3 = 0;
        float f3 = 0.0f;
        while (parcel.dataPosition() < iJ0) {
            int i9 = parcel.readInt();
            switch ((char) i9) {
                case 1:
                    iR = c.R(i9, parcel);
                    break;
                case 2:
                    jS = c.S(i9, parcel);
                    break;
                case 3:
                case 7:
                case '\t':
                default:
                    c.i0(i9, parcel);
                    break;
                case 4:
                    strT = c.t(i9, parcel);
                    break;
                case 5:
                    iR3 = c.R(i9, parcel);
                    break;
                case 6:
                    arrayListU = c.u(i9, parcel);
                    break;
                case '\b':
                    jS2 = c.S(i9, parcel);
                    break;
                case '\n':
                    strT3 = c.t(i9, parcel);
                    break;
                case 11:
                    iR2 = c.R(i9, parcel);
                    break;
                case '\f':
                    strT2 = c.t(i9, parcel);
                    break;
                case '\r':
                    strT4 = c.t(i9, parcel);
                    break;
                case 14:
                    iR4 = c.R(i9, parcel);
                    break;
                case 15:
                    c.l0(parcel, i9, 4);
                    f3 = parcel.readFloat();
                    break;
                case 16:
                    jS3 = c.S(i9, parcel);
                    break;
                case 17:
                    strT5 = c.t(i9, parcel);
                    break;
                case 18:
                    zP = c.P(i9, parcel);
                    break;
            }
        }
        c.y(iJ0, parcel);
        return new WakeLockEvent(iR, jS, iR2, strT, iR3, arrayListU, strT2, jS2, iR4, strT3, strT4, f3, jS3, strT5, zP);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i9) {
        return new WakeLockEvent[i9];
    }
}

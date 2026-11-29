package com.google.android.gms.internal.amapi;

import android.os.Parcel;
import java.io.IOException;
import java.io.InputStream;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbfv {
    public static zzazu zza(Parcel parcel, zzavg zzavgVar) throws zzbcg {
        int i9 = parcel.readInt();
        if (i9 == 0) {
            return new zzazu();
        }
        Object[] objArr = new Object[i9 + i9];
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            int i12 = parcel.readInt();
            int i13 = i10 + 4;
            byte[] bArrZzc = zzc(parcel, i12, i13);
            int i14 = i13 + i12;
            int i15 = i11 + i11;
            objArr[i15] = bArrZzc;
            int i16 = parcel.readInt();
            if (i16 == -1) {
                throw new zzbcg(zzbcf.zze.zzh("Parcelable metadata values not allowed"), null);
            }
            if (i16 < 0) {
                throw new zzbcg(zzbcf.zzi.zzh("Unrecognized metadata sentinel"), null);
            }
            int i17 = i14 + 4;
            byte[] bArrZzc2 = zzc(parcel, i16, i17);
            i10 = i17 + i16;
            objArr[i15 + 1] = bArrZzc2;
        }
        return zzayf.zzc(i9, objArr);
    }

    public static void zzb(Parcel parcel, @Nullable zzazu zzazuVar) throws zzbcg, IOException {
        int length;
        int i9;
        int iZza = zzazuVar != null ? zzayf.zza(zzazuVar) : 0;
        if (iZza == 0) {
            parcel.writeInt(0);
            return;
        }
        Object[] objArrZzd = zzayf.zzd(zzazuVar);
        parcel.writeInt(iZza);
        for (int i10 = 0; i10 < iZza; i10++) {
            int i11 = i10 + i10;
            byte[] bArr = (byte[]) objArrZzd[i11];
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
            Object obj = objArrZzd[i11 + 1];
            if (obj instanceof byte[]) {
                byte[] bArr2 = (byte[]) obj;
                parcel.writeInt(bArr2.length);
                parcel.writeByteArray(bArr2);
            } else {
                if (obj instanceof zzbgi) {
                    parcel.writeInt(-1);
                    throw null;
                }
                byte[] bArrZzb = zzbfa.zzb();
                try {
                    InputStream inputStream = (InputStream) obj;
                    int i12 = 0;
                    while (true) {
                        length = bArrZzb.length;
                        if (i12 >= length || (i9 = inputStream.read(bArrZzb, i12, length - i12)) == -1) {
                            break;
                            break;
                        }
                        i12 += i9;
                    }
                    if (i12 == length) {
                        throw new zzbcg(zzbcf.zzf.zzh("Metadata value too large"), null);
                    }
                    parcel.writeInt(i12);
                    if (i12 > 0) {
                        parcel.writeByteArray(bArrZzb, 0, i12);
                    }
                    zzbfa.zza(bArrZzb);
                } catch (Throwable th) {
                    zzbfa.zza(bArrZzb);
                    throw th;
                }
            }
        }
    }

    private static byte[] zzc(Parcel parcel, int i9, int i10) throws zzbcg {
        if (i10 + i9 > 8192) {
            throw new zzbcg(zzbcf.zzf.zzh("Metadata too large"), null);
        }
        byte[] bArr = new byte[i9];
        if (i9 > 0) {
            parcel.readByteArray(bArr);
        }
        return bArr;
    }
}

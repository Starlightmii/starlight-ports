package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.google.common.io.a;
import com.google.common.io.c;
import com.google.common.io.d;
import com.google.common.io.e;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@NotThreadSafe
public final class zzazu {
    static final e zzb;
    private Object[] zzd;
    private int zze;
    private static final Logger zzc = Logger.getLogger(zzazu.class.getName());
    public static final zzazo zza = new zzazm();

    static {
        c cVar = e.f6638a;
        Character ch2 = cVar.d;
        c cVarF = cVar;
        if (ch2 != null) {
            cVarF = cVar.f(cVar.c);
        }
        zzb = cVarF;
    }

    public zzazu() {
    }

    private final int zzi() {
        Object[] objArr = this.zzd;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    private final Object zzj(int i9) {
        return this.zzd[i9 + i9 + 1];
    }

    private final void zzk(int i9) {
        Object[] objArr = new Object[i9];
        if (!zzl()) {
            Object[] objArr2 = this.zzd;
            int i10 = this.zze;
            System.arraycopy(objArr2, 0, objArr, 0, i10 + i10);
        }
        this.zzd = objArr;
    }

    private final boolean zzl() {
        return this.zze == 0;
    }

    private final byte[] zzm(int i9) {
        return (byte[]) this.zzd[i9 + i9];
    }

    private final byte[] zzn(int i9) {
        Object objZzj = zzj(i9);
        if (objZzj instanceof byte[]) {
            return (byte[]) objZzj;
        }
        throw null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Metadata(");
        for (int i9 = 0; i9 < this.zze; i9++) {
            if (i9 != 0) {
                sb2.append(',');
            }
            byte[] bArrZzm = zzm(i9);
            Charset charset = StandardCharsets.US_ASCII;
            String str = new String(bArrZzm, charset);
            sb2.append(str);
            sb2.append('=');
            if (str.endsWith("-bin")) {
                e eVar = zzb;
                byte[] bArrZzn = zzn(i9);
                eVar.getClass();
                int length = bArrZzn.length;
                y.n(0, length, bArrZzn.length);
                a aVar = ((d) eVar).c;
                StringBuilder sb3 = new StringBuilder(a.a.p(length, aVar.f6634f, RoundingMode.CEILING) * aVar.f6633e);
                try {
                    eVar.c(sb3, bArrZzn, length);
                    sb2.append(sb3.toString());
                } catch (IOException e3) {
                    throw new AssertionError(e3);
                }
            } else {
                sb2.append(new String(zzn(i9), charset));
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    public final int zza() {
        return this.zze;
    }

    @Nullable
    public final Object zzb(zzazp zzazpVar) {
        int i9 = this.zze;
        do {
            i9--;
            if (i9 < 0) {
                return null;
            }
        } while (!Arrays.equals(zzazpVar.zzd(), zzm(i9)));
        Object objZzj = zzj(i9);
        if (objZzj instanceof byte[]) {
            return zzazpVar.zza((byte[]) objZzj);
        }
        throw null;
    }

    public final void zzd(zzazp zzazpVar) {
        if (zzl()) {
            return;
        }
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int i11 = this.zze;
            if (i9 >= i11) {
                Arrays.fill(this.zzd, i10 + i10, i11 + i11, (Object) null);
                this.zze = i10;
                return;
            }
            if (!Arrays.equals(zzazpVar.zzd(), zzm(i9))) {
                int i12 = i10 + i10;
                this.zzd[i12] = zzm(i9);
                Object objZzj = zzj(i9);
                if (this.zzd instanceof byte[][]) {
                    zzk(zzi());
                }
                this.zzd[i12 + 1] = objZzj;
                i10++;
            }
            i9++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final void zze(zzazu zzazuVar) {
        if (zzazuVar.zzl()) {
            return;
        }
        int iZzi = zzi();
        int i9 = this.zze;
        int i10 = i9 + i9;
        int i11 = iZzi - i10;
        if (zzl()) {
            int i12 = zzazuVar.zze;
            zzk(i12 + i12 + i10);
        } else {
            int i13 = zzazuVar.zze;
            if (i11 < i13 + i13) {
                int i14 = zzazuVar.zze;
                zzk(i14 + i14 + i10);
            }
        }
        Object[] objArr = zzazuVar.zzd;
        Object[] objArr2 = this.zzd;
        int i15 = this.zze;
        int i16 = zzazuVar.zze;
        System.arraycopy(objArr, 0, objArr2, i15 + i15, i16 + i16);
        this.zze += zzazuVar.zze;
    }

    public final void zzf(zzazp zzazpVar, Object obj) {
        y.l(zzazpVar, "key");
        y.l(obj, "value");
        int i9 = this.zze;
        int i10 = i9 + i9;
        if (i10 == 0 || i10 == zzi()) {
            zzk(Math.max(i10 + i10, 8));
        }
        int i11 = this.zze;
        this.zzd[i11 + i11] = zzazpVar.zzd();
        int i12 = this.zze;
        this.zzd[i12 + i12 + 1] = zzazpVar.zzb(obj);
        this.zze++;
    }

    public final boolean zzg(zzazp zzazpVar) {
        for (int i9 = 0; i9 < this.zze; i9++) {
            if (Arrays.equals(zzazpVar.zzd(), zzm(i9))) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final Object[] zzh() {
        int i9 = this.zze;
        Object[] objArr = new Object[i9 + i9];
        for (int i10 = 0; i10 < this.zze; i10++) {
            int i11 = i10 + i10;
            objArr[i11] = zzm(i10);
            Object objZzj = zzj(i10);
            if (!(objZzj instanceof byte[])) {
                throw null;
            }
            objArr[i11 + 1] = objZzj;
        }
        return objArr;
    }

    public zzazu(int i9, Object[] objArr) {
        this.zze = i9;
        this.zzd = objArr;
    }
}

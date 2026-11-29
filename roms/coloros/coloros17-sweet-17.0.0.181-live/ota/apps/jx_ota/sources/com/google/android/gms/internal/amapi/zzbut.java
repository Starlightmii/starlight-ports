package com.google.android.gms.internal.amapi;

import com.allawn.cryptography.util.cbor.CborTagType;
import com.google.common.base.y;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
final class zzbut implements zzazw {
    private static final ThreadLocal zza = new ThreadLocal();
    private final zzasy zzb;
    private final zzasr zzc;

    public zzbut(zzasr zzasrVar, int i9) {
        y.l(zzasrVar, "defaultInstance cannot be null");
        this.zzc = zzasrVar;
        this.zzb = zzasrVar.zzaC();
    }

    @Override // com.google.android.gms.internal.amapi.zzazw
    public final /* bridge */ /* synthetic */ InputStream zza(Object obj) {
        return new zzbus((zzasr) obj, this.zzb);
    }

    @Override // com.google.android.gms.internal.amapi.zzazw
    public final /* bridge */ /* synthetic */ Object zzb(InputStream inputStream) {
        zzaqo zzaqoVarZzK;
        byte[] bArr;
        try {
            int iAvailable = inputStream.available();
            if (iAvailable > 0 && iAvailable <= 4194304) {
                ThreadLocal threadLocal = zza;
                Reference reference = (Reference) threadLocal.get();
                if (reference == null || (bArr = (byte[]) reference.get()) == null || bArr.length < iAvailable) {
                    bArr = new byte[iAvailable];
                    threadLocal.set(new WeakReference(bArr));
                }
                int i9 = iAvailable;
                while (i9 > 0) {
                    int i10 = inputStream.read(bArr, iAvailable - i9, i9);
                    if (i10 == -1) {
                        break;
                    }
                    i9 -= i10;
                }
                if (i9 != 0) {
                    throw new RuntimeException("size inaccurate: " + iAvailable + " != " + (iAvailable - i9));
                }
                zzaqoVarZzK = zzaqo.zzL(bArr, 0, iAvailable);
            } else {
                if (iAvailable == 0) {
                    return this.zzc;
                }
                zzaqoVarZzK = null;
            }
            if (zzaqoVarZzK == null) {
                zzaqoVarZzK = zzaqo.zzK(inputStream, 4096);
            }
            zzaqoVarZzK.zzI(CborTagType.MAX_VALUE);
            try {
                zzasr zzasrVar = (zzasr) this.zzb.zza(zzaqoVarZzK, zzbuu.zza);
                try {
                    zzaqoVarZzK.zzB(0);
                    return zzasrVar;
                } catch (zzasa e3) {
                    throw e3;
                }
            } catch (zzasa e10) {
                throw new zzbci(zzbcf.zzi.zzh("Invalid protobuf byte sequence").zzg(e10), null);
            }
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }
}

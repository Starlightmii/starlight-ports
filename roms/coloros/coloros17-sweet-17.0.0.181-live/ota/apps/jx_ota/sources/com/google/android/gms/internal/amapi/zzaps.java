package com.google.android.gms.internal.amapi;

import com.google.android.gms.internal.amapi.zzapr;
import com.google.android.gms.internal.amapi.zzaps;
import dc.a;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzaps<MessageType extends zzaps<MessageType, BuilderType>, BuilderType extends zzapr<MessageType, BuilderType>> implements zzasr {
    protected transient int zza = 0;

    public static void zzao(Iterable iterable, List list) {
        zzapr.zzx(iterable, list);
    }

    public int zzam(zzate zzateVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzasr
    public final zzaqj zzan() {
        try {
            int iZzar = zzar();
            zzaqj zzaqjVar = zzaqj.zza;
            byte[] bArr = new byte[iZzar];
            int i9 = zzaqt.zzb;
            zzaqq zzaqqVar = new zzaqq(bArr, 0, iZzar);
            zzaM(zzaqqVar);
            return zzaqf.zza(zzaqqVar, bArr);
        } catch (IOException e3) {
            throw new RuntimeException(a.u("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e3);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzasr
    public final byte[] zzap() {
        try {
            int iZzar = zzar();
            byte[] bArr = new byte[iZzar];
            int i9 = zzaqt.zzb;
            zzaqq zzaqqVar = new zzaqq(bArr, 0, iZzar);
            zzaM(zzaqqVar);
            zzaqqVar.zzB();
            return bArr;
        } catch (IOException e3) {
            throw new RuntimeException(a.u("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e3);
        }
    }
}

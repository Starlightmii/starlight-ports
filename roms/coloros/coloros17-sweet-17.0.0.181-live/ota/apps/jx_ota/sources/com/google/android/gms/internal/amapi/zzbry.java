package com.google.android.gms.internal.amapi;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
final class zzbry implements zzbso {
    private zzbry() {
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzbso
    public final void zzb(zzbcf zzbcfVar) {
    }

    @Override // com.google.android.gms.internal.amapi.zzbso
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.amapi.zzbte
    public final void zzf(zzbtd zzbtdVar) {
        while (true) {
            InputStream inputStreamZzg = zzbtdVar.zzg();
            if (inputStreamZzg == null) {
                return;
            }
            try {
                inputStreamZzg.close();
            } catch (IOException e3) {
                while (true) {
                    InputStream inputStreamZzg2 = zzbtdVar.zzg();
                    if (inputStreamZzg2 == null) {
                        throw new RuntimeException(e3);
                    }
                    try {
                        inputStreamZzg2.close();
                    } catch (IOException e10) {
                        zzbsi.zzb.logp(Level.WARNING, "io.grpc.internal.ServerImpl$NoopListener", "messagesAvailable", "Exception closing stream", (Throwable) e10);
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbte
    public final void zzg() {
    }

    public /* synthetic */ zzbry(zzbsh zzbshVar) {
    }
}

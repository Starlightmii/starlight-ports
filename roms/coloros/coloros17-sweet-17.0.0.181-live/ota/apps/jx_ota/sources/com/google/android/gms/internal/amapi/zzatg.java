package com.google.android.gms.internal.amapi;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzatg extends zzatl {
    public zzatg() {
        super(null);
    }

    @Override // com.google.android.gms.internal.amapi.zzatl
    public final void zza() {
        if (!zzj()) {
            for (int i9 = 0; i9 < zzc(); i9++) {
                Map.Entry entryZzg = zzg(i9);
                if (((zzarc) ((zzath) entryZzg).zza()).zze()) {
                    entryZzg.setValue(Collections.unmodifiableList((List) entryZzg.getValue()));
                }
            }
            for (Map.Entry entry : zzd()) {
                if (((zzarc) entry.getKey()).zze()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zza();
    }
}

package com.google.android.gms.internal.amapi;

import android.os.IBinder;
import androidx.lifecycle.y;
import com.google.common.base.e0;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzapk implements e0 {
    private final zzbbg zza;
    private final zzbdg zzb;
    private boolean zzc;

    public /* synthetic */ zzapk(zzbbg zzbbgVar, zzbdg zzbdgVar, y yVar, zzapl zzaplVar) {
        this.zza = zzbbgVar;
        this.zzb = zzbdgVar;
        zzbdj.zza(yVar.getLifecycle(), zzbbgVar);
    }

    @Override // com.google.common.base.e0
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized IBinder get() {
        if (!this.zzc) {
            try {
                this.zzc = true;
                ((zzbsi) this.zza).zzm();
            } catch (IOException e3) {
                ((zzajy) ((zzajy) ((zzajy) zzapm.zza.zzb()).zzg(e3)).zzh("com/google/frameworks/client/data/android/binder/IoGrpcInterop$ServerLifecycle", "get", 76, "IoGrpcInterop.java")).zzn("Unable to start server %s", this.zza);
            }
        }
        return this.zzb.zza();
    }
}

package com.google.android.managementapi.oemsystemupdate.model;

import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
final class zzcm extends SystemUpdate.Builder {
    private String zza;
    private SystemUpdate.ApiLevelChange zzb;
    private Integer zzc;
    private Instant zzd;
    private Long zze;
    private String zzf;
    private Instruction zzg;
    private SystemUpdate.SystemUpdateState zzh;

    public zzcm() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.Builder
    public final SystemUpdate build() {
        SystemUpdate.ApiLevelChange apiLevelChange;
        Integer num;
        Instant instant;
        Long l4;
        String str;
        String str2 = this.zza;
        if (str2 != null && (apiLevelChange = this.zzb) != null && (num = this.zzc) != null && (instant = this.zzd) != null && (l4 = this.zze) != null && (str = this.zzf) != null) {
            return new zzco(str2, apiLevelChange, num, instant, l4, str, this.zzg, this.zzh, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.zza == null) {
            sb2.append(" name");
        }
        if (this.zzb == null) {
            sb2.append(" apiLevelChange");
        }
        if (this.zzc == null) {
            sb2.append(" apiLevel");
        }
        if (this.zzd == null) {
            sb2.append(" receivedTime");
        }
        if (this.zze == null) {
            sb2.append(" sizeBytes");
        }
        if (this.zzf == null) {
            sb2.append(" securityPatchLevel");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.Builder
    public final SystemUpdate.Builder setApiLevel(Integer num) {
        if (num == null) {
            throw new NullPointerException("Null apiLevel");
        }
        this.zzc = num;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.Builder
    public final SystemUpdate.Builder setApiLevelChange(SystemUpdate.ApiLevelChange apiLevelChange) {
        if (apiLevelChange == null) {
            throw new NullPointerException("Null apiLevelChange");
        }
        this.zzb = apiLevelChange;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.Builder
    public final SystemUpdate.Builder setName(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.Builder
    public final SystemUpdate.Builder setReceivedTime(Instant instant) {
        if (instant == null) {
            throw new NullPointerException("Null receivedTime");
        }
        this.zzd = instant;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.Builder
    public final SystemUpdate.Builder setSecurityPatchLevel(String str) {
        if (str == null) {
            throw new NullPointerException("Null securityPatchLevel");
        }
        this.zzf = str;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.Builder
    public final SystemUpdate.Builder setSizeBytes(Long l4) {
        if (l4 == null) {
            throw new NullPointerException("Null sizeBytes");
        }
        this.zze = l4;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.Builder
    public final SystemUpdate.Builder zza(Instruction instruction) {
        this.zzg = instruction;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.Builder
    public final SystemUpdate.Builder zzb(SystemUpdate.SystemUpdateState systemUpdateState) {
        this.zzh = systemUpdateState;
        return this;
    }

    public zzcm(SystemUpdate systemUpdate) {
        this.zza = systemUpdate.getName();
        this.zzb = systemUpdate.getApiLevelChange();
        this.zzc = systemUpdate.getApiLevel();
        this.zzd = systemUpdate.getReceivedTime();
        this.zze = systemUpdate.getSizeBytes();
        this.zzf = systemUpdate.getSecurityPatchLevel();
        this.zzg = systemUpdate.zza();
        this.zzh = systemUpdate.zzb();
    }
}

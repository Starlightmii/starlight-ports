package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzcdz implements zzarp {
    static final zzarp zza = new zzcdz();

    private zzcdz() {
    }

    @Override // com.google.android.gms.internal.amapi.zzarp
    public final boolean zza(int i9) {
        zzcea zzceaVar;
        if (i9 == 0) {
            zzceaVar = zzcea.COMMAND_SOURCE_UNSPECIFIED;
        } else if (i9 != 1) {
            zzceaVar = i9 != 2 ? null : zzcea.SERVER;
        } else {
            zzceaVar = zzcea.DEVICE;
        }
        return zzceaVar != null;
    }
}

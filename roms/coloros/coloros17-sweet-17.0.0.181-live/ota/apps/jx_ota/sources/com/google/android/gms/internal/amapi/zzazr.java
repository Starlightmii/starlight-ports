package com.google.android.gms.internal.amapi;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
final class zzazr extends zzazp {
    private final zzazs zzb;

    public /* synthetic */ zzazr(String str, boolean z10, zzazs zzazsVar, zzazt zzaztVar) {
        super(str, z10, zzazsVar, null);
        y.j(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        y.l(zzazsVar, "marshaller");
        this.zzb = zzazsVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzazp
    public final Object zza(byte[] bArr) {
        return this.zzb.zza(bArr);
    }

    @Override // com.google.android.gms.internal.amapi.zzazp
    public final byte[] zzb(Object obj) {
        byte[] bArrZzb = this.zzb.zzb(obj);
        y.l(bArrZzb, "null marshaller.toAsciiString()");
        return bArrZzb;
    }
}

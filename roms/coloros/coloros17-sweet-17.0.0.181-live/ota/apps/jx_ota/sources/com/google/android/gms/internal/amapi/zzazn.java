package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
final class zzazn extends zzazp {
    private final zzazo zzb;

    public /* synthetic */ zzazn(String str, boolean z10, zzazo zzazoVar, zzazt zzaztVar) {
        super(str, false, zzazoVar, null);
        y.j(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        y.l(zzazoVar, "marshaller");
        this.zzb = zzazoVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzazp
    public final Object zza(byte[] bArr) {
        return this.zzb.zza(new String(bArr, StandardCharsets.US_ASCII));
    }

    @Override // com.google.android.gms.internal.amapi.zzazp
    public final byte[] zzb(Object obj) {
        String strZzb = this.zzb.zzb(obj);
        y.l(strZzb, "null marshaller.toAsciiString()");
        return strZzb.getBytes(StandardCharsets.US_ASCII);
    }
}

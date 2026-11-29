package com.google.android.gms.internal.amapi;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class zzake extends zzakv {
    public zzake(String str, Class cls, boolean z10) {
        super("group_by", cls, true);
    }

    @Override // com.google.android.gms.internal.amapi.zzakv
    public final void zza(Iterator it, zzaku zzakuVar) {
        if (it.hasNext()) {
            Object next = it.next();
            if (!it.hasNext()) {
                zzakuVar.zza(zzf(), next);
                return;
            }
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(next);
            do {
                sb2.append(',');
                sb2.append(it.next());
            } while (it.hasNext());
            String strZzf = zzf();
            sb2.append(']');
            zzakuVar.zza(strZzf, sb2.toString());
        }
    }
}

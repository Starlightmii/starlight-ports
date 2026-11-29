package com.google.android.gms.internal.amapi;

import com.heytap.mcssdk.mode.CommandMessage;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class zzakf extends zzakv {
    public zzakf(String str, Class cls, boolean z10) {
        super(CommandMessage.TYPE_TAGS, cls, false);
    }

    @Override // com.google.android.gms.internal.amapi.zzakv
    public final /* bridge */ /* synthetic */ void zzb(Object obj, zzaku zzakuVar) {
        zzant zzantVar = (zzant) obj;
        if (zzantVar == null) {
            return;
        }
        for (Map.Entry entry : zzantVar.zzd().entrySet()) {
            if (((Set) entry.getValue()).isEmpty()) {
                zzakuVar.zza((String) entry.getKey(), null);
            } else {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    zzakuVar.zza((String) entry.getKey(), it.next());
                }
            }
        }
    }
}

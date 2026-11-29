package com.google.android.gms.internal.amapi;

import android.content.Intent;
import com.google.common.collect.ImmutableSet;
import com.heytap.backup.sdk.common.utils.Constants;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Collection;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbfs extends zzbar {
    private static Intent zzg(String str) {
        try {
            return Intent.parseUri(str, 1);
        } catch (URISyntaxException e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbak
    @Nullable
    public final zzbaq zza(zzbcs zzbcsVar, zzbai zzbaiVar) {
        if (Objects.equals(zzbcsVar.zze(), Constants.MessagerConstants.INTENT_KEY)) {
            return new zzbfr(zzg(zzbcsVar.toString()), zzbaiVar);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.amapi.zzbak
    @Nullable
    public final zzbaq zzb(URI uri, zzbai zzbaiVar) {
        if (Objects.equals(uri.getScheme(), Constants.MessagerConstants.INTENT_KEY)) {
            return new zzbfr(zzg(uri.toString()), zzbaiVar);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.amapi.zzbak
    public final String zzc() {
        return Constants.MessagerConstants.INTENT_KEY;
    }

    @Override // com.google.android.gms.internal.amapi.zzbar
    public final int zzd() {
        return 3;
    }

    @Override // com.google.android.gms.internal.amapi.zzbar
    public final /* synthetic */ Collection zze() {
        return ImmutableSet.of(zzbcv.class);
    }

    @Override // com.google.android.gms.internal.amapi.zzbar
    public final boolean zzf() {
        return true;
    }
}

package com.google.android.gms.internal.amapi;

import com.google.common.base.d0;
import com.google.common.base.y;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzbkk extends zzbar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5202a = 0;
    private static final boolean zza = zzayi.zza(zzbkk.class.getClassLoader());

    @Override // com.google.android.gms.internal.amapi.zzbak
    public final zzbaq zza(zzbcs zzbcsVar, zzbai zzbaiVar) {
        if (!"dns".equals(zzbcsVar.zze())) {
            return null;
        }
        List listZzf = zzbcsVar.zzf();
        y.j(!listZzf.isEmpty(), "expected 1 path segment in target %s but found %s", zzbcsVar, listZzf);
        return new zzbkj(zzbcsVar.zzd(), (String) listZzf.get(0), zzbaiVar, zzblf.zzk, new d0(), zza);
    }

    @Override // com.google.android.gms.internal.amapi.zzbak
    public final zzbaq zzb(URI uri, zzbai zzbaiVar) {
        if (!"dns".equals(uri.getScheme())) {
            return null;
        }
        String path = uri.getPath();
        y.l(path, "targetPath");
        y.j(path.startsWith("/"), "the path component (%s) of the target (%s) must start with '/'", path, uri);
        return new zzbkj(uri.getAuthority(), path.substring(1), zzbaiVar, zzblf.zzk, new d0(), zza);
    }

    @Override // com.google.android.gms.internal.amapi.zzbak
    public final String zzc() {
        return "dns";
    }

    @Override // com.google.android.gms.internal.amapi.zzbar
    public final int zzd() {
        return 5;
    }

    @Override // com.google.android.gms.internal.amapi.zzbar
    public final Collection zze() {
        return Collections.singleton(InetSocketAddress.class);
    }

    @Override // com.google.android.gms.internal.amapi.zzbar
    public final boolean zzf() {
        return true;
    }
}

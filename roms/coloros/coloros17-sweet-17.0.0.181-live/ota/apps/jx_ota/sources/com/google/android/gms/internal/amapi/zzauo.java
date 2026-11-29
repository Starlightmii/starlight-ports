package com.google.android.gms.internal.amapi;

import com.google.common.io.e;
import java.security.GeneralSecurityException;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzauo {
    public static final zzaus zza(String migrationTokenValue, zzaoo zzaooVar) throws zzaun {
        j.g(migrationTokenValue, "migrationTokenValue");
        try {
            zzauv zzauvVarZze = zzauv.zze(e.f6639b.a(migrationTokenValue));
            j.f(zzauvVarZze, "parseFrom(...)");
            zzaus zzausVarZzd = zzaus.zzd(zzauvVarZze.zzc());
            j.d(zzausVarZzd);
            return zzausVarZzd;
        } catch (zzasa e3) {
            throw new zzaun("Error while decoding proto", e3);
        } catch (IllegalArgumentException e10) {
            throw new zzaun("Error while parsing base64", e10);
        } catch (GeneralSecurityException e11) {
            throw new zzaun("Signature mismatch", e11);
        }
    }
}

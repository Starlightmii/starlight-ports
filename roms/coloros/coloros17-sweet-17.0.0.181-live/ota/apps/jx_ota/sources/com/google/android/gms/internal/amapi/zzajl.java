package com.google.android.gms.internal.amapi;

import java.util.List;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.j;
import kotlin.text.o;

/* JADX INFO: loaded from: classes.dex */
public final class zzajl {
    public static final /* synthetic */ int zza = 0;
    private static final zzajh zzb = zzajg.zza("GrpcCallDetailsUtils");
    private static final zzbyw zzc;

    static {
        zzcdc zzcdcVarZza = zzcdb.zza(zzbyw.zzc());
        zzcdcVarZza.zzd(zzbyv.OK);
        zzcdcVarZza.zze(zzbcb.OK.zza());
        zzc = zzcdcVarZza.zzb();
    }

    public static final zzbyw zza() {
        return zzc;
    }

    public static final zzbyw zzb(zzbcg zzbcgVar) {
        j.g(zzbcgVar, "<this>");
        zzcdc zzcdcVarZza = zzcdb.zza(zzbyw.zzc());
        zzbcf zzbcfVarZzb = zzbcgVar.zzb();
        j.f(zzbcfVarZzb, "getStatus(...)");
        zzcdcVarZza.zzd(zze(zzbcfVarZzb));
        zzcdcVarZza.zze(zzbcgVar.zzb().zzb().zza());
        if (zzcdcVarZza.zza() == zzbyv.PERMISSION_DENIED) {
            zzcde zzcdeVarZza = zzcdd.zza(zzbyt.zzd());
            zzaui zzauiVarZza = zzcdeVarZza.zza();
            String message = zzbcgVar.getMessage();
            if (message == null) {
                message = "";
            }
            zzcdeVarZza.zzc(zzauiVarZza, zzd(message));
            zzcdcVarZza.zzc(zzcdeVarZza.zzb());
        }
        return zzcdcVarZza.zzb();
    }

    public static final zzbyw zzc(zzbci zzbciVar) {
        j.g(zzbciVar, "<this>");
        zzcdc zzcdcVarZza = zzcdb.zza(zzbyw.zzc());
        zzbcf zzbcfVarZzb = zzbciVar.zzb();
        j.f(zzbcfVarZzb, "getStatus(...)");
        zzcdcVarZza.zzd(zze(zzbcfVarZzb));
        zzcdcVarZza.zze(zzbciVar.zzb().zzb().zza());
        if (zzcdcVarZza.zza() == zzbyv.PERMISSION_DENIED) {
            zzcde zzcdeVarZza = zzcdd.zza(zzbyt.zzd());
            zzaui zzauiVarZza = zzcdeVarZza.zza();
            String message = zzbciVar.getMessage();
            if (message == null) {
                message = "";
            }
            zzcdeVarZza.zzc(zzauiVarZza, zzd(message));
            zzcdcVarZza.zzc(zzcdeVarZza.zzb());
        }
        return zzcdcVarZza.zzb();
    }

    private static final List zzd(String str) {
        ListBuilder listBuilder = new ListBuilder(0, 1, null);
        if (o.a0(str, "Rejected by (internal-only) security policy")) {
            listBuilder.add(zzbys.INTERNAL_ONLY);
        }
        if (o.a0(str, "Rejected by device owner policy")) {
            listBuilder.add(zzbys.DEVICE_OWNER);
        }
        if (o.a0(str, "Rejected by profile owner policy")) {
            listBuilder.add(zzbys.PROFILE_OWNER);
        }
        if (o.a0(str, "Rejected by profile owner on organization-owned device policy")) {
            listBuilder.add(zzbys.PROFILE_OWNER_ON_ORGANIZATION_OWNED_DEVICE);
        }
        if (o.a0(str, "Rejected by signature check security policy") || o.a0(str, "Rejected by (SHA-256 hash signature check) security policy")) {
            listBuilder.add(zzbys.SIGNATURE_CHECK);
        }
        if (o.a0(str, "Rejected by permission check security policy")) {
            listBuilder.add(zzbys.PERMISSION_CHECK);
        }
        if (o.a0(str, "Rejected by (1st-party only) security policy")) {
            listBuilder.add(zzbys.FIRST_PARTY_ONLY);
        }
        if (o.a0(str, "Rejected by (1st-party only Allowlist) security policy. Package not allowed.")) {
            listBuilder.add(zzbys.FIRST_PARTY_ONLY_PACKAGE_NOT_ALLOWED);
        }
        if (o.a0(str, "Rejected by (1st-party only Allowlist) security policy. Not google-signed.")) {
            listBuilder.add(zzbys.FIRST_PARTY_ONLY_NOT_GOOGLE_SIGNED);
        }
        return listBuilder.build();
    }

    private static final zzbyv zze(zzbcf zzbcfVar) {
        zzbcb zzbcbVarZzb = zzbcfVar.zzb();
        if (zzbcbVarZzb != null) {
            switch (zzbcbVarZzb.ordinal()) {
                case 1:
                    return zzbyv.CANCELLED;
                case 2:
                    return zzbyv.UNKNOWN;
                case 3:
                    return zzbyv.INVALID_ARGUMENT;
                case 4:
                    return zzbyv.DEADLINE_EXCEEDED;
                case 5:
                    return zzbyv.NOT_FOUND;
                case 6:
                    return zzbyv.ALREADY_EXISTS;
                case 7:
                    return zzbyv.PERMISSION_DENIED;
                case 8:
                    return zzbyv.RESOURCE_EXHAUSTED;
                case 9:
                    return zzbyv.FAILED_PRECONDITION;
                case 10:
                    return zzbyv.ABORTED;
                case 11:
                    return zzbyv.OUT_OF_RANGE;
                case 12:
                    return zzbyv.UNIMPLEMENTED;
                case 13:
                    return zzbyv.INTERNAL;
                case 14:
                    return zzbyv.UNAVAILABLE;
                case 15:
                    return zzbyv.DATA_LOSS;
                case 16:
                    return zzbyv.UNAUTHENTICATED;
            }
        }
        zzajh zzajhVar = zzb;
        zzbcfVar.toString();
        zzajhVar.zzd("Unrecognized status code: ".concat(String.valueOf(zzbcfVar)));
        return zzbyv.STATUS_UNRECOGNIZED;
    }
}

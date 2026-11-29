package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.device.model.Metadata$DataIssue$IssueLevel;
import com.google.android.managementapi.device.model.Metadata$DataIssue$IssueType;
import com.google.android.managementapi.device.model.SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.u6;
import com.google.common.collect.x2;
import h5.b;
import h5.c;
import h5.e;
import h5.f;
import h5.g;
import h5.l;
import h5.m;
import h5.n;
import h5.o;
import h5.q;
import h5.r;
import h5.s;
import h5.t;
import java.time.Instant;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class zzmd {
    public static b zza(zzpm zzpmVar) {
        if (ImmutableList.of() == null) {
            throw new NullPointerException("Null dataIssues");
        }
        List<zzpl> listZzd = zzpmVar.zzd();
        u6.o(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i9 = 0;
        for (zzpl zzplVar : listZzd) {
            Metadata$DataIssue$IssueType metadata$DataIssue$IssueType = Metadata$DataIssue$IssueType.ISSUE_TYPE_UNSPECIFIED;
            if (metadata$DataIssue$IssueType == null) {
                throw new NullPointerException("Null issueType");
            }
            Metadata$DataIssue$IssueLevel metadata$DataIssue$IssueLevel = Metadata$DataIssue$IssueLevel.ISSUE_LEVEL_UNSPECIFIED;
            if (metadata$DataIssue$IssueLevel == null) {
                throw new NullPointerException("Null issueLevel");
            }
            q cVar = n.f9418a;
            int iOrdinal = zzplVar.zzd().ordinal();
            if (iOrdinal == 1) {
                metadata$DataIssue$IssueType = Metadata$DataIssue$IssueType.PERMISSION_ISSUE;
            } else if (iOrdinal == 2) {
                metadata$DataIssue$IssueType = Metadata$DataIssue$IssueType.UNSUPPORTED_ON_CURRENT_VERSION;
            } else if (iOrdinal == 3) {
                metadata$DataIssue$IssueType = Metadata$DataIssue$IssueType.CACHED_DATA_USED;
            } else if (iOrdinal == 4) {
                metadata$DataIssue$IssueType = Metadata$DataIssue$IssueType.INTERNAL_ERROR;
            } else if (iOrdinal == 5) {
                metadata$DataIssue$IssueType = Metadata$DataIssue$IssueType.SIGNAL_UNDETERMINED;
            }
            if (metadata$DataIssue$IssueType == null) {
                throw new NullPointerException("Null issueType");
            }
            int iOrdinal2 = zzplVar.zzc().ordinal();
            if (iOrdinal2 == 1) {
                metadata$DataIssue$IssueLevel = Metadata$DataIssue$IssueLevel.WARNING;
            } else if (iOrdinal2 == 2) {
                metadata$DataIssue$IssueLevel = Metadata$DataIssue$IssueLevel.ERROR;
            }
            if (metadata$DataIssue$IssueLevel == null) {
                throw new NullPointerException("Null issueLevel");
            }
            int iZzk = zzplVar.zzk();
            int i10 = iZzk - 1;
            if (iZzk == 0) {
                throw null;
            }
            if (i10 == 0) {
                zzpi zzpiVarZzb = zzplVar.zzb();
                if (Instant.EPOCH == null) {
                    throw new NullPointerException("Null cacheFreshnessTime");
                }
                Instant instantZzc = zzc(zzpiVarZzb.zzd());
                if (instantZzc == null) {
                    throw new NullPointerException("Null cacheFreshnessTime");
                }
                cVar = new c(new g(instantZzc));
            }
            f fVar = new f(metadata$DataIssue$IssueType, metadata$DataIssue$IssueLevel, cVar);
            int i11 = i9 + 1;
            int iC = x2.c(objArrCopyOf.length, i11);
            if (iC > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
            }
            objArrCopyOf[i9] = fVar;
            i9 = i11;
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) ImmutableList.asImmutableList(objArrCopyOf, i9));
        if (immutableListCopyOf != null) {
            return new e(immutableListCopyOf);
        }
        throw new NullPointerException("Null dataIssues");
    }

    public static ImmutableList zzb(List list) {
        int i9 = 4;
        String str = "initialCapacity";
        u6.o(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            zzqc zzqcVar = (zzqc) it.next();
            SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent softwareInfo$SecurityPatchInfo$SecurityPatchComponent = SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent.SECURITY_PATCH_COMPONENT_UNSPECIFIED;
            if (softwareInfo$SecurityPatchInfo$SecurityPatchComponent == null) {
                throw new NullPointerException("Null component");
            }
            if (ImmutableList.of() == null) {
                throw new NullPointerException("Null securityPatchLevel");
            }
            int iOrdinal = zzqcVar.zzd().ordinal();
            int i11 = 1;
            if (iOrdinal == 1) {
                softwareInfo$SecurityPatchInfo$SecurityPatchComponent = SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent.SYSTEM;
            } else if (iOrdinal == 2) {
                softwareInfo$SecurityPatchInfo$SecurityPatchComponent = SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent.SYSTEM_MODULES;
            } else if (iOrdinal == i9) {
                softwareInfo$SecurityPatchInfo$SecurityPatchComponent = SoftwareInfo$SecurityPatchInfo$SecurityPatchComponent.KERNEL;
            }
            if (softwareInfo$SecurityPatchInfo$SecurityPatchComponent == null) {
                throw new NullPointerException("Null component");
            }
            List<zzqb> listZzg = zzqcVar.zzg();
            u6.o(i9, str);
            Object[] objArrCopyOf2 = new Object[i9];
            int i12 = 0;
            for (zzqb zzqbVar : listZzg) {
                t sVar = r.f9423a;
                b bVarZza = zzqbVar.zzo() ? zza(zzqbVar.zzb()) : null;
                b bVarZza2 = zzqbVar.zzm() ? zza(zzqbVar.zza()) : null;
                int iZzp = zzqbVar.zzp();
                int i13 = iZzp - 1;
                if (iZzp == 0) {
                    throw null;
                }
                if (i13 == 0) {
                    zzqa zzqaVarZzd = zzqbVar.zzd();
                    sVar = new s(new o(Integer.valueOf(zzqaVarZzd.zzb()), Integer.valueOf(zzqaVarZzd.zzc()), Integer.valueOf(zzqaVarZzd.zza()), Integer.valueOf(zzqaVarZzd.zzd())), 1);
                } else if (i13 == i11) {
                    String strZzg = zzqbVar.zzg();
                    Objects.requireNonNull(strZzg);
                    sVar = new s(strZzg, 0);
                }
                m mVar = new m(bVarZza, bVarZza2, sVar);
                int i14 = i12 + 1;
                int iC = x2.c(objArrCopyOf2.length, i14);
                if (iC > objArrCopyOf2.length) {
                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iC);
                }
                objArrCopyOf2[i12] = mVar;
                i12 = i14;
                str = str;
                i11 = 1;
            }
            String str2 = str;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) ImmutableList.asImmutableList(objArrCopyOf2, i12));
            if (immutableListCopyOf == null) {
                throw new NullPointerException("Null securityPatchLevel");
            }
            l lVar = new l(softwareInfo$SecurityPatchInfo$SecurityPatchComponent, zzqcVar.zzl() ? zza(zzqcVar.zza()) : null, immutableListCopyOf, zzqcVar.zzm() ? zza(zzqcVar.zzb()) : null);
            int i15 = i10 + 1;
            int iC2 = x2.c(objArrCopyOf.length, i15);
            if (iC2 > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC2);
            }
            objArrCopyOf[i10] = lVar;
            i10 = i15;
            str = str2;
            i9 = 4;
        }
        return ImmutableList.asImmutableList(objArrCopyOf, i10);
    }

    public static Instant zzc(zzatq zzatqVar) {
        return Instant.ofEpochSecond(zzatqVar.zzd(), zzatqVar.zzc());
    }
}

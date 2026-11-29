package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.commands.model.Command$ClearAppsDataStatus$PerAppStatus$ClearStatus;
import com.google.android.managementapi.commands.model.Command$RequestDeviceInfoStatus$Status;
import com.google.android.managementapi.commands.model.Command$State;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.e3;
import com.google.common.collect.u6;
import com.google.common.collect.x2;
import f5.a;
import f5.b;
import f5.d;
import f5.e;
import f5.f;
import f5.h;
import f5.i;
import f5.k;
import f5.l;
import f5.m;
import f5.n;
import f5.o;
import f5.p;
import f5.q;
import f5.r;
import java.time.Instant;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzgz {
    public static final b zza(zzkc zzkcVar) {
        j.g(zzkcVar, "<this>");
        Object objConvert = zzhp.zza.reverse().convert(zzkcVar);
        j.d(objConvert);
        zzim zzimVar = (zzim) objConvert;
        if (Instant.EPOCH == null) {
            throw new NullPointerException("Null createTime");
        }
        Command$State command$State = Command$State.UNSPECIFIED;
        if (command$State == null) {
            throw new NullPointerException("Null state");
        }
        p mVar = o.f8836a;
        String strZzl = zzimVar.zzl();
        if (strZzl == null) {
            throw new NullPointerException("Null commandId");
        }
        Instant instantZzb = zzhd.zzb(zzimVar.zzk());
        if (instantZzb == null) {
            throw new NullPointerException("Null createTime");
        }
        Instant instantZzb2 = zzhd.zzb(zzimVar.zzj());
        if (instantZzb2 == null) {
            throw new NullPointerException("Null completeTime");
        }
        int iOrdinal = zzimVar.zzh().ordinal();
        if (iOrdinal == 1) {
            command$State = Command$State.GENERIC_ERROR;
        } else if (iOrdinal == 2) {
            command$State = Command$State.PENDING;
        } else if (iOrdinal == 3) {
            command$State = Command$State.COMPLETE;
        }
        if (command$State == null) {
            throw new NullPointerException("Null state");
        }
        int iZzC = zzimVar.zzC();
        int i9 = iZzC - 1;
        if (iZzC == 0) {
            throw null;
        }
        if (i9 == 0) {
            zzia zziaVarZzb = zzimVar.zzb();
            if (ImmutableMap.of() == null) {
                throw new NullPointerException("Null statusMap");
            }
            Map mapZze = zziaVarZzb.zze();
            e3 e3Var = new e3(4);
            for (String str : mapZze.keySet()) {
                zzhy zzhyVar = (zzhy) mapZze.get(str);
                if (zzhyVar != null) {
                    Command$ClearAppsDataStatus$PerAppStatus$ClearStatus command$ClearAppsDataStatus$PerAppStatus$ClearStatus = Command$ClearAppsDataStatus$PerAppStatus$ClearStatus.UNSPECIFIED;
                    if (command$ClearAppsDataStatus$PerAppStatus$ClearStatus == null) {
                        throw new NullPointerException("Null clearStatus");
                    }
                    int iOrdinal2 = zzhyVar.zzb().ordinal();
                    if (iOrdinal2 == 1) {
                        command$ClearAppsDataStatus$PerAppStatus$ClearStatus = Command$ClearAppsDataStatus$PerAppStatus$ClearStatus.SUCCESS;
                    } else if (iOrdinal2 == 2) {
                        command$ClearAppsDataStatus$PerAppStatus$ClearStatus = Command$ClearAppsDataStatus$PerAppStatus$ClearStatus.APP_NOT_FOUND;
                    } else if (iOrdinal2 == 3) {
                        command$ClearAppsDataStatus$PerAppStatus$ClearStatus = Command$ClearAppsDataStatus$PerAppStatus$ClearStatus.APP_PROTECTED;
                    } else if (iOrdinal2 == 4) {
                        command$ClearAppsDataStatus$PerAppStatus$ClearStatus = Command$ClearAppsDataStatus$PerAppStatus$ClearStatus.API_LEVEL;
                    }
                    if (command$ClearAppsDataStatus$PerAppStatus$ClearStatus == null) {
                        throw new NullPointerException("Null clearStatus");
                    }
                    e3Var.g(str, new f(command$ClearAppsDataStatus$PerAppStatus$ClearStatus));
                }
            }
            ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) e3Var.b(true));
            if (immutableMapCopyOf == null) {
                throw new NullPointerException("Null statusMap");
            }
            mVar = new m(new r(immutableMapCopyOf), 0);
        } else if (i9 == 2) {
            a aVarZza = zzhd.zza(zzimVar.zzc());
            Objects.requireNonNull(aVarZza);
            mVar = new n(aVarZza, 0);
        } else if (i9 == 3) {
            a aVarZza2 = zzhd.zza(zzimVar.zzd());
            Objects.requireNonNull(aVarZza2);
            mVar = new n(aVarZza2, 1);
        } else if (i9 == 4) {
            zzik zzikVarZzg = zzimVar.zzg();
            Command$RequestDeviceInfoStatus$Status command$RequestDeviceInfoStatus$Status = Command$RequestDeviceInfoStatus$Status.STATUS_UNSPECIFIED;
            if (command$RequestDeviceInfoStatus$Status == null) {
                throw new NullPointerException("Null status");
            }
            l eVar = k.f8831a;
            int iZze = zzikVarZzg.zze() - 2;
            if (iZze == 1) {
                command$RequestDeviceInfoStatus$Status = Command$RequestDeviceInfoStatus$Status.SUCCEEDED;
            } else if (iZze == 2) {
                command$RequestDeviceInfoStatus$Status = Command$RequestDeviceInfoStatus$Status.PENDING_USER_ACTION;
            } else if (iZze == 3) {
                command$RequestDeviceInfoStatus$Status = Command$RequestDeviceInfoStatus$Status.USER_DECLINED;
            } else if (iZze == 4) {
                command$RequestDeviceInfoStatus$Status = Command$RequestDeviceInfoStatus$Status.UNSUPPORTED;
            }
            if (command$RequestDeviceInfoStatus$Status == null) {
                throw new NullPointerException("Null status");
            }
            int iZzd = zzikVarZzg.zzd();
            int i10 = iZzd - 1;
            if (iZzd == 0) {
                throw null;
            }
            if (i10 == 0) {
                zzij zzijVarZza = zzikVarZzg.zza();
                if (ImmutableList.of() == null) {
                    throw new NullPointerException("Null eids");
                }
                List listZzc = zzijVarZza.zzc();
                u6.o(4, "initialCapacity");
                Object[] objArrCopyOf = new Object[4];
                Iterator it = listZzc.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    String strZzb = ((zzii) it.next()).zzb();
                    if (strZzb == null) {
                        throw new NullPointerException("Null eid");
                    }
                    f5.j jVar = new f5.j(strZzb);
                    int i12 = i11 + 1;
                    int iC = x2.c(objArrCopyOf.length, i12);
                    if (iC > objArrCopyOf.length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                    }
                    objArrCopyOf[i11] = jVar;
                    i11 = i12;
                }
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) ImmutableList.asImmutableList(objArrCopyOf, i11));
                if (immutableListCopyOf == null) {
                    throw new NullPointerException("Null eids");
                }
                eVar = new e(new i(immutableListCopyOf));
            }
            mVar = new m(new h(command$RequestDeviceInfoStatus$Status, eVar), 1);
        }
        return new q(strZzl, instantZzb, instantZzb2, command$State, mVar);
    }

    public static final zzjb zzb(d dVar) {
        j.g(dVar, "<this>");
        throw null;
    }
}

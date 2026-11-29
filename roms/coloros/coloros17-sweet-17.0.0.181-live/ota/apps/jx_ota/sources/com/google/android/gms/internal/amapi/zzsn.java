package com.google.android.gms.internal.amapi;

import ag.e;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import com.google.android.managementapi.dpcmigration.DpcMigrationApiLevelException;
import com.google.android.managementapi.dpcmigration.DpcMigrationAwaitingMigrationException;
import com.google.android.managementapi.dpcmigration.DpcMigrationDeviceIdMismatchException;
import com.google.android.managementapi.dpcmigration.DpcMigrationDpcPackageNameMismatchException;
import com.google.android.managementapi.dpcmigration.DpcMigrationDpcPackageSignatureMismatchException;
import com.google.android.managementapi.dpcmigration.DpcMigrationInternalException;
import com.google.android.managementapi.dpcmigration.DpcMigrationManagementModeMismatchException;
import com.google.android.managementapi.dpcmigration.DpcMigrationTokenExpiredException;
import com.google.android.managementapi.dpcmigration.DpcMigrationTokenParseException;
import com.google.android.managementapi.dpcmigration.DpcMigrationTokenSignatureException;
import com.google.android.managementapi.dpcmigration.DpcMigrationUnknownException;
import com.google.android.managementapi.dpcmigration.model.DpcMigrationAttempt$State;
import com.google.common.util.concurrent.d0;
import j5.a;
import j5.b;
import j5.c;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.KotlinNothingValueException;
import kotlin.collections.EmptyList;
import kotlin.collections.o;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.u;
import kotlinx.coroutines.y;
import r.d;

/* JADX INFO: loaded from: classes.dex */
public final class zzsn {
    private static final zzajh zza = zzajg.zza("AndroidDeviceManagementApiDpcMigrationClient");
    private final Context zzb;
    private final u zzc;
    private final zzto zzd;
    private final DevicePolicyManager zze;
    private final String zzf;
    private final zzajm zzg;

    /* JADX WARN: Multi-variable type inference failed */
    public zzsn(Context context) {
        j.g(context, "context");
        int i9 = zzajd.zza;
        zzavn channel = zzajd.zza(context, new ComponentName("com.google.android.apps.work.clouddpc", "com.google.android.apps.work.clouddpc.vanilla.dpcmigration.services.DpcMigrationEndpointService"), null);
        zzajm zzajmVar = new zzajm(context, null, 2, 0 == true ? 1 : 0);
        e dispatcher = g0.f11138a;
        j.g(channel, "channel");
        j.g(dispatcher, "dispatcher");
        this.zzb = context;
        this.zzg = zzajmVar;
        this.zzc = dispatcher;
        zzavm DEFAULT = zzavm.zza;
        j.f(DEFAULT, "DEFAULT");
        this.zzd = new zzto(channel, DEFAULT);
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) d.b(context, DevicePolicyManager.class);
        if (devicePolicyManager != null) {
            this.zze = devicePolicyManager;
            this.zzf = context.getPackageName();
        } else {
            IllegalStateException illegalStateException = new IllegalStateException("DevicePolicyManager is null");
            zzh(this, zzajmVar.zza(zzava.DPC_MIGRATION), zzcek.MIGRATION_EVENT_TYPE_INITIALIZE_CLIENT, zzcdy.API_LAYER_PUBLIC, false, false, zzcem.MIGRATION_FAILURE_REASON_NULL_DEVICE_POLICY_MANAGER, null, null, null, 224, null);
            throw illegalStateException;
        }
    }

    public static /* synthetic */ void zzd(c cVar, zzsn zzsnVar, zzaji zzajiVar, Iterable iterable, boolean z10, boolean z11, zzcem zzcemVar, zzbyw zzbywVar, int i9, Object obj) {
        zzcek zzcekVar = zzcek.MIGRATION_EVENT_TYPE_UNSPECIFIED;
        throw null;
    }

    public static /* synthetic */ void zze(zzsn zzsnVar, zzaji zzajiVar, Iterable iterable, boolean z10, boolean z11, zzcem zzcemVar, zzbyw zzbywVar, int i9, Object obj) {
        zzg(zzsnVar, zzajiVar, zzcek.MIGRATION_EVENT_TYPE_LIST_MIGRATIONS, iterable, ((i9 & 8) == 0) & z10, ((i9 & 16) == 0) & z11, (i9 & 32) != 0 ? null : zzcemVar, null, null, (i9 & 64) != 0 ? null : zzbywVar, 96, null);
    }

    public static /* synthetic */ void zzf(zzsn zzsnVar, zzaji zzajiVar, String str, zzcdy zzcdyVar, boolean z10, boolean z11, zzcem zzcemVar, zzbyw zzbywVar, int i9, Object obj) {
        zzh(zzsnVar, zzajiVar, zzcek.MIGRATION_EVENT_TYPE_START_MIGRATION, zzcdyVar, ((i9 & 16) == 0) & z10, ((i9 & 32) == 0) & z11, (i9 & 64) != 0 ? null : zzcemVar, str, null, (i9 & 128) != 0 ? null : zzbywVar, 64, null);
    }

    public static /* synthetic */ void zzg(zzsn zzsnVar, zzaji zzajiVar, zzcek zzcekVar, Iterable iterable, boolean z10, boolean z11, zzcem zzcemVar, String str, String str2, zzbyw zzbywVar, int i9, Object obj) {
        zzp(zzajiVar, zzcekVar, iterable, ((i9 & 4) == 0) & z10, ((i9 & 8) == 0) & z11, (i9 & 16) != 0 ? null : zzcemVar, null, (i9 & 64) != 0 ? null : str2, zzbywVar);
    }

    public static /* synthetic */ void zzh(zzsn zzsnVar, zzaji zzajiVar, zzcek zzcekVar, zzcdy zzcdyVar, boolean z10, boolean z11, zzcem zzcemVar, String str, String str2, zzbyw zzbywVar, int i9, Object obj) {
        zzr(zzajiVar, zzcekVar, zzcdyVar, ((i9 & 4) == 0) & z10, ((i9 & 8) == 0) & z11, (i9 & 16) != 0 ? null : zzcemVar, (i9 & 32) != 0 ? null : str, null, (i9 & 128) != 0 ? null : zzbywVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object zzi(c cVar, zzaje zzajeVar, kotlin.coroutines.c cVar2) throws DpcMigrationInternalException {
        zzsi zzsiVar;
        if (cVar2 instanceof zzsi) {
            zzsiVar = (zzsi) cVar2;
            int i9 = zzsiVar.zze;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzsiVar.zze = i9 - Integer.MIN_VALUE;
            } else {
                zzsiVar = new zzsi(this, cVar2);
            }
        } else {
            zzsiVar = new zzsi(this, cVar2);
        }
        Object obj = zzsiVar.zzc;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzsiVar.zze;
        if (i10 == 0) {
            kotlin.d.b(obj);
            zzaji zzajiVarZza = this.zzg.zza(zzava.DPC_MIGRATION);
            zzd(cVar, this, zzajiVarZza, o9.e.E(zzajeVar.zza()), true, false, null, null, 224, null);
            zzajiVarZza.zzb();
            j.g(cVar, "<this>");
            throw null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        zzaji zzajiVar = (zzaji) zzsiVar.zzb;
        zzaje zzajeVar2 = zzsiVar.zzf;
        androidx.view.e.y(zzsiVar.zza);
        try {
            kotlin.d.b(obj);
            zzud zzudVar = (zzud) obj;
            zzd(null, this, zzajiVar, o9.e.E(zzcdy.API_LAYER_WIRE), false, true, null, zzajl.zza(), 80, null);
            zzd(null, this, zzajiVar, o9.e.E(zzajeVar2.zza()), false, true, null, null, 208, null);
            if (!zzudVar.zzd()) {
                return null;
            }
            zztv zztvVarZza = zzudVar.zza();
            j.f(zztvVarZza, "getDpcMigrationAttempt(...)");
            return zzst.zza(zzsz.zza(zztvVarZza));
        } catch (zzbcg e3) {
            zza.zze("getMigrationAttempt gRPC call to CloudDPC failed", e3);
            List listS0 = o.s0(zzcdy.API_LAYER_WIRE, zzajeVar2.zza());
            if (!j.b(e3.zzb(), zzbcf.zze)) {
                zzd(null, this, zzajiVar, listS0, false, false, zzcem.MIGRATION_FAILURE_REASON_INTERNAL_EXCEPTION, zzajl.zzb(e3), 48, null);
                throw new DpcMigrationInternalException(e3);
            }
            zzd(null, this, zzajiVar, listS0, false, false, zzcem.MIGRATION_FAILURE_REASON_SECURITY_EXCEPTION, zzajl.zzb(e3), 48, null);
            zzq();
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzj(zzaje zzajeVar, kotlin.coroutines.c cVar) throws DpcMigrationInternalException {
        zzsj zzsjVar;
        List listS0;
        zzaji zzajiVar;
        zzbcg e3;
        if (cVar instanceof zzsj) {
            zzsjVar = (zzsj) cVar;
            int i9 = zzsjVar.zze;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzsjVar.zze = i9 - Integer.MIN_VALUE;
            } else {
                zzsjVar = new zzsj(this, cVar);
            }
        } else {
            zzsjVar = new zzsj(this, cVar);
        }
        Object obj = zzsjVar.zzc;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzsjVar.zze;
        if (i10 == 0) {
            kotlin.d.b(obj);
            zzaji zzajiVarZza = this.zzg.zza(zzava.DPC_MIGRATION);
            zze(this, zzajiVarZza, o9.e.E(zzajeVar.zza()), true, false, null, null, 112, null);
            zzue builder = zzuf.zza();
            j.g(builder, "builder");
            zzavb value = zzajiVarZza.zzb();
            j.g(value, "value");
            builder.zza(value);
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            zzuf zzufVar = (zzuf) zzarmVarZzA;
            zzcdy zzcdyVar = zzcdy.API_LAYER_WIRE;
            listS0 = o.s0(zzcdyVar, zzajeVar.zza());
            try {
                zze(this, zzajiVarZza, o9.e.E(zzcdyVar), true, false, null, null, 112, null);
                zzto zztoVar = this.zzd;
                zzsjVar.zza = zzajiVarZza;
                zzsjVar.zzb = listS0;
                zzsjVar.zze = 1;
                Object objZzb = zztoVar.zzb(zzufVar, new zzazu(), zzsjVar);
                if (objZzb == coroutineSingletons) {
                    return coroutineSingletons;
                }
                zzajiVar = zzajiVarZza;
                obj = objZzb;
                zzuh zzuhVar = (zzuh) obj;
                zze(this, zzajiVar, listS0, false, true, null, zzajl.zza(), 40, null);
                return zzst.zzc(zzuhVar);
            } catch (zzbcg e10) {
                zzajiVar = zzajiVarZza;
                e3 = e10;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            listS0 = (List) zzsjVar.zzb;
            zzaji zzajiVar2 = (zzaji) zzsjVar.zza;
            try {
                kotlin.d.b(obj);
                zzajiVar = zzajiVar2;
                try {
                    zzuh zzuhVar2 = (zzuh) obj;
                    zze(this, zzajiVar, listS0, false, true, null, zzajl.zza(), 40, null);
                    return zzst.zzc(zzuhVar2);
                } catch (zzbcg e11) {
                    e3 = e11;
                }
            } catch (zzbcg e12) {
                e3 = e12;
                zzajiVar = zzajiVar2;
            }
        }
        zza.zze("listDpcMigrationAttempts gRPC call to CloudDPC failed", e3);
        zzbyw zzbywVarZzb = zzajl.zzb(e3);
        if (!j.b(e3.zzb(), zzbcf.zze)) {
            zze(this, zzajiVar, listS0, false, false, zzcem.MIGRATION_FAILURE_REASON_INTERNAL_EXCEPTION, zzbywVarZzb, 24, null);
            throw new DpcMigrationInternalException(e3);
        }
        zze(this, zzajiVar, listS0, false, false, zzcem.MIGRATION_FAILURE_REASON_SECURITY_EXCEPTION, zzbywVarZzb, 24, null);
        zzq();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object zzk(ComponentName componentName, ComponentName componentName2, b bVar, zzaje zzajeVar, kotlin.coroutines.c cVar) throws DpcMigrationAwaitingMigrationException, DpcMigrationTokenParseException, DpcMigrationTokenExpiredException, DpcMigrationTokenSignatureException, DpcMigrationInternalException, DpcMigrationManagementModeMismatchException, DpcMigrationDpcPackageSignatureMismatchException, DpcMigrationDeviceIdMismatchException, DpcMigrationApiLevelException, DpcMigrationDpcPackageNameMismatchException, DpcMigrationUnknownException {
        zzsk zzskVar;
        zzcem zzcemVar;
        zzcem zzcemVar2;
        if (cVar instanceof zzsk) {
            zzskVar = (zzsk) cVar;
            int i9 = zzskVar.zzd;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzskVar.zzd = i9 - Integer.MIN_VALUE;
            } else {
                zzskVar = new zzsk(this, cVar);
            }
        } else {
            zzskVar = new zzsk(this, cVar);
        }
        Object obj = zzskVar.zzb;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzskVar.zzd;
        if (i10 == 0) {
            kotlin.d.b(obj);
            this.zzg.zza(zzava.DPC_MIGRATION);
            throw null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = zzskVar.zzf;
        zzaji zzajiVar = (zzaji) zzskVar.zza;
        zzaje zzajeVar2 = zzskVar.zze;
        try {
            kotlin.d.b(obj);
            zzvd zzvdVar = (zzvd) obj;
            zzf(this, zzajiVar, str, zzcdy.API_LAYER_WIRE, false, true, null, zzajl.zza(), 80, null);
            if (zzvdVar.zze()) {
                zztv zztvVarZza = zzvdVar.zza();
                j.f(zztvVarZza, "getDpcMigrationAttempt(...)");
                a aVarZza = zzst.zza(zzsz.zza(zztvVarZza));
                boolean z10 = ((j5.d) aVarZza).c != DpcMigrationAttempt$State.PREPARING_FOR_MIGRATION;
                zzcdy zzcdyVarZza = zzajeVar2.zza();
                if (z10) {
                    zzajh zzajhVar = zza;
                    DpcMigrationAttempt$State dpcMigrationAttempt$State = ((j5.d) aVarZza).c;
                    Objects.toString(dpcMigrationAttempt$State);
                    zzajhVar.zzd("Expected state for DpcMigrationAttempt is PREPARING_FOR_MIGRATION, but it was ".concat(String.valueOf(dpcMigrationAttempt$State)));
                    zzcemVar2 = zzcem.MIGRATION_FAILURE_REASON_UNEXPECTED_MIGRATION_STATUS;
                } else {
                    zzcemVar2 = null;
                }
                zzf(this, zzajiVar, str, zzcdyVarZza, false, !z10, zzcemVar2, null, 144, null);
                return aVarZza;
            }
            zzcdy zzcdyVarZza2 = zzajeVar2.zza();
            if (zzvdVar.zzm()) {
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_TOKEN_PARSE_EXCEPTION;
            } else if (zzvdVar.zzn()) {
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_TOKEN_SIGNATURE_EXCEPTION;
            } else if (zzvdVar.zzd()) {
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_API_LEVEL_EXCEPTION;
            } else if (zzvdVar.zzh()) {
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_DEVICE_ID_MISMATCH_EXCEPTION;
            } else if (zzvdVar.zzk()) {
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_MANAGEMENT_MODE_MISMATCH_EXCEPTION;
            } else if (zzvdVar.zzi()) {
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_DPC_PACKAGE_NAME_MISMATCH_EXCEPTION;
            } else if (zzvdVar.zzj()) {
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_DPC_PACKAGE_SIGNATURE_MISMATCH_EXCEPTION;
            } else if (zzvdVar.zzg()) {
                zzcemVar = zzcem.MIGRATION_FAILURE_REASON_AWAITING_MIGRATION_EXCEPTION;
            } else {
                zzcemVar = zzvdVar.zzl() ? zzcem.MIGRATION_FAILURE_REASON_TOKEN_EXPIRED_EXCEPTION : zzcem.MIGRATION_FAILURE_REASON_UNSPECIFIED;
            }
            zzf(this, zzajiVar, str, zzcdyVarZza2, false, false, zzcemVar, null, 176, null);
            if (zzvdVar.zzm()) {
                throw DpcMigrationTokenParseException.INSTANCE;
            }
            if (zzvdVar.zzn()) {
                throw DpcMigrationTokenSignatureException.INSTANCE;
            }
            if (zzvdVar.zzd()) {
                throw DpcMigrationApiLevelException.INSTANCE;
            }
            if (zzvdVar.zzh()) {
                throw DpcMigrationDeviceIdMismatchException.INSTANCE;
            }
            if (zzvdVar.zzk()) {
                throw DpcMigrationManagementModeMismatchException.INSTANCE;
            }
            if (zzvdVar.zzi()) {
                throw DpcMigrationDpcPackageNameMismatchException.INSTANCE;
            }
            if (zzvdVar.zzj()) {
                throw DpcMigrationDpcPackageSignatureMismatchException.INSTANCE;
            }
            if (zzvdVar.zzg()) {
                throw DpcMigrationAwaitingMigrationException.INSTANCE;
            }
            if (zzvdVar.zzl()) {
                throw DpcMigrationTokenExpiredException.INSTANCE;
            }
            throw DpcMigrationUnknownException.INSTANCE;
        } catch (zzbcg e3) {
            zza.zze("startDpcMigration gRPC call to CloudDPC failed", e3);
            zzcdy zzcdyVar = zzcdy.API_LAYER_WIRE;
            zzcem zzcemVar3 = zzcem.MIGRATION_FAILURE_REASON_INTERNAL_EXCEPTION;
            zzf(this, zzajiVar, str, zzcdyVar, false, false, zzcemVar3, zzajl.zzb(e3), 48, null);
            zzf(this, zzajiVar, str, zzajeVar2.zza(), false, false, zzcemVar3, null, 176, null);
            throw new DpcMigrationInternalException(e3);
        }
    }

    private final y zzl() {
        return a0.a(this.zzc);
    }

    private final void zzm(ComponentName componentName, String str, zzaji zzajiVar, zzaje zzajeVar) {
        if (!j.b(this.zzb.getPackageName(), componentName.getPackageName())) {
            zzh(this, zzajiVar, zzcek.MIGRATION_EVENT_TYPE_START_MIGRATION, zzajeVar.zza(), false, false, zzcem.MIGRATION_FAILURE_REASON_ADMIN_COMPONENT_NAME_NOT_SAME_PACKAGE, str, null, null, 204, null);
            throw new IllegalArgumentException("adminComponentName must belong to the same package as the calling app.");
        }
        List<ComponentName> activeAdmins = this.zze.getActiveAdmins();
        if (activeAdmins == null) {
            activeAdmins = EmptyList.INSTANCE;
        }
        if (activeAdmins.contains(componentName)) {
            zza.zzb("Verified adminComponentName");
        } else {
            zzh(this, zzajiVar, zzcek.MIGRATION_EVENT_TYPE_START_MIGRATION, zzajeVar.zza(), false, false, zzcem.MIGRATION_FAILURE_REASON_ADMIN_COMPONENT_NAME_NOT_ACTIVE_ADMIN, str, null, null, 204, null);
            throw new IllegalArgumentException("adminComponentName must be an active admin.");
        }
    }

    private static final void zzn(zzsn zzsnVar, zzaji zzajiVar, zzaje zzajeVar, zzcem zzcemVar, String str) {
        zzh(zzsnVar, zzajiVar, zzcek.MIGRATION_EVENT_TYPE_START_MIGRATION, zzajeVar.zza(), false, false, zzcemVar, str, null, null, 204, null);
    }

    private static final void zzo(zzsn zzsnVar, zzaji zzajiVar, zzaje zzajeVar, String str, zzcem zzcemVar) {
        zzh(zzsnVar, zzajiVar, zzcek.MIGRATION_EVENT_TYPE_START_MIGRATION, zzajeVar.zza(), false, false, zzcemVar, str, null, null, 204, null);
    }

    private static final void zzp(zzaji zzajiVar, zzcek zzcekVar, Iterable iterable, boolean z10, boolean z11, zzcem zzcemVar, String str, String str2, zzbyw zzbywVar) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzcdy zzcdyVar = (zzcdy) it.next();
            zzccs zzccsVarZza = zzccr.zza(zzbyd.zzc());
            zzccsVarZza.zzd(zzcekVar);
            zzccsVarZza.zzb(zzcdyVar);
            if (zzcemVar != null) {
                zzccu zzccuVarZza = zzcct.zza(zzbxs.zzc());
                zzccuVarZza.zzb(zzcemVar);
                zzccsVarZza.zze(zzccuVarZza.zza());
            }
            if (z10) {
                zzccsVarZza.zzh(zzccv.zza(zzbxu.zzc()).zza());
            }
            if (z11) {
                zzccsVarZza.zzi(zzccx.zza(zzbxw.zzc()).zza());
            }
            if (str != null) {
                zzccsVarZza.zzg(str);
            }
            if (str2 != null) {
                zzccsVarZza.zzf(str2);
            }
            zzbyd zzbydVarZza = zzccsVarZza.zza();
            zzajh zzajhVar = zza;
            zzajhVar.zzb("sending event type=" + zzcekVar + ", apiLayer=" + zzcdyVar + ", failureReason=" + zzcemVar + ", isPending=" + z10 + ", isSuccess=" + z11);
            StringBuilder sb2 = new StringBuilder("with tokenName=");
            sb2.append(str);
            sb2.append(", attemptName=");
            sb2.append(str2);
            zzajhVar.zzb(sb2.toString());
            zzajhVar.zzb("with flow id ".concat(String.valueOf(zzajiVar.zzb().zzg())));
            zzbwl zzbwlVarZza = zzbwk.zza(zzbxb.zzc());
            zzbwlVarZza.zzn(zzcei.DPC_MIGRATION_EVENT);
            zzbwlVarZza.zzm(zzbydVarZza);
            if (zzcdyVar == zzcdy.API_LAYER_WIRE && zzbywVar != null) {
                zzbwlVarZza.zzq(zzbywVar);
            }
            zzajiVar.zzc(zzbwlVarZza.zza());
        }
    }

    private static final Void zzq() {
        throw new SecurityException("Permission denied. The most likely cause is that the caller is not a Device Owner or a\n Profile Owner (or, where applicable, a previous Device Owner or Profile Owner)");
    }

    private static final void zzr(zzaji zzajiVar, zzcek zzcekVar, zzcdy zzcdyVar, boolean z10, boolean z11, zzcem zzcemVar, String str, String str2, zzbyw zzbywVar) {
        zzp(zzajiVar, zzcekVar, o9.e.E(zzcdyVar), z10, z11, zzcemVar, str, null, zzbywVar);
    }

    public final d0 getMigrationAttempt(c getMigrationAttemptRequest) {
        j.g(getMigrationAttemptRequest, "getMigrationAttemptRequest");
        throw null;
    }

    public final Object getMigrationAttemptAwait(c cVar, kotlin.coroutines.c<? super a> cVar2) {
        return zzi(cVar, zzaje.KOTLIN_SUSPEND, cVar2);
    }

    public final d0 listMigrationAttempts() {
        return a8.e.q(zzl(), new zzsl(this, null));
    }

    public final Object listMigrationAttemptsAwait(kotlin.coroutines.c<? super List<? extends a>> cVar) {
        return zzj(zzaje.KOTLIN_SUSPEND, cVar);
    }

    public final d0 migrateDeviceManagementToAndroidManagementApi(ComponentName notificationServiceComponentName, ComponentName adminComponentName, b migrationRequest) {
        j.g(notificationServiceComponentName, "notificationServiceComponentName");
        j.g(adminComponentName, "adminComponentName");
        j.g(migrationRequest, "migrationRequest");
        throw null;
    }

    public final Object migrateDeviceManagementToAndroidManagementApiAwait(ComponentName componentName, ComponentName componentName2, b bVar, kotlin.coroutines.c<? super a> cVar) {
        return zzk(componentName, componentName2, bVar, zzaje.KOTLIN_SUSPEND, cVar);
    }
}

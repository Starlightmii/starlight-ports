package com.google.android.gms.internal.amapi;

import android.content.ComponentName;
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
import j5.b;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzsm extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzsn zzb;
    final /* synthetic */ ComponentName zzc;
    final /* synthetic */ ComponentName zzd;
    final /* synthetic */ b zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzsm(zzsn zzsnVar, ComponentName componentName, ComponentName componentName2, b bVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzsnVar;
        this.zzc = componentName;
        this.zzd = componentName2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzsm(this.zzb, this.zzc, this.zzd, null, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzsm) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws DpcMigrationAwaitingMigrationException, DpcMigrationTokenParseException, DpcMigrationTokenExpiredException, DpcMigrationTokenSignatureException, DpcMigrationInternalException, DpcMigrationManagementModeMismatchException, DpcMigrationDpcPackageSignatureMismatchException, DpcMigrationDeviceIdMismatchException, DpcMigrationApiLevelException, DpcMigrationDpcPackageNameMismatchException, DpcMigrationUnknownException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzsn zzsnVar = this.zzb;
            ComponentName componentName = this.zzc;
            ComponentName componentName2 = this.zzd;
            zzaje zzajeVar = zzaje.LISTENABLE_FUTURE;
            this.zza = 1;
            obj = zzsnVar.zzk(componentName, componentName2, null, zzajeVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return obj;
    }
}

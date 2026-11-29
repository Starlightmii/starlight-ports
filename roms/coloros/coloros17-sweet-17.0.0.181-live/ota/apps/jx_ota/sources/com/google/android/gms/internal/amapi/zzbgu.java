package com.google.android.gms.internal.amapi;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.UserHandle;
import androidx.view.e;
import com.google.common.base.y;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
final class zzbgu implements ServiceConnection, zzbdu {
    private static final Logger zza = Logger.getLogger(zzbgu.class.getName());
    private final Intent zzb;

    @Nullable
    private final UserHandle zzc;
    private final int zzd;
    private final zzbdt zze;
    private final Executor zzf;

    @Nullable
    private Context zzg;
    private int zzh;
    private int zzi;

    public zzbgu(Executor executor, Context context, zzbdc zzbdcVar, Intent intent, @Nullable UserHandle userHandle, int i9, zzbdt zzbdtVar) {
        synchronized (this) {
            this.zzb = intent;
            this.zzd = i9;
            this.zze = zzbdtVar;
            this.zzg = context;
            this.zzf = executor;
            this.zzc = userHandle;
            this.zzh = 1;
            this.zzi = 1;
        }
    }

    private final Context zzf(String str) throws zzbcg {
        y.p("Already unbound!", this.zzg != null);
        try {
            UserHandle userHandle = this.zzc;
            return userHandle == null ? this.zzg : zzbgy.zza(this.zzg, userHandle, 0);
        } catch (ReflectiveOperationException unused) {
            throw new zzbcg(zzbcf.zzi.zzh("Cross-user pre-auth".concat(" requires SDK_INT >= R and @SystemApi visibility")), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzg(zzbcf zzbcfVar) {
        Logger logger = zza;
        Level level = Level.FINEST;
        logger.logp(level, "io.grpc.binder.internal.ServiceBinding", "notifyUnbound", "notify unbound ", zzbcfVar);
        this.zzg = null;
        if (this.zzi != 4) {
            this.zzi = 4;
            logger.logp(level, "io.grpc.binder.internal.ServiceBinding", "notifyUnbound", "notify unbound - notifying");
            this.zze.zzb(zzbcfVar);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        zze(zzbcf.zzj.zzh(e.m("Remote Service component ", componentName.getClassName(), " was disabled, or its package ", componentName.getPackageName(), " was disabled, force-stopped, replaced or uninstalled (onBindingDied).")));
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        Intent intent = this.zzb;
        zze(zzbcf.zzh.zzh("Remote Service returned null from onBind() for " + String.valueOf(intent) + " (onNullBinding): " + String.valueOf(componentName)));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean z10;
        synchronized (this) {
            try {
                if (this.zzh == 2) {
                    this.zzh = 3;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10 && this.zzi == 1) {
            this.zzi = 3;
            zza.logp(Level.FINEST, "io.grpc.binder.internal.ServiceBinding", "notifyBound", "notify bound - notifying");
            this.zze.zza(iBinder);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zze(zzbcf.zzj.zzh("Server process crashed, exited or was killed (onServiceDisconnected): ".concat(String.valueOf(componentName))));
    }

    @Override // com.google.android.gms.internal.amapi.zzbdu
    public final ServiceInfo zza() throws zzbcg {
        PackageManager packageManager = zzf("Cross-user pre-auth").getPackageManager();
        Intent intent = this.zzb;
        ResolveInfo resolveInfoResolveService = packageManager.resolveService(intent, 268435456);
        if (resolveInfoResolveService != null) {
            return resolveInfoResolveService.serviceInfo;
        }
        throw new zzbcg(zzbcf.zzh.zzh(e.m("resolveService(", String.valueOf(intent), " / ", String.valueOf(this.zzc), ") was null")), null);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x0022 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    /* JADX WARN: Code duplicated, block: B:15:0x0025 A[Catch: all -> 0x0036, RuntimeException -> 0x0039, SecurityException -> 0x003b, TryCatch #3 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x0006, B:10:0x001a, B:26:0x004b, B:34:0x00aa, B:36:0x00b0, B:37:0x00b2, B:41:0x00c4, B:40:0x00b7, B:15:0x0025, B:25:0x0048, B:22:0x003d, B:23:0x0042, B:31:0x0078, B:33:0x0092, B:8:0x0017), top: B:50:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x003d A[Catch: all -> 0x0036, RuntimeException -> 0x0039, SecurityException -> 0x003b, TryCatch #3 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x0006, B:10:0x001a, B:26:0x004b, B:34:0x00aa, B:36:0x00b0, B:37:0x00b2, B:41:0x00c4, B:40:0x00b7, B:15:0x0025, B:25:0x0048, B:22:0x003d, B:23:0x0042, B:31:0x0078, B:33:0x0092, B:8:0x0017), top: B:50:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0042 A[Catch: all -> 0x0036, RuntimeException -> 0x0039, SecurityException -> 0x003b, TryCatch #3 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x0006, B:10:0x001a, B:26:0x004b, B:34:0x00aa, B:36:0x00b0, B:37:0x00b2, B:41:0x00c4, B:40:0x00b7, B:15:0x0025, B:25:0x0048, B:22:0x003d, B:23:0x0042, B:31:0x0078, B:33:0x0092, B:8:0x0017), top: B:50:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0048 A[Catch: all -> 0x0036, RuntimeException -> 0x0039, SecurityException -> 0x003b, TryCatch #3 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x0006, B:10:0x001a, B:26:0x004b, B:34:0x00aa, B:36:0x00b0, B:37:0x00b2, B:41:0x00c4, B:40:0x00b7, B:15:0x0025, B:25:0x0048, B:22:0x003d, B:23:0x0042, B:31:0x0078, B:33:0x0092, B:8:0x0017), top: B:50:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x004b A[Catch: all -> 0x0036, RuntimeException -> 0x0039, SecurityException -> 0x003b, TRY_LEAVE, TryCatch #3 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x0006, B:10:0x001a, B:26:0x004b, B:34:0x00aa, B:36:0x00b0, B:37:0x00b2, B:41:0x00c4, B:40:0x00b7, B:15:0x0025, B:25:0x0048, B:22:0x003d, B:23:0x0042, B:31:0x0078, B:33:0x0092, B:8:0x0017), top: B:50:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #3 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x0006, B:10:0x001a, B:26:0x004b, B:34:0x00aa, B:36:0x00b0, B:37:0x00b2, B:41:0x00c4, B:40:0x00b7, B:15:0x0025, B:25:0x0048, B:22:0x003d, B:23:0x0042, B:31:0x0078, B:33:0x0092, B:8:0x0017), top: B:50:0x0001, inners: #1 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x004b, please report this as an issue */
    @Override // com.google.android.gms.internal.amapi.zzbdu
    public final synchronized void zzb() {
        final zzbcf zzbcfVarZzh;
        zzbgt zzbgtVar;
        int iOrdinal;
        boolean zBindService;
        try {
            if (this.zzh == 1) {
                this.zzh = 2;
                Context context = this.zzg;
                Intent intent = this.zzb;
                int i9 = this.zzd;
                UserHandle userHandle = this.zzc;
                zzbgt zzbgtVar2 = zzbgt.BIND_SERVICE;
                if (userHandle == null) {
                    zzbgtVar = zzbgtVar2;
                    try {
                        iOrdinal = zzbgtVar.ordinal();
                        if (iOrdinal != 0) {
                            zBindService = context.bindService(intent, this, i9);
                        } else if (iOrdinal != 1) {
                            if (iOrdinal != 2) {
                                zBindService = ((DevicePolicyManager) context.getSystemService("device_policy")).bindDeviceAdminServiceAsUser((ComponentName) null, intent, this, i9, userHandle);
                            }
                            zzbcfVarZzh = zzbcf.zzh.zzh(zzbgtVar.zza() + "(" + String.valueOf(intent) + ") returned false");
                        } else {
                            zBindService = context.bindServiceAsUser(intent, this, i9, userHandle);
                        }
                        if (zBindService) {
                            zzbcfVarZzh = zzbcf.zza;
                        } else {
                            zzbcfVarZzh = zzbcf.zzh.zzh(zzbgtVar.zza() + "(" + String.valueOf(intent) + ") returned false");
                        }
                    } catch (SecurityException e3) {
                        e = e3;
                        zzbgtVar2 = zzbgtVar;
                        zzbcfVarZzh = zzbcf.zze.zzg(e).zzh("SecurityException from ".concat(String.valueOf(zzbgtVar2.zza())));
                    } catch (RuntimeException e10) {
                        e = e10;
                        zzbgtVar2 = zzbgtVar;
                        zzbcfVarZzh = zzbcf.zzi.zzg(e).zzh("RuntimeException from ".concat(String.valueOf(zzbgtVar2.zza())));
                    }
                } else {
                    try {
                        zzbgtVar2 = zzbgt.BIND_SERVICE_AS_USER;
                        zzbgtVar = zzbgtVar2;
                        iOrdinal = zzbgtVar.ordinal();
                        if (iOrdinal != 0) {
                            zBindService = context.bindService(intent, this, i9);
                        } else if (iOrdinal != 1) {
                            if (iOrdinal != 2) {
                                zBindService = ((DevicePolicyManager) context.getSystemService("device_policy")).bindDeviceAdminServiceAsUser((ComponentName) null, intent, this, i9, userHandle);
                            }
                            zzbcfVarZzh = zzbcf.zzh.zzh(zzbgtVar.zza() + "(" + String.valueOf(intent) + ") returned false");
                        } else {
                            zBindService = context.bindServiceAsUser(intent, this, i9, userHandle);
                        }
                        if (zBindService) {
                            zzbcfVarZzh = zzbcf.zza;
                        } else {
                            zzbcfVarZzh = zzbcf.zzh.zzh(zzbgtVar.zza() + "(" + String.valueOf(intent) + ") returned false");
                        }
                    } catch (SecurityException e11) {
                        e = e11;
                        zzbcfVarZzh = zzbcf.zze.zzg(e).zzh("SecurityException from ".concat(String.valueOf(zzbgtVar2.zza())));
                        if (!zzbcfVarZzh.zzm()) {
                            try {
                                this.zzg.unbindService(this);
                            } catch (RuntimeException e12) {
                                zza.logp(Level.FINE, "io.grpc.binder.internal.ServiceBinding", "handleBindServiceFailure", "Could not clean up after bindService() failure.", (Throwable) e12);
                            }
                            this.zzh = 4;
                            this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbgr
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.zza.zzg(zzbcfVarZzh);
                                }
                            });
                        }
                    } catch (RuntimeException e13) {
                        e = e13;
                        zzbcfVarZzh = zzbcf.zzi.zzg(e).zzh("RuntimeException from ".concat(String.valueOf(zzbgtVar2.zza())));
                        if (!zzbcfVarZzh.zzm()) {
                            this.zzg.unbindService(this);
                            this.zzh = 4;
                            this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbgr
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.zza.zzg(zzbcfVarZzh);
                                }
                            });
                        }
                    }
                }
                if (!zzbcfVarZzh.zzm()) {
                    this.zzg.unbindService(this);
                    this.zzh = 4;
                    this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbgr
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.zza.zzg(zzbcfVarZzh);
                        }
                    });
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void zze(final zzbcf zzbcfVar) {
        Context context;
        synchronized (this) {
            int i9 = this.zzh;
            context = (i9 == 2 || i9 == 3) ? this.zzg : null;
            this.zzh = 4;
        }
        this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbgs
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzg(zzbcfVar);
            }
        });
        if (context != null) {
            context.unbindService(this);
        }
    }
}

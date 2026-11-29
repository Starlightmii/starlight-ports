package com.google.android.gms.internal.amapi;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class zzawm extends zzawu implements Closeable {
    private final zzawz zzf;
    private final zzawu zzg;
    private ArrayList zzh;
    private zzawn zzi;
    private Throwable zzj;
    private ScheduledFuture zzk;
    private boolean zzl;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ zzawm(zzawu zzawuVar, zzawt zzawtVar) {
        zzawt zzawtVar2 = null;
        super(zzawuVar.zzd);
        this.zzf = zzawuVar.zzb();
        this.zzg = new zzawu(this.zzd);
    }

    public static /* bridge */ /* synthetic */ void zzf(zzawm zzawmVar, zzawz zzawzVar, ScheduledExecutorService scheduledExecutorService) {
        if (zzawzVar.zzi()) {
            zzawmVar.zzj(new TimeoutException("context timed out"));
        } else {
            synchronized (zzawmVar) {
                zzawmVar.zzk = zzawzVar.zzg(new zzawl(zzawmVar), scheduledExecutorService);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzs(zzawp zzawpVar) {
        synchronized (this) {
            try {
                if (zzk()) {
                    zzawpVar.zzb();
                } else {
                    ArrayList arrayList = this.zzh;
                    if (arrayList == null) {
                        ArrayList arrayList2 = new ArrayList();
                        this.zzh = arrayList2;
                        arrayList2.add(zzawpVar);
                        zzawm zzawmVar = this.zzc;
                        if (zzawmVar != null) {
                            zzawk zzawkVar = new zzawk(this);
                            this.zzi = zzawkVar;
                            zzawmVar.zzs(new zzawp(zzawo.INSTANCE, zzawkVar, this));
                        }
                    } else {
                        arrayList.add(zzawpVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void zzt(zzawn zzawnVar, zzawu zzawuVar) {
        synchronized (this) {
            try {
                ArrayList arrayList = this.zzh;
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        zzawp zzawpVar = (zzawp) this.zzh.get(size);
                        if (zzawpVar.zza == zzawnVar && zzawpVar.zzc == zzawuVar) {
                            this.zzh.remove(size);
                            break;
                        }
                    }
                    if (this.zzh.isEmpty()) {
                        zzawm zzawmVar = this.zzc;
                        if (zzawmVar != null) {
                            zzawmVar.zzt(this.zzi, zzawmVar);
                        }
                        this.zzi = null;
                        this.zzh = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        zzj(null);
    }

    @Override // com.google.android.gms.internal.amapi.zzawu
    public final zzawu zza() {
        return this.zzg.zza();
    }

    @Override // com.google.android.gms.internal.amapi.zzawu
    public final zzawz zzb() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.amapi.zzawu
    public final Throwable zzc() {
        if (zzk()) {
            return this.zzj;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.amapi.zzawu
    public final void zzg(zzawn zzawnVar, Executor executor) {
        zzawu.zzr(executor, "executor");
        zzs(new zzawp(executor, zzawnVar, this));
    }

    @Override // com.google.android.gms.internal.amapi.zzawu
    public final void zzh(zzawu zzawuVar) {
        this.zzg.zzh(zzawuVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzawu
    public final void zzi(zzawn zzawnVar) {
        zzt(zzawnVar, this);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean zzj(Throwable th) {
        int i9;
        boolean z10;
        ScheduledFuture scheduledFuture;
        synchronized (this) {
            try {
                if (this.zzl) {
                    z10 = false;
                    scheduledFuture = null;
                } else {
                    this.zzl = true;
                    scheduledFuture = this.zzk;
                    if (scheduledFuture != null) {
                        this.zzk = null;
                    } else {
                        scheduledFuture = null;
                    }
                    this.zzj = th;
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        if (z10) {
            synchronized (this) {
                try {
                    ArrayList arrayList = this.zzh;
                    if (arrayList != null) {
                        zzawn zzawnVar = this.zzi;
                        this.zzi = null;
                        this.zzh = null;
                        int size = arrayList.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            zzawp zzawpVar = (zzawp) arrayList.get(i10);
                            if (zzawpVar.zzc == this) {
                                zzawpVar.zzb();
                            }
                        }
                        int size2 = arrayList.size();
                        for (i9 = 0; i9 < size2; i9++) {
                            zzawp zzawpVar2 = (zzawp) arrayList.get(i9);
                            if (zzawpVar2.zzc != this) {
                                zzawpVar2.zzb();
                            }
                        }
                        zzawm zzawmVar = this.zzc;
                        if (zzawmVar != null) {
                            zzawmVar.zzt(zzawnVar, zzawmVar);
                            return true;
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return z10;
    }

    @Override // com.google.android.gms.internal.amapi.zzawu
    public final boolean zzk() {
        synchronized (this) {
            try {
                if (this.zzl) {
                    return true;
                }
                if (!super.zzk()) {
                    return false;
                }
                zzj(super.zzc());
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ zzawm(zzawu zzawuVar, zzawz zzawzVar, zzawt zzawtVar) {
        zzawt zzawtVar2 = null;
        super(zzawuVar.zzd);
        this.zzf = zzawzVar;
        this.zzg = new zzawu(this.zzd);
    }
}

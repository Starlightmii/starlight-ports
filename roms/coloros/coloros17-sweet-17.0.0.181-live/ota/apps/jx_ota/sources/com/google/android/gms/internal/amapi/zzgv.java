package com.google.android.gms.internal.amapi;

import android.content.Context;
import androidx.view.e;
import com.google.android.managementapi.commands.CommandException;
import com.google.common.util.concurrent.d0;
import f5.b;
import f5.d;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.u;
import kotlinx.coroutines.y;
import sf.a;

/* JADX INFO: loaded from: classes.dex */
public final class zzgv {
    private static final zzajh zza = zzajg.zza("LocalCommandClient");
    private final Context zzb;
    private final u zzc;
    private final zzjj zzd;
    private final Lazy zze;
    private final zzajm zzf;

    public zzgv(Context context, zzavn channel, zzajm firelogFlowLoggerFactory, u dispatcher) {
        j.g(context, "context");
        j.g(channel, "channel");
        j.g(firelogFlowLoggerFactory, "firelogFlowLoggerFactory");
        j.g(dispatcher, "dispatcher");
        this.zzb = context;
        this.zzf = firelogFlowLoggerFactory;
        this.zzc = dispatcher;
        this.zzd = zzjl.zza(channel);
        this.zze = LazyKt.lazy(new a() { // from class: com.google.android.gms.internal.amapi.zzgp
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Object mo43invoke() {
                return new zzgs(this.zza);
            }
        });
    }

    private final zzgs zzc() {
        return (zzgs) this.zze.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:35:0x008d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzd(d dVar, zzaje zzajeVar, c cVar) throws Exception {
        zzgt zzgtVar;
        zzaji zzajiVar;
        d dVar2;
        if (cVar instanceof zzgt) {
            zzgtVar = (zzgt) cVar;
            int i9 = zzgtVar.zzf;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzgtVar.zzf = i9 - Integer.MIN_VALUE;
            } else {
                zzgtVar = new zzgt(this, cVar);
            }
        } else {
            zzgtVar = new zzgt(this, cVar);
        }
        Object obj = zzgtVar.zzd;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzgtVar.zzf;
        boolean z10 = false;
        if (i10 == 0) {
            kotlin.d.b(obj);
            zza.zzb("Issuing command request...");
            zzaji zzajiVarZza = this.zzf.zza(zzava.ISSUE_COMMAND);
            zzf(zzajiVarZza, dVar, zzceg.START, zzajeVar.zza(), null);
            try {
                zzajiVarZza.zzb();
                throw null;
            } catch (Exception e3) {
                e = e3;
                zzajiVar = zzajiVarZza;
                dVar2 = dVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzajiVar = (zzaji) zzgtVar.zzb;
            zzajeVar = zzgtVar.zzg;
            e.y(zzgtVar.zza);
            try {
                kotlin.d.b(obj);
                try {
                    zzkc zzkcVar = (zzkc) obj;
                    zza.zza("Issued command request");
                    zzceg zzcegVar = zzceg.SUCCESS;
                    zzf(zzajiVar, null, zzcegVar, zzcdy.API_LAYER_WIRE, zzajl.zza());
                    try {
                        b bVarZza = zzgz.zza(zzkcVar);
                        zzf(zzajiVar, null, zzcegVar, zzajeVar.zza(), null);
                        return bVarZza;
                    } catch (Exception e10) {
                        e = e10;
                        z10 = true;
                        dVar2 = null;
                        if (!z10) {
                            if (!(e instanceof zzbcg)) {
                                zzf(zzajiVar, dVar2, zzceg.FAILURE, zzcdy.API_LAYER_WIRE, zzajl.zzb((zzbcg) e));
                            } else if (e instanceof zzbci) {
                                zzf(zzajiVar, dVar2, zzceg.FAILURE, zzcdy.API_LAYER_WIRE, zzajl.zzc((zzbci) e));
                            } else {
                                zzf(zzajiVar, dVar2, zzceg.FAILURE, zzcdy.API_LAYER_WIRE, null);
                            }
                        }
                        zzg(e, zzajiVar, dVar2, zzajeVar.zza());
                        throw new KotlinNothingValueException();
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Exception e12) {
                e = e12;
            }
        }
        if (!z10) {
            if (!(e instanceof zzbcg)) {
                zzf(zzajiVar, dVar2, zzceg.FAILURE, zzcdy.API_LAYER_WIRE, zzajl.zzb((zzbcg) e));
            } else if (e instanceof zzbci) {
                zzf(zzajiVar, dVar2, zzceg.FAILURE, zzcdy.API_LAYER_WIRE, zzajl.zzc((zzbci) e));
            } else {
                zzf(zzajiVar, dVar2, zzceg.FAILURE, zzcdy.API_LAYER_WIRE, null);
            }
        }
        zzg(e, zzajiVar, dVar2, zzajeVar.zza());
        throw new KotlinNothingValueException();
    }

    private final y zze() {
        return a0.a(this.zzc);
    }

    private static final void zzf(zzaji zzajiVar, d dVar, zzceg zzcegVar, zzcdy zzcdyVar, zzbyw zzbywVar) {
        zzbwk.zza(zzbxb.zzc()).zzn(zzcei.COMMAND_EVENT);
        zzbxc builder = zzbxd.zzc();
        j.g(builder, "builder");
        throw null;
    }

    private static final Void zzg(Exception exc, zzaji zzajiVar, d dVar, zzcdy zzcdyVar) throws Exception {
        zza.zze("Request failure", exc);
        if (exc instanceof CommandException) {
            throw exc;
        }
        throw new CommandException(exc.getMessage(), exc);
    }

    public final d0 getCommand(f5.c request) {
        j.g(request, "request");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getCommandAwait(f5.c cVar, c<? super b> cVar2) throws Exception {
        zzgr zzgrVar;
        if (cVar2 instanceof zzgr) {
            zzgrVar = (zzgr) cVar2;
            int i9 = zzgrVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzgrVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzgrVar = new zzgr(this, cVar2);
            }
        } else {
            zzgrVar = new zzgr(this, cVar2);
        }
        Object obj = zzgrVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzgrVar.zzc;
        try {
            if (i10 == 0) {
                kotlin.d.b(obj);
                zza.zzb("Getting command request...");
                j.g(cVar, "<this>");
                throw null;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
            zzkc zzkcVar = (zzkc) obj;
            zza.zza("Got command request");
            j.d(zzkcVar);
            return zzgz.zza(zzkcVar);
        } catch (Exception e3) {
            zzg(e3, null, null, null);
            throw new KotlinNothingValueException();
        }
    }

    public final e5.b getInstallCustomAppCommandHelper() {
        return zzc();
    }

    public final d0 issueCommand(d request) {
        j.g(request, "request");
        throw null;
    }

    public final Object issueCommandAwait(d dVar, c<? super b> cVar) {
        return zzd(dVar, zzaje.KOTLIN_SUSPEND, cVar);
    }
}

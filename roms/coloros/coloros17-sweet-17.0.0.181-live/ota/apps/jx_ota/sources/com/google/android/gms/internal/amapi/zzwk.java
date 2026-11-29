package com.google.android.gms.internal.amapi;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.heytap.nearx.tangramconfig.stat.Const;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.Set;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.n;
import kotlin.time.DurationUnit;
import kotlin.time.b;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q;
import o9.e;
import s4.a;

/* JADX INFO: loaded from: classes.dex */
public final class zzwk implements zzwr {
    private static final Set zza = a.R("com.google.android.apps.work.clouddpc");
    private static final long zzb;
    private static final zzajh zzc;
    private final Context zzd;
    private final f zze;

    static {
        int i9 = b.c;
        zzb = e.m0(2, DurationUnit.MINUTES);
        zzc = zzajg.zza("PlayInstallClient");
    }

    public zzwk(Context context) {
        j.g(context, "context");
        this.zzd = context;
        this.zze = new kotlinx.coroutines.flow.b(new zzwb(this, null), EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    public static final /* synthetic */ zzwq zzb(zzwk zzwkVar, Bundle bundle) {
        zzwq zzwqVar;
        String string = bundle.getString(ClientDataEntity.COL_EXCEPTION_TYPE);
        if (string != null) {
            zzc.zzd("Exception type: ".concat(string));
        }
        int i9 = bundle.getInt("status_code");
        switch (i9) {
            case Const.STEP_CONFIG_DELETE_EMERGENCE /* -8 */:
            case Const.STEP_ZIP_DECOMPRESS_FAILED /* -7 */:
            case Const.STEP_MD5_VERIFY_FAILED /* -6 */:
            case Const.STEP_CONFIG_EMERGENCE /* -3 */:
            case -2:
            case -1:
                zzwqVar = zzwp.zza;
                break;
            case Const.STEP_CONFIG_ALREADY_EXIST /* -5 */:
                zzwqVar = zzwl.zza;
                break;
            case Const.STEP_CONFIG_NO_NETWORK /* -4 */:
                zzwqVar = zzwn.zza;
                break;
            case 0:
                zzwqVar = zzwm.zza;
                break;
            default:
                zzwqVar = zzwp.zza;
                break;
        }
        zzc.zzb("Status code: " + i9);
        return zzwqVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzh(c cVar) throws Throwable {
        zzwc zzwcVar;
        Object objR;
        if (cVar instanceof zzwc) {
            zzwcVar = (zzwc) cVar;
            int i9 = zzwcVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzwcVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzwcVar = new zzwc(this, cVar);
            }
        } else {
            zzwcVar = new zzwc(this, cVar);
        }
        Object qVar = zzwcVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzwcVar.zzc;
        try {
            if (i10 == 0) {
                d.b(qVar);
                long j2 = zzb;
                zzwg zzwgVar = new zzwg(this, null);
                zzwcVar.zzc = 1;
                long jU = a0.u(j2);
                if (jU <= 0) {
                    throw new TimeoutCancellationException("Timed out immediately");
                }
                p1 p1Var = new p1(jU, zzwcVar);
                a0.n(p1Var, new i0(a0.i(p1Var.d.getContext()).e(p1Var.f11204e, p1Var, p1Var.c), 0));
                try {
                    n.a(2, zzwgVar);
                    qVar = zzwgVar.invoke(p1Var, p1Var);
                } catch (Throwable th) {
                    qVar = new q(th, false);
                }
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (qVar == coroutineSingletons2 || (objR = p1Var.R(qVar)) == a0.f10988e) {
                    qVar = coroutineSingletons2;
                } else if (objR instanceof q) {
                    Throwable th2 = ((q) objR).f11206a;
                    if (!(th2 instanceof TimeoutCancellationException) || ((TimeoutCancellationException) th2).coroutine != p1Var) {
                        throw th2;
                    }
                    if (qVar instanceof q) {
                        throw ((q) qVar).f11206a;
                    }
                } else {
                    qVar = a0.v(objR);
                }
                if (qVar == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.b(qVar);
            }
            return (zzwq) qVar;
        } catch (TimeoutCancellationException unused) {
            zzc.zzd("TimeoutCancellationException");
            return zzwn.zza;
        }
    }

    private final Object zzi(Context context, String str, c cVar) {
        i iVar = new i(1, v6.a.A(cVar));
        iVar.v();
        Intent action = new Intent().setPackage("com.android.vending").setAction("com.google.android.finsky.BIND_PLAY_INSTALL_SERVICE");
        j.f(action, "setAction(...)");
        zzwj zzwjVar = new zzwj(context, str, iVar, this);
        if (!context.bindService(action, zzwjVar, 1)) {
            iVar.resumeWith(Result.m48constructorimpl(d.a(new RuntimeException("Failed to bind to Play Install Service"))));
        }
        iVar.k(new zzwi(context, zzwjVar));
        Object objU = iVar.u();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objU;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.amapi.zzwr
    public final Object zze(String str, c cVar) throws Throwable {
        zzwh zzwhVar;
        if (cVar instanceof zzwh) {
            zzwhVar = (zzwh) cVar;
            int i9 = zzwhVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzwhVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzwhVar = new zzwh(this, cVar);
            }
        } else {
            zzwhVar = new zzwh(this, cVar);
        }
        Object objZzi = zzwhVar.zza;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzwhVar.zzc;
        if (i10 != 0) {
            if (i10 == 1) {
                d.b(objZzi);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.b(objZzi);
            }
        }
        d.b(objZzi);
        if (!zza.contains(str)) {
            zzc.zzd("Requested package name is not allowed: ".concat(String.valueOf(str)));
            throw new IllegalArgumentException("Requested package name is not allowed: ".concat(String.valueOf(str)));
        }
        Context context = this.zzd;
        zzwhVar.zzc = 1;
        objZzi = zzi(context, str, zzwhVar);
        if (objZzi == obj) {
            return obj;
        }
        zzwq zzwqVar = (zzwq) objZzi;
        if (!j.b(zzwqVar, zzwm.zza)) {
            return zzwqVar;
        }
        zzwhVar.zzc = 2;
        objZzi = zzh(zzwhVar);
        return objZzi == obj ? obj : objZzi;
    }
}

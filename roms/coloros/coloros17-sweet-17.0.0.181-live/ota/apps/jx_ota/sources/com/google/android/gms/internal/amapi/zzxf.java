package com.google.android.gms.internal.amapi;

import android.content.ComponentName;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.i;
import sf.c;
import v6.a;

/* JADX INFO: loaded from: classes.dex */
public final class zzxf implements zzxl {
    public static final /* synthetic */ int zza = 0;
    private static final zzajh zzb = zzajg.zza("DefaultPhoneskyUpdaterClient");
    private final Context zzc;
    private final c zzd;

    public zzxf(Context context, ComponentName componentName, c phoneskyUpdaterFactory) {
        j.g(context, "context");
        j.g(phoneskyUpdaterFactory, "phoneskyUpdaterFactory");
        this.zzc = context;
        this.zzd = phoneskyUpdaterFactory;
    }

    @Override // com.google.android.gms.internal.amapi.zzxl
    public final Object zzb(kotlin.coroutines.c cVar) {
        i iVar = new i(1, a.A(cVar));
        iVar.v();
        HandlerThread handlerThread = new HandlerThread("PhoneskyUpdaterClient-Background");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        handler.post(new zzxd((zzn) this.zzd.invoke(this.zzc, handler), new zzxe(iVar), iVar, handlerThread));
        Object objU = iVar.u();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objU;
    }
}

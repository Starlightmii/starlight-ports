package com.google.android.gms.internal.amapi;

import a8.d;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import com.google.android.gms.common.api.e;
import com.google.android.managementapi.common.exceptions.ApiLevelException;
import com.google.android.managementapi.common.exceptions.InvalidArgumentException;
import com.google.android.managementapi.environment.model.Environment$AndroidDevicePolicyEnvironment$State;
import com.google.android.managementapi.environment.model.Environment$AndroidDevicePolicyEnvironment$Version;
import com.google.common.util.concurrent.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k5.a;
import kotlin.collections.n;
import kotlin.collections.o;
import kotlin.collections.p;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.u;
import l5.f;
import sf.b;
import sf.c;
import w4.g;

/* JADX INFO: loaded from: classes.dex */
public final class zzvi implements a {
    public static final zzvh zza = new zzvh(null);
    private static final zzajh zzb = zzajg.zza("DefaultEnvironmentClient");
    private final Context zzc;
    private final zzvz zzd;
    private final u zze;
    private a zzf;
    private final zzajm zzg;

    static {
        o.s0(zzcdy.API_LAYER_WIRE, zzcdy.API_LAYER_PUBLIC);
        d dVarA = f.a();
        Environment$AndroidDevicePolicyEnvironment$Version environment$AndroidDevicePolicyEnvironment$Version = Environment$AndroidDevicePolicyEnvironment$Version.UP_TO_DATE;
        dVarA.D(environment$AndroidDevicePolicyEnvironment$Version);
        dVarA.C(Environment$AndroidDevicePolicyEnvironment$State.INSTALLED);
        dVarA.g();
        d dVarA2 = f.a();
        dVarA2.c = environment$AndroidDevicePolicyEnvironment$Version;
        dVarA2.C(Environment$AndroidDevicePolicyEnvironment$State.READY);
        dVarA2.g();
        d dVarA3 = f.a();
        dVarA3.D(Environment$AndroidDevicePolicyEnvironment$Version.VERSION_UNSPECIFIED);
        dVarA3.C(Environment$AndroidDevicePolicyEnvironment$State.STATE_UNSPECIFIED);
        dVarA3.g();
    }

    public zzvi(Context context, zzvz environmentAmapiClient, zzajm firelogFlowLoggerFactory, u dispatcher) {
        j.g(context, "context");
        j.g(environmentAmapiClient, "environmentAmapiClient");
        j.g(firelogFlowLoggerFactory, "firelogFlowLoggerFactory");
        j.g(dispatcher, "dispatcher");
        this.zzc = context;
        this.zzd = environmentAmapiClient;
        this.zzg = firelogFlowLoggerFactory;
        this.zze = dispatcher;
    }

    private final void zza(List list) throws InvalidArgumentException, ApiLevelException {
        zzb(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g5.a aVar = (g5.a) it.next();
            int i9 = Build.VERSION.SDK_INT;
            zzvh zzvhVar = zza;
            if (i9 < zzvh.zza(zzvhVar, aVar)) {
                throw new ApiLevelException(zzvh.zza(zzvhVar, aVar));
            }
        }
        if (this.zzf != null) {
            return;
        }
        int i10 = zzxz.zza;
        if (zzxn.zza(list)) {
            final Context context = this.zzc;
            u uVar = this.zze;
            b bVar = new b() { // from class: com.google.android.gms.internal.amapi.zzxm
                @Override // sf.b
                public final Object invoke(Object obj) {
                    final ComponentName notificationServiceComponentName = (ComponentName) obj;
                    int i11 = zzxz.zza;
                    j.g(notificationServiceComponentName, "notificationServiceComponentName");
                    return new zzxf(context, notificationServiceComponentName, new c() { // from class: com.google.android.gms.internal.amapi.zzxb
                        @Override // sf.c
                        public final Object invoke(Object obj2, Object obj3) {
                            Context ctx = (Context) obj2;
                            Handler handler = (Handler) obj3;
                            int i12 = zzxf.zza;
                            j.g(ctx, "ctx");
                            j.g(handler, "handler");
                            return new zzn(notificationServiceComponentName, ctx, handler);
                        }
                    });
                }
            };
            zzwk zzwkVar = new zzwk(context);
            DevicePolicyManager devicePolicyManager = (DevicePolicyManager) context.getSystemService(DevicePolicyManager.class);
            if (devicePolicyManager == null) {
                throw new IllegalStateException("DevicePolicyManager is null");
            }
            this.zzf = new zzxz(context, uVar, bVar, zzwkVar, devicePolicyManager, new zzvz(context), zzxg.zza, new zzajm(context, null, 2, null));
            return;
        }
        int i11 = zzvy.zza;
        if (!zzvn.zza(list)) {
            list.toString();
            throw new InvalidArgumentException("Unsupported role: ".concat(String.valueOf(list)), null, 2, null);
        }
        Context context2 = this.zzc;
        zzvz zzvzVar = this.zzd;
        zzajm zzajmVar = this.zzg;
        u uVar2 = this.zze;
        j.g(context2, "context");
        this.zzf = new zzvy(context2, zzvzVar, zzajmVar, uVar2, new w4.f(context2, g.f13525a, com.google.android.gms.common.api.b.f5035k, e.c), new b() { // from class: com.google.android.gms.internal.amapi.zzvm
            @Override // sf.b
            public final Object invoke(Object obj) {
                return zzvy.zza((zzavn) obj);
            }
        });
    }

    private static final void zzb(List list) throws InvalidArgumentException {
        List list2 = list;
        ArrayList arrayList = new ArrayList(p.u0(list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((g5.g) ((g5.a) it.next())).f9151a);
        }
        if (arrayList.isEmpty()) {
            zzb.zzd("At least one role must be specified.");
            throw new InvalidArgumentException("At least one role must be specified.", null, 2, null);
        }
        if (n.y0(arrayList).size() == arrayList.size()) {
            return;
        }
        zzajh zzajhVar = zzb;
        arrayList.toString();
        zzajhVar.zzd("Role types must be distinct. Duplicate role types: ".concat(arrayList.toString()));
        throw new InvalidArgumentException("Role types must be distinct.", null, 2, null);
    }

    public final Object getEnvironment(l5.b bVar, kotlin.coroutines.c<? super l5.a> cVar) {
        throw null;
    }

    public final d0 getEnvironmentAsync(l5.b request) {
        j.g(request, "request");
        throw null;
    }

    public final Object prepareEnvironment(l5.c cVar, ComponentName componentName, kotlin.coroutines.c<? super l5.d> cVar2) {
        throw null;
    }

    public final d0 prepareEnvironmentAsync(l5.c request, ComponentName componentName) {
        j.g(request, "request");
        throw null;
    }
}

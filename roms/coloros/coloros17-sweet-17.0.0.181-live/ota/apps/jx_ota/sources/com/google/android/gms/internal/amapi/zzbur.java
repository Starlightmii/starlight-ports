package com.google.android.gms.internal.amapi;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.i;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.channels.e;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.flow.e2;
import kotlinx.coroutines.flow.f;
import sf.a;
import sf.b;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
public final class zzbur {
    public static final zzbbn zza(final i context, final zzazz descriptor, final c implementation) {
        j.g(context, "context");
        j.g(descriptor, "descriptor");
        j.g(implementation, "implementation");
        if (descriptor.zzb() != zzazx.UNARY) {
            descriptor.toString();
            throw new IllegalArgumentException("Expected a unary method descriptor but got ".concat(descriptor.toString()));
        }
        final b bVar = new b() { // from class: com.google.android.gms.internal.amapi.zzbuh
            @Override // sf.b
            public final Object invoke(Object obj) {
                f requests = (f) obj;
                j.g(requests, "requests");
                return new zzbuq(zzbuc.zzb(requests, "request", descriptor), implementation);
            }
        };
        zzbbn zzbbnVarZzc = zzbbn.zzc(descriptor, new zzbbk() { // from class: com.google.android.gms.internal.amapi.zzbug
            @Override // com.google.android.gms.internal.amapi.zzbbk
            public final zzbbi zza(final zzbbj zzbbjVar, zzazu zzazuVar) {
                Object objZza = zzbtx.zza.zza(zzawu.zzo());
                j.f(objZza, "get(...)");
                i iVarPlus = context.plus((i) objZza);
                zzawu zzawuVarZzo = zzawu.zzo();
                j.f(zzawuVarZzo, "current(...)");
                i iVarPlus2 = iVarPlus.plus(new zzbtz(zzawuVarZzo));
                j.d(zzbbjVar);
                zzbuf zzbufVar = new zzbuf(new a() { // from class: com.google.android.gms.internal.amapi.zzbui
                    @Override // sf.a
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo43invoke() {
                        return Boolean.valueOf(zzbbjVar.zzg());
                    }
                });
                e eVarA = n.a(1, null, 6);
                return new zzbuj(a0.p(a0.a(iVarPlus2), null, null, new zzbun(bVar, new e2(new zzbuk(new AtomicBoolean(false), zzbbjVar, eVarA, null)), zzbufVar, zzbbjVar, null), 3), eVarA, zzbbjVar, zzbufVar);
            }
        });
        j.f(zzbbnVarZzc, "create(...)");
        return zzbbnVarZzc;
    }
}

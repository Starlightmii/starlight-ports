package com.google.android.gms.internal.amapi;

import androidx.view.e;
import com.coui.appcompat.poplist.d;
import com.google.common.base.y;
import com.heytap.mcssdk.mode.Message;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicReferenceArray;
import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class zzazz {
    private final zzazx zza;
    private final String zzb;

    @Nullable
    private final String zzc;
    private final zzazw zzd;
    private final zzazw zze;
    private final boolean zzf;

    public zzazz(zzazx zzazxVar, String str, zzazw zzazwVar, zzazw zzazwVar2, Object obj, boolean z10, boolean z11, boolean z12, zzazy zzazyVar) {
        new AtomicReferenceArray(2);
        y.l(zzazxVar, Message.TYPE);
        this.zza = zzazxVar;
        y.l(str, "fullMethodName");
        this.zzb = str;
        int iLastIndexOf = str.lastIndexOf(47);
        this.zzc = iLastIndexOf == -1 ? null : str.substring(0, iLastIndexOf);
        y.l(zzazwVar, "requestMarshaller");
        this.zzd = zzazwVar;
        y.l(zzazwVar2, "responseMarshaller");
        this.zze = zzazwVar2;
        this.zzf = z12;
    }

    public static zzazv zza(zzazw zzazwVar, zzazw zzazwVar2) {
        zzazv zzazvVar = new zzazv(null);
        zzazvVar.zzb(null);
        zzazvVar.zzc(null);
        return zzazvVar;
    }

    public static String zzg(String str, String str2) {
        y.l(str, "fullServiceName");
        y.l(str2, "methodName");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        return e.p(sb2, "/", str2);
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zzb, "fullMethodName");
        dVarE.b(this.zza, Message.TYPE);
        dVarE.e("idempotent", false);
        dVarE.e("safe", false);
        dVarE.e("sampledToLocalTracing", this.zzf);
        dVarE.b(this.zzd, "requestMarshaller");
        dVarE.b(this.zze, "responseMarshaller");
        dVarE.b(null, "schemaDescriptor");
        dVarE.f3967b = true;
        return dVarE.toString();
    }

    public final zzazx zzb() {
        return this.zza;
    }

    public final InputStream zzc(Object obj) {
        return this.zzd.zza(obj);
    }

    public final InputStream zzd(Object obj) {
        return this.zze.zza(obj);
    }

    public final Object zze(InputStream inputStream) {
        return this.zzd.zzb(inputStream);
    }

    public final Object zzf(InputStream inputStream) {
        return this.zze.zzb(inputStream);
    }

    public final String zzh() {
        return this.zzb;
    }

    @Nullable
    public final String zzi() {
        return this.zzc;
    }

    public final boolean zzj() {
        return this.zzf;
    }
}

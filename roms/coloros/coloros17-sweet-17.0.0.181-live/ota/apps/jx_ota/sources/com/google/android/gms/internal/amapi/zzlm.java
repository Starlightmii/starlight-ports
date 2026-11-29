package com.google.android.gms.internal.amapi;

import android.content.ComponentName;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzlm {
    public static final ComponentName zza(zzap zzapVar) {
        j.g(zzapVar, "<this>");
        return ComponentName.unflattenFromString(zzapVar.zzd());
    }

    public static final zzlt zzb(ComponentName componentName) {
        j.g(componentName, "<this>");
        zzls builder = zzlt.zza();
        j.g(builder, "builder");
        String packageName = componentName.getPackageName();
        j.f(packageName, "getPackageName(...)");
        builder.zzb(packageName);
        String className = componentName.getClassName();
        j.f(className, "getClassName(...)");
        builder.zza(className);
        zzarm zzarmVarZzA = builder.zzA();
        j.f(zzarmVarZzA, "build(...)");
        return (zzlt) zzarmVarZzA;
    }
}

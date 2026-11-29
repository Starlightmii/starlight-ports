package com.google.android.gms.internal.amapi;

import kotlin.jvm.internal.FunctionReferenceImpl;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzyq extends FunctionReferenceImpl implements c {
    public zzyq(Object obj) {
        super(2, obj, zzyr.class, "onEnvironmentEvent", "onEnvironmentEvent(Lcom/google/android/managementapi/environment/proto/wire/Wire$EnvironmentEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzyr) this.receiver).zza((zzzf) obj, (kotlin.coroutines.c) obj2);
    }
}

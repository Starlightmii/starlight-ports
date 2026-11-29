package com.google.android.gms.internal.amapi;

import kotlin.jvm.internal.FunctionReferenceImpl;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzdo extends FunctionReferenceImpl implements c {
    public zzdo(Object obj) {
        super(2, obj, zzdp.class, "accountSetupChanged", "accountSetupChanged(Lcom/google/android/managementapi/accountsetup/proto/wire/Wire$AccountSetupChangedRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdp) this.receiver).zza((zzeh) obj, (kotlin.coroutines.c) obj2);
    }
}

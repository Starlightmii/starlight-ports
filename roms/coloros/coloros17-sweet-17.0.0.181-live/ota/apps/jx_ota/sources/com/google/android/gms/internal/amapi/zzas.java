package com.google.android.gms.internal.amapi;

import androidx.view.result.a;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzas implements a, g {
    private final /* synthetic */ b zza;

    public zzas(b function) {
        j.g(function, "function");
        this.zza = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof a) && (obj instanceof g)) {
            return j.b(getFunctionDelegate(), ((g) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.g
    public final kotlin.a getFunctionDelegate() {
        return this.zza;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.view.result.a
    public final /* synthetic */ void onActivityResult(Object obj) {
        this.zza.invoke(obj);
    }
}

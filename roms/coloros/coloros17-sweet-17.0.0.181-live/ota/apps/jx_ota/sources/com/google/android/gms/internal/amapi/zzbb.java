package com.google.android.gms.internal.amapi;

import androidx.view.result.ActivityResult;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlinx.coroutines.a0;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzbb extends FunctionReferenceImpl implements b {
    public zzbb(Object obj) {
        super(1, obj, zzbi.class, "onAddAccountComplete", "onAddAccountComplete(Landroidx/activity/result/ActivityResult;)V", 0);
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ActivityResult p1 = (ActivityResult) obj;
        j.g(p1, "p0");
        zzbi zzbiVar = (zzbi) this.receiver;
        a0.p(a0.a(zzbiVar.zzg), null, null, new zzbe(zzbiVar, p1, null), 3);
        return n.f10928a;
    }
}

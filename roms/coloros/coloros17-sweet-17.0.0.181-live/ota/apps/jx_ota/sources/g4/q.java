package g4;

import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: loaded from: classes.dex */
public final class q extends com.google.android.gms.common.api.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.common.api.f f9128a;

    public q(com.google.android.gms.common.api.f fVar) {
        this.f9128a = fVar;
    }

    public final c a(c cVar) {
        com.google.android.gms.common.api.f fVar = this.f9128a;
        fVar.getClass();
        boolean z10 = true;
        if (!cVar.x && !((Boolean) BasePendingResult.f5046y.get()).booleanValue()) {
            z10 = false;
        }
        cVar.x = z10;
        e eVar = fVar.f5045j;
        eVar.getClass();
        u uVar = new u(new w(cVar), eVar.f9099i.get(), fVar);
        com.google.android.gms.internal.common.f fVar2 = eVar.f9103m;
        fVar2.sendMessage(fVar2.obtainMessage(4, uVar));
        return cVar;
    }
}

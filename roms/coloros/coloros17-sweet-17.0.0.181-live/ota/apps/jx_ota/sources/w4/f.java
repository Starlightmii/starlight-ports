package w4;

import a5.i;
import com.google.android.gms.auth.managed.deviceposture.PrepareEnvironmentRequest;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.amapi.zzvt;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.google.android.gms.common.api.f implements e4.a {
    public final i c(PrepareEnvironmentRequest request, zzvt zzvtVar) {
        j.g(request, "request");
        g4.j jVar = new g4.j();
        jVar.f9106b = true;
        jVar.c = 1688;
        jVar.f9105a = new Feature[]{h.f13526a};
        jVar.d = new aa.g(request, 17, zzvtVar, false);
        i iVarB = b(0, new g4.j(jVar, (Feature[]) jVar.f9105a, jVar.f9106b, jVar.c));
        j.f(iVarB, "doRead(...)");
        return iVarB;
    }
}

package ma;

import androidx.appcompat.widget.c0;
import com.oplus.drs.core.upload.upload.ChannelType;
import com.oplus.drs.core.upload.upload.ContinueAction;
import com.oplus.drs.core.upload.upload.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends k {
    public final com.oplus.drs.core.upload.upload.b c = new com.oplus.drs.core.upload.upload.b();
    public final com.oplus.drs.core.upload.upload.b d = new com.oplus.drs.core.upload.upload.b();

    @Override // com.oplus.drs.core.upload.upload.k
    public final ChannelType b() {
        return ChannelType.NON_REALTIME;
    }

    @Override // com.oplus.drs.core.upload.upload.k
    public final void c() {
        this.f7653a.d = false;
        this.c.b();
        this.d.b();
        this.f7653a.b();
    }

    @Override // com.oplus.drs.core.upload.upload.k
    public final void d(String str) {
        c();
    }

    @Override // com.oplus.drs.core.upload.upload.k
    public final void e() {
        this.f7654b = false;
        com.oplus.drs.core.upload.upload.b bVar = this.f7653a;
        bVar.b();
        bVar.d = true;
        com.oplus.drs.core.upload.upload.b bVar2 = this.c;
        bVar2.b();
        bVar2.d = true;
        com.oplus.drs.core.upload.upload.b bVar3 = this.d;
        bVar3.b();
        bVar3.d = true;
    }

    @Override // com.oplus.drs.core.upload.upload.k
    public final List g(c0 c0Var, boolean z10) {
        com.oplus.drs.core.upload.upload.b bVar = this.c;
        boolean z11 = false;
        List listP = c0Var.p(z10, bVar.f7618a, bVar.f7619b, new int[]{0, 1, 2, 3});
        com.oplus.drs.core.upload.upload.b bVar2 = this.d;
        List listP2 = c0Var.p(z10, bVar2.f7618a, bVar2.f7619b, new int[]{4, 5});
        boolean z12 = (listP == null || ((ArrayList) listP).isEmpty()) ? false : true;
        if (listP2 != null && !((ArrayList) listP2).isEmpty()) {
            z11 = true;
        }
        if (!z12 && !z11) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z12) {
            arrayList.addAll(listP);
        }
        if (z11) {
            arrayList.addAll(listP2);
        }
        return arrayList;
    }

    @Override // com.oplus.drs.core.upload.upload.k
    public final ContinueAction h() {
        return ContinueAction.YIELD_AND_CONTINUE;
    }
}

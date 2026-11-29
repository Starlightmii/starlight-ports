package ma;

import androidx.appcompat.widget.c0;
import com.oplus.drs.core.db.service.t;
import com.oplus.drs.core.upload.upload.ChannelType;
import com.oplus.drs.core.upload.upload.ContinueAction;
import com.oplus.drs.core.upload.upload.k;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k {
    @Override // com.oplus.drs.core.upload.upload.k
    public final ChannelType b() {
        return ChannelType.PSEUDO;
    }

    @Override // com.oplus.drs.core.upload.upload.k
    public final void c() {
        this.f7653a.b();
    }

    @Override // com.oplus.drs.core.upload.upload.k
    public final List g(c0 c0Var, boolean z10) {
        com.oplus.drs.core.upload.upload.b bVar = this.f7653a;
        long[] jArr = bVar.f7618a;
        long[] jArr2 = bVar.f7619b;
        t tVar = (t) c0Var.f716a;
        tVar.getClass();
        tVar.i(System.currentTimeMillis());
        return c0Var.r(z10, jArr, jArr2, true);
    }

    @Override // com.oplus.drs.core.upload.upload.k
    public final ContinueAction h() {
        return ContinueAction.YIELD_AND_CONTINUE;
    }
}

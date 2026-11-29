package g4;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends BasePendingResult {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(com.oplus.drs.core.rt.c cVar, q qVar) {
        super(qVar);
        i4.l.e(qVar, "GoogleApiClient must not be null");
        i4.l.e(cVar, "Api must not be null");
    }

    public abstract void a0(com.google.android.gms.common.api.c cVar);

    public final void b0(Status status) {
        i4.l.a("Failed result must not be success", !(status.f5033a <= 0));
        Z(W(status));
    }
}

package g4;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k implements com.google.android.gms.common.api.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BasePendingResult f9107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ aa.g f9108b;

    public k(aa.g gVar, BasePendingResult basePendingResult) {
        this.f9108b = gVar;
        this.f9107a = basePendingResult;
    }

    @Override // com.google.android.gms.common.api.k
    public final void a(Status status) {
        ((Map) this.f9108b.f195b).remove(this.f9107a);
    }
}

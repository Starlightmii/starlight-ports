package w4;

import com.google.android.gms.auth.managed.deviceposture.PrepareEnvironmentException;
import com.google.android.gms.auth.managed.deviceposture.PrepareEnvironmentResponse;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.amapi.zzvt;
import com.google.android.gms.internal.deviceposture.zze;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class e extends zze {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a5.c f13523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zzvt f13524b;

    public e(a5.c cVar, zzvt zzvtVar) {
        this.f13523a = cVar;
        this.f13524b = zzvtVar;
    }

    @Override // com.google.android.gms.internal.deviceposture.zzf
    public final void zzb() {
        this.f13524b.onAndroidDevicePolicyInstallConsentAccepted();
    }

    @Override // com.google.android.gms.internal.deviceposture.zzf
    public final void zzc(Status status, PrepareEnvironmentResponse response) {
        j.g(status, "status");
        j.g(response, "response");
        boolean z10 = status.f5033a <= 0;
        a5.c cVar = this.f13523a;
        if (z10) {
            cVar.b(response);
        } else {
            cVar.a(new PrepareEnvironmentException(status, response));
        }
    }
}

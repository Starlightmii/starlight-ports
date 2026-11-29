package i4;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class q extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.internal.b f9770g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(com.google.android.gms.common.internal.b bVar, int i9, Bundle bundle) {
        super(bVar, i9, bundle);
        Objects.requireNonNull(bVar);
        this.f9770g = bVar;
    }

    @Override // i4.j
    public final boolean a() {
        this.f9770g.f5112i.a(ConnectionResult.f5011f);
        return true;
    }

    @Override // i4.j
    public final void b(ConnectionResult connectionResult) {
        com.google.android.gms.common.internal.b bVar = this.f9770g;
        bVar.getClass();
        bVar.f5112i.a(connectionResult);
        System.currentTimeMillis();
    }
}

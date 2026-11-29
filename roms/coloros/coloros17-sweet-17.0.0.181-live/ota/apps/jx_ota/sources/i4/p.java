package i4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class p extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IBinder f9768g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.internal.b f9769h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(com.google.android.gms.common.internal.b bVar, int i9, IBinder iBinder, Bundle bundle) {
        super(bVar, i9, bundle);
        Objects.requireNonNull(bVar);
        this.f9769h = bVar;
        this.f9768g = iBinder;
    }

    @Override // i4.j
    public final boolean a() {
        IBinder iBinder = this.f9768g;
        try {
            l.d(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            com.google.android.gms.common.internal.b bVar = this.f9769h;
            if (!bVar.r().equals(interfaceDescriptor)) {
                String strR = bVar.r();
                Log.w("GmsClient", dc.a.i(new StringBuilder(strR.length() + 34 + String.valueOf(interfaceDescriptor).length()), "service descriptor mismatch: ", strR, " vs. ", interfaceDescriptor));
                return false;
            }
            IInterface iInterfaceN = bVar.n(iBinder);
            if (iInterfaceN == null || !(bVar.v(2, 4, iInterfaceN) || bVar.v(3, 4, iInterfaceN))) {
                return false;
            }
            bVar.f5122s = null;
            i iVar = bVar.f5117n;
            if (iVar == null) {
                return true;
            }
            ((com.google.android.gms.common.api.g) iVar.f9757a).b();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // i4.j
    public final void b(ConnectionResult connectionResult) {
        i iVar = this.f9769h.f5118o;
        if (iVar != null) {
            ((com.google.android.gms.common.api.h) iVar.f9757a).c(connectionResult);
        }
        System.currentTimeMillis();
    }
}

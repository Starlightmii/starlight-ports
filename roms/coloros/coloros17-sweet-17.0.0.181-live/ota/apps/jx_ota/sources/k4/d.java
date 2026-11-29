package k4;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.appcompat.widget.c0;
import com.google.android.gms.common.Feature;
import g4.n;

/* JADX INFO: loaded from: classes.dex */
public final class d extends com.google.android.gms.common.internal.b {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final i4.d f10696y;

    public d(Context context, Looper looper, c0 c0Var, i4.d dVar, n nVar, n nVar2) {
        super(context, looper, 270, c0Var, nVar, nVar2);
        this.f10696y = dVar;
    }

    @Override // com.google.android.gms.common.api.c
    public final int e() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.b
    public final IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new a(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 2);
    }

    @Override // com.google.android.gms.common.internal.b
    public final Feature[] o() {
        return v4.c.f13364b;
    }

    @Override // com.google.android.gms.common.internal.b
    public final Bundle p() {
        this.f10696y.getClass();
        return new Bundle();
    }

    @Override // com.google.android.gms.common.internal.b
    public final String r() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.b
    public final String s() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.b
    public final boolean t() {
        return true;
    }
}

package z4;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.appcompat.widget.c0;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends com.google.android.gms.common.internal.b implements com.google.android.gms.common.api.c {
    public static final /* synthetic */ int C = 0;
    public final Bundle A;
    public final Integer B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f13715y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final c0 f13716z;

    public a(Context context, Looper looper, c0 c0Var, Bundle bundle, g gVar, h hVar) {
        super(context, looper, 44, c0Var, gVar, hVar);
        this.f13715y = true;
        this.f13716z = c0Var;
        this.A = bundle;
        this.B = (Integer) c0Var.f719f;
    }

    @Override // com.google.android.gms.common.api.c
    public final int e() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.b, com.google.android.gms.common.api.c
    public final boolean l() {
        return this.f13715y;
    }

    @Override // com.google.android.gms.common.internal.b
    public final IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof c ? (c) iInterfaceQueryLocalInterface : new c(iBinder, "com.google.android.gms.signin.internal.ISignInService", 2);
    }

    @Override // com.google.android.gms.common.internal.b
    public final Bundle p() {
        c0 c0Var = this.f13716z;
        boolean zEquals = this.c.getPackageName().equals((String) c0Var.c);
        Bundle bundle = this.A;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) c0Var.c);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.b
    public final String r() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.b
    public final String s() {
        return "com.google.android.gms.signin.service.START";
    }
}

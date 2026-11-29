package k4;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.appcompat.widget.c0;
import androidx.view.e;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.h;
import g4.n;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends v6.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10694e;

    @Override // v6.a
    public com.google.android.gms.common.api.c c(Context context, Looper looper, c0 c0Var, Object obj, g gVar, h hVar) {
        switch (this.f10694e) {
            case 2:
                c0Var.getClass();
                Integer num = (Integer) c0Var.f719f;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new z4.a(context, looper, c0Var, bundle, gVar, hVar);
            case 3:
                e.y(obj);
                throw null;
            case 4:
                return new com.google.android.gms.internal.auth.h(context, looper, 120, c0Var, gVar, hVar);
            default:
                return super.c(context, looper, c0Var, obj, gVar, hVar);
        }
    }

    @Override // v6.a
    public com.google.android.gms.common.api.c d(Context context, Looper looper, c0 c0Var, Object obj, n nVar, n nVar2) {
        switch (this.f10694e) {
            case 0:
                return new d(context, looper, c0Var, (i4.d) obj, nVar, nVar2);
            case 1:
                com.google.android.gms.common.api.a apiOptions = (com.google.android.gms.common.api.a) obj;
                j.g(context, "context");
                j.g(looper, "looper");
                j.g(apiOptions, "apiOptions");
                return new w4.c(context, looper, 373, c0Var, nVar, nVar2);
            default:
                return super.d(context, looper, c0Var, obj, nVar, nVar2);
        }
    }
}

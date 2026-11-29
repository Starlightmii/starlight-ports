package com.platform.usercenter.network.interceptor;

import android.text.TextUtils;
import com.oplus.ota.enterprise.download.b;
import com.platform.usercenter.tools.log.UCLogUtil;
import eg.f;
import java.io.IOException;
import okhttp3.f0;
import okhttp3.k0;
import okhttp3.w;
import okhttp3.x;
import okhttp3.y;
import okhttp3.z;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbsDomainInterceptor implements z {
    public abstract w createHttpUrlBuilder(x xVar);

    public abstract String getNewHost(f0 f0Var);

    @Override // okhttp3.z
    public k0 intercept(y yVar) throws IOException {
        x xVarA;
        f fVar = (f) yVar;
        f0 f0Var = fVar.f8760e;
        x xVarD = f0Var.d();
        String newHost = getNewHost(f0Var);
        w wVarCreateHttpUrlBuilder = createHttpUrlBuilder(xVarD);
        if (TextUtils.isEmpty(newHost)) {
            wVarCreateHttpUrlBuilder.d(xVarD.d);
            xVarA = wVarCreateHttpUrlBuilder.a();
        } else {
            wVarCreateHttpUrlBuilder.d(newHost);
            xVarA = wVarCreateHttpUrlBuilder.a();
        }
        b bVarC = f0Var.c();
        bVarC.f8018b = xVarA;
        f0 f0VarB = bVarC.b();
        UCLogUtil.e("Final URL-----", f0VarB.d().f12258i);
        return fVar.b(f0VarB);
    }

    @Deprecated
    public abstract boolean isWhiteDomain(x xVar);

    @Deprecated
    public abstract boolean shouldUpdateDomainConfig();
}

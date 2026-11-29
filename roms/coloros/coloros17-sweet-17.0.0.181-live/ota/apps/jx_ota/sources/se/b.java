package se;

import android.text.TextUtils;
import com.platform.account.net.app.AppConfig;
import com.platform.account.net.netrequest.annotation.NoDynamicHost;
import eg.f;
import okhttp3.f0;
import okhttp3.k0;
import okhttp3.w;
import okhttp3.x;
import okhttp3.y;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13079a;

    public /* synthetic */ b(int i9) {
        this.f13079a = i9;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0046  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ca  */
    @Override // okhttp3.z
    public final k0 intercept(y yVar) {
        String strA;
        String str;
        switch (this.f13079a) {
            case 0:
                f fVar = (f) yVar;
                f0 f0Var = fVar.f8760e;
                if (!a(f0Var)) {
                    ne.a.e("CloudHostConfigInterceptor", "no need intercept");
                    return fVar.b(f0Var);
                }
                if (((NoDynamicHost) com.platform.account.net.utils.d.c(f0Var, NoDynamicHost.class)) != null) {
                    ne.a.c("CloudHostConfigInterceptor", Thread.currentThread() + "not intercept, no need dynamic host");
                    return fVar.b(f0Var);
                }
                synchronized (b.class) {
                    x xVarD = f0Var.d();
                    w wVar = new w();
                    wVar.d(xVarD.d);
                    wVar.g(xVarD.f12252a);
                    ne.a.c("CloudHostConfigInterceptor", Thread.currentThread() + ", isSuccess:" + ke.c.b(wVar.a().f12258i));
                    break;
                }
                return fVar.b(f0Var);
            default:
                f fVar2 = (f) yVar;
                f0 f0Var2 = fVar2.f8760e;
                if (!a(f0Var2)) {
                    ne.a.e("CloudReplaceHostInterceptor", "no need intercept");
                    return fVar2.b(f0Var2);
                }
                if (((NoDynamicHost) com.platform.account.net.utils.d.c(f0Var2, NoDynamicHost.class)) != null) {
                    ne.a.c("CloudReplaceHostInterceptor", "not intercept, no need change host");
                    return fVar2.b(f0Var2);
                }
                x xVarD2 = f0Var2.d();
                w wVar2 = new w();
                wVar2.d(xVarD2.d);
                wVar2.g(xVarD2.f12252a);
                String str2 = wVar2.a().f12258i;
                String str3 = null;
                if (ke.a.a(str2) != null) {
                    AppConfig appConfig = ke.a.f10836b;
                    if (appConfig != null && !TextUtils.isEmpty(appConfig.getRegion())) {
                        strA = ke.a.a(str2).a(ke.a.f10836b.getRegion(), "default");
                    } else if (ke.a.a(str2) == null) {
                        strA = null;
                    } else {
                        strA = (String) ke.a.a(str2).f11463a.get("default");
                    }
                } else {
                    strA = null;
                }
                ne.a.e("CloudReplaceHostInterceptor", "url = " + strA);
                if (TextUtils.isEmpty(strA)) {
                    return fVar2.b(f0Var2);
                }
                if (!TextUtils.isEmpty(strA)) {
                    AppConfig appConfig2 = ke.a.f10836b;
                    if (appConfig2 == null || appConfig2.isHttps()) {
                        try {
                            x xVarH = x.h(strA);
                            if (xVarH != null) {
                                str = xVarH.f12252a;
                            } else {
                                str = null;
                            }
                        } catch (Exception e3) {
                            ne.a.e("CloudReplaceHostInterceptor", "exception = " + e3.getMessage());
                        }
                    } else {
                        str = "http";
                    }
                    break;
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(strA)) {
                    try {
                        x xVarH2 = x.h(strA);
                        if (xVarH2 != null) {
                            str3 = xVarH2.d;
                        }
                    } catch (Exception e10) {
                        ne.a.e("CloudReplaceHostInterceptor", "exception = " + e10.getMessage());
                    }
                    break;
                }
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
                    return fVar2.b(f0Var2);
                }
                w wVarF = f0Var2.d().f();
                wVarF.g(str);
                wVarF.d(str3);
                x xVarA = wVarF.a();
                ne.a.e("CloudReplaceHostInterceptor", "final url = ".concat(xVarA.f12258i));
                com.oplus.ota.enterprise.download.b bVarC = f0Var2.c();
                bVarC.f8018b = xVarA;
                return fVar2.b(bVarC.b());
        }
    }
}

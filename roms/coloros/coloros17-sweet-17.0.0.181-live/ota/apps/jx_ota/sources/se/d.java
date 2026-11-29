package se;

import android.content.Context;
import android.text.TextUtils;
import eg.f;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.f0;
import okhttp3.k0;
import okhttp3.y;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f13083b;
    public final me.a c;

    public /* synthetic */ d(Context context, me.a aVar, int i9) {
        this.f13082a = i9;
        this.f13083b = context;
        this.c = aVar;
    }

    @Override // okhttp3.z
    public final k0 intercept(y yVar) throws IOException {
        switch (this.f13082a) {
            case 0:
                Context context = this.f13083b;
                me.a aVar = this.c;
                f fVar = (f) yVar;
                f0 f0VarB = fVar.f8760e;
                if (!a(f0VarB)) {
                    ne.a.e("HeaderInterceptor", "no need intercept");
                    return fVar.b(f0VarB);
                }
                try {
                    HashMap mapB = re.a.b(context, aVar);
                    mapB.putAll(re.c.d(context, aVar));
                    mapB.putAll(com.platform.account.net.utils.b.h(aVar));
                    if (aVar.getCommonHeader() != null) {
                        mapB.putAll(aVar.getCommonHeader());
                    }
                    if (!mapB.isEmpty()) {
                        for (Map.Entry entry : mapB.entrySet()) {
                            String str = (String) entry.getKey();
                            String str2 = (String) entry.getValue();
                            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                                String strN = com.platform.account.net.utils.b.n(str2.trim());
                                com.oplus.ota.enterprise.download.b bVarC = f0VarB.c();
                                bVarC.a(str.trim(), strN);
                                f0VarB = bVarC.b();
                            }
                        }
                    }
                } catch (Exception e3) {
                    ne.a.a("HeaderInterceptor", e3.toString());
                }
                try {
                    return ((f) yVar).b(f0VarB);
                } catch (Exception e10) {
                    ne.a.a("HeaderInterceptor", e10.toString());
                    throw new IOException(e10);
                }
            default:
                Context context2 = this.f13083b;
                me.a aVar2 = this.c;
                f fVar2 = (f) yVar;
                f0 f0VarB2 = fVar2.f8760e;
                if (!a(f0VarB2)) {
                    ne.a.e("HeaderInterceptor", "no need intercept");
                    return fVar2.b(f0VarB2);
                }
                try {
                    HashMap mapB2 = re.a.b(context2, aVar2);
                    mapB2.putAll(re.c.d(context2, aVar2));
                    mapB2.putAll(com.platform.account.net.utils.b.h(aVar2));
                    if (aVar2 != null && aVar2.getCommonHeader() != null) {
                        mapB2.putAll(aVar2.getCommonHeader());
                    }
                    if (!mapB2.isEmpty()) {
                        for (Map.Entry entry2 : mapB2.entrySet()) {
                            String str3 = (String) entry2.getKey();
                            String str4 = (String) entry2.getValue();
                            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                                String strN2 = com.platform.account.net.utils.b.n(str4.trim());
                                com.oplus.ota.enterprise.download.b bVarC2 = f0VarB2.c();
                                bVarC2.a(str3.trim(), strN2);
                                f0VarB2 = bVarC2.b();
                            }
                        }
                    }
                } catch (Exception e11) {
                    ne.a.a("HeaderInterceptor", e11.toString());
                }
                try {
                    return ((f) yVar).b(f0VarB2);
                } catch (Exception e12) {
                    ne.a.a("HeaderInterceptor", e12.toString());
                    throw new IOException(e12);
                }
        }
    }
}

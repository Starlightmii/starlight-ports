package v9;

import androidx.view.e;
import eg.f;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.j;
import okhttp3.f0;
import okhttp3.k0;
import okhttp3.y;
import okhttp3.z;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public final class a implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13409a;

    @Override // okhttp3.z
    public final k0 intercept(y yVar) {
        switch (this.f13409a) {
            case 0:
                AtomicLong atomicLong = c.f13411a;
                f fVar = (f) yVar;
                return fVar.b(fVar.f8760e);
            default:
                f fVar2 = (f) yVar;
                d.e("OK_HTTP", "Start HTTP Request");
                StringBuilder sb2 = new StringBuilder("  URL: ");
                f0 f0Var = fVar2.f8760e;
                sb2.append(f0Var.d());
                d.f("OK_HTTP", sb2.toString());
                d.e("OK_HTTP", "  Method: " + f0Var.f12103b);
                d.f("OK_HTTP", "  Headers:");
                for (String str : f0Var.c.h()) {
                    StringBuilder sbV = e.v("    ", str, ": ");
                    sbV.append(f0Var.a(str));
                    d.f("OK_HTTP", sbV.toString());
                }
                k0 k0VarB = fVar2.b(f0Var);
                d.e("OK_HTTP", "Receive HTTP Response");
                d.e("OK_HTTP", "  Code: " + k0VarB.b());
                d.e("OK_HTTP", "  Message: " + k0VarB.c);
                d.f("OK_HTTP", "  Response Headers:");
                for (String name : k0VarB.f12210f.h()) {
                    StringBuilder sb3 = new StringBuilder("    ");
                    sb3.append(name);
                    sb3.append(": ");
                    j.g(name, "name");
                    sb3.append(k0.c(name, k0VarB));
                    d.f("OK_HTTP", sb3.toString());
                }
                return k0VarB;
        }
    }
}

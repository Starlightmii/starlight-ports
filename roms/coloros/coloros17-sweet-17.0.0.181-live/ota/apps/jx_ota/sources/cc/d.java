package cc;

import android.content.Context;
import androidx.appcompat.app.z;
import com.google.gson.h;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final d c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a8.e[] f2913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2914b;

    static {
        d dVar = new d();
        dVar.f2913a = null;
        c = dVar;
    }

    public final h a() {
        h hVar = new h();
        try {
            for (a8.e eVar : this.f2913a) {
                if (Thread.currentThread().isInterrupted()) {
                    break;
                }
                eVar.R(hVar);
            }
        } catch (Exception e3) {
            a.a.q(e3.toString());
        }
        return hVar;
    }

    public final void b(Context context) {
        this.f2914b = System.currentTimeMillis();
        g gVar = new g();
        gVar.f2931q = new z(gVar, 1);
        a aVar = new a();
        aVar.f2890h = "";
        aVar.f2891i = "";
        aVar.f2892j = "";
        aVar.f2893k = "";
        aVar.f2894l = "";
        aVar.f2895m = "phone";
        e eVar = new e();
        eVar.f2915h = "";
        eVar.f2916i = "";
        eVar.f2917j = false;
        eVar.f2918k = "";
        b bVar = new b();
        bVar.f2899h = false;
        bVar.f2900i = "";
        bVar.f2901j = false;
        bVar.f2902k = false;
        bVar.f2903l = false;
        bVar.f2904m = false;
        bVar.f2905n = false;
        bVar.f2906o = 0;
        a8.e[] eVarArr = {gVar, aVar, eVar, bVar, new c(), new f()};
        this.f2913a = eVarArr;
        for (int i9 = 0; i9 < 6; i9++) {
            try {
                a8.e eVar2 = eVarArr[i9];
                if (Thread.currentThread().isInterrupted()) {
                    return;
                }
                System.currentTimeMillis();
                eVar2.r(context);
                System.currentTimeMillis();
            } catch (Exception e3) {
                a.a.q(e3.toString());
                return;
            }
        }
    }
}

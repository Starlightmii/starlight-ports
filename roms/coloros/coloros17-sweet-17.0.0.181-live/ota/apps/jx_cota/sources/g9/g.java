package g9;

import android.content.Context;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import com.bumptech.glide.manager.n;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l.c f6096a = new l.c(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l.c f6097b = new l.c(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6098c = false;
    public HashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f6099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f6100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e9.b f6101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e9.a f6102h;

    public g(Context context) {
        this.f6100f = null;
        n nVar = new n();
        nVar.f2989c = new d(0, nVar);
        nVar.f2987a = false;
        nVar.f2988b = Choreographer.getInstance();
        this.f6100f = nVar;
        nVar.d = this;
        z7.d.d = (context.getResources().getDisplayMetrics().density * 55.0f) + 0.5f;
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            z7.d.f11086c = 1.0f / defaultDisplay.getRefreshRate();
        }
        this.f6101g = new e9.b();
        this.f6102h = a(new b4.d(), 0, 5, 0.0f, 0.0f, "Ground");
    }

    public static void b(c cVar) {
        HashMap map = cVar.f6082e;
        if (map == null) {
            return;
        }
        for (f fVar : map.values()) {
            if (fVar != null) {
                fVar.f6095c = cVar.f6084g.f6108g.f2545b * 1.0f;
            }
        }
    }

    public final e9.a a(b4.d dVar, int i7, int i10, float f2, float f10, String str) {
        e9.b bVar = this.f6101g;
        bVar.getClass();
        e9.a aVar = new e9.a(dVar, i7, i10, f2, f10);
        aVar.f5628t = str;
        aVar.f5616g = (e9.a) bVar.f5631c;
        bVar.f5631c = aVar;
        bVar.f5629a++;
        return aVar;
    }
}

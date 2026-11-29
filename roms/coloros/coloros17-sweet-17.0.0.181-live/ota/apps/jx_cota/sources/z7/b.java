package z7;

import android.content.Context;
import r8.f0;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11080a;

    public /* synthetic */ b(int i7) {
        this.f11080a = i7;
    }

    @Override // z7.a
    public final void a(h hVar) {
        switch (this.f11080a) {
            case 0:
                g0.a("DownloadHelper", "app icon all download.");
                Context context = hVar.f11102a;
                r8.a.A1(true);
                if (r8.a.x0(context) && !r8.a.g0()) {
                    f0.j(context).m();
                    break;
                }
                break;
            default:
                g0.a("DownloadHelper", "app icon partial download.");
                Context context2 = hVar.f11102a;
                r8.a.A1(true);
                if (r8.a.x0(context2) && !r8.a.g0()) {
                    f0.j(context2).m();
                    break;
                }
                break;
        }
    }
}

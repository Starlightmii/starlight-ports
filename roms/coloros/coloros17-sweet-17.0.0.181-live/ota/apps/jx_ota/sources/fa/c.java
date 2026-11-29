package fa;

import com.oplus.ota.shelf.s;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8891b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ e d;

    public /* synthetic */ c(e eVar, String str, HashMap map, int i9) {
        this.f8890a = i9;
        this.d = eVar;
        this.f8891b = str;
        this.c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8890a) {
            case 0:
                String str = this.f8891b;
                e eVar = this.d;
                try {
                    s sVar = eVar.f8897b;
                    HashMap map = this.c;
                    sVar.getClass();
                    if (!map.isEmpty()) {
                        s.w(new ga.a(sVar, map, str, 1));
                        break;
                    }
                } catch (Exception e3) {
                    v8.d.d(5, "DataReconciliationManager", "recordUploadAttemptBatch error: appId=" + str, e3);
                }
                eVar.r();
                break;
            default:
                String str2 = this.f8891b;
                e eVar2 = this.d;
                try {
                    s sVar2 = eVar2.f8897b;
                    HashMap map2 = this.c;
                    sVar2.getClass();
                    if (!map2.isEmpty()) {
                        s.w(new ga.a(sVar2, map2, str2, 0));
                        break;
                    }
                } catch (Exception e10) {
                    v8.d.d(5, "DataReconciliationManager", "recordUploadRequestBatch error: appId=" + str2, e10);
                }
                eVar2.r();
                break;
        }
    }
}

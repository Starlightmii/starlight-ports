package va;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f13419b;
    public final /* synthetic */ f c;

    public /* synthetic */ b(f fVar, c cVar, int i9) {
        this.f13418a = i9;
        this.c = fVar;
        this.f13419b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        switch (this.f13418a) {
            case 0:
                f fVar = this.c;
                c cVar = this.f13419b;
                fVar.getClass();
                String strD = f.d(cVar);
                String str2 = this.f13419b.f13420a;
                String strG = f.g(strD);
                f fVar2 = this.c;
                c cVar2 = this.f13419b;
                fVar2.getClass();
                if (TextUtils.isEmpty(strD)) {
                    str = "none";
                } else if (TextUtils.isEmpty(cVar2.f13426i) || !strD.equals(cVar2.f13426i)) {
                    str = (TextUtils.isEmpty(cVar2.f13425h) || !strD.equals(cVar2.f13425h)) ? "OpenIdUtils_fallback" : "lastSyncedDuid";
                } else {
                    str = "latestObservedDuid";
                }
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_SdkRuleManager", "initialSync requesting, appId=%s, duid=%s, duidSource=%s", str2, strG, str);
                this.c.j(this.f13419b, strD, false, "init");
                break;
            default:
                c cVar3 = this.f13419b;
                f fVar3 = this.c;
                fVar3.getClass();
                fVar3.j(cVar3, f.d(cVar3), false, "periodic");
                break;
        }
    }
}

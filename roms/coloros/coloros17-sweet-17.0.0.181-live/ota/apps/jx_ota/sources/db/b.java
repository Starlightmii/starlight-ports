package db;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f8552b;
    public final /* synthetic */ h c;

    public /* synthetic */ b(h hVar, e eVar, int i9) {
        this.f8551a = i9;
        this.c = hVar;
        this.f8552b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8551a) {
            case 0:
                String strA = h.a(this.c, this.f8552b);
                StringBuilder sb2 = new StringBuilder("initialSync requesting, appId=");
                sb2.append(this.f8552b.f8559a);
                sb2.append(", duidValid=");
                sb2.append(h.d(strA));
                sb2.append(", duidSource=");
                h hVar = this.c;
                e eVar = this.f8552b;
                hVar.getClass();
                String str = "none";
                if (!TextUtils.isEmpty(strA)) {
                    if (!TextUtils.isEmpty(eVar.f8565i) && strA.equals(eVar.f8565i)) {
                        str = "latestObservedDuid";
                    } else if (!TextUtils.isEmpty(eVar.f8564h) && strA.equals(eVar.f8564h)) {
                        str = "lastSyncedDuid";
                    }
                }
                sb2.append(str);
                a.a.C("DRS_SDK_COMMON_SdkRuleManager", sb2.toString());
                this.c.h(this.f8552b, strA, false, "init");
                break;
            case 1:
                h hVar2 = this.c;
                e eVar2 = this.f8552b;
                hVar2.h(eVar2, h.a(hVar2, eVar2), false, "periodic");
                break;
            default:
                h hVar3 = this.c;
                e eVar3 = this.f8552b;
                hVar3.h(eVar3, h.a(hVar3, eVar3), false, "periodic");
                break;
        }
    }
}

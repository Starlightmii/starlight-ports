package com.oplus.systemui.plugins.r8;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class Ak implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Ck c;
    public final /* synthetic */ Fk d;

    public /* synthetic */ Ak(Fk fk, Ck ck, int i) {
        this.b = i;
        this.d = fk;
        this.c = ck;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007e  */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        switch (this.b) {
            case 0:
                String strA = Fk.a(this.d, this.c);
                StringBuilder sb = new StringBuilder("initialSync requesting, appId=");
                sb.append(this.c.a);
                sb.append(", duidValid=");
                sb.append(Fk.d(strA));
                sb.append(", duidSource=");
                Fk fk = this.d;
                Ck ck = this.c;
                fk.getClass();
                if (TextUtils.isEmpty(strA)) {
                    str = "none";
                } else if (!TextUtils.isEmpty(ck.i) && strA.equals(ck.i)) {
                    str = "latestObservedDuid";
                } else if (TextUtils.isEmpty(ck.h) || !strA.equals(ck.h)) {
                    str = "none";
                } else {
                    str = "lastSyncedDuid";
                }
                sb.append(str);
                AbstractC0594uc.m("DRS_SDK_COMMON_SdkRuleManager", sb.toString());
                this.d.h(this.c, strA, false, "init");
                break;
            case 1:
                Fk fk2 = this.d;
                Ck ck2 = this.c;
                fk2.h(ck2, Fk.a(fk2, ck2), false, "periodic");
                break;
            default:
                Fk fk3 = this.d;
                Ck ck3 = this.c;
                fk3.h(ck3, Fk.a(fk3, ck3), false, "periodic");
                break;
        }
    }
}

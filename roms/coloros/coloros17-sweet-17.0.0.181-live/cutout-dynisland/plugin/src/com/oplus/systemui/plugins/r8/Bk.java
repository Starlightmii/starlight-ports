package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class Bk implements Runnable {
    public final /* synthetic */ Ck b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ String e;
    public final /* synthetic */ Fk f;

    public Bk(Fk fk, Ck ck, String str, boolean z, String str2) {
        this.f = fk;
        this.b = ck;
        this.c = str;
        this.d = z;
        this.e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        Fk fk = this.f;
        Ck ck = this.b;
        final String str2 = this.c;
        boolean z = this.d;
        String str3 = this.e;
        fk.getClass();
        final boolean z2 = z || (Fk.d(str2) && !TextUtils.equals(str2, ck.h));
        StringBuilder sb = new StringBuilder("requestRulesInternal, appId=");
        com.heytap.log.a.z(sb, ck.a, ", reason=", str3, ", duidValid=");
        sb.append(Fk.d(str2));
        String str4 = ", forceFull=";
        sb.append(", forceFull=");
        sb.append(z);
        sb.append(", effectiveForceFull=");
        sb.append(z2);
        sb.append(", eventVersion=");
        sb.append(ck.d);
        sb.append(", sampleVersion=");
        sb.append(ck.e);
        AbstractC0594uc.m("DRS_SDK_COMMON_SdkRuleManager", sb.toString());
        try {
            final Context context = AbstractC0423o8.U0;
            try {
                if (context != null) {
                    try {
                        context.getPackageManager().getPackageInfo("com.oplus.framework.network.drs", 0);
                    } catch (PackageManager.NameNotFoundException unused) {
                    } catch (Exception unused2) {
                    }
                    final String str5 = ck.a;
                    final int i = ck.d;
                    try {
                        final int i2 = ck.e;
                        final String[] strArr = {null};
                        final String str6 = z2 ? null : ck.k;
                        final String str7 = z2 ? null : ck.l;
                        try {
                            Thread thread = new Thread(new Runnable() { // from class: com.oplus.systemui.plugins.r8.zk
                                @Override // java.lang.Runnable
                                public final void run() {
                                    String[] strArr2 = strArr;
                                    Context context2 = context;
                                    try {
                                        strArr2[0] = Ti.d(context2).c(str5, i, i2, str2, z2, str6, str7);
                                    } catch (Throwable unused3) {
                                    }
                                }
                            }, "drs-rule-provider-call");
                            thread.setDaemon(true);
                            thread.start();
                            try {
                                thread.join(3000L);
                            } catch (InterruptedException unused3) {
                                Thread.currentThread().interrupt();
                                thread.interrupt();
                            }
                            String str8 = strArr[0];
                            if (str8 == null || str8.isEmpty()) {
                                AbstractC0594uc.K("DRS_SDK_COMMON_SdkRuleManager", "getEventRules via Provider null/empty, appId=" + ck.a + ", reason=" + str3);
                            } else {
                                try {
                                    fk.b(ck, str2, str8);
                                    str = "DRS_SDK_COMMON_SdkRuleManager";
                                    try {
                                        AbstractC0594uc.m(str, "sync rules ok via Provider, appId=" + ck.a + ", reason=" + str3 + ", ruleCount=" + ck.j.size());
                                    } catch (Throwable th) {
                                        th = th;
                                        AbstractC0594uc.K(str, "apply rule snapshot failed, appId=" + ck.a + ", err=" + th.getMessage());
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    str = "DRS_SDK_COMMON_SdkRuleManager";
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            str4 = "DRS_SDK_COMMON_SdkRuleManager";
                            AbstractC0594uc.h(str4, "requestRulesInternal exception, appId=" + ck.a + ": " + th.getMessage());
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        str4 = "DRS_SDK_COMMON_SdkRuleManager";
                    }
                    fk.e(ck);
                    return;
                }
                AbstractC0594uc.K("DRS_SDK_COMMON_SdkRuleManager", "requestRulesInternal: DRS not available, skip, appId=" + ck.a);
                fk.e(ck);
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            str4 = "DRS_SDK_COMMON_SdkRuleManager";
        }
    }
}

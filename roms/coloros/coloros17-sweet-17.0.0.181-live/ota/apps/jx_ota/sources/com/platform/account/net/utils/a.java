package com.platform.account.net.utils;

import android.content.Context;
import com.heytap.usercenter.accountsdk.helper.AccountHelper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8410a = 0;

    static {
        b.c("kge&gxxg&}{mzkmf|mz");
        b.c("kge&gxd}{&~ax");
        b.c("kge&`mq|ix&}{mzkmf|mz");
        b.c("kge&`mq|ix&~ax");
        b.c("kge&gxxg&}{mzkmf|mz");
        b.c("kge&gxd}{&~ax");
        b.c(AccountHelper.OP_ACCOUNT_PACKAGE_NAME_XOR8);
        b.c("kge&`mq|ix&}{mzkmf|mz");
        b.c("kge&`mq|ix&~ax");
    }

    public static int a(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (Exception e3) {
            ne.a.a("ApkInfoHelper", e3.toString());
            return 0;
        }
    }
}

package com.accountservice;

import android.content.Context;
import com.heytap.usercenter.accountsdk.helper.AccountHelper;
import com.platform.usercenter.common.net.AcNetworkBase;
import com.platform.usercenter.common.util.AcLogUtil;

/* JADX INFO: loaded from: classes.dex */
public class t extends AcNetworkBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile t f3020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f3021b;

    public t(Context context) {
        super(context);
    }

    public static t a(Context context) {
        if (f3020a == null) {
            synchronized (t.class) {
                try {
                    if (f3020a == null) {
                        f3020a = new t(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (f3021b) {
            super.init(context);
            f3021b = false;
        }
        return f3020a;
    }

    @Override // com.platform.usercenter.common.net.AcNetworkBase
    public void init(Context context) {
        super.init(context);
        f3021b = false;
    }

    @Override // com.platform.usercenter.common.net.AcNetworkBase
    public boolean isOpen() {
        return false;
    }

    @Override // com.platform.usercenter.common.net.AcNetworkBase
    public boolean isOverseaOnePlus() {
        boolean z10 = com.platform.account.net.utils.b.o(this.mContext) && com.platform.account.net.utils.d.c && com.platform.account.net.utils.a.a(this.mContext, com.platform.account.net.utils.b.c(AccountHelper.OP_ACCOUNT_PACKAGE_NAME_XOR8)) >= 82800;
        AcLogUtil.i("AcIDNetworkUtil", "set isOverseaOp $isOverseaOp");
        return z10;
    }

    @Override // com.platform.usercenter.common.net.AcNetworkBase
    public ve.a setNetworkBuilder(String str, ve.a aVar) {
        if (aVar != null) {
            aVar.c = new v(this.mContext);
        }
        return aVar;
    }
}

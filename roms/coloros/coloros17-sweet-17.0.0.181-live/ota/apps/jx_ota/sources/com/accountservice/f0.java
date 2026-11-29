package com.accountservice;

import android.content.ContentProviderClient;
import android.os.Bundle;
import android.os.RemoteException;
import com.platform.usercenter.account.ams.apis.beans.MethodConstant;
import com.platform.usercenter.account.ams.provider.AcAccountSdkInitProvider;
import com.platform.usercenter.common.util.AcLogUtil;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends Lambda implements sf.b {
    public final /* synthetic */ String $fileName;
    public final /* synthetic */ String $key;
    public final /* synthetic */ boolean $mustEncrypted;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(String str, String str2, boolean z10) {
        super(1);
        this.$fileName = str;
        this.$key = str2;
        this.$mustEncrypted = z10;
    }

    @Override // sf.b
    public final Boolean invoke(ContentProviderClient contentProviderClient) throws RemoteException {
        boolean z10 = false;
        if (contentProviderClient == null) {
            StringBuilder sbA = g.a("clear file ");
            sbA.append(this.$fileName);
            sbA.append(" failed: provider is null");
            AcLogUtil.e("AcRequestHelper", sbA.toString());
        } else {
            Bundle bundle = new Bundle();
            String str = this.$key;
            boolean z11 = this.$mustEncrypted;
            if (str != null) {
                bundle.putString(AcAccountSdkInitProvider.EXTRA_SP_KEY, str);
            }
            bundle.putBoolean(AcAccountSdkInitProvider.EXTRA_SP_MUST_ENCRYPTED, z11);
            Bundle bundleCall = contentProviderClient.call(MethodConstant.CLEAR_CACHE, this.$fileName, bundle);
            z10 = bundleCall != null ? bundleCall.getBoolean(AcAccountSdkInitProvider.EXTRA_RESULT) : false;
            StringBuilder sbA2 = g.a("clear file ");
            sbA2.append(this.$fileName);
            sbA2.append(' ');
            sbA2.append(z10);
            AcLogUtil.i("AcRequestHelper", sbA2.toString());
        }
        return Boolean.valueOf(z10);
    }
}

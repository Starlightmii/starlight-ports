package com.accountservice;

import android.content.ContentProviderClient;
import android.os.Bundle;
import com.platform.usercenter.account.ams.apis.beans.MethodConstant;
import com.platform.usercenter.account.ams.provider.AcAccountSdkInitProvider;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends Lambda implements sf.b {
    public final /* synthetic */ String $content;
    public final /* synthetic */ String $fileName;
    public final /* synthetic */ String $key;
    public final /* synthetic */ Ref$ObjectRef<String> $msg;
    public final /* synthetic */ boolean $mustEncrypted;
    public final /* synthetic */ Ref$BooleanRef $res;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Ref$BooleanRef ref$BooleanRef, String str, Ref$ObjectRef<String> ref$ObjectRef, String str2, String str3, boolean z10) {
        super(1);
        this.$res = ref$BooleanRef;
        this.$fileName = str;
        this.$msg = ref$ObjectRef;
        this.$key = str2;
        this.$content = str3;
        this.$mustEncrypted = z10;
    }

    @Override // sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ContentProviderClient) obj);
        return kotlin.n.f10928a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(ContentProviderClient contentProviderClient) {
        Bundle bundleCall;
        Bundle bundle = new Bundle();
        String str = this.$key;
        String str2 = this.$content;
        boolean z10 = this.$mustEncrypted;
        bundle.putString(AcAccountSdkInitProvider.EXTRA_SP_KEY, str);
        bundle.putString(AcAccountSdkInitProvider.EXTRA_SP_VALUE, str2);
        bundle.putBoolean(AcAccountSdkInitProvider.EXTRA_SP_MUST_ENCRYPTED, z10);
        this.$res.element = (contentProviderClient == null || (bundleCall = contentProviderClient.call(MethodConstant.SAVE, this.$fileName, bundle)) == null) ? false : bundleCall.getBoolean(AcAccountSdkInitProvider.EXTRA_RESULT);
        this.$msg.element = this.$res.element ? androidx.view.e.p(g.a("write "), this.$fileName, " success!") : androidx.view.e.p(g.a("write "), this.$fileName, " error: Call provider error!");
    }
}

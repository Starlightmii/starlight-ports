package com.accountservice;

import android.content.Context;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.AuthResponse;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRequestHelper;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends Lambda implements sf.b {
    public final /* synthetic */ String $appId;
    public final /* synthetic */ sf.b $callback;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ p $feqController;
    public final /* synthetic */ String $traceId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(String str, Context context, String str2, p pVar, sf.b bVar) {
        super(1);
        this.$traceId = str;
        this.$context = context;
        this.$appId = str2;
        this.$feqController = pVar;
        this.$callback = bVar;
    }

    @Override // sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AcApiResponse<AuthResponse>) obj);
        return kotlin.n.f10928a;
    }

    public final void invoke(AcApiResponse<AuthResponse> response) {
        kotlin.jvm.internal.j.g(response, "response");
        StringBuilder sb2 = new StringBuilder("refreshToken response code: ");
        sb2.append(response.getCode());
        sb2.append(", data is null? ");
        sb2.append(response.getData() == null);
        sb2.append(", traceId: ");
        sb2.append(this.$traceId);
        AcLogUtil.i("AcRefreshTokenApi", sb2.toString());
        if (response.getData() != null) {
            Context context = this.$context;
            AuthResponse data = response.getData();
            kotlin.jvm.internal.j.d(data);
            AcRequestHelper.a(context, data, this.$appId);
        }
        this.$feqController.a(this.$appId + "_refresh_token_api", response);
        this.$callback.invoke(response);
    }
}

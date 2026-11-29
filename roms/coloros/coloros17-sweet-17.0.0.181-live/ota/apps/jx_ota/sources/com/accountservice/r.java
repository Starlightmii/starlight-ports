package com.accountservice;

import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;

/* JADX INFO: loaded from: classes.dex */
public final class r implements AcCallback<AcApiResponse<AcAccountInfo>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f3018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f3019b;
    public final /* synthetic */ String c;
    public final /* synthetic */ sf.b d;

    public r(String str, p pVar, String str2, sf.b bVar) {
        this.f3018a = str;
        this.f3019b = pVar;
        this.c = str2;
        this.d = bVar;
    }

    @Override // com.platform.usercenter.account.ams.apis.AcCallback
    public void call(AcApiResponse<AcAccountInfo> acApiResponse) {
        AcApiResponse<AcAccountInfo> response = acApiResponse;
        kotlin.jvm.internal.j.g(response, "response");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("requestBasicInfo response code: ");
        sb2.append(response.getCode());
        sb2.append("，traceId: ");
        e.a(sb2, this.f3018a, "AcGetProfileApi");
        this.f3019b.a(this.c + "_get_profile_api", response);
        this.d.invoke(response);
    }
}

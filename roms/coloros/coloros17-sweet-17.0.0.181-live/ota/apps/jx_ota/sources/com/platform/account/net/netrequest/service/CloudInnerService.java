package com.platform.account.net.netrequest.service;

import androidx.annotation.Keep;
import ch.a;
import ch.o;
import com.platform.account.net.netrequest.annotation.NoDynamicHost;
import com.platform.account.net.netrequest.annotation.NoIntercept;
import com.platform.account.net.netrequest.bean.DynamicHostRequest;
import com.platform.account.net.netrequest.bean.DynamicHostResponse;
import com.platform.account.net.netrequest.uc.CoreResponse;
import retrofit2.c;
import se.b;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public interface CloudInnerService {
    @NoIntercept({b.class, b.class})
    @o("/api/config/domain-config")
    @NoDynamicHost
    c<CoreResponse<DynamicHostResponse>> getDynamicHostConfig(@a DynamicHostRequest dynamicHostRequest);
}

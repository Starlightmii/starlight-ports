package com.oplus.account.netrequest.service;

import androidx.annotation.Keep;
import ch.o;
import com.oplus.account.netrequest.annotation.AcIgnoreIntercept;
import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import com.oplus.account.netrequest.intercepter.b;
import retrofit2.c;
import x7.a;

/* JADX INFO: loaded from: classes.dex */
@Keep
public interface AcInnerRequestService {
    @o("/config-web/domain-config")
    @AcIgnoreIntercept({b.class})
    @AcNeedEncrypt(version = "v1")
    c<a> requestInitHostConfig();
}

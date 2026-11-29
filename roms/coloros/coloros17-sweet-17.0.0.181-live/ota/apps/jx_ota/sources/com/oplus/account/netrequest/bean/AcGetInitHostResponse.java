package com.oplus.account.netrequest.bean;

import androidx.annotation.Keep;
import java.util.Map;
import o7.b;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class AcGetInitHostResponse {

    @b("countryDomainMapping")
    public Map<String, String> hostUrlMap;

    @b("refreshInterval")
    public long refreshInterval;

    @b("country")
    public String region;
}

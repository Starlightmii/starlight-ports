package com.platform.usercenter.account.ams.apis;

import ch.a;
import ch.i;
import ch.o;
import com.platform.account.net.netrequest.annotation.NoDynamicHost;
import com.platform.account.net.netrequest.annotation.NoIntercept;
import com.platform.account.net.netrequest.uc.CoreResponse;
import java.util.List;
import kotlin.Metadata;
import ve.c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001JS\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH'¢\u0006\u0004\b\r\u0010\u000eJS\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\f0\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH'¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/LogUploadApi;", "", "", "timestamp", "", "ran", "", "pkg", "sign", "", "list", "Lretrofit2/c;", "Lcom/platform/account/net/netrequest/uc/CoreResponse;", "uploadByNoDynamicHost", "(JILjava/lang/String;Ljava/lang/String;Ljava/util/List;)Lretrofit2/c;", "uploadByDynamicHost", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface LogUploadApi {
    @NoIntercept({c.class})
    @o("log/upload")
    retrofit2.c<CoreResponse<Object>> uploadByDynamicHost(@i("Timestamp") long timestamp, @i("Random-Number") int ran, @i("Package") String pkg, @i("Sign") String sign, @a List<String> list);

    @NoIntercept({c.class})
    @o("log/upload")
    @NoDynamicHost
    retrofit2.c<CoreResponse<Object>> uploadByNoDynamicHost(@i("Timestamp") long timestamp, @i("Random-Number") int ran, @i("Package") String pkg, @i("Sign") String sign, @a List<String> list);
}

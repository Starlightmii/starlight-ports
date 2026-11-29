package sa;

import com.heytap.msp.okipc.IPCRawRealCall;
import com.heytap.msp.okipc.IPCRawRequest;
import com.heytap.msp.okipc.client.IPCClientInterceptor;
import com.heytap.msp.okipc.interceptor.Chain;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class a implements IPCClientInterceptor {
    @Override // com.heytap.msp.okipc.client.IPCClientInterceptor, com.heytap.msp.okipc.interceptor.Interceptor
    public final Void intercept(Chain<IPCRawRequest, Void, IPCRawRealCall> chain) {
        IPCRawRequest iPCRawRequestRequest = chain.request();
        iPCRawRequestRequest.headers.add("X-Request-Id", UUID.randomUUID().toString());
        return chain.proceed(iPCRawRequestRequest);
    }
}

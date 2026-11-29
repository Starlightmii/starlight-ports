package com.heytap.msp.okipc.client;

import android.os.Bundle;
import com.heytap.msp.okipc.Constants;
import com.heytap.msp.okipc.IErrorHandler;
import com.heytap.msp.okipc.IPCIntermediate;
import com.heytap.msp.okipc.IPCRawResponse;
import com.heytap.msp.okipc.aidl.IChannelCallback;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public class IChannelCallbackWrapper extends IChannelCallback.Stub {
    Executor executor;

    public IChannelCallbackWrapper(Executor executor) {
        this.executor = executor;
    }

    @Override // com.heytap.msp.okipc.aidl.IChannelCallback
    public final void callback(final Bundle bundle) {
        try {
            this.executor.execute(new Runnable() { // from class: com.heytap.msp.okipc.client.IChannelCallbackWrapper.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Bundle bundle2 = bundle;
                        int i9 = bundle2 != null ? bundle2.getInt(Constants.MSP_TRANSACTION_TYPE) : 0;
                        if (i9 == 0) {
                            IChannelCallbackWrapper.this.onResponse(IPCRawResponse.clientFetchServer(bundle));
                        } else {
                            if (i9 != 1) {
                                return;
                            }
                            IChannelCallbackWrapper.this.onIntermediate(IPCIntermediate.of(bundle));
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (RejectedExecutionException e3) {
            IErrorHandler errorHandler = IPCClient.getErrorHandler();
            if (errorHandler != null) {
                errorHandler.handleError(e3);
            }
        }
    }

    public void onIntermediate(IPCIntermediate iPCIntermediate) {
    }

    public void onResponse(IPCRawResponse iPCRawResponse) {
    }
}

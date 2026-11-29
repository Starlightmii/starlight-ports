package sa;

import com.heytap.msp.okipc.IPCRawCall;
import com.heytap.msp.okipc.client.EventListener;

/* JADX INFO: loaded from: classes.dex */
public final class b implements EventListener.Factory {
    @Override // com.heytap.msp.okipc.client.EventListener.Factory
    public final EventListener create(IPCRawCall iPCRawCall) {
        return new e();
    }
}

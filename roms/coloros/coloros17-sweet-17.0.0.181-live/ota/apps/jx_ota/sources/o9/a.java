package o9;

import com.heytap.msp.okipc.IPCRawRequest;
import com.heytap.msp.okipc.IPCRawResponse;
import com.heytap.msp.okipc.server.IPCServerCall;
import com.heytap.msp.okipc.server.ServerEventListener;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ServerEventListener {
    public static String a(int i9) {
        if (i9 >= 1024) {
            return String.format("%.2fKB", Double.valueOf(((double) i9) / 1024.0d));
        }
        return i9 + "B";
    }

    @Override // com.heytap.msp.okipc.server.ServerEventListener
    public final void onCallExecuteEnd(IPCServerCall iPCServerCall) {
        if (iPCServerCall == null || iPCServerCall.request() == null) {
            return;
        }
        v8.d.e("IPC_SERV", "onCallExecuteEnd: path=" + iPCServerCall.request().path + " completed");
    }

    @Override // com.heytap.msp.okipc.server.ServerEventListener
    public final void onCallExecuteStart(IPCServerCall iPCServerCall) {
        if (iPCServerCall == null || iPCServerCall.request() == null) {
            return;
        }
        v8.d.e("IPC_SERV", "onCallExecuteStart: path=" + iPCServerCall.request().path);
    }

    @Override // com.heytap.msp.okipc.server.ServerEventListener
    public final void onCallFailed(IPCServerCall iPCServerCall, Throwable th) {
        StringBuilder sbV = androidx.view.e.v("onCallFailed: path=", (iPCServerCall == null || iPCServerCall.request() == null) ? "unknown" : iPCServerCall.request().path, ", error=");
        sbV.append(th.getMessage());
        v8.d.d(5, "IPC_SERV", sbV.toString(), th);
    }

    @Override // com.heytap.msp.okipc.server.ServerEventListener
    public final void onCallParsed(IPCServerCall iPCServerCall) {
        if (iPCServerCall == null || iPCServerCall.request() == null) {
            return;
        }
        IPCRawRequest iPCRawRequestRequest = iPCServerCall.request();
        byte[] bArr = iPCRawRequestRequest.body;
        v8.d.e("IPC_SERV", "onCallParsed: path=" + iPCRawRequestRequest.path + ", headers=" + iPCRawRequestRequest.headers + ", bodySize=" + a(bArr != null ? bArr.length : 0) + ", callingPkg=" + iPCRawRequestRequest.getCallingPkg());
    }

    @Override // com.heytap.msp.okipc.server.ServerEventListener
    public final void onCallReceived(int i9) {
        v8.d.e("IPC_SERV", "onCallReceived: call received from uid=" + i9);
    }

    @Override // com.heytap.msp.okipc.server.ServerEventListener
    public final void onCallRespond(IPCServerCall iPCServerCall, IPCRawResponse iPCRawResponse) {
        byte[] bArr;
        String str = (iPCServerCall == null || iPCServerCall.request() == null) ? "unknown" : iPCServerCall.request().path;
        String strValueOf = (iPCServerCall == null || iPCServerCall.request() == null) ? "" : String.valueOf(iPCServerCall.request().headers);
        int length = (iPCRawResponse == null || (bArr = iPCRawResponse.body) == null) ? 0 : bArr.length;
        int i9 = iPCRawResponse != null ? iPCRawResponse.statusCode : -1;
        StringBuilder sbL = dc.a.l("onCallRespond: path=", str, ", reqHeaders=", strValueOf, ", statusCode=");
        sbL.append(i9);
        sbL.append(", responseBodySize=");
        sbL.append(a(length));
        v8.d.j("IPC_SERV", sbL.toString());
    }

    @Override // com.heytap.msp.okipc.server.ServerEventListener
    public final void onProviderQuery() {
        v8.d.e("IPC_SERV", "onProviderQuery: Provider query received");
    }

    @Override // com.heytap.msp.okipc.server.ServerEventListener
    public final void onRouteDispatch(IPCServerCall iPCServerCall, String str) {
        v8.d.j("IPC_SERV", "onRouteDispatch: dispatching to route path=" + str);
    }

    @Override // com.heytap.msp.okipc.server.ServerEventListener
    public final void onServerStarted() {
        v8.d.j("IPC_SERV", "onServerStarted: IPCServer initialized successfully");
    }

    @Override // com.heytap.msp.okipc.server.ServerEventListener
    public final void onServerStarting() {
        v8.d.j("IPC_SERV", "onServerStarting: IPCServer initialization starting...");
    }

    @Override // com.heytap.msp.okipc.server.ServerEventListener
    public final void onServiceBind() {
        v8.d.j("IPC_SERV", "onServiceBind: IPC service bound");
    }

    @Override // com.heytap.msp.okipc.server.ServerEventListener
    public final void onServiceCreate() {
        v8.d.j("IPC_SERV", "onServiceCreate: IPC service created");
    }

    @Override // com.heytap.msp.okipc.server.ServerEventListener
    public final void onServiceDestroy() {
        v8.d.j("IPC_SERV", "onServiceDestroy: IPC service destroyed");
    }

    @Override // com.heytap.msp.okipc.server.ServerEventListener
    public final void onServiceStart() {
        v8.d.j("IPC_SERV", "onServiceStart: IPC service started");
    }

    @Override // com.heytap.msp.okipc.server.ServerEventListener
    public final void onServiceUnbind() {
        v8.d.j("IPC_SERV", "onServiceUnbind: IPC service unbound");
    }
}

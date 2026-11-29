package com.heytap.msp.okipc.server.routing;

import android.util.Log;
import com.heytap.msp.okipc.exception.IPCServerRouteException;
import com.heytap.msp.okipc.server.ExecuteOnceHandler;
import com.heytap.msp.okipc.server.Handler;
import com.heytap.msp.okipc.server.IPCServerCall;
import com.heytap.msp.okipc.server.UncontrollHandler;

/* JADX INFO: loaded from: classes.dex */
public class Routing {
    private final IPCServerCall call;
    private final Route route;

    public Routing(Route route, IPCServerCall iPCServerCall) {
        this.route = route;
        this.call = iPCServerCall;
    }

    public void dispatch() {
        RouteResolveResult routeResolveResultResolve = new RouteContext(this.route, this.call).resolve();
        if (!(routeResolveResultResolve instanceof RouteResolveResult.Success)) {
            if (routeResolveResultResolve instanceof RouteResolveResult.Fail) {
                this.call.respond(new IPCServerRouteException(this.call.request().path));
                Log.i("error", ((RouteResolveResult.Fail) routeResolveResultResolve).reason);
                return;
            }
            return;
        }
        RouteResolveResult.Success success = (RouteResolveResult.Success) routeResolveResultResolve;
        Handler handler = success.handler;
        if (handler instanceof ExecuteOnceHandler) {
            try {
                this.call.respond(((ExecuteOnceHandler) handler).handle(this.call));
                return;
            } catch (Throwable th) {
                this.call.respond(th);
                return;
            }
        }
        if (handler instanceof UncontrollHandler) {
            ((UncontrollHandler) handler).handle(this.call);
            return;
        }
        Log.w("ipcserver", "No handler bound for path " + success.getPath());
    }
}

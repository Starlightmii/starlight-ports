package com.heytap.msp.okipc.server.routing;

import android.net.Uri;
import com.heytap.msp.okipc.IPCRawCall;
import com.heytap.msp.okipc.server.Handler;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RouteContext {
    public final IPCRawCall call;
    public final Route routing;
    public final List<String> segments;

    public RouteContext(Route route, IPCRawCall iPCRawCall) {
        this.routing = route;
        this.call = iPCRawCall;
        this.segments = Uri.parse(iPCRawCall.request().path).getPathSegments();
    }

    private Handler findHandler() {
        return this.routing.handlerFor(this.segments.isEmpty() ? null : this.segments.get(0));
    }

    public RouteResolveResult resolve() {
        if (this.segments.size() > 1) {
            return new RouteResolveResult.Fail("nested path segments are not supported");
        }
        if (this.routing.selector.evaluate(this, 0) != RouterSelectorEvaluation.Success) {
            return new RouteResolveResult.Fail("root path mismatch");
        }
        Handler handlerFindHandler = findHandler();
        String str = "/";
        if (handlerFindHandler != null) {
            if (!this.segments.isEmpty()) {
                str = "/" + this.segments.get(0);
            }
            return new RouteResolveResult.Success(handlerFindHandler, str);
        }
        StringBuilder sb2 = new StringBuilder("no handler registered for path ");
        if (!this.segments.isEmpty()) {
            str = "/" + this.segments.get(0);
        }
        sb2.append(str);
        return new RouteResolveResult.Fail(sb2.toString());
    }
}

package com.heytap.msp.okipc.server.routing;

import com.heytap.msp.okipc.IPCRawResponse;
import com.heytap.msp.okipc.server.ExecuteOnceHandler;
import com.heytap.msp.okipc.server.Handler;
import com.heytap.msp.okipc.server.IPCServerCall;
import com.heytap.msp.okipc.server.UncontrollHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Route {
    public Environment environment;
    public Handler handler;
    private final Map<String, Handler> handlersBySegment;
    public RouteSelector selector;

    public interface ManualDispatchBlock {
        void invoke(IPCServerCall iPCServerCall);
    }

    public interface RouteBlock {
        IPCRawResponse invoke(IPCServerCall iPCServerCall) throws Exception;
    }

    public Route(RouteSelector routeSelector, Environment environment) {
        this.handlersBySegment = new LinkedHashMap();
        this.selector = routeSelector;
        this.environment = environment;
    }

    public static List<String> parseRoutingSegments(String str) {
        String strTrim = str.trim();
        if (strTrim.isEmpty() || strTrim.equals("/")) {
            return Collections.emptyList();
        }
        if (strTrim.contains("?")) {
            throw new IllegalArgumentException("Query parameters are not supported in routing paths.");
        }
        if (strTrim.startsWith("/")) {
            strTrim = strTrim.substring(1);
        }
        if (strTrim.contains("/")) {
            throw new IllegalArgumentException("Only a single path segment is supported.");
        }
        if (strTrim.contains("{") || strTrim.contains("}")) {
            throw new IllegalArgumentException("Path parameter syntax is no longer supported.");
        }
        if (strTrim.isEmpty()) {
            throw new IllegalArgumentException("Path segment must not be empty.");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(strTrim);
        return arrayList;
    }

    public Route handle(Handler handler) {
        this.handler = handler;
        return this;
    }

    public Handler handlerFor(String str) {
        return str == null ? this.handler : this.handlersBySegment.get(str);
    }

    public Route path(String str, Handler handler) {
        List<String> routingSegments = parseRoutingSegments(str);
        if (routingSegments.size() > 1) {
            throw new IllegalArgumentException("Only single path segment is supported.");
        }
        String str2 = routingSegments.isEmpty() ? null : routingSegments.get(0);
        if (str2 == null) {
            this.handler = handler;
        } else {
            this.handlersBySegment.put(str2, handler);
        }
        return this;
    }

    public Route route(String str, Handler handler) {
        path(str, handler);
        return this;
    }

    public Route routeManualDispatch(String str, final ManualDispatchBlock manualDispatchBlock) {
        path(str, new UncontrollHandler() { // from class: com.heytap.msp.okipc.server.routing.Route.2
            @Override // com.heytap.msp.okipc.server.UncontrollHandler
            public void handle(IPCServerCall iPCServerCall) {
                manualDispatchBlock.invoke(iPCServerCall);
            }
        });
        return this;
    }

    public Route route(String str, final RouteBlock routeBlock) {
        path(str, new ExecuteOnceHandler() { // from class: com.heytap.msp.okipc.server.routing.Route.1
            @Override // com.heytap.msp.okipc.server.ExecuteOnceHandler
            public IPCRawResponse handle(IPCServerCall iPCServerCall) throws Exception {
                return routeBlock.invoke(iPCServerCall);
            }
        });
        return this;
    }

    public Route() {
        this(new RootRouteSelector(), new Environment());
    }
}

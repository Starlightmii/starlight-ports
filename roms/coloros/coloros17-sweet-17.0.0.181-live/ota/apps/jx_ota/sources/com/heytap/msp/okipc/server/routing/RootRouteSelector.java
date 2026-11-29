package com.heytap.msp.okipc.server.routing;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RootRouteSelector extends RouteSelector {
    private final List<String> parts;
    private final RouterSelectorEvaluation successEvaluationResult;

    public RootRouteSelector(String str) {
        this.successEvaluationResult = RouterSelectorEvaluation.Success;
        this.parts = Route.parseRoutingSegments(str);
    }

    @Override // com.heytap.msp.okipc.server.routing.RouteSelector
    public RouterSelectorEvaluation evaluate(RouteContext routeContext, int i9) {
        if (i9 != 0) {
            throw new IllegalStateException("Root selector should be evaluated first.");
        }
        if (this.parts.isEmpty()) {
            return this.successEvaluationResult;
        }
        List<String> list = routeContext.segments;
        if (list.size() != this.parts.size()) {
            return RouterSelectorEvaluation.Fail;
        }
        for (int i10 = 0; i10 < this.parts.size(); i10++) {
            if (!list.get(i10).equals(this.parts.get(i10))) {
                return RouterSelectorEvaluation.Fail;
            }
        }
        return this.successEvaluationResult;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (int i9 = 0; i9 < this.parts.size(); i9++) {
            if (i9 > 0) {
                sb2.append("/");
            }
            sb2.append(this.parts.get(i9));
        }
        return sb2.toString();
    }

    public RootRouteSelector() {
        this("");
    }
}

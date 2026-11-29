package com.heytap.msp.okipc.server.routing;

import com.heytap.msp.okipc.server.Handler;

/* JADX INFO: loaded from: classes.dex */
public interface RouteResolveResult {

    public static final class Fail implements RouteResolveResult {
        public final String reason;

        public Fail(String str) {
            this.reason = str;
        }
    }

    public static final class Success implements RouteResolveResult {
        public final Handler handler;
        public final String path;

        public Success(Handler handler, String str) {
            this.handler = handler;
            this.path = str;
        }

        public String getPath() {
            return this.path;
        }
    }
}

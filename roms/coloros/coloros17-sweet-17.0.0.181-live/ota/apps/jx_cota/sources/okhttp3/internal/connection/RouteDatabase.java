package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import ka.i;
import okhttp3.Route;

/* JADX INFO: loaded from: classes.dex */
public final class RouteDatabase {
    private final Set<Route> failedRoutes = new LinkedHashSet();

    public final synchronized void connected(Route route) {
        i.e(route, "route");
        this.failedRoutes.remove(route);
    }

    public final synchronized void failed(Route route) {
        i.e(route, "failedRoute");
        this.failedRoutes.add(route);
    }

    public final synchronized boolean shouldPostpone(Route route) {
        i.e(route, "route");
        return this.failedRoutes.contains(route);
    }
}

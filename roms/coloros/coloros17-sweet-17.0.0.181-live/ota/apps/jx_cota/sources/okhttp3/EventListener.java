package okhttp3;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import ka.f;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class EventListener {
    public static final Companion Companion = new Companion(null);
    public static final EventListener NONE = new EventListener() { // from class: okhttp3.EventListener$Companion$NONE$1
    };

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }
    }

    public interface Factory {
        EventListener create(Call call);
    }

    public void cacheConditionalHit(Call call, Response response) {
        i.e(call, "call");
        i.e(response, "cachedResponse");
    }

    public void cacheHit(Call call, Response response) {
        i.e(call, "call");
        i.e(response, "response");
    }

    public void cacheMiss(Call call) {
        i.e(call, "call");
    }

    public void callEnd(Call call) {
        i.e(call, "call");
    }

    public void callFailed(Call call, IOException iOException) {
        i.e(call, "call");
        i.e(iOException, "ioe");
    }

    public void callStart(Call call) {
        i.e(call, "call");
    }

    public void canceled(Call call) {
        i.e(call, "call");
    }

    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        i.e(call, "call");
        i.e(inetSocketAddress, "inetSocketAddress");
        i.e(proxy, "proxy");
    }

    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        i.e(call, "call");
        i.e(inetSocketAddress, "inetSocketAddress");
        i.e(proxy, "proxy");
        i.e(iOException, "ioe");
    }

    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        i.e(call, "call");
        i.e(inetSocketAddress, "inetSocketAddress");
        i.e(proxy, "proxy");
    }

    public void connectionAcquired(Call call, Connection connection) {
        i.e(call, "call");
        i.e(connection, "connection");
    }

    public void connectionReleased(Call call, Connection connection) {
        i.e(call, "call");
        i.e(connection, "connection");
    }

    public void dnsEnd(Call call, String str, List<InetAddress> list) {
        i.e(call, "call");
        i.e(str, "domainName");
        i.e(list, "inetAddressList");
    }

    public void dnsStart(Call call, String str) {
        i.e(call, "call");
        i.e(str, "domainName");
    }

    public void proxySelectEnd(Call call, HttpUrl httpUrl, List<Proxy> list) {
        i.e(call, "call");
        i.e(httpUrl, "url");
        i.e(list, "proxies");
    }

    public void proxySelectStart(Call call, HttpUrl httpUrl) {
        i.e(call, "call");
        i.e(httpUrl, "url");
    }

    public void requestBodyEnd(Call call, long j) {
        i.e(call, "call");
    }

    public void requestBodyStart(Call call) {
        i.e(call, "call");
    }

    public void requestFailed(Call call, IOException iOException) {
        i.e(call, "call");
        i.e(iOException, "ioe");
    }

    public void requestHeadersEnd(Call call, Request request) {
        i.e(call, "call");
        i.e(request, "request");
    }

    public void requestHeadersStart(Call call) {
        i.e(call, "call");
    }

    public void responseBodyEnd(Call call, long j) {
        i.e(call, "call");
    }

    public void responseBodyStart(Call call) {
        i.e(call, "call");
    }

    public void responseFailed(Call call, IOException iOException) {
        i.e(call, "call");
        i.e(iOException, "ioe");
    }

    public void responseHeadersEnd(Call call, Response response) {
        i.e(call, "call");
        i.e(response, "response");
    }

    public void responseHeadersStart(Call call) {
        i.e(call, "call");
    }

    public void satisfactionFailure(Call call, Response response) {
        i.e(call, "call");
        i.e(response, "response");
    }

    public void secureConnectEnd(Call call, Handshake handshake) {
        i.e(call, "call");
    }

    public void secureConnectStart(Call call) {
        i.e(call, "call");
    }
}

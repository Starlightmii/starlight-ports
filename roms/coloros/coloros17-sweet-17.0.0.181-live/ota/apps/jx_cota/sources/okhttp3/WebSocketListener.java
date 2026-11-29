package okhttp3;

import ka.i;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public abstract class WebSocketListener {
    public void onClosed(WebSocket webSocket, int i7, String str) {
        i.e(webSocket, "webSocket");
        i.e(str, "reason");
    }

    public void onClosing(WebSocket webSocket, int i7, String str) {
        i.e(webSocket, "webSocket");
        i.e(str, "reason");
    }

    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        i.e(webSocket, "webSocket");
        i.e(th, "t");
    }

    public void onMessage(WebSocket webSocket, String str) {
        i.e(webSocket, "webSocket");
        i.e(str, "text");
    }

    public void onOpen(WebSocket webSocket, Response response) {
        i.e(webSocket, "webSocket");
        i.e(response, "response");
    }

    public void onMessage(WebSocket webSocket, ByteString byteString) {
        i.e(webSocket, "webSocket");
        i.e(byteString, "bytes");
    }
}

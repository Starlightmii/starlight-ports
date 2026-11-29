package okhttp3.internal.http2;

import java.util.List;
import ka.i;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes.dex */
public interface PushObserver {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final PushObserver CANCEL = new Companion.PushObserverCancel();

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static final class PushObserverCancel implements PushObserver {
            @Override // okhttp3.internal.http2.PushObserver
            public boolean onData(int i7, BufferedSource bufferedSource, int i10, boolean z10) {
                i.e(bufferedSource, "source");
                bufferedSource.skip(i10);
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public boolean onHeaders(int i7, List<Header> list, boolean z10) {
                i.e(list, "responseHeaders");
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public boolean onRequest(int i7, List<Header> list) {
                i.e(list, "requestHeaders");
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public void onReset(int i7, ErrorCode errorCode) {
                i.e(errorCode, "errorCode");
            }
        }

        private Companion() {
        }
    }

    boolean onData(int i7, BufferedSource bufferedSource, int i10, boolean z10);

    boolean onHeaders(int i7, List<Header> list, boolean z10);

    boolean onRequest(int i7, List<Header> list);

    void onReset(int i7, ErrorCode errorCode);
}

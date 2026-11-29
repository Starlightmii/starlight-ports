package com.oplus.channel.server;

import com.oplus.channel.server.data.Command;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public interface ClientProxy {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void destroy$default(ClientProxy clientProxy, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: destroy");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            clientProxy.destroy(z);
        }

        public static /* synthetic */ void observe$default(ClientProxy clientProxy, String str, byte[] bArr, Function1 function1, boolean z, Object obj, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: observe");
            }
            if ((i & 8) != 0) {
                z = false;
            }
            boolean z2 = z;
            if ((i & 16) != 0) {
                obj = null;
            }
            clientProxy.observe(str, bArr, function1, z2, obj);
        }

        public static /* synthetic */ List pullCommand$default(ClientProxy clientProxy, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pullCommand");
            }
            if ((i & 1) != 0) {
                z = true;
            }
            return clientProxy.pullCommand(z);
        }

        public static /* synthetic */ void replaceObserve$default(ClientProxy clientProxy, String str, byte[] bArr, Function1 function1, boolean z, Object obj, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: replaceObserve");
            }
            if ((i & 16) != 0) {
                obj = null;
            }
            clientProxy.replaceObserve(str, bArr, function1, z, obj);
        }

        public static /* synthetic */ void request$default(ClientProxy clientProxy, byte[] bArr, boolean z, Object obj, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: request");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                obj = null;
            }
            clientProxy.request(bArr, z, obj);
        }

        public static /* synthetic */ void requestOnce$default(ClientProxy clientProxy, String str, byte[] bArr, Function1 function1, long j, boolean z, Object obj, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestOnce");
            }
            if ((i & 1) != 0) {
                str = "default";
            }
            if ((i & 8) != 0) {
                j = -1;
            }
            if ((i & 16) != 0) {
                z = false;
            }
            if ((i & 32) != 0) {
                obj = null;
            }
            String str2 = str;
            clientProxy.requestOnce(str2, bArr, function1, j, z, obj);
        }

        public static /* synthetic */ void stopObserve$default(ClientProxy clientProxy, Function1 function1, boolean z, Object obj, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopObserve");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                obj = null;
            }
            clientProxy.stopObserve(function1, z, obj);
        }

        public static /* synthetic */ void unObserve$default(ClientProxy clientProxy, Function1 function1, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unObserve");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            clientProxy.unObserve(function1, z);
        }

        public static /* synthetic */ void request$default(ClientProxy clientProxy, byte[] bArr, boolean z, Object obj, boolean z2, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: request");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                obj = null;
            }
            if ((i & 8) != 0) {
                z2 = true;
            }
            clientProxy.request(bArr, z, obj, z2);
        }
    }

    void destroy(boolean z);

    List<Command> getCommandList();

    void observe(String str, byte[] bArr, Function1<? super byte[], Unit> function1, boolean z, Object obj);

    List<Command> pullCommand(boolean z);

    void replaceObserve(String str, byte[] bArr, Function1<? super byte[], Unit> function1, boolean z, Object obj);

    void request(byte[] bArr, boolean z, Object obj);

    void request(byte[] bArr, boolean z, Object obj, boolean z2);

    void requestOnce(String str, byte[] bArr, Function1<? super byte[], Unit> function1, long j, boolean z, Object obj);

    void runCallback(String str, byte[] bArr);

    void stopObserve(Function1<? super byte[], Unit> function1, boolean z, Object obj);

    void unObserve(Function1<? super byte[], Unit> function1, boolean z);
}

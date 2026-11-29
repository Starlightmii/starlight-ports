package com.platform.usercenter.tools.handler;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes2.dex */
public class WeakHandlerHelper {

    public interface IHandler<T> {
        void handleMessage(Message message, T t4);
    }

    public static <T> WeakHandler<T> getWeakHandler(T t4, IHandler<T> iHandler) {
        return new StaticWeakHandler(iHandler, t4);
    }

    public static class StaticWeakHandler<T> extends WeakHandler<T> {
        private IHandler<T> handler;

        public StaticWeakHandler(IHandler<T> iHandler, T t4) {
            super(t4);
            this.handler = iHandler;
        }

        @Override // com.platform.usercenter.tools.handler.WeakHandler
        public void handleMessage(Message message, T t4) {
            IHandler<T> iHandler = this.handler;
            if (iHandler != null) {
                iHandler.handleMessage(message, t4);
            }
        }

        public StaticWeakHandler(Looper looper, IHandler<T> iHandler, T t4) {
            super(looper, t4);
            this.handler = iHandler;
        }
    }

    public static <T> WeakHandler<T> getWeakHandler(T t4, Looper looper, IHandler<T> iHandler) {
        return new StaticWeakHandler(looper, iHandler, t4);
    }
}

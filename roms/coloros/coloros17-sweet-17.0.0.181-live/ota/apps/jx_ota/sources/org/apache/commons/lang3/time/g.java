package org.apache.commons.lang3.time;

import java.io.Closeable;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12443a;

    public /* synthetic */ g(int i9) {
        this.f12443a = i9;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f12443a) {
            case 0:
                ((ConcurrentMap) obj).clear();
                break;
            default:
                try {
                    ((Closeable) obj).close();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                break;
        }
    }
}

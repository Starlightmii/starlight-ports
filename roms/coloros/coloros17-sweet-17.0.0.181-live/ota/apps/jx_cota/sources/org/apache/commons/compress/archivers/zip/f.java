package org.apache.commons.compress.archivers.zip;

import java.io.Closeable;
import java.nio.channels.FileChannel;
import java.util.Objects;
import java.util.function.Consumer;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.monitor.FileAlterationObserver;
import org.apache.commons.lang3.function.FailableRunnable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7636a;

    public /* synthetic */ f(int i7) {
        this.f7636a = i7;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f7636a) {
            case 0:
                IOUtils.closeQuietly((FileChannel) obj);
                break;
            case 1:
                IOUtils.closeQuietly((Closeable) obj);
                break;
            case 2:
                ((FileAlterationObserver) obj).checkAndNotify();
                break;
            default:
                Objects.requireNonNull((FailableRunnable) obj, "runnable");
                break;
        }
    }
}

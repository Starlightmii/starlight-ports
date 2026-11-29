package org.apache.commons.io.output;

import java.io.IOException;
import org.apache.commons.io.function.IORunnable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements IORunnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UncheckedFilterOutputStream f7831b;

    public /* synthetic */ d(UncheckedFilterOutputStream uncheckedFilterOutputStream, int i7) {
        this.f7830a = i7;
        this.f7831b = uncheckedFilterOutputStream;
    }

    @Override // org.apache.commons.io.function.IORunnable
    public final void run() throws IOException {
        int i7 = this.f7830a;
        UncheckedFilterOutputStream uncheckedFilterOutputStream = this.f7831b;
        switch (i7) {
            case 0:
                uncheckedFilterOutputStream.lambda$flush$1();
                break;
            default:
                uncheckedFilterOutputStream.lambda$close$0();
                break;
        }
    }
}

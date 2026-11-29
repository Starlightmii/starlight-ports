package org.apache.commons.io.output;

import java.io.IOException;
import org.apache.commons.io.function.IORunnable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements IORunnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UncheckedFilterWriter f7835b;

    public /* synthetic */ f(UncheckedFilterWriter uncheckedFilterWriter, int i7) {
        this.f7834a = i7;
        this.f7835b = uncheckedFilterWriter;
    }

    @Override // org.apache.commons.io.function.IORunnable
    public final void run() throws IOException {
        int i7 = this.f7834a;
        UncheckedFilterWriter uncheckedFilterWriter = this.f7835b;
        switch (i7) {
            case 0:
                uncheckedFilterWriter.lambda$flush$4();
                break;
            default:
                uncheckedFilterWriter.lambda$close$3();
                break;
        }
    }
}

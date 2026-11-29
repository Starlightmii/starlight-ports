package org.apache.commons.io.input;

import java.io.IOException;
import org.apache.commons.io.function.IORunnable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements IORunnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UncheckedBufferedReader f7804b;

    public /* synthetic */ h(UncheckedBufferedReader uncheckedBufferedReader, int i7) {
        this.f7803a = i7;
        this.f7804b = uncheckedBufferedReader;
    }

    @Override // org.apache.commons.io.function.IORunnable
    public final void run() throws IOException {
        int i7 = this.f7803a;
        UncheckedBufferedReader uncheckedBufferedReader = this.f7804b;
        switch (i7) {
            case 0:
                uncheckedBufferedReader.lambda$reset$8();
                break;
            default:
                uncheckedBufferedReader.lambda$close$0();
                break;
        }
    }
}

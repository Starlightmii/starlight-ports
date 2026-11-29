package org.apache.commons.io.input;

import java.io.IOException;
import org.apache.commons.io.function.IORunnable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements IORunnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UncheckedFilterReader f7812b;

    public /* synthetic */ l(UncheckedFilterReader uncheckedFilterReader, int i7) {
        this.f7811a = i7;
        this.f7812b = uncheckedFilterReader;
    }

    @Override // org.apache.commons.io.function.IORunnable
    public final void run() throws IOException {
        int i7 = this.f7811a;
        UncheckedFilterReader uncheckedFilterReader = this.f7812b;
        switch (i7) {
            case 0:
                uncheckedFilterReader.lambda$close$0();
                break;
            default:
                uncheckedFilterReader.lambda$reset$7();
                break;
        }
    }
}

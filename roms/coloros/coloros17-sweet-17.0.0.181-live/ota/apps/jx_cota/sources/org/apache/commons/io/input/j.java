package org.apache.commons.io.input;

import java.io.IOException;
import org.apache.commons.io.function.IORunnable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements IORunnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UncheckedFilterInputStream f7808b;

    public /* synthetic */ j(UncheckedFilterInputStream uncheckedFilterInputStream, int i7) {
        this.f7807a = i7;
        this.f7808b = uncheckedFilterInputStream;
    }

    @Override // org.apache.commons.io.function.IORunnable
    public final void run() throws IOException {
        int i7 = this.f7807a;
        UncheckedFilterInputStream uncheckedFilterInputStream = this.f7808b;
        switch (i7) {
            case 0:
                uncheckedFilterInputStream.lambda$reset$5();
                break;
            default:
                uncheckedFilterInputStream.lambda$close$1();
                break;
        }
    }
}

package org.apache.commons.io.output;

import java.io.IOException;
import org.apache.commons.io.function.IOConsumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements IOConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UncheckedFilterWriter f7837b;

    public /* synthetic */ g(UncheckedFilterWriter uncheckedFilterWriter, int i7) {
        this.f7836a = i7;
        this.f7837b = uncheckedFilterWriter;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) throws IOException {
        switch (this.f7836a) {
            case 0:
                this.f7837b.lambda$write$5((char[]) obj);
                break;
            case 1:
                this.f7837b.lambda$write$8((String) obj);
                break;
            default:
                this.f7837b.lambda$write$7(((Integer) obj).intValue());
                break;
        }
    }
}

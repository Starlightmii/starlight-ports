package org.apache.commons.io.output;

import java.io.IOException;
import org.apache.commons.io.function.IOConsumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements IOConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UncheckedFilterOutputStream f7829b;

    public /* synthetic */ c(UncheckedFilterOutputStream uncheckedFilterOutputStream, int i7) {
        this.f7828a = i7;
        this.f7829b = uncheckedFilterOutputStream;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) throws IOException {
        switch (this.f7828a) {
            case 0:
                this.f7829b.lambda$write$4(((Integer) obj).intValue());
                break;
            default:
                this.f7829b.lambda$write$2((byte[]) obj);
                break;
        }
    }
}

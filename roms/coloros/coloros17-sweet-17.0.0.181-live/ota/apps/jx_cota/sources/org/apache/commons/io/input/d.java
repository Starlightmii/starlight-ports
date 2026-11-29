package org.apache.commons.io.input;

import java.io.IOException;
import java.io.Writer;
import org.apache.commons.io.function.IOConsumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements IOConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7795b;

    public /* synthetic */ d(int i7, int i10) {
        this.f7794a = i10;
        this.f7795b = i7;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) throws IOException {
        int i7 = this.f7794a;
        int i10 = this.f7795b;
        switch (i7) {
            case 0:
                ((ObservableInputStream.Observer) obj).data(i10);
                break;
            default:
                ((Writer) obj).write(i10);
                break;
        }
    }
}

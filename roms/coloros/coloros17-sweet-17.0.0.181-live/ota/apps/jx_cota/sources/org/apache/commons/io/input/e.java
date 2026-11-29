package org.apache.commons.io.input;

import java.io.IOException;
import java.io.Writer;
import org.apache.commons.io.function.IOConsumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements IOConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7798c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e(Object obj, int i7, int i10, int i11) {
        this.f7796a = i11;
        this.d = obj;
        this.f7797b = i7;
        this.f7798c = i10;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) throws IOException {
        switch (this.f7796a) {
            case 0:
                ((ObservableInputStream.Observer) obj).data((byte[]) this.d, this.f7797b, this.f7798c);
                break;
            case 1:
                ((Writer) obj).append((CharSequence) this.d, this.f7797b, this.f7798c);
                break;
            case 2:
                ((Writer) obj).write((char[]) this.d, this.f7797b, this.f7798c);
                break;
            default:
                ((Writer) obj).write((String) this.d, this.f7797b, this.f7798c);
                break;
        }
    }
}

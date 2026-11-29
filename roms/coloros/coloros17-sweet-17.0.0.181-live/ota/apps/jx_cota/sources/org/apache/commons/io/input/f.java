package org.apache.commons.io.input;

import java.io.IOException;
import java.io.Writer;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.output.ProxyOutputStream;
import org.apache.commons.io.output.ProxyWriter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements IOConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7800b;

    public /* synthetic */ f(int i7, Object obj) {
        this.f7799a = i7;
        this.f7800b = obj;
    }

    @Override // org.apache.commons.io.function.IOConsumer
    public final void accept(Object obj) throws IOException {
        switch (this.f7799a) {
            case 0:
                ((ObservableInputStream.Observer) obj).error((IOException) this.f7800b);
                break;
            case 1:
                ((ProxyInputStream) this.f7800b).handleIOException((IOException) obj);
                break;
            case 2:
                ((UncheckedBufferedReader) this.f7800b).lambda$mark$1(((Integer) obj).intValue());
                break;
            case 3:
                ((UncheckedFilterReader) this.f7800b).lambda$mark$1(((Integer) obj).intValue());
                break;
            case 4:
                ((StringBuilder) this.f7800b).append((String) obj);
                break;
            case 5:
                ((Writer) obj).write((String) this.f7800b);
                break;
            case 6:
                ((Writer) obj).append((CharSequence) this.f7800b);
                break;
            case 7:
                ((Writer) obj).write((char[]) this.f7800b);
                break;
            case 8:
                ((ProxyOutputStream) this.f7800b).handleIOException((IOException) obj);
                break;
            default:
                ((ProxyWriter) this.f7800b).handleIOException((IOException) obj);
                break;
        }
    }
}

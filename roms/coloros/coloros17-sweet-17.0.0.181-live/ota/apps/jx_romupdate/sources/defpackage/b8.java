package defpackage;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b8 implements Supplier {
    public /* synthetic */ a0 a;

    @Override // java.util.function.Supplier
    public final Object get() {
        try {
            return this.a.get();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}

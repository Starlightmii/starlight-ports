package defpackage;

import java.security.PrivilegedAction;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.compress.compressors.CompressorStreamFactory;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o3 implements PrivilegedAction {
    public final /* synthetic */ int a;

    public /* synthetic */ o3(int i) {
        this.a = i;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        switch (this.a) {
            case 0:
                return ArchiveStreamFactory.lambda$findAvailableArchiveOutputStreamProviders$3();
            case 1:
                return ArchiveStreamFactory.lambda$findAvailableArchiveInputStreamProviders$1();
            case 2:
                return CompressorStreamFactory.lambda$findAvailableCompressorOutputStreamProviders$3();
            default:
                return CompressorStreamFactory.lambda$findAvailableCompressorInputStreamProviders$1();
        }
    }
}

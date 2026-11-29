package defpackage;

import java.util.TreeMap;
import java.util.function.Consumer;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.compress.archivers.ArchiveStreamProvider;
import org.apache.commons.compress.compressors.CompressorStreamFactory;
import org.apache.commons.compress.compressors.CompressorStreamProvider;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m3 implements Consumer {
    public final /* synthetic */ int a;
    public /* synthetic */ TreeMap b;

    public /* synthetic */ m3(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        TreeMap treeMap = this.b;
        switch (i) {
            case 0:
                ArchiveStreamFactory.lambda$findAvailableArchiveInputStreamProviders$0(treeMap, (ArchiveStreamProvider) obj);
                break;
            case 1:
                ArchiveStreamFactory.lambda$findAvailableArchiveOutputStreamProviders$2(treeMap, (ArchiveStreamProvider) obj);
                break;
            case 2:
                CompressorStreamFactory.lambda$findAvailableCompressorInputStreamProviders$0(treeMap, (CompressorStreamProvider) obj);
                break;
            default:
                CompressorStreamFactory.lambda$findAvailableCompressorOutputStreamProviders$2(treeMap, (CompressorStreamProvider) obj);
                break;
        }
    }
}

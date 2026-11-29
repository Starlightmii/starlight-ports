package org.apache.commons.compress.archivers.zip;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.commons.compress.parallel.FileBasedScatterGatherBackingStore;
import org.apache.commons.compress.parallel.ScatterGatherBackingStore;
import org.apache.commons.compress.parallel.ScatterGatherBackingStoreSupplier;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class DefaultBackingStoreSupplier implements ScatterGatherBackingStoreSupplier {
    private static final String PREFIX = "parallelscatter";
    private final Path dir;
    private final AtomicInteger storeNum = new AtomicInteger();

    public DefaultBackingStoreSupplier(Path path) {
        this.dir = path;
    }

    @Override // org.apache.commons.compress.parallel.ScatterGatherBackingStoreSupplier
    public ScatterGatherBackingStore get() {
        String str = "n" + this.storeNum.incrementAndGet();
        Path path = this.dir;
        return new FileBasedScatterGatherBackingStore(path == null ? Files.createTempFile(PREFIX, str, new FileAttribute[0]) : Files.createTempFile(path, PREFIX, str, new FileAttribute[0]));
    }
}

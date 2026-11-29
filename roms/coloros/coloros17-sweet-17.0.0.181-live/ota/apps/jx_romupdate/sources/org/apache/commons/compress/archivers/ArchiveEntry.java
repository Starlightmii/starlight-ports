package org.apache.commons.compress.archivers;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public interface ArchiveEntry {
    public static final long SIZE_UNKNOWN = -1;

    Date getLastModifiedDate();

    String getName();

    long getSize();

    boolean isDirectory();

    default Path resolveIn(Path path) throws IOException {
        String name = getName();
        Path pathNormalize = path.resolve(name).normalize();
        if (pathNormalize.startsWith(path)) {
            return pathNormalize;
        }
        throw new IOException(String.format("Zip slip '%s' + '%s' -> '%s'", path, name, pathNormalize));
    }
}

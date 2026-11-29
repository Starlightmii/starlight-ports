package okio;

import java.util.ArrayList;
import java.util.Map;
import ka.f;
import ka.i;
import pa.e;
import qa.b;
import x9.l;
import x9.u;
import x9.x;

/* JADX INFO: loaded from: classes.dex */
public final class FileMetadata {
    private final Long createdAtMillis;
    private final Map<b, Object> extras;
    private final boolean isDirectory;
    private final boolean isRegularFile;
    private final Long lastAccessedAtMillis;
    private final Long lastModifiedAtMillis;
    private final Long size;
    private final Path symlinkTarget;

    public FileMetadata() {
        this(false, false, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FileMetadata copy$default(FileMetadata fileMetadata, boolean z10, boolean z11, Path path, Long l2, Long l4, Long l10, Long l11, Map map, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z10 = fileMetadata.isRegularFile;
        }
        if ((i7 & 2) != 0) {
            z11 = fileMetadata.isDirectory;
        }
        if ((i7 & 4) != 0) {
            path = fileMetadata.symlinkTarget;
        }
        if ((i7 & 8) != 0) {
            l2 = fileMetadata.size;
        }
        if ((i7 & 16) != 0) {
            l4 = fileMetadata.createdAtMillis;
        }
        if ((i7 & 32) != 0) {
            l10 = fileMetadata.lastModifiedAtMillis;
        }
        if ((i7 & 64) != 0) {
            l11 = fileMetadata.lastAccessedAtMillis;
        }
        if ((i7 & 128) != 0) {
            map = fileMetadata.extras;
        }
        Long l12 = l11;
        Map map2 = map;
        Long l13 = l4;
        Long l14 = l10;
        return fileMetadata.copy(z10, z11, path, l2, l13, l14, l12, map2);
    }

    public final FileMetadata copy(boolean z10, boolean z11, Path path, Long l2, Long l4, Long l10, Long l11, Map<b, ? extends Object> map) {
        i.e(map, "extras");
        return new FileMetadata(z10, z11, path, l2, l4, l10, l11, map);
    }

    public final <T> T extra(b bVar) {
        i.e(bVar, com.heytap.mcssdk.constant.b.f5034b);
        T t9 = (T) this.extras.get(bVar);
        if (t9 == null) {
            return null;
        }
        e.b(bVar, t9);
        return t9;
    }

    public final Long getCreatedAtMillis() {
        return this.createdAtMillis;
    }

    public final Map<b, Object> getExtras() {
        return this.extras;
    }

    public final Long getLastAccessedAtMillis() {
        return this.lastAccessedAtMillis;
    }

    public final Long getLastModifiedAtMillis() {
        return this.lastModifiedAtMillis;
    }

    public final Long getSize() {
        return this.size;
    }

    public final Path getSymlinkTarget() {
        return this.symlinkTarget;
    }

    public final boolean isDirectory() {
        return this.isDirectory;
    }

    public final boolean isRegularFile() {
        return this.isRegularFile;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.isRegularFile) {
            arrayList.add("isRegularFile");
        }
        if (this.isDirectory) {
            arrayList.add("isDirectory");
        }
        if (this.size != null) {
            arrayList.add("byteCount=" + this.size);
        }
        if (this.createdAtMillis != null) {
            arrayList.add("createdAt=" + this.createdAtMillis);
        }
        if (this.lastModifiedAtMillis != null) {
            arrayList.add("lastModifiedAt=" + this.lastModifiedAtMillis);
        }
        if (this.lastAccessedAtMillis != null) {
            arrayList.add("lastAccessedAt=" + this.lastAccessedAtMillis);
        }
        if (!this.extras.isEmpty()) {
            arrayList.add("extras=" + this.extras);
        }
        return l.D(arrayList, "FileMetadata(", ")", null, 56);
    }

    public FileMetadata(boolean z10, boolean z11, Path path, Long l2, Long l4, Long l10, Long l11, Map<b, ? extends Object> map) {
        i.e(map, "extras");
        this.isRegularFile = z10;
        this.isDirectory = z11;
        this.symlinkTarget = path;
        this.size = l2;
        this.createdAtMillis = l4;
        this.lastModifiedAtMillis = l10;
        this.lastAccessedAtMillis = l11;
        this.extras = x.t(map);
    }

    public /* synthetic */ FileMetadata(boolean z10, boolean z11, Path path, Long l2, Long l4, Long l10, Long l11, Map map, int i7, f fVar) {
        this((i7 & 1) != 0 ? false : z10, (i7 & 2) != 0 ? false : z11, (i7 & 4) != 0 ? null : path, (i7 & 8) != 0 ? null : l2, (i7 & 16) != 0 ? null : l4, (i7 & 32) != 0 ? null : l10, (i7 & 64) != 0 ? null : l11, (i7 & 128) != 0 ? u.f10714a : map);
    }
}

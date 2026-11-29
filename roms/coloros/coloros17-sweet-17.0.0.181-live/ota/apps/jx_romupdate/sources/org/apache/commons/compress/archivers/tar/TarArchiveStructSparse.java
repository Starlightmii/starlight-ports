package org.apache.commons.compress.archivers.tar;

import defpackage.k3;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class TarArchiveStructSparse {
    private final long numbytes;
    private final long offset;

    public TarArchiveStructSparse(long j, long j2) {
        if (j < 0) {
            k3.w("offset must not be negative");
            throw null;
        }
        if (j2 < 0) {
            k3.w("numbytes must not be negative");
            throw null;
        }
        this.offset = j;
        this.numbytes = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && TarArchiveStructSparse.class == obj.getClass()) {
            TarArchiveStructSparse tarArchiveStructSparse = (TarArchiveStructSparse) obj;
            if (this.offset == tarArchiveStructSparse.offset && this.numbytes == tarArchiveStructSparse.numbytes) {
                return true;
            }
        }
        return false;
    }

    public long getNumbytes() {
        return this.numbytes;
    }

    public long getOffset() {
        return this.offset;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.offset), Long.valueOf(this.numbytes));
    }

    public String toString() {
        return "TarArchiveStructSparse{offset=" + this.offset + ", numbytes=" + this.numbytes + '}';
    }
}

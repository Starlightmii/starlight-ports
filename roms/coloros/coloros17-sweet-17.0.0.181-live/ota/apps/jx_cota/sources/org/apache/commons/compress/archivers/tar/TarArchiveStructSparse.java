package org.apache.commons.compress.archivers.tar;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class TarArchiveStructSparse {
    private final long numbytes;
    private final long offset;

    public TarArchiveStructSparse(long j, long j3) {
        if (j < 0) {
            throw new IllegalArgumentException("offset must not be negative");
        }
        if (j3 < 0) {
            throw new IllegalArgumentException("numbytes must not be negative");
        }
        this.offset = j;
        this.numbytes = j3;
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

package org.apache.commons.compress.archivers.zip;

import java.io.Serializable;
import java.nio.file.Path;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class ZipSplitReadOnlySeekableByteChannel$ZipSplitSegmentComparator implements Comparator<Path>, Serializable {
    private static final long serialVersionUID = 20200123;

    private ZipSplitReadOnlySeekableByteChannel$ZipSplitSegmentComparator() {
    }

    @Override // java.util.Comparator
    public int compare(Path path, Path path2) {
        String strA = qg.f.a(path);
        String strA2 = strA != null ? og.d.a(strA) : null;
        String strA3 = qg.f.a(path2);
        String strA4 = strA3 != null ? og.d.a(strA3) : null;
        if (!strA2.startsWith("z")) {
            return -1;
        }
        if (strA4.startsWith("z")) {
            return Integer.valueOf(Integer.parseInt(strA2.substring(1))).compareTo(Integer.valueOf(Integer.parseInt(strA4.substring(1))));
        }
        return 1;
    }
}

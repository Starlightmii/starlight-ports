package org.apache.commons.compress.compressors.zstandard;

import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.utils.OsgiUtils;

/* JADX INFO: loaded from: classes.dex */
public class ZstdUtils {
    private static final byte[] ZSTANDARD_FRAME_MAGIC = {40, -75, 47, -3};
    private static final byte[] SKIPPABLE_FRAME_MAGIC = {42, TarConstants.LF_MULTIVOLUME, 24};
    private static volatile CachedAvailability cachedZstdAvailability = CachedAvailability.DONT_CACHE;

    public enum CachedAvailability {
        DONT_CACHE,
        CACHED_AVAILABLE,
        CACHED_UNAVAILABLE
    }

    static {
        setCacheZstdAvailablity(!OsgiUtils.isRunningInOsgiEnvironment());
    }

    private ZstdUtils() {
    }

    public static CachedAvailability getCachedZstdAvailability() {
        return cachedZstdAvailability;
    }

    private static boolean internalIsZstdCompressionAvailable() {
        try {
            Class.forName("com.github.luben.zstd.ZstdInputStream");
            return true;
        } catch (Exception | NoClassDefFoundError unused) {
            return false;
        }
    }

    public static boolean isZstdCompressionAvailable() {
        CachedAvailability cachedAvailability = cachedZstdAvailability;
        if (cachedAvailability != CachedAvailability.DONT_CACHE) {
            return cachedAvailability == CachedAvailability.CACHED_AVAILABLE;
        }
        return internalIsZstdCompressionAvailable();
    }

    public static boolean matches(byte[] bArr, int i7) {
        if (i7 < ZSTANDARD_FRAME_MAGIC.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            byte[] bArr2 = ZSTANDARD_FRAME_MAGIC;
            if (i10 >= bArr2.length) {
                return true;
            }
            if (bArr[i10] == bArr2[i10]) {
                i10++;
            } else {
                if (80 != (bArr[0] & 240)) {
                    return false;
                }
                int i11 = 0;
                while (true) {
                    byte[] bArr3 = SKIPPABLE_FRAME_MAGIC;
                    if (i11 >= bArr3.length) {
                        return true;
                    }
                    int i12 = i11 + 1;
                    if (bArr[i12] != bArr3[i11]) {
                        return false;
                    }
                    i11 = i12;
                }
            }
        }
    }

    public static void setCacheZstdAvailablity(boolean z10) {
        if (!z10) {
            cachedZstdAvailability = CachedAvailability.DONT_CACHE;
        } else if (cachedZstdAvailability == CachedAvailability.DONT_CACHE) {
            cachedZstdAvailability = internalIsZstdCompressionAvailable() ? CachedAvailability.CACHED_AVAILABLE : CachedAvailability.CACHED_UNAVAILABLE;
        }
    }
}

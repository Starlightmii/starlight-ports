package org.apache.commons.compress.compressors.zstandard;

import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.utils.OsgiUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ZstdUtils {
    private static final byte[] ZSTANDARD_FRAME_MAGIC = {40, -75, 47, -3};
    private static final byte[] SKIPPABLE_FRAME_MAGIC = {42, TarConstants.LF_MULTIVOLUME, 24};
    private static volatile a cachedZstdAvailability = a.DONT_CACHE;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public enum a {
        DONT_CACHE,
        CACHED_AVAILABLE,
        CACHED_UNAVAILABLE
    }

    static {
        setCacheZstdAvailablity(!OsgiUtils.isRunningInOsgiEnvironment());
    }

    private ZstdUtils() {
    }

    public static a getCachedZstdAvailability() {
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
        a aVar = cachedZstdAvailability;
        if (aVar != a.DONT_CACHE) {
            return aVar == a.CACHED_AVAILABLE;
        }
        return internalIsZstdCompressionAvailable();
    }

    public static boolean matches(byte[] bArr, int i) {
        if (i < ZSTANDARD_FRAME_MAGIC.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = ZSTANDARD_FRAME_MAGIC;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i2] == bArr2[i2]) {
                i2++;
            } else {
                if (80 != (bArr[0] & 240)) {
                    return false;
                }
                int i3 = 0;
                while (true) {
                    byte[] bArr3 = SKIPPABLE_FRAME_MAGIC;
                    if (i3 >= bArr3.length) {
                        return true;
                    }
                    int i4 = i3 + 1;
                    if (bArr[i4] != bArr3[i3]) {
                        return false;
                    }
                    i3 = i4;
                }
            }
        }
    }

    public static void setCacheZstdAvailablity(boolean z) {
        if (!z) {
            cachedZstdAvailability = a.DONT_CACHE;
        } else if (cachedZstdAvailability == a.DONT_CACHE) {
            cachedZstdAvailability = internalIsZstdCompressionAvailable() ? a.CACHED_AVAILABLE : a.CACHED_UNAVAILABLE;
        }
    }
}

package ya;

import com.allawn.cryptography.entity.ExceptionCode;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        ((d) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return ((((((((((3100 + ((int) 15000)) * 31) + 3) * 31) + ((int) 10485760)) * 31) + ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR) * 31) + 1) * 31) + 7;
    }

    public final String toString() {
        return "UploadConfig{batchSize=100, uploadInterval=15000, maxRetryCount=3, maxCacheSize=10485760, maxCacheCount=10000, enableCompress=true, expiredDays=7}";
    }
}

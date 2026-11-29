package com.google.android.gms.internal.amapi;

import androidx.view.e;
import com.google.common.base.y;
import java.nio.charset.StandardCharsets;
import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public abstract class zzazp {
    public static final /* synthetic */ int zza = 0;
    private static final BitSet zzb;
    private final String zzc;
    private final String zzd;
    private final byte[] zze;

    static {
        BitSet bitSet = new BitSet(127);
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        for (char c = '0'; c <= '9'; c = (char) (c + 1)) {
            bitSet.set(c);
        }
        for (char c4 = 'a'; c4 <= 'z'; c4 = (char) (c4 + 1)) {
            bitSet.set(c4);
        }
        zzb = bitSet;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x005b A[SYNTHETIC] */
    public zzazp(String str, boolean z10, Object obj, zzazt zzaztVar) {
        y.l(str, "name");
        this.zzc = str;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        y.l(lowerCase, "name");
        y.f("token must have at least 1 tchar", !lowerCase.isEmpty());
        if (lowerCase.equals("connection")) {
            zzazu.zzc.logp(Level.WARNING, "io.grpc.Metadata$Key", "validateName", "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
        }
        int i9 = 0;
        while (i9 < lowerCase.length()) {
            char cCharAt = lowerCase.charAt(i9);
            if (z10 && cCharAt == ':') {
                if (i9 == 0) {
                    i9 = 0;
                } else {
                    cCharAt = ':';
                    if (zzb.get(cCharAt)) {
                        throw new IllegalArgumentException(y.y("Invalid character '%s' in key name '%s'", Character.valueOf(cCharAt), lowerCase));
                    }
                }
            } else if (zzb.get(cCharAt)) {
                throw new IllegalArgumentException(y.y("Invalid character '%s' in key name '%s'", Character.valueOf(cCharAt), lowerCase));
            }
            i9++;
        }
        this.zzd = lowerCase;
        this.zze = lowerCase.getBytes(StandardCharsets.US_ASCII);
    }

    public static zzazp zzc(String str, zzazo zzazoVar) {
        return new zzazn(str, false, zzazoVar, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.zzd.equals(((zzazp) obj).zzd);
    }

    public final int hashCode() {
        return this.zzd.hashCode();
    }

    public final String toString() {
        return e.p(new StringBuilder("Key{name='"), this.zzd, "'}");
    }

    public abstract Object zza(byte[] bArr);

    public abstract byte[] zzb(Object obj);

    public final byte[] zzd() {
        return this.zze;
    }
}

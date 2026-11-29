package org.apache.commons.compress.archivers.zip;

import java.math.BigDecimal;
import java.math.MathContext;
import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements u {
    public static final ZipShort d = new ZipShort(10);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ZipShort f12300e = new ZipShort(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ZipShort f12301f = new ZipShort(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ZipEightByteInteger f12302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ZipEightByteInteger f12303b;
    public ZipEightByteInteger c;

    public static FileTime a(ZipEightByteInteger zipEightByteInteger) {
        if (zipEightByteInteger == null || ZipEightByteInteger.ZERO.equals(zipEightByteInteger)) {
            return null;
        }
        long longValue = zipEightByteInteger.getLongValue();
        MathContext mathContext = rg.a.f12918a;
        BigDecimal[] bigDecimalArrDivideAndRemainder = BigDecimal.valueOf(longValue).add(rg.a.c).divideAndRemainder(rg.a.d, rg.a.f12918a);
        return FileTime.from(Instant.ofEpochSecond(bigDecimalArrDivideAndRemainder[0].longValueExact(), bigDecimalArrDivideAndRemainder[1].multiply(rg.a.f12920e).longValueExact()));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Objects.equals(this.f12302a, lVar.f12302a) && Objects.equals(this.f12303b, lVar.f12303b) && Objects.equals(this.c, lVar.c);
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final ZipShort getHeaderId() {
        return d;
    }

    public final int hashCode() {
        ZipEightByteInteger zipEightByteInteger = this.f12302a;
        int iHashCode = zipEightByteInteger != null ? (-123) ^ zipEightByteInteger.hashCode() : -123;
        ZipEightByteInteger zipEightByteInteger2 = this.f12303b;
        if (zipEightByteInteger2 != null) {
            iHashCode ^= Integer.rotateLeft(zipEightByteInteger2.hashCode(), 11);
        }
        ZipEightByteInteger zipEightByteInteger3 = this.c;
        return zipEightByteInteger3 != null ? iHashCode ^ Integer.rotateLeft(zipEightByteInteger3.hashCode(), 22) : iHashCode;
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromCentralDirectoryData(byte[] bArr, int i9, int i10) {
        ZipEightByteInteger zipEightByteInteger = ZipEightByteInteger.ZERO;
        this.f12302a = zipEightByteInteger;
        this.f12303b = zipEightByteInteger;
        this.c = zipEightByteInteger;
        parseFromLocalFileData(bArr, i9, i10);
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public final void parseFromLocalFileData(byte[] bArr, int i9, int i10) {
        int i11 = i10 + i9;
        int value = i9 + 4;
        while (value + 4 <= i11) {
            int i12 = value + 2;
            if (new ZipShort(bArr, value).equals(f12300e)) {
                if (i11 - i12 >= 26) {
                    if (f12301f.equals(new ZipShort(bArr, i12))) {
                        this.f12302a = new ZipEightByteInteger(bArr, value + 4);
                        this.f12303b = new ZipEightByteInteger(bArr, value + 12);
                        this.c = new ZipEightByteInteger(bArr, value + 20);
                        return;
                    }
                    return;
                }
                return;
            }
            value = new ZipShort(bArr, i12).getValue() + 2 + i12;
        }
    }

    public final String toString() {
        return "0x000A Zip Extra Field: Modify:[" + a(this.f12302a) + "]  Access:[" + a(this.f12303b) + "]  Create:[" + a(this.c) + "] ";
    }
}

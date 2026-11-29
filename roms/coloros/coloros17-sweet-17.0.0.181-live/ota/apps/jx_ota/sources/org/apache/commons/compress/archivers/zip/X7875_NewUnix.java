package org.apache.commons.compress.archivers.zip;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public class X7875_NewUnix implements u, Cloneable, Serializable {
    static final ZipShort HEADER_ID = new ZipShort(30837);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ZipShort f12275a = new ZipShort(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigInteger f12276b = BigInteger.valueOf(1000);
    private static final long serialVersionUID = 1;
    private BigInteger gid;
    private BigInteger uid;
    private int version = 1;

    public X7875_NewUnix() {
        BigInteger bigInteger = f12276b;
        this.uid = bigInteger;
        this.gid = bigInteger;
    }

    public static byte[] trimLeadingZeroesForceMinLength(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        int i9 = 0;
        for (int i10 = 0; i10 < length && bArr[i10] == 0; i10++) {
            i9++;
        }
        int iMax = Math.max(1, bArr.length - i9);
        byte[] bArr2 = new byte[iMax];
        int length2 = iMax - (bArr.length - i9);
        System.arraycopy(bArr, i9, bArr2, length2, iMax - length2);
        return bArr2;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof X7875_NewUnix)) {
            return false;
        }
        X7875_NewUnix x7875_NewUnix = (X7875_NewUnix) obj;
        return this.version == x7875_NewUnix.version && this.uid.equals(x7875_NewUnix.uid) && this.gid.equals(x7875_NewUnix.gid);
    }

    public byte[] getCentralDirectoryData() {
        return ng.b.f11921a;
    }

    public ZipShort getCentralDirectoryLength() {
        return f12275a;
    }

    public long getGID() {
        return w.d(this.gid);
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public ZipShort getHeaderId() {
        return HEADER_ID;
    }

    public byte[] getLocalFileDataData() {
        byte[] byteArray = this.uid.toByteArray();
        byte[] byteArray2 = this.gid.toByteArray();
        byte[] bArrTrimLeadingZeroesForceMinLength = trimLeadingZeroesForceMinLength(byteArray);
        int iB = org.apache.commons.lang3.e.b(bArrTrimLeadingZeroesForceMinLength);
        byte[] bArrTrimLeadingZeroesForceMinLength2 = trimLeadingZeroesForceMinLength(byteArray2);
        int iB2 = org.apache.commons.lang3.e.b(bArrTrimLeadingZeroesForceMinLength2);
        int i9 = iB + 3;
        byte[] bArr = new byte[i9 + iB2];
        if (bArrTrimLeadingZeroesForceMinLength != null) {
            w.c(bArrTrimLeadingZeroesForceMinLength);
        }
        if (bArrTrimLeadingZeroesForceMinLength2 != null) {
            w.c(bArrTrimLeadingZeroesForceMinLength2);
        }
        bArr[0] = w.e(this.version);
        bArr[1] = w.e(iB);
        if (bArrTrimLeadingZeroesForceMinLength != null) {
            System.arraycopy(bArrTrimLeadingZeroesForceMinLength, 0, bArr, 2, iB);
        }
        bArr[2 + iB] = w.e(iB2);
        if (bArrTrimLeadingZeroesForceMinLength2 != null) {
            System.arraycopy(bArrTrimLeadingZeroesForceMinLength2, 0, bArr, i9, iB2);
        }
        return bArr;
    }

    public ZipShort getLocalFileDataLength() {
        return new ZipShort(org.apache.commons.lang3.e.b(trimLeadingZeroesForceMinLength(this.uid.toByteArray())) + 3 + org.apache.commons.lang3.e.b(trimLeadingZeroesForceMinLength(this.gid.toByteArray())));
    }

    public long getUID() {
        return w.d(this.uid);
    }

    public int hashCode() {
        return this.gid.hashCode() ^ (Integer.rotateLeft(this.uid.hashCode(), 16) ^ (this.version * (-1234567)));
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public void parseFromCentralDirectoryData(byte[] bArr, int i9, int i10) throws ZipException {
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public void parseFromLocalFileData(byte[] bArr, int i9, int i10) throws ZipException {
        BigInteger bigInteger = f12276b;
        this.uid = bigInteger;
        this.gid = bigInteger;
        if (i10 < 3) {
            throw new ZipException(androidx.view.e.h(i10, "X7875_NewUnix length is too short, only ", " bytes"));
        }
        int i11 = i9 + 1;
        this.version = Byte.toUnsignedInt(bArr[i9]);
        int i12 = i9 + 2;
        int unsignedInt = Byte.toUnsignedInt(bArr[i11]);
        int i13 = unsignedInt + 3;
        if (i13 > i10) {
            throw new ZipException("X7875_NewUnix invalid: uidSize " + unsignedInt + " doesn't fit into " + i10 + " bytes");
        }
        int i14 = unsignedInt + i12;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i12, i14);
        w.c(bArrCopyOfRange);
        this.uid = new BigInteger(1, bArrCopyOfRange);
        int i15 = i14 + 1;
        int unsignedInt2 = Byte.toUnsignedInt(bArr[i14]);
        if (i13 + unsignedInt2 <= i10) {
            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i15, unsignedInt2 + i15);
            w.c(bArrCopyOfRange2);
            this.gid = new BigInteger(1, bArrCopyOfRange2);
        } else {
            throw new ZipException("X7875_NewUnix invalid: gidSize " + unsignedInt2 + " doesn't fit into " + i10 + " bytes");
        }
    }

    public void setGID(long j2) {
        this.gid = w.b(j2);
    }

    public void setUID(long j2) {
        this.uid = w.b(j2);
    }

    public String toString() {
        return "0x7875 Zip Extra Field: UID=" + this.uid + " GID=" + this.gid;
    }
}

package org.apache.commons.compress.archivers.zip;

import java.io.Serializable;
import java.math.MathContext;
import java.nio.file.attribute.FileTime;
import java.util.Arrays;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public class X5455_ExtendedTimestamp implements u, Cloneable, Serializable {
    public static final byte ACCESS_TIME_BIT = 2;
    public static final byte CREATE_TIME_BIT = 4;
    public static final ZipShort HEADER_ID = new ZipShort(21589);
    public static final byte MODIFY_TIME_BIT = 1;
    private static final long serialVersionUID = 1;
    private ZipLong accessTime;
    private boolean bit0_modifyTimePresent;
    private boolean bit1_accessTimePresent;
    private boolean bit2_createTimePresent;
    private ZipLong createTime;
    private byte flags;
    private ZipLong modifyTime;

    public static ZipLong b(long j2) {
        MathContext mathContext = rg.a.f12918a;
        if (-2147483648L > j2 || j2 > 2147483647L) {
            throw new IllegalArgumentException(androidx.view.e.k("X5455 timestamps must fit in a signed 32 bit integer: ", j2));
        }
        return new ZipLong(j2);
    }

    public static Date c(ZipLong zipLong) {
        if (zipLong != null) {
            return new Date(((long) zipLong.getIntValue()) * 1000);
        }
        return null;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof X5455_ExtendedTimestamp)) {
            return false;
        }
        X5455_ExtendedTimestamp x5455_ExtendedTimestamp = (X5455_ExtendedTimestamp) obj;
        return (this.flags & 7) == (x5455_ExtendedTimestamp.flags & 7) && Objects.equals(this.modifyTime, x5455_ExtendedTimestamp.modifyTime) && Objects.equals(this.accessTime, x5455_ExtendedTimestamp.accessTime) && Objects.equals(this.createTime, x5455_ExtendedTimestamp.createTime);
    }

    public FileTime getAccessFileTime() {
        ZipLong zipLong = this.accessTime;
        if (zipLong == null) {
            return null;
        }
        long intValue = zipLong.getIntValue();
        MathContext mathContext = rg.a.f12918a;
        return FileTime.from(intValue, TimeUnit.SECONDS);
    }

    public Date getAccessJavaTime() {
        return c(this.accessTime);
    }

    public ZipLong getAccessTime() {
        return this.accessTime;
    }

    public byte[] getCentralDirectoryData() {
        return Arrays.copyOf(getLocalFileDataData(), getCentralDirectoryLength().getValue());
    }

    public ZipShort getCentralDirectoryLength() {
        return new ZipShort((this.bit0_modifyTimePresent ? 4 : 0) + 1);
    }

    public FileTime getCreateFileTime() {
        ZipLong zipLong = this.createTime;
        if (zipLong == null) {
            return null;
        }
        long intValue = zipLong.getIntValue();
        MathContext mathContext = rg.a.f12918a;
        return FileTime.from(intValue, TimeUnit.SECONDS);
    }

    public Date getCreateJavaTime() {
        return c(this.createTime);
    }

    public ZipLong getCreateTime() {
        return this.createTime;
    }

    public byte getFlags() {
        return this.flags;
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public ZipShort getHeaderId() {
        return HEADER_ID;
    }

    public byte[] getLocalFileDataData() {
        ZipLong zipLong;
        ZipLong zipLong2;
        byte[] bArr = new byte[getLocalFileDataLength().getValue()];
        bArr[0] = 0;
        int i9 = 1;
        if (this.bit0_modifyTimePresent) {
            bArr[0] = (byte) 1;
            System.arraycopy(this.modifyTime.getBytes(), 0, bArr, 1, 4);
            i9 = 5;
        }
        if (this.bit1_accessTimePresent && (zipLong2 = this.accessTime) != null) {
            bArr[0] = (byte) (bArr[0] | 2);
            System.arraycopy(zipLong2.getBytes(), 0, bArr, i9, 4);
            i9 += 4;
        }
        if (this.bit2_createTimePresent && (zipLong = this.createTime) != null) {
            bArr[0] = (byte) (bArr[0] | 4);
            System.arraycopy(zipLong.getBytes(), 0, bArr, i9, 4);
        }
        return bArr;
    }

    public ZipShort getLocalFileDataLength() {
        int i9 = 0;
        int i10 = (this.bit0_modifyTimePresent ? 4 : 0) + 1 + ((!this.bit1_accessTimePresent || this.accessTime == null) ? 0 : 4);
        if (this.bit2_createTimePresent && this.createTime != null) {
            i9 = 4;
        }
        return new ZipShort(i10 + i9);
    }

    public FileTime getModifyFileTime() {
        ZipLong zipLong = this.modifyTime;
        if (zipLong == null) {
            return null;
        }
        long intValue = zipLong.getIntValue();
        MathContext mathContext = rg.a.f12918a;
        return FileTime.from(intValue, TimeUnit.SECONDS);
    }

    public Date getModifyJavaTime() {
        return c(this.modifyTime);
    }

    public ZipLong getModifyTime() {
        return this.modifyTime;
    }

    public int hashCode() {
        int iRotateLeft = (this.flags & 7) * (-123);
        ZipLong zipLong = this.modifyTime;
        if (zipLong != null) {
            iRotateLeft ^= zipLong.hashCode();
        }
        ZipLong zipLong2 = this.accessTime;
        if (zipLong2 != null) {
            iRotateLeft ^= Integer.rotateLeft(zipLong2.hashCode(), 11);
        }
        ZipLong zipLong3 = this.createTime;
        return zipLong3 != null ? iRotateLeft ^ Integer.rotateLeft(zipLong3.hashCode(), 22) : iRotateLeft;
    }

    public boolean isBit0_modifyTimePresent() {
        return this.bit0_modifyTimePresent;
    }

    public boolean isBit1_accessTimePresent() {
        return this.bit1_accessTimePresent;
    }

    public boolean isBit2_createTimePresent() {
        return this.bit2_createTimePresent;
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public void parseFromCentralDirectoryData(byte[] bArr, int i9, int i10) throws ZipException {
        setFlags((byte) 0);
        this.modifyTime = null;
        this.accessTime = null;
        this.createTime = null;
        parseFromLocalFileData(bArr, i9, i10);
    }

    @Override // org.apache.commons.compress.archivers.zip.u
    public void parseFromLocalFileData(byte[] bArr, int i9, int i10) throws ZipException {
        int i11;
        int i12;
        setFlags((byte) 0);
        this.modifyTime = null;
        this.accessTime = null;
        this.createTime = null;
        if (i10 < 1) {
            throw new ZipException(androidx.view.e.h(i10, "X5455_ExtendedTimestamp too short, only ", " bytes"));
        }
        int i13 = i10 + i9;
        int i14 = i9 + 1;
        setFlags(bArr[i9]);
        if (!this.bit0_modifyTimePresent || (i12 = i9 + 5) > i13) {
            this.bit0_modifyTimePresent = false;
        } else {
            this.modifyTime = new ZipLong(bArr, i14);
            i14 = i12;
        }
        if (!this.bit1_accessTimePresent || (i11 = i14 + 4) > i13) {
            this.bit1_accessTimePresent = false;
        } else {
            this.accessTime = new ZipLong(bArr, i14);
            i14 = i11;
        }
        if (!this.bit2_createTimePresent || i14 + 4 > i13) {
            this.bit2_createTimePresent = false;
        } else {
            this.createTime = new ZipLong(bArr, i14);
        }
    }

    public void setAccessFileTime(FileTime fileTime) {
        ZipLong zipLongB;
        if (fileTime == null) {
            zipLongB = null;
        } else {
            MathContext mathContext = rg.a.f12918a;
            zipLongB = b(fileTime.to(TimeUnit.SECONDS));
        }
        setAccessTime(zipLongB);
    }

    public void setAccessJavaTime(Date date) {
        setAccessTime(date == null ? null : b(date.getTime() / 1000));
    }

    public void setAccessTime(ZipLong zipLong) {
        this.bit1_accessTimePresent = zipLong != null;
        byte b4 = this.flags;
        this.flags = (byte) (zipLong != null ? b4 | 2 : b4 & (-3));
        this.accessTime = zipLong;
    }

    public void setCreateFileTime(FileTime fileTime) {
        ZipLong zipLongB;
        if (fileTime == null) {
            zipLongB = null;
        } else {
            MathContext mathContext = rg.a.f12918a;
            zipLongB = b(fileTime.to(TimeUnit.SECONDS));
        }
        setCreateTime(zipLongB);
    }

    public void setCreateJavaTime(Date date) {
        setCreateTime(date == null ? null : b(date.getTime() / 1000));
    }

    public void setCreateTime(ZipLong zipLong) {
        this.bit2_createTimePresent = zipLong != null;
        byte b4 = this.flags;
        this.flags = (byte) (zipLong != null ? b4 | 4 : b4 & (-5));
        this.createTime = zipLong;
    }

    public void setFlags(byte b4) {
        this.flags = b4;
        this.bit0_modifyTimePresent = (b4 & 1) == 1;
        this.bit1_accessTimePresent = (b4 & 2) == 2;
        this.bit2_createTimePresent = (b4 & 4) == 4;
    }

    public void setModifyFileTime(FileTime fileTime) {
        ZipLong zipLongB;
        if (fileTime == null) {
            zipLongB = null;
        } else {
            MathContext mathContext = rg.a.f12918a;
            zipLongB = b(fileTime.to(TimeUnit.SECONDS));
        }
        setModifyTime(zipLongB);
    }

    public void setModifyJavaTime(Date date) {
        setModifyTime(date == null ? null : b(date.getTime() / 1000));
    }

    public void setModifyTime(ZipLong zipLong) {
        this.bit0_modifyTimePresent = zipLong != null;
        this.flags = (byte) (zipLong != null ? 1 | this.flags : this.flags & (-2));
        this.modifyTime = zipLong;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("0x5455 Zip Extra Field: Flags=");
        sb2.append(Integer.toBinaryString(w.e(this.flags)));
        sb2.append(" ");
        if (this.bit0_modifyTimePresent && this.modifyTime != null) {
            Date modifyJavaTime = getModifyJavaTime();
            sb2.append(" Modify:[");
            sb2.append(modifyJavaTime);
            sb2.append("] ");
        }
        if (this.bit1_accessTimePresent && this.accessTime != null) {
            Date accessJavaTime = getAccessJavaTime();
            sb2.append(" Access:[");
            sb2.append(accessJavaTime);
            sb2.append("] ");
        }
        if (this.bit2_createTimePresent && this.createTime != null) {
            Date createJavaTime = getCreateJavaTime();
            sb2.append(" Create:[");
            sb2.append(createJavaTime);
            sb2.append("] ");
        }
        return sb2.toString();
    }
}

package org.apache.commons.compress.harmony.pack200;

import java.io.OutputStream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import org.apache.commons.compress.utils.ExactMath;

/* JADX INFO: loaded from: classes.dex */
public class FileBands extends BandSet {
    private final CpBands cpBands;
    private final List<Archive.PackingFile> fileList;
    private final CPUTF8[] fileName;
    private final byte[][] file_bits;
    private final int[] file_modtime;
    private int[] file_name;
    private final int[] file_options;
    private final long[] file_size;
    private final PackingOptions options;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileBands(CpBands cpBands, SegmentHeader segmentHeader, PackingOptions packingOptions, Archive.SegmentUnit segmentUnit, int i7) {
        super(i7, segmentHeader);
        CpBands cpBands2 = cpBands;
        PackingOptions packingOptions2 = packingOptions;
        List<Archive.PackingFile> fileList = segmentUnit.getFileList();
        this.fileList = fileList;
        this.options = packingOptions2;
        this.cpBands = cpBands2;
        int size = fileList.size();
        this.fileName = new CPUTF8[size];
        this.file_modtime = new int[size];
        this.file_size = new long[size];
        this.file_options = new int[size];
        this.file_bits = new byte[size][];
        int archive_modtime = segmentHeader.getArchive_modtime();
        HashSet hashSet = new HashSet();
        Iterator<Pack200ClassReader> it = segmentUnit.getClassList().iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getClassName());
        }
        CPUTF8 cPUtf8 = cpBands2.getCPUtf8("");
        boolean zEquals = "keep".equals(packingOptions2.getModificationTime());
        int i10 = 0;
        int i11 = Integer.MIN_VALUE;
        int i12 = 0;
        int iAdd = 0;
        while (i12 < size) {
            Archive.PackingFile packingFile = this.fileList.get(i12);
            String name = packingFile.getName();
            if (!name.endsWith(".class") || packingOptions2.isPassFile(name)) {
                this.fileName[i12] = cpBands2.getCPUtf8(name);
            } else {
                int[] iArr = this.file_options;
                iArr[i12] = iArr[i12] | 2;
                if (hashSet.contains(name.substring(i10, name.length() - 6))) {
                    this.fileName[i12] = cPUtf8;
                } else {
                    this.fileName[i12] = cpBands2.getCPUtf8(name);
                }
            }
            if (packingOptions2.isKeepDeflateHint() && packingFile.isDefalteHint()) {
                int[] iArr2 = this.file_options;
                iArr2[i12] = iArr2[i12] | 1;
            }
            byte[] contents = packingFile.getContents();
            long[] jArr = this.file_size;
            int i13 = i11;
            long length = contents.length;
            jArr[i12] = length;
            iAdd = ExactMath.add(iAdd, length);
            int modtime = (int) (((packingFile.getModtime() + ((long) TimeZone.getDefault().getRawOffset())) / 1000) - ((long) archive_modtime));
            this.file_modtime[i12] = modtime;
            i11 = (zEquals || i13 >= modtime) ? i13 : modtime;
            this.file_bits[i12] = packingFile.getContents();
            i12++;
            cpBands2 = cpBands;
            packingOptions2 = packingOptions;
            i10 = 0;
        }
        int i14 = i11;
        if (zEquals) {
            return;
        }
        Arrays.fill(this.file_modtime, i14);
    }

    private int[] flatten(byte[][] bArr) {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            length += bArr2.length;
        }
        int[] iArr = new int[length];
        int i7 = 0;
        for (byte[] bArr3 : bArr) {
            int length2 = bArr3.length;
            int i10 = 0;
            while (i10 < length2) {
                iArr[i7] = bArr3[i10] & 255;
                i10++;
                i7++;
            }
        }
        return iArr;
    }

    public void finaliseBands() {
        this.file_name = new int[this.fileName.length];
        for (int i7 = 0; i7 < this.file_name.length; i7++) {
            if (this.fileName[i7].equals(this.cpBands.getCPUtf8(""))) {
                String name = this.fileList.get(i7).getName();
                if (this.options.isPassFile(name)) {
                    this.fileName[i7] = this.cpBands.getCPUtf8(name);
                    int[] iArr = this.file_options;
                    iArr[i7] = iArr[i7] & (-3);
                }
            }
            this.file_name[i7] = this.fileName[i7].getIndex();
        }
    }

    @Override // org.apache.commons.compress.harmony.pack200.BandSet
    public void pack(OutputStream outputStream) {
        PackingUtils.log("Writing file bands...");
        int[] iArr = this.file_name;
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        byte[] bArrEncodeBandInt = encodeBandInt("file_name", iArr, bHSDCodec);
        StringBuilder sbN = okio.a.n(outputStream, bArrEncodeBandInt, "Wrote ");
        sbN.append(bArrEncodeBandInt.length);
        sbN.append(" bytes from file_name[");
        okio.a.q(sbN, this.file_name.length, "]");
        byte[] bArrEncodeFlags = encodeFlags("file_size", this.file_size, bHSDCodec, bHSDCodec, this.segmentHeader.have_file_size_hi());
        StringBuilder sbN2 = okio.a.n(outputStream, bArrEncodeFlags, "Wrote ");
        sbN2.append(bArrEncodeFlags.length);
        sbN2.append(" bytes from file_size[");
        okio.a.q(sbN2, this.file_size.length, "]");
        if (this.segmentHeader.have_file_modtime()) {
            byte[] bArrEncodeBandInt2 = encodeBandInt("file_modtime", this.file_modtime, Codec.DELTA5);
            StringBuilder sbN3 = okio.a.n(outputStream, bArrEncodeBandInt2, "Wrote ");
            sbN3.append(bArrEncodeBandInt2.length);
            sbN3.append(" bytes from file_modtime[");
            okio.a.q(sbN3, this.file_modtime.length, "]");
        }
        if (this.segmentHeader.have_file_options()) {
            byte[] bArrEncodeBandInt3 = encodeBandInt("file_options", this.file_options, bHSDCodec);
            StringBuilder sbN4 = okio.a.n(outputStream, bArrEncodeBandInt3, "Wrote ");
            sbN4.append(bArrEncodeBandInt3.length);
            sbN4.append(" bytes from file_options[");
            okio.a.q(sbN4, this.file_options.length, "]");
        }
        byte[] bArrEncodeBandInt4 = encodeBandInt("file_bits", flatten(this.file_bits), Codec.BYTE1);
        StringBuilder sbN5 = okio.a.n(outputStream, bArrEncodeBandInt4, "Wrote ");
        sbN5.append(bArrEncodeBandInt4.length);
        sbN5.append(" bytes from file_bits[");
        okio.a.q(sbN5, this.file_bits.length, "]");
    }
}

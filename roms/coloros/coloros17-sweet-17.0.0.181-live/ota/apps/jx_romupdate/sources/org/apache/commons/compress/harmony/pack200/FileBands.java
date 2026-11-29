package org.apache.commons.compress.harmony.pack200;

import defpackage.a9;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import org.apache.commons.compress.utils.ExactMath;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class FileBands extends BandSet {
    private final CpBands cpBands;
    private final List<Archive.a> fileList;
    private final CPUTF8[] fileName;
    private final byte[][] file_bits;
    private final int[] file_modtime;
    private int[] file_name;
    private final int[] file_options;
    private final long[] file_size;
    private final PackingOptions options;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileBands(CpBands cpBands, SegmentHeader segmentHeader, PackingOptions packingOptions, Archive.b bVar, int i) {
        super(i, segmentHeader);
        CpBands cpBands2 = cpBands;
        PackingOptions packingOptions2 = packingOptions;
        List<Archive.a> fileList = bVar.getFileList();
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
        Iterator<Pack200ClassReader> it = bVar.getClassList().iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getClassName());
        }
        CPUTF8 cPUtf8 = cpBands2.getCPUtf8("");
        boolean zEquals = "keep".equals(packingOptions2.getModificationTime());
        int i2 = 0;
        int i3 = Integer.MIN_VALUE;
        int i4 = 0;
        int iAdd = 0;
        while (i4 < size) {
            Archive.a aVar = this.fileList.get(i4);
            String name = aVar.getName();
            if (!name.endsWith(".class") || packingOptions2.isPassFile(name)) {
                this.fileName[i4] = cpBands2.getCPUtf8(name);
            } else {
                int[] iArr = this.file_options;
                iArr[i4] = iArr[i4] | 2;
                boolean zContains = hashSet.contains(name.substring(i2, name.length() - 6));
                CPUTF8[] cputf8Arr = this.fileName;
                if (zContains) {
                    cputf8Arr[i4] = cPUtf8;
                } else {
                    cputf8Arr[i4] = cpBands2.getCPUtf8(name);
                }
            }
            if (packingOptions2.isKeepDeflateHint() && aVar.isDefalteHint()) {
                int[] iArr2 = this.file_options;
                iArr2[i4] = iArr2[i4] | 1;
            }
            byte[] contents = aVar.getContents();
            long[] jArr = this.file_size;
            int i5 = i3;
            long length = contents.length;
            jArr[i4] = length;
            iAdd = ExactMath.add(iAdd, length);
            int modtime = (int) (((aVar.getModtime() + ((long) TimeZone.getDefault().getRawOffset())) / 1000) - ((long) archive_modtime));
            this.file_modtime[i4] = modtime;
            i3 = (zEquals || i5 >= modtime) ? i5 : modtime;
            this.file_bits[i4] = aVar.getContents();
            i4++;
            cpBands2 = cpBands;
            packingOptions2 = packingOptions;
            i2 = 0;
        }
        int i6 = i3;
        if (zEquals) {
            return;
        }
        Arrays.fill(this.file_modtime, i6);
    }

    private int[] flatten(byte[][] bArr) {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            length += bArr2.length;
        }
        int[] iArr = new int[length];
        int i = 0;
        for (byte[] bArr3 : bArr) {
            int length2 = bArr3.length;
            int i2 = 0;
            while (i2 < length2) {
                iArr[i] = bArr3[i2] & 255;
                i2++;
                i++;
            }
        }
        return iArr;
    }

    public void finaliseBands() {
        this.file_name = new int[this.fileName.length];
        for (int i = 0; i < this.file_name.length; i++) {
            if (this.fileName[i].equals(this.cpBands.getCPUtf8(""))) {
                String name = this.fileList.get(i).getName();
                if (this.options.isPassFile(name)) {
                    this.fileName[i] = this.cpBands.getCPUtf8(name);
                    int[] iArr = this.file_options;
                    iArr[i] = iArr[i] & (-3);
                }
            }
            this.file_name[i] = this.fileName[i].getIndex();
        }
    }

    @Override // org.apache.commons.compress.harmony.pack200.BandSet
    public void pack(OutputStream outputStream) {
        PackingUtils.log("Writing file bands...");
        int[] iArr = this.file_name;
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        byte[] bArrEncodeBandInt = encodeBandInt("file_name", iArr, bHSDCodec);
        StringBuilder sbG = a9.g(outputStream, bArrEncodeBandInt, "Wrote ");
        sbG.append(bArrEncodeBandInt.length);
        sbG.append(" bytes from file_name[");
        a9.i(sbG, this.file_name.length, "]");
        byte[] bArrEncodeFlags = encodeFlags("file_size", this.file_size, bHSDCodec, bHSDCodec, this.segmentHeader.have_file_size_hi());
        StringBuilder sbG2 = a9.g(outputStream, bArrEncodeFlags, "Wrote ");
        sbG2.append(bArrEncodeFlags.length);
        sbG2.append(" bytes from file_size[");
        a9.i(sbG2, this.file_size.length, "]");
        if (this.segmentHeader.have_file_modtime()) {
            byte[] bArrEncodeBandInt2 = encodeBandInt("file_modtime", this.file_modtime, Codec.DELTA5);
            StringBuilder sbG3 = a9.g(outputStream, bArrEncodeBandInt2, "Wrote ");
            sbG3.append(bArrEncodeBandInt2.length);
            sbG3.append(" bytes from file_modtime[");
            a9.i(sbG3, this.file_modtime.length, "]");
        }
        if (this.segmentHeader.have_file_options()) {
            byte[] bArrEncodeBandInt3 = encodeBandInt("file_options", this.file_options, bHSDCodec);
            StringBuilder sbG4 = a9.g(outputStream, bArrEncodeBandInt3, "Wrote ");
            sbG4.append(bArrEncodeBandInt3.length);
            sbG4.append(" bytes from file_options[");
            a9.i(sbG4, this.file_options.length, "]");
        }
        byte[] bArrEncodeBandInt4 = encodeBandInt("file_bits", flatten(this.file_bits), Codec.BYTE1);
        StringBuilder sbG5 = a9.g(outputStream, bArrEncodeBandInt4, "Wrote ");
        sbG5.append(bArrEncodeBandInt4.length);
        sbG5.append(" bytes from file_bits[");
        a9.i(sbG5, this.file_bits.length, "]");
    }
}

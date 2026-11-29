package org.apache.commons.compress.harmony.unpack200;

import defpackage.a9;
import defpackage.k3;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import org.apache.commons.compress.harmony.pack200.BHSDCodec;
import org.apache.commons.compress.harmony.pack200.Codec;
import org.apache.commons.compress.harmony.pack200.Pack200Exception;
import org.apache.commons.compress.utils.IOUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class SegmentHeader {
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    private static final int[] magic = {202, 254, 208, 13};
    private int archiveMajor;
    private int archiveMinor;
    private long archiveModtime;
    private long archiveSize;
    private int archiveSizeOffset;
    private int attributeDefinitionCount;
    private InputStream bandHeadersInputStream;
    private int bandHeadersSize;
    private int classCount;
    private int cpClassCount;
    private int cpDescriptorCount;
    private int cpDoubleCount;
    private int cpFieldCount;
    private int cpFloatCount;
    private int cpIMethodCount;
    private int cpIntCount;
    private int cpLongCount;
    private int cpMethodCount;
    private int cpSignatureCount;
    private int cpStringCount;
    private int cpUTF8Count;
    private int defaultClassMajorVersion;
    private int defaultClassMinorVersion;
    private int innerClassCount;
    private int numberOfFiles;
    private SegmentOptions options;
    private final Segment segment;
    private int segmentsRemaining;

    public SegmentHeader(Segment segment) {
        this.segment = segment;
    }

    private int[] decodeScalar(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i) {
        this.segment.log(2, "Parsed #" + str + " (" + i + ")");
        return bHSDCodec.decodeInts(i, inputStream);
    }

    private void parseArchiveFileCounts(InputStream inputStream) {
        if (this.options.hasArchiveFileCounts()) {
            BHSDCodec bHSDCodec = Codec.UNSIGNED5;
            setArchiveSize((((long) decodeScalar("archive_size_hi", inputStream, bHSDCodec)) << 32) | ((long) decodeScalar("archive_size_lo", inputStream, bHSDCodec)));
            this.archiveSizeOffset = inputStream.available();
            setSegmentsRemaining(decodeScalar("archive_next_count", inputStream, bHSDCodec));
            setArchiveModtime(decodeScalar("archive_modtime", inputStream, bHSDCodec));
            this.numberOfFiles = decodeScalar("file_count", inputStream, bHSDCodec);
        }
    }

    private void parseArchiveSpecialCounts(InputStream inputStream) {
        if (getOptions().hasSpecialFormats()) {
            BHSDCodec bHSDCodec = Codec.UNSIGNED5;
            this.bandHeadersSize = decodeScalar("band_headers_size", inputStream, bHSDCodec);
            setAttributeDefinitionCount(decodeScalar("attr_definition_count", inputStream, bHSDCodec));
        }
    }

    private void parseClassCounts(InputStream inputStream) {
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        this.innerClassCount = decodeScalar("ic_count", inputStream, bHSDCodec);
        this.defaultClassMinorVersion = decodeScalar("default_class_minver", inputStream, bHSDCodec);
        this.defaultClassMajorVersion = decodeScalar("default_class_majver", inputStream, bHSDCodec);
        this.classCount = decodeScalar("class_count", inputStream, bHSDCodec);
    }

    private void parseCpCounts(InputStream inputStream) {
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        this.cpUTF8Count = decodeScalar("cp_Utf8_count", inputStream, bHSDCodec);
        if (getOptions().hasCPNumberCounts()) {
            this.cpIntCount = decodeScalar("cp_Int_count", inputStream, bHSDCodec);
            this.cpFloatCount = decodeScalar("cp_Float_count", inputStream, bHSDCodec);
            this.cpLongCount = decodeScalar("cp_Long_count", inputStream, bHSDCodec);
            this.cpDoubleCount = decodeScalar("cp_Double_count", inputStream, bHSDCodec);
        }
        this.cpStringCount = decodeScalar("cp_String_count", inputStream, bHSDCodec);
        this.cpClassCount = decodeScalar("cp_Class_count", inputStream, bHSDCodec);
        this.cpSignatureCount = decodeScalar("cp_Signature_count", inputStream, bHSDCodec);
        this.cpDescriptorCount = decodeScalar("cp_Descr_count", inputStream, bHSDCodec);
        this.cpFieldCount = decodeScalar("cp_Field_count", inputStream, bHSDCodec);
        this.cpMethodCount = decodeScalar("cp_Method_count", inputStream, bHSDCodec);
        this.cpIMethodCount = decodeScalar("cp_Imethod_count", inputStream, bHSDCodec);
    }

    private void setArchiveMajorVersion(int i) throws Pack200Exception {
        if (i != 150) {
            throw new Pack200Exception(a9.a(i, "Invalid segment major version: "));
        }
        this.archiveMajor = i;
    }

    private void setArchiveMinorVersion(int i) throws Pack200Exception {
        if (i != 7) {
            throw new Pack200Exception("Invalid segment minor version");
        }
        this.archiveMinor = i;
    }

    private void setAttributeDefinitionCount(long j) {
        this.attributeDefinitionCount = (int) j;
    }

    private void setBandHeadersData(byte[] bArr) {
        this.bandHeadersInputStream = new ByteArrayInputStream(bArr);
    }

    public long getArchiveModtime() {
        return this.archiveModtime;
    }

    public long getArchiveSize() {
        return this.archiveSize;
    }

    public int getArchiveSizeOffset() {
        return this.archiveSizeOffset;
    }

    public int getAttributeDefinitionCount() {
        return this.attributeDefinitionCount;
    }

    public InputStream getBandHeadersInputStream() {
        if (this.bandHeadersInputStream == null) {
            this.bandHeadersInputStream = new ByteArrayInputStream(EMPTY_BYTE_ARRAY);
        }
        return this.bandHeadersInputStream;
    }

    public int getBandHeadersSize() {
        return this.bandHeadersSize;
    }

    public int getClassCount() {
        return this.classCount;
    }

    public int getCpClassCount() {
        return this.cpClassCount;
    }

    public int getCpDescriptorCount() {
        return this.cpDescriptorCount;
    }

    public int getCpDoubleCount() {
        return this.cpDoubleCount;
    }

    public int getCpFieldCount() {
        return this.cpFieldCount;
    }

    public int getCpFloatCount() {
        return this.cpFloatCount;
    }

    public int getCpIMethodCount() {
        return this.cpIMethodCount;
    }

    public int getCpIntCount() {
        return this.cpIntCount;
    }

    public int getCpLongCount() {
        return this.cpLongCount;
    }

    public int getCpMethodCount() {
        return this.cpMethodCount;
    }

    public int getCpSignatureCount() {
        return this.cpSignatureCount;
    }

    public int getCpStringCount() {
        return this.cpStringCount;
    }

    public int getCpUTF8Count() {
        return this.cpUTF8Count;
    }

    public int getDefaultClassMajorVersion() {
        return this.defaultClassMajorVersion;
    }

    public int getDefaultClassMinorVersion() {
        return this.defaultClassMinorVersion;
    }

    public int getInnerClassCount() {
        return this.innerClassCount;
    }

    public int getNumberOfFiles() {
        return this.numberOfFiles;
    }

    public SegmentOptions getOptions() {
        return this.options;
    }

    public int getSegmentsRemaining() {
        return this.segmentsRemaining;
    }

    public void read(InputStream inputStream) {
        int[] iArrDecodeScalar = decodeScalar("archive_magic_word", inputStream, Codec.BYTE1, magic.length);
        int i = 0;
        while (true) {
            int[] iArr = magic;
            if (i >= iArr.length) {
                BHSDCodec bHSDCodec = Codec.UNSIGNED5;
                setArchiveMinorVersion(decodeScalar("archive_minver", inputStream, bHSDCodec));
                setArchiveMajorVersion(decodeScalar("archive_majver", inputStream, bHSDCodec));
                this.options = new SegmentOptions(decodeScalar("archive_options", inputStream, bHSDCodec));
                parseArchiveFileCounts(inputStream);
                parseArchiveSpecialCounts(inputStream);
                parseCpCounts(inputStream);
                parseClassCounts(inputStream);
                if (getBandHeadersSize() > 0) {
                    setBandHeadersData(IOUtils.readRange(inputStream, getBandHeadersSize()));
                }
                this.archiveSizeOffset -= inputStream.available();
                return;
            }
            if (iArrDecodeScalar[i] != iArr[i]) {
                k3.A("Bad header");
                return;
            }
            i++;
        }
    }

    public void setArchiveModtime(long j) {
        this.archiveModtime = j;
    }

    public void setArchiveSize(long j) {
        this.archiveSize = j;
    }

    public void setSegmentsRemaining(long j) {
        this.segmentsRemaining = (int) j;
    }

    public void unpack() {
    }

    private int decodeScalar(String str, InputStream inputStream, BHSDCodec bHSDCodec) throws Pack200Exception {
        int iDecode = bHSDCodec.decode(inputStream);
        this.segment.log(2, "Parsed #" + str + " as " + iDecode);
        return iDecode;
    }
}

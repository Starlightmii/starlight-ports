package org.apache.commons.compress.harmony.pack200;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class SegmentHeader extends BandSet {
    private static final int archive_majver = 150;
    private static final int archive_minver = 7;
    private static final int[] magic = {202, 254, 208, 13};
    private int archive_modtime;
    private int archive_next_count;
    private int archive_options;
    private int archive_size_hi;
    private int archive_size_lo;
    private int attribute_definition_count;
    private final IntList band_headers;
    private int class_count;
    private int cp_Class_count;
    private int cp_Descr_count;
    private int cp_Double_count;
    private int cp_Field_count;
    private int cp_Float_count;
    private int cp_Imethod_count;
    private int cp_Int_count;
    private int cp_Long_count;
    private int cp_Method_count;
    private int cp_Signature_count;
    private int cp_String_count;
    private int cp_Utf8_count;
    private boolean deflate_hint;
    private int file_count;
    private boolean have_all_code_flags;
    private boolean have_class_flags_hi;
    private boolean have_code_flags_hi;
    private boolean have_field_flags_hi;
    private final boolean have_file_modtime;
    private final boolean have_file_options;
    private boolean have_file_size_hi;
    private boolean have_method_flags_hi;
    private int ic_count;
    private final Counter majverCounter;

    public static final class Counter {
        private final int[] counts;
        private int length;
        private final int[] objs;

        private Counter() {
            this.objs = new int[8];
            this.counts = new int[8];
        }

        public void add(int i7) {
            int i10;
            int i11 = 0;
            boolean z10 = false;
            while (true) {
                i10 = this.length;
                if (i11 >= i10) {
                    break;
                }
                if (this.objs[i11] == i7) {
                    int[] iArr = this.counts;
                    iArr[i11] = iArr[i11] + 1;
                    z10 = true;
                }
                i11++;
            }
            if (z10) {
                return;
            }
            int[] iArr2 = this.objs;
            iArr2[i10] = i7;
            this.counts[i10] = 1;
            int i12 = i10 + 1;
            this.length = i12;
            if (i12 > iArr2.length - 1) {
                System.arraycopy(iArr2, 0, new Object[iArr2.length + 8], 0, i12);
            }
        }

        public int getMostCommon() {
            int i7 = 0;
            for (int i10 = 0; i10 < this.length; i10++) {
                int[] iArr = this.counts;
                if (iArr[i10] > iArr[i7]) {
                    i7 = i10;
                }
            }
            return this.objs[i7];
        }
    }

    public SegmentHeader() {
        super(1, null);
        this.band_headers = new IntList();
        this.have_all_code_flags = true;
        this.have_file_modtime = true;
        this.have_file_options = true;
        this.majverCounter = new Counter();
    }

    private void calculateArchiveOptions() {
        if (this.attribute_definition_count > 0 || this.band_headers.size() > 0) {
            this.archive_options |= 1;
        }
        if (this.cp_Int_count > 0 || this.cp_Float_count > 0 || this.cp_Long_count > 0 || this.cp_Double_count > 0) {
            this.archive_options |= 2;
        }
        if (this.have_all_code_flags) {
            this.archive_options |= 4;
        }
        if (this.file_count > 0) {
            this.archive_options |= 16;
        }
        if (this.deflate_hint) {
            this.archive_options |= 32;
        }
        int i7 = this.archive_options;
        this.archive_options = i7 | 192;
        if (this.have_file_size_hi) {
            this.archive_options = i7 | 448;
        }
        if (this.have_class_flags_hi) {
            this.archive_options |= 512;
        }
        if (this.have_field_flags_hi) {
            this.archive_options |= 1024;
        }
        if (this.have_method_flags_hi) {
            this.archive_options |= 2048;
        }
        if (this.have_code_flags_hi) {
            this.archive_options |= 4096;
        }
    }

    private void writeArchiveFileCounts(OutputStream outputStream) throws IOException {
        if ((this.archive_options & 16) > 0) {
            int i7 = this.archive_size_hi;
            BHSDCodec bHSDCodec = Codec.UNSIGNED5;
            outputStream.write(encodeScalar(i7, bHSDCodec));
            outputStream.write(encodeScalar(this.archive_size_lo, bHSDCodec));
            outputStream.write(encodeScalar(this.archive_next_count, bHSDCodec));
            outputStream.write(encodeScalar(this.archive_modtime, bHSDCodec));
            outputStream.write(encodeScalar(this.file_count, bHSDCodec));
        }
    }

    private void writeArchiveSpecialCounts(OutputStream outputStream) throws IOException {
        if ((this.archive_options & 1) > 0) {
            int size = this.band_headers.size();
            BHSDCodec bHSDCodec = Codec.UNSIGNED5;
            outputStream.write(encodeScalar(size, bHSDCodec));
            outputStream.write(encodeScalar(this.attribute_definition_count, bHSDCodec));
        }
    }

    private void writeClassCounts(OutputStream outputStream) throws IOException {
        int mostCommon = this.majverCounter.getMostCommon();
        int i7 = this.ic_count;
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        outputStream.write(encodeScalar(i7, bHSDCodec));
        outputStream.write(encodeScalar(0, bHSDCodec));
        outputStream.write(encodeScalar(mostCommon, bHSDCodec));
        outputStream.write(encodeScalar(this.class_count, bHSDCodec));
    }

    private void writeCpCounts(OutputStream outputStream) throws IOException {
        int i7 = this.cp_Utf8_count;
        BHSDCodec bHSDCodec = Codec.UNSIGNED5;
        outputStream.write(encodeScalar(i7, bHSDCodec));
        if ((this.archive_options & 2) != 0) {
            outputStream.write(encodeScalar(this.cp_Int_count, bHSDCodec));
            outputStream.write(encodeScalar(this.cp_Float_count, bHSDCodec));
            outputStream.write(encodeScalar(this.cp_Long_count, bHSDCodec));
            outputStream.write(encodeScalar(this.cp_Double_count, bHSDCodec));
        }
        outputStream.write(encodeScalar(this.cp_String_count, bHSDCodec));
        outputStream.write(encodeScalar(this.cp_Class_count, bHSDCodec));
        outputStream.write(encodeScalar(this.cp_Signature_count, bHSDCodec));
        outputStream.write(encodeScalar(this.cp_Descr_count, bHSDCodec));
        outputStream.write(encodeScalar(this.cp_Field_count, bHSDCodec));
        outputStream.write(encodeScalar(this.cp_Method_count, bHSDCodec));
        outputStream.write(encodeScalar(this.cp_Imethod_count, bHSDCodec));
    }

    public void addMajorVersion(int i7) {
        this.majverCounter.add(i7);
    }

    public void appendBandCodingSpecifier(int i7) {
        this.band_headers.add(i7);
    }

    public int getArchive_modtime() {
        return this.archive_modtime;
    }

    public int getDefaultMajorVersion() {
        return this.majverCounter.getMostCommon();
    }

    public boolean have_all_code_flags() {
        return this.have_all_code_flags;
    }

    public boolean have_class_flags_hi() {
        return this.have_class_flags_hi;
    }

    public boolean have_code_flags_hi() {
        return this.have_code_flags_hi;
    }

    public boolean have_field_flags_hi() {
        return this.have_field_flags_hi;
    }

    public boolean have_file_modtime() {
        return true;
    }

    public boolean have_file_options() {
        return true;
    }

    public boolean have_file_size_hi() {
        return this.have_file_size_hi;
    }

    public boolean have_method_flags_hi() {
        return this.have_method_flags_hi;
    }

    @Override // org.apache.commons.compress.harmony.pack200.BandSet
    public void pack(OutputStream outputStream) throws IOException {
        int[] iArr = magic;
        BHSDCodec bHSDCodec = Codec.BYTE1;
        outputStream.write(encodeScalar(iArr, bHSDCodec));
        BHSDCodec bHSDCodec2 = Codec.UNSIGNED5;
        outputStream.write(encodeScalar(7, bHSDCodec2));
        outputStream.write(encodeScalar(archive_majver, bHSDCodec2));
        calculateArchiveOptions();
        outputStream.write(encodeScalar(this.archive_options, bHSDCodec2));
        writeArchiveFileCounts(outputStream);
        writeArchiveSpecialCounts(outputStream);
        writeCpCounts(outputStream);
        writeClassCounts(outputStream);
        if (this.band_headers.size() > 0) {
            outputStream.write(encodeScalar(this.band_headers.toArray(), bHSDCodec));
        }
    }

    public void setAttribute_definition_count(int i7) {
        this.attribute_definition_count = i7;
    }

    public void setClass_count(int i7) {
        this.class_count = i7;
    }

    public void setCp_Class_count(int i7) {
        this.cp_Class_count = i7;
    }

    public void setCp_Descr_count(int i7) {
        this.cp_Descr_count = i7;
    }

    public void setCp_Double_count(int i7) {
        this.cp_Double_count = i7;
    }

    public void setCp_Field_count(int i7) {
        this.cp_Field_count = i7;
    }

    public void setCp_Float_count(int i7) {
        this.cp_Float_count = i7;
    }

    public void setCp_Imethod_count(int i7) {
        this.cp_Imethod_count = i7;
    }

    public void setCp_Int_count(int i7) {
        this.cp_Int_count = i7;
    }

    public void setCp_Long_count(int i7) {
        this.cp_Long_count = i7;
    }

    public void setCp_Method_count(int i7) {
        this.cp_Method_count = i7;
    }

    public void setCp_Signature_count(int i7) {
        this.cp_Signature_count = i7;
    }

    public void setCp_String_count(int i7) {
        this.cp_String_count = i7;
    }

    public void setCp_Utf8_count(int i7) {
        this.cp_Utf8_count = i7;
    }

    public void setDeflate_hint(boolean z10) {
        this.deflate_hint = z10;
    }

    public void setFile_count(int i7) {
        this.file_count = i7;
    }

    public void setHave_all_code_flags(boolean z10) {
        this.have_all_code_flags = z10;
    }

    public void setHave_class_flags_hi(boolean z10) {
        this.have_class_flags_hi = z10;
    }

    public void setHave_code_flags_hi(boolean z10) {
        this.have_code_flags_hi = z10;
    }

    public void setHave_field_flags_hi(boolean z10) {
        this.have_field_flags_hi = z10;
    }

    public void setHave_method_flags_hi(boolean z10) {
        this.have_method_flags_hi = z10;
    }

    public void setIc_count(int i7) {
        this.ic_count = i7;
    }
}

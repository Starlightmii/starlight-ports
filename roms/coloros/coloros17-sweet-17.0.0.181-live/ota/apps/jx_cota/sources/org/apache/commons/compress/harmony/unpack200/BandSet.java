package org.apache.commons.compress.harmony.unpack200;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import org.apache.commons.compress.harmony.pack200.BHSDCodec;
import org.apache.commons.compress.harmony.pack200.Codec;
import org.apache.commons.compress.harmony.pack200.CodecEncoding;
import org.apache.commons.compress.harmony.pack200.Pack200Exception;
import org.apache.commons.compress.harmony.pack200.PopulationCodec;
import org.apache.commons.compress.harmony.pack200.j;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPClass;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPDouble;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPFieldRef;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPFloat;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPInteger;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPInterfaceMethodRef;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPLong;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPMethodRef;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPNameAndType;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPString;
import org.apache.commons.compress.harmony.unpack200.bytecode.CPUTF8;
import org.apache.commons.compress.utils.ExactMath;

/* JADX INFO: loaded from: classes.dex */
public abstract class BandSet {
    protected SegmentHeader header;
    protected Segment segment;

    public BandSet(Segment segment) {
        this.segment = segment;
        this.header = segment.getSegmentHeader();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getReferences$0(String[] strArr, int[] iArr, int i7) {
        return strArr[iArr[i7]];
    }

    public int[] decodeBandInt(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i7) {
        int[] iArrDecodeInts;
        Codec codec;
        if (i7 < 0) {
            throw new Pack200Exception("count < 0");
        }
        if (bHSDCodec.getB() == 1 || i7 == 0) {
            return bHSDCodec.decodeInts(i7, inputStream);
        }
        int[] iArrDecodeInts2 = bHSDCodec.decodeInts(1, inputStream);
        if (iArrDecodeInts2.length == 0) {
            return iArrDecodeInts2;
        }
        int i10 = iArrDecodeInts2[0];
        if (bHSDCodec.isSigned() && i10 >= -256 && i10 <= -1) {
            Codec codec2 = CodecEncoding.getCodec((-1) - i10, this.header.getBandHeadersInputStream(), bHSDCodec);
            iArrDecodeInts = codec2.decodeInts(i7, inputStream);
            codec = codec2;
        } else if (bHSDCodec.isSigned() || i10 < bHSDCodec.getL() || i10 > bHSDCodec.getL() + 255) {
            iArrDecodeInts = bHSDCodec.decodeInts(i7 - 1, inputStream, i10);
            codec = bHSDCodec;
        } else {
            Codec codec3 = CodecEncoding.getCodec(i10 - bHSDCodec.getL(), this.header.getBandHeadersInputStream(), bHSDCodec);
            iArrDecodeInts = codec3.decodeInts(i7, inputStream);
            codec = codec3;
        }
        if (codec instanceof PopulationCodec) {
            PopulationCodec populationCodec = (PopulationCodec) codec;
            int[] iArr = (int[]) populationCodec.getFavoured().clone();
            Arrays.sort(iArr);
            for (int i11 = 0; i11 < iArrDecodeInts.length; i11++) {
                Codec favouredCodec = Arrays.binarySearch(iArr, iArrDecodeInts[i11]) > -1 ? populationCodec.getFavouredCodec() : populationCodec.getUnfavouredCodec();
                if (favouredCodec instanceof BHSDCodec) {
                    BHSDCodec bHSDCodec2 = (BHSDCodec) favouredCodec;
                    if (bHSDCodec2.isDelta()) {
                        long jCardinality = bHSDCodec2.cardinality();
                        while (iArrDecodeInts[i11] > bHSDCodec2.largest()) {
                            iArrDecodeInts[i11] = (int) (((long) iArrDecodeInts[i11]) - jCardinality);
                        }
                        while (iArrDecodeInts[i11] < bHSDCodec2.smallest()) {
                            iArrDecodeInts[i11] = ExactMath.add(iArrDecodeInts[i11], jCardinality);
                        }
                    }
                }
            }
        }
        return iArrDecodeInts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String[] getReferences(int[] iArr, String[] strArr) {
        String[] strArr2 = new String[iArr.length];
        Arrays.setAll(strArr2, new j(strArr, iArr, 1));
        return strArr2;
    }

    public CPClass[] parseCPClassReferences(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i7) {
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        CPClass[] cPClassArr = new CPClass[iArrDecodeBandInt.length];
        for (int i10 = 0; i10 < i7; i10++) {
            cPClassArr[i10] = this.segment.getCpBands().cpClassValue(iArrDecodeBandInt[i10]);
        }
        return cPClassArr;
    }

    public CPNameAndType[] parseCPDescriptorReferences(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i7) {
        CpBands cpBands = this.segment.getCpBands();
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        CPNameAndType[] cPNameAndTypeArr = new CPNameAndType[iArrDecodeBandInt.length];
        for (int i10 = 0; i10 < i7; i10++) {
            cPNameAndTypeArr[i10] = cpBands.cpNameAndTypeValue(iArrDecodeBandInt[i10]);
        }
        return cPNameAndTypeArr;
    }

    public CPDouble[] parseCPDoubleReferences(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i7) {
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        CPDouble[] cPDoubleArr = new CPDouble[iArrDecodeBandInt.length];
        for (int i10 = 0; i10 < i7; i10++) {
            cPDoubleArr[i10] = this.segment.getCpBands().cpDoubleValue(iArrDecodeBandInt[i10]);
        }
        return cPDoubleArr;
    }

    public CPFieldRef[] parseCPFieldRefReferences(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i7) {
        CpBands cpBands = this.segment.getCpBands();
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        CPFieldRef[] cPFieldRefArr = new CPFieldRef[iArrDecodeBandInt.length];
        for (int i10 = 0; i10 < i7; i10++) {
            cPFieldRefArr[i10] = cpBands.cpFieldValue(iArrDecodeBandInt[i10]);
        }
        return cPFieldRefArr;
    }

    public CPFloat[] parseCPFloatReferences(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i7) {
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        CPFloat[] cPFloatArr = new CPFloat[iArrDecodeBandInt.length];
        for (int i10 = 0; i10 < i7; i10++) {
            cPFloatArr[i10] = this.segment.getCpBands().cpFloatValue(iArrDecodeBandInt[i10]);
        }
        return cPFloatArr;
    }

    public CPInteger[] parseCPIntReferences(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i7) throws Pack200Exception {
        int[] cpInt = this.segment.getCpBands().getCpInt();
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        CPInteger[] cPIntegerArr = new CPInteger[iArrDecodeBandInt.length];
        for (int i10 = 0; i10 < i7; i10++) {
            int i11 = iArrDecodeBandInt[i10];
            if (i11 < 0 || i11 >= cpInt.length) {
                StringBuilder sbS = a0.c.s("Something has gone wrong during parsing references, index = ", i11, ", array size = ");
                sbS.append(cpInt.length);
                throw new Pack200Exception(sbS.toString());
            }
            cPIntegerArr[i10] = this.segment.getCpBands().cpIntegerValue(i11);
        }
        return cPIntegerArr;
    }

    public CPInterfaceMethodRef[] parseCPInterfaceMethodRefReferences(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i7) {
        CpBands cpBands = this.segment.getCpBands();
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        CPInterfaceMethodRef[] cPInterfaceMethodRefArr = new CPInterfaceMethodRef[iArrDecodeBandInt.length];
        for (int i10 = 0; i10 < i7; i10++) {
            cPInterfaceMethodRefArr[i10] = cpBands.cpIMethodValue(iArrDecodeBandInt[i10]);
        }
        return cPInterfaceMethodRefArr;
    }

    public CPLong[] parseCPLongReferences(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i7) throws Pack200Exception {
        long[] cpLong = this.segment.getCpBands().getCpLong();
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        CPLong[] cPLongArr = new CPLong[iArrDecodeBandInt.length];
        for (int i10 = 0; i10 < i7; i10++) {
            int i11 = iArrDecodeBandInt[i10];
            if (i11 < 0 || i11 >= cpLong.length) {
                StringBuilder sbS = a0.c.s("Something has gone wrong during parsing references, index = ", i11, ", array size = ");
                sbS.append(cpLong.length);
                throw new Pack200Exception(sbS.toString());
            }
            cPLongArr[i10] = this.segment.getCpBands().cpLongValue(i11);
        }
        return cPLongArr;
    }

    public CPMethodRef[] parseCPMethodRefReferences(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i7) {
        CpBands cpBands = this.segment.getCpBands();
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        CPMethodRef[] cPMethodRefArr = new CPMethodRef[iArrDecodeBandInt.length];
        for (int i10 = 0; i10 < i7; i10++) {
            cPMethodRefArr[i10] = cpBands.cpMethodValue(iArrDecodeBandInt[i10]);
        }
        return cPMethodRefArr;
    }

    public CPUTF8[] parseCPSignatureReferences(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i7) {
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        CPUTF8[] cputf8Arr = new CPUTF8[iArrDecodeBandInt.length];
        for (int i10 = 0; i10 < i7; i10++) {
            cputf8Arr[i10] = this.segment.getCpBands().cpSignatureValue(iArrDecodeBandInt[i10]);
        }
        return cputf8Arr;
    }

    public CPString[] parseCPStringReferences(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i7) {
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        CPString[] cPStringArr = new CPString[iArrDecodeBandInt.length];
        for (int i10 = 0; i10 < i7; i10++) {
            cPStringArr[i10] = this.segment.getCpBands().cpStringValue(iArrDecodeBandInt[i10]);
        }
        return cPStringArr;
    }

    public CPUTF8[] parseCPUTF8References(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i7) {
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        CPUTF8[] cputf8Arr = new CPUTF8[iArrDecodeBandInt.length];
        for (int i10 = 0; i10 < i7; i10++) {
            cputf8Arr[i10] = this.segment.getCpBands().cpUTF8Value(iArrDecodeBandInt[i10]);
        }
        return cputf8Arr;
    }

    public long[] parseFlags(String str, InputStream inputStream, int i7, BHSDCodec bHSDCodec, BHSDCodec bHSDCodec2) {
        return parseFlags(str, inputStream, new int[]{i7}, bHSDCodec, bHSDCodec2)[0];
    }

    public String[] parseReferences(String str, InputStream inputStream, BHSDCodec bHSDCodec, int i7, String[] strArr) {
        return parseReferences(str, inputStream, bHSDCodec, new int[]{i7}, strArr)[0];
    }

    public abstract void read(InputStream inputStream);

    public abstract void unpack();

    public void unpack(InputStream inputStream) {
        read(inputStream);
        unpack();
    }

    public long[] parseFlags(String str, InputStream inputStream, int i7, BHSDCodec bHSDCodec, boolean z10) {
        int[] iArr = {i7};
        if (!z10) {
            bHSDCodec = null;
        }
        return parseFlags(str, inputStream, iArr, bHSDCodec, bHSDCodec)[0];
    }

    public String[][] parseReferences(String str, InputStream inputStream, BHSDCodec bHSDCodec, int[] iArr, String[] strArr) throws Pack200Exception {
        int length = iArr.length;
        if (length == 0) {
            return new String[][]{new String[0]};
        }
        int i7 = 0;
        for (int i10 : iArr) {
            i7 += i10;
        }
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        String[] strArr2 = new String[i7];
        for (int i11 = 0; i11 < i7; i11++) {
            int i12 = iArrDecodeBandInt[i11];
            if (i12 < 0 || i12 >= strArr.length) {
                StringBuilder sbS = a0.c.s("Something has gone wrong during parsing references, index = ", i12, ", array size = ");
                sbS.append(strArr.length);
                throw new Pack200Exception(sbS.toString());
            }
            strArr2[i11] = strArr[i12];
        }
        String[][] strArr3 = new String[length][];
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = iArr[i14];
            String[] strArr4 = new String[i15];
            strArr3[i14] = strArr4;
            System.arraycopy(strArr2, i13, strArr4, 0, i15);
            i13 += i15;
        }
        return strArr3;
    }

    public String[][] getReferences(int[][] iArr, String[] strArr) {
        int length = iArr.length;
        String[][] strArr2 = new String[length][];
        for (int i7 = 0; i7 < length; i7++) {
            strArr2[i7] = new String[iArr[i7].length];
            int i10 = 0;
            while (true) {
                String[] strArr3 = strArr2[i7];
                if (i10 < strArr3.length) {
                    strArr3[i10] = strArr[iArr[i7][i10]];
                    i10++;
                }
            }
        }
        return strArr2;
    }

    public long[][] parseFlags(String str, InputStream inputStream, int[] iArr, BHSDCodec bHSDCodec, BHSDCodec bHSDCodec2) {
        int length = iArr.length;
        if (length == 0) {
            return new long[][]{new long[0]};
        }
        long[][] jArr = new long[length][];
        int i7 = 0;
        for (int i10 : iArr) {
            i7 += i10;
        }
        int[] iArrDecodeBandInt = bHSDCodec != null ? decodeBandInt(str, inputStream, bHSDCodec, i7) : null;
        int[] iArrDecodeBandInt2 = decodeBandInt(str, inputStream, bHSDCodec2, i7);
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            jArr[i12] = new long[iArr[i12]];
            int i13 = 0;
            while (true) {
                long[] jArr2 = jArr[i12];
                if (i13 < jArr2.length) {
                    if (iArrDecodeBandInt != null) {
                        jArr2[i13] = (((long) iArrDecodeBandInt[i11]) << 32) | (((long) iArrDecodeBandInt2[i11]) & 4294967295L);
                    } else {
                        jArr2[i13] = iArrDecodeBandInt2[i11];
                    }
                    i11++;
                    i13++;
                }
            }
        }
        return jArr;
    }

    public CPUTF8[][] parseCPSignatureReferences(String str, InputStream inputStream, BHSDCodec bHSDCodec, int[] iArr) {
        int i7 = 0;
        for (int i10 : iArr) {
            i7 += i10;
        }
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        CPUTF8[] cputf8Arr = new CPUTF8[i7];
        for (int i11 = 0; i11 < i7; i11++) {
            cputf8Arr[i11] = this.segment.getCpBands().cpSignatureValue(iArrDecodeBandInt[i11]);
        }
        CPUTF8[][] cputf8Arr2 = new CPUTF8[iArr.length][];
        int i12 = 0;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            CPUTF8[] cputf8Arr3 = new CPUTF8[i14];
            cputf8Arr2[i13] = cputf8Arr3;
            System.arraycopy(cputf8Arr, i12, cputf8Arr3, 0, i14);
            i12 += i14;
        }
        return cputf8Arr2;
    }

    public CPUTF8[][] parseCPUTF8References(String str, InputStream inputStream, BHSDCodec bHSDCodec, int[] iArr) {
        CPUTF8[][] cputf8Arr = new CPUTF8[iArr.length][];
        int i7 = 0;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            int i11 = iArr[i10];
            cputf8Arr[i10] = new CPUTF8[i11];
            i7 += i11;
        }
        CPUTF8[] cputf8Arr2 = new CPUTF8[i7];
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        for (int i12 = 0; i12 < i7; i12++) {
            cputf8Arr2[i12] = this.segment.getCpBands().cpUTF8Value(iArrDecodeBandInt[i12]);
        }
        int i13 = 0;
        for (int i14 = 0; i14 < iArr.length; i14++) {
            int i15 = iArr[i14];
            CPUTF8[] cputf8Arr3 = new CPUTF8[i15];
            cputf8Arr[i14] = cputf8Arr3;
            System.arraycopy(cputf8Arr2, i13, cputf8Arr3, 0, i15);
            i13 += i15;
        }
        return cputf8Arr;
    }

    public long[][] parseFlags(String str, InputStream inputStream, int[] iArr, BHSDCodec bHSDCodec, boolean z10) {
        BHSDCodec bHSDCodec2;
        BHSDCodec bHSDCodec3;
        if (z10) {
            bHSDCodec3 = bHSDCodec;
            bHSDCodec2 = bHSDCodec3;
        } else {
            bHSDCodec2 = bHSDCodec;
            bHSDCodec3 = null;
        }
        return parseFlags(str, inputStream, iArr, bHSDCodec3, bHSDCodec2);
    }

    public int[][] decodeBandInt(String str, InputStream inputStream, BHSDCodec bHSDCodec, int[] iArr) {
        int length = iArr.length;
        int[][] iArr2 = new int[length][];
        int i7 = 0;
        for (int i10 : iArr) {
            i7 += i10;
        }
        int[] iArrDecodeBandInt = decodeBandInt(str, inputStream, bHSDCodec, i7);
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            if (i13 <= iArrDecodeBandInt.length) {
                iArr2[i12] = new int[i13];
                int i14 = 0;
                while (true) {
                    int[] iArr3 = iArr2[i12];
                    if (i14 < iArr3.length) {
                        iArr3[i14] = iArrDecodeBandInt[i11];
                        i11++;
                        i14++;
                    }
                }
            } else {
                throw new IOException("Counts value exceeds length of twoDResult");
            }
        }
        return iArr2;
    }
}

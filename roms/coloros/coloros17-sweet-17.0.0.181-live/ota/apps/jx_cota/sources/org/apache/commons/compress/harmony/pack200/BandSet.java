package org.apache.commons.compress.harmony.pack200;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.IntStream;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public abstract class BandSet {
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    private static final int[] effortThresholds = {0, 0, TarArchiveEntry.MILLIS_PER_SECOND, 500, 100, 100, 100, 100, 100, 0};
    private long[] canonicalLargest;
    private long[] canonicalSmallest;
    final int effort;
    protected final SegmentHeader segmentHeader;

    public class BandAnalysisResults {
        private Codec betterCodec;
        private byte[] encodedBand;
        private int[] extraMetadata;
        private int numCodecsTried;
        private int saved;

        public BandAnalysisResults() {
        }

        public static /* synthetic */ int access$408(BandAnalysisResults bandAnalysisResults) {
            int i7 = bandAnalysisResults.numCodecsTried;
            bandAnalysisResults.numCodecsTried = i7 + 1;
            return i7;
        }

        public static /* synthetic */ int access$412(BandAnalysisResults bandAnalysisResults, int i7) {
            int i10 = bandAnalysisResults.numCodecsTried + i7;
            bandAnalysisResults.numCodecsTried = i10;
            return i10;
        }

        public static /* synthetic */ int access$612(BandAnalysisResults bandAnalysisResults, int i7) {
            int i10 = bandAnalysisResults.saved + i7;
            bandAnalysisResults.saved = i10;
            return i10;
        }
    }

    public class BandData {
        private double averageAbsoluteDelta;
        private double averageAbsoluteValue;
        private final int[] band;
        private int deltaIsAscending;
        private Map<Integer, Integer> distinctValues;
        private int largest;
        private int largestDelta;
        private int smallDeltaCount;
        private int smallest;
        private int smallestDelta;

        public BandData(int[] iArr) {
            this.smallest = Integer.MAX_VALUE;
            this.largest = Integer.MIN_VALUE;
            this.band = iArr;
            for (int i7 = 0; i7 < iArr.length; i7++) {
                int i10 = iArr[i7];
                if (i10 < this.smallest) {
                    this.smallest = i10;
                }
                if (i10 > this.largest) {
                    this.largest = i10;
                }
                if (i7 != 0) {
                    int i11 = i10 - iArr[i7 - 1];
                    if (i11 < this.smallestDelta) {
                        this.smallestDelta = i11;
                    }
                    if (i11 > this.largestDelta) {
                        this.largestDelta = i11;
                    }
                    if (i11 >= 0) {
                        this.deltaIsAscending++;
                    }
                    this.averageAbsoluteDelta = (((double) Math.abs(i11)) / ((double) (iArr.length - 1))) + this.averageAbsoluteDelta;
                    if (Math.abs(i11) < 256) {
                        this.smallDeltaCount++;
                    }
                } else {
                    int i12 = iArr[0];
                    this.smallestDelta = i12;
                    this.largestDelta = i12;
                }
                this.averageAbsoluteValue = (((double) Math.abs(iArr[i7])) / ((double) iArr.length)) + this.averageAbsoluteValue;
                if (BandSet.this.effort > 3) {
                    if (this.distinctValues == null) {
                        this.distinctValues = new HashMap();
                    }
                    Integer numValueOf = Integer.valueOf(iArr[i7]);
                    Integer num = this.distinctValues.get(numValueOf);
                    this.distinctValues.put(numValueOf, num == null ? 1 : Integer.valueOf(num.intValue() + 1));
                }
            }
        }

        public boolean anyNegatives() {
            return this.smallest < 0;
        }

        public boolean mainlyPositiveDeltas() {
            return ((float) this.deltaIsAscending) / ((float) this.band.length) > 0.95f;
        }

        public boolean mainlySmallDeltas() {
            return ((float) this.smallDeltaCount) / ((float) this.band.length) > 0.7f;
        }

        public int numDistinctValues() {
            Map<Integer, Integer> map = this.distinctValues;
            return map == null ? this.band.length : map.size();
        }

        public boolean wellCorrelated() {
            return this.averageAbsoluteDelta * 3.1d < this.averageAbsoluteValue;
        }
    }

    public BandSet(int i7, SegmentHeader segmentHeader) {
        this.effort = i7;
        this.segmentHeader = segmentHeader;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:44:0x0102  */
    /* JADX WARN: Code duplicated, block: B:45:0x0126  */
    /* JADX WARN: Code duplicated, block: B:47:0x012c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0150  */
    /* JADX WARN: Code duplicated, block: B:51:0x0185  */
    /* JADX WARN: Code duplicated, block: B:54:0x0193  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a5 A[EDGE_INSN: B:59:0x01a5->B:56:0x01a5 BREAK  A[LOOP:1: B:53:0x0191->B:60:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:? A[LOOP:1: B:53:0x0191->B:60:?, LOOP_END, SYNTHETIC] */
    private BandAnalysisResults analyseBand(String str, int[] iArr, BHSDCodec bHSDCodec) {
        BandSet bandSet;
        String str2;
        int[] iArr2;
        BHSDCodec bHSDCodec2;
        ArrayList arrayList;
        int size;
        int i7;
        BandAnalysisResults bandAnalysisResults = new BandAnalysisResults();
        if (this.canonicalLargest == null) {
            this.canonicalLargest = new long[116];
            this.canonicalSmallest = new long[116];
            int i10 = 1;
            while (true) {
                long[] jArr = this.canonicalLargest;
                if (i10 >= jArr.length) {
                    break;
                }
                jArr[i10] = CodecEncoding.getCanonicalCodec(i10).largest();
                this.canonicalSmallest[i10] = CodecEncoding.getCanonicalCodec(i10).smallest();
                i10++;
            }
        }
        BandData bandData = new BandData(iArr);
        byte[] bArrEncode = bHSDCodec.encode(iArr);
        bandAnalysisResults.encodedBand = bArrEncode;
        if (bArrEncode.length > (iArr.length + 23) - (this.effort * 2)) {
            if (!bandData.anyNegatives()) {
                long j = bandData.largest;
                BHSDCodec bHSDCodec3 = Codec.BYTE1;
                if (j <= bHSDCodec3.largest()) {
                    bandAnalysisResults.encodedBand = bHSDCodec3.encode(iArr);
                    bandAnalysisResults.betterCodec = bHSDCodec3;
                    return bandAnalysisResults;
                }
            }
            if (this.effort <= 3 || str.equals("POPULATION")) {
                bandSet = this;
                str2 = str;
                iArr2 = iArr;
                bHSDCodec2 = bHSDCodec;
                arrayList = new ArrayList();
                if (bandData.mainlyPositiveDeltas() && bandData.mainlySmallDeltas()) {
                    arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs2);
                }
                if (bandData.wellCorrelated()) {
                    if (bandData.mainlyPositiveDeltas()) {
                        arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs1);
                        arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs3);
                        arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs4);
                        arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs5);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs1);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs3);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs4);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs5);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs2);
                    } else {
                        arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs1);
                        arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs3);
                        arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs2);
                        arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs4);
                        arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs5);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaSignedCodecs1);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaSignedCodecs2);
                    }
                } else if (bandData.anyNegatives()) {
                    arrayList.add(CanonicalCodecFamilies.nonDeltaSignedCodecs1);
                    arrayList.add(CanonicalCodecFamilies.nonDeltaSignedCodecs2);
                    arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs1);
                    arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs2);
                    arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs3);
                    arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs4);
                    arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs5);
                } else {
                    arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs1);
                    arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs3);
                    arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs4);
                    arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs5);
                    arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs2);
                    arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs1);
                    arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs3);
                    arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs4);
                    arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs5);
                }
                if (str2.equalsIgnoreCase("cpint")) {
                    System.out.print("");
                }
                size = arrayList.size();
                i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    bandSet.tryCodecs(str2, iArr2, bHSDCodec2, bandData, bandAnalysisResults, bArrEncode, (BHSDCodec[]) obj);
                    if (bandSet.timeToStop(bandAnalysisResults)) {
                        break;
                    }
                }
            } else {
                int iNumDistinctValues = bandData.numDistinctValues();
                float length = iNumDistinctValues / iArr.length;
                if (iNumDistinctValues >= 100) {
                    double d = length;
                    if (d >= 0.02d && (this.effort <= 6 || d >= 0.04d)) {
                        bandSet = this;
                        str2 = str;
                        iArr2 = iArr;
                        bHSDCodec2 = bHSDCodec;
                    }
                    arrayList = new ArrayList();
                    if (bandData.mainlyPositiveDeltas()) {
                        arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs2);
                    }
                    if (bandData.wellCorrelated()) {
                        if (bandData.mainlyPositiveDeltas()) {
                            arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs1);
                            arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs3);
                            arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs4);
                            arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs5);
                            arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs1);
                            arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs3);
                            arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs4);
                            arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs5);
                            arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs2);
                        } else {
                            arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs1);
                            arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs3);
                            arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs2);
                            arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs4);
                            arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs5);
                            arrayList.add(CanonicalCodecFamilies.nonDeltaSignedCodecs1);
                            arrayList.add(CanonicalCodecFamilies.nonDeltaSignedCodecs2);
                        }
                    } else if (bandData.anyNegatives()) {
                        arrayList.add(CanonicalCodecFamilies.nonDeltaSignedCodecs1);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaSignedCodecs2);
                        arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs1);
                        arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs2);
                        arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs3);
                        arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs4);
                        arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs5);
                    } else {
                        arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs1);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs3);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs4);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs5);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs2);
                        arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs1);
                        arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs3);
                        arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs4);
                        arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs5);
                    }
                    if (str2.equalsIgnoreCase("cpint")) {
                        System.out.print("");
                    }
                    size = arrayList.size();
                    i7 = 0;
                    while (i7 < size) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        bandSet.tryCodecs(str2, iArr2, bHSDCodec2, bandData, bandAnalysisResults, bArrEncode, (BHSDCodec[]) obj2);
                        if (bandSet.timeToStop(bandAnalysisResults)) {
                            break;
                            break;
                        }
                    }
                }
                bandSet = this;
                str2 = str;
                iArr2 = iArr;
                bHSDCodec2 = bHSDCodec;
                bandSet.encodeWithPopulationCodec(str2, iArr2, bHSDCodec2, bandData, bandAnalysisResults);
                if (!bandSet.timeToStop(bandAnalysisResults)) {
                    arrayList = new ArrayList();
                    if (bandData.mainlyPositiveDeltas()) {
                        arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs2);
                    }
                    if (bandData.wellCorrelated()) {
                        if (bandData.mainlyPositiveDeltas()) {
                            arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs1);
                            arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs3);
                            arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs4);
                            arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs5);
                            arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs1);
                            arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs3);
                            arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs4);
                            arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs5);
                            arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs2);
                        } else {
                            arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs1);
                            arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs3);
                            arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs2);
                            arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs4);
                            arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs5);
                            arrayList.add(CanonicalCodecFamilies.nonDeltaSignedCodecs1);
                            arrayList.add(CanonicalCodecFamilies.nonDeltaSignedCodecs2);
                        }
                    } else if (bandData.anyNegatives()) {
                        arrayList.add(CanonicalCodecFamilies.nonDeltaSignedCodecs1);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaSignedCodecs2);
                        arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs1);
                        arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs2);
                        arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs3);
                        arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs4);
                        arrayList.add(CanonicalCodecFamilies.deltaSignedCodecs5);
                    } else {
                        arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs1);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs3);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs4);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs5);
                        arrayList.add(CanonicalCodecFamilies.nonDeltaUnsignedCodecs2);
                        arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs1);
                        arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs3);
                        arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs4);
                        arrayList.add(CanonicalCodecFamilies.deltaUnsignedCodecs5);
                    }
                    if (str2.equalsIgnoreCase("cpint")) {
                        System.out.print("");
                    }
                    size = arrayList.size();
                    i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList.get(i7);
                        i7++;
                        bandSet.tryCodecs(str2, iArr2, bHSDCodec2, bandData, bandAnalysisResults, bArrEncode, (BHSDCodec[]) obj3);
                        if (bandSet.timeToStop(bandAnalysisResults)) {
                            break;
                            break;
                        }
                    }
                }
            }
        }
        return bandAnalysisResults;
    }

    private void encodeWithPopulationCodec(String str, int[] iArr, BHSDCodec bHSDCodec, BandData bandData, BandAnalysisResults bandAnalysisResults) {
        byte[] bArrEncode;
        int l2;
        Codec codec;
        Codec codec2;
        int i7;
        BandAnalysisResults.access$412(bandAnalysisResults, 3);
        final Map map = bandData.distinctValues;
        ArrayList arrayList = new ArrayList();
        map.forEach(new d(map, arrayList, 0));
        if (map.size() > 255) {
            arrayList.sort(new Comparator() { // from class: org.apache.commons.compress.harmony.pack200.e
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return BandSet.lambda$encodeWithPopulationCodec$2(map, (Integer) obj, (Integer) obj2);
                }
            });
        }
        HashMap map2 = new HashMap();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            map2.put((Integer) arrayList.get(i10), Integer.valueOf(i10));
        }
        IntList intList = new IntList();
        int[] iArr2 = new int[iArr.length];
        int i11 = 0;
        while (true) {
            if (i11 >= iArr.length) {
                break;
            }
            Integer num = (Integer) map2.get(Integer.valueOf(iArr[i11]));
            if (num == null) {
                iArr2[i11] = 0;
                intList.add(iArr[i11]);
            } else {
                iArr2[i11] = num.intValue() + 1;
            }
            i11++;
        }
        arrayList.add((Integer) arrayList.get(arrayList.size() - 1));
        int[] iArrIntegerListToArray = integerListToArray(arrayList);
        int[] array = intList.toArray();
        BandAnalysisResults bandAnalysisResultsAnalyseBand = analyseBand("POPULATION", iArrIntegerListToArray, bHSDCodec);
        BandAnalysisResults bandAnalysisResultsAnalyseBand2 = analyseBand("POPULATION", array, bHSDCodec);
        int size = arrayList.size() - 1;
        if (size < 256) {
            bArrEncode = Codec.BYTE1.encode(iArr2);
            l2 = 0;
            i7 = 1;
            codec2 = null;
        } else {
            BandAnalysisResults bandAnalysisResultsAnalyseBand3 = analyseBand("POPULATION", iArr2, bHSDCodec);
            Codec codec3 = bandAnalysisResultsAnalyseBand3.betterCodec;
            bArrEncode = bandAnalysisResultsAnalyseBand3.encodedBand;
            if (codec3 == null) {
                codec3 = bHSDCodec;
            }
            BHSDCodec bHSDCodec2 = (BHSDCodec) codec3;
            l2 = bHSDCodec2.getL();
            int h3 = bHSDCodec2.getH();
            int s9 = bHSDCodec2.getS();
            int b10 = bHSDCodec2.getB();
            boolean zIsDelta = bHSDCodec2.isDelta();
            if (s9 == 0 && !zIsDelta) {
                if (b10 > 1) {
                    codec = codec3;
                    if (new BHSDCodec(b10 - 1, h3).largest() >= size) {
                    }
                } else {
                    codec = codec3;
                }
                switch (l2) {
                    case 4:
                        codec2 = codec;
                        i7 = 1;
                        break;
                    case 8:
                        codec2 = codec;
                        i7 = 2;
                        break;
                    case 16:
                        codec2 = codec;
                        i7 = 3;
                        break;
                    case 32:
                        i7 = 4;
                        codec2 = codec;
                        break;
                    case 64:
                        i7 = 5;
                        codec2 = codec;
                        break;
                    case 128:
                        i7 = 6;
                        codec2 = codec;
                        break;
                    case 192:
                        i7 = 7;
                        codec2 = codec;
                        break;
                    case 224:
                        i7 = 8;
                        codec2 = codec;
                        break;
                    case 240:
                        i7 = 9;
                        codec2 = codec;
                        break;
                    case 248:
                        i7 = 10;
                        codec2 = codec;
                        break;
                    case 252:
                        i7 = 11;
                        codec2 = codec;
                        break;
                }
            } else {
                codec = codec3;
            }
            codec2 = codec;
            i7 = 0;
        }
        byte[] bArr = bandAnalysisResultsAnalyseBand.encodedBand;
        byte[] bArr2 = bandAnalysisResultsAnalyseBand2.encodedBand;
        Codec codec4 = bandAnalysisResultsAnalyseBand.betterCodec;
        Codec codec5 = bandAnalysisResultsAnalyseBand2.betterCodec;
        int i12 = (i7 * 4) + (codec4 != null ? 0 : 1) + 141 + (codec5 == null ? 2 : 0);
        IntList intList2 = new IntList(3);
        if (codec4 != null) {
            IntStream.of(CodecEncoding.getSpecifier(codec4, null)).forEach(new f(0, intList2));
        }
        if (i7 == 0) {
            IntStream.of(CodecEncoding.getSpecifier(codec2, null)).forEach(new f(0, intList2));
        }
        if (codec5 != null) {
            IntStream.of(CodecEncoding.getSpecifier(codec5, null)).forEach(new f(0, intList2));
        }
        int[] array2 = intList2.toArray();
        byte[] bArrEncode2 = Codec.UNSIGNED5.encode(array2);
        byte[] bArrEncode3 = bHSDCodec.encode(new int[]{bHSDCodec.isSigned() ? (-1) - i12 : i12 + bHSDCodec.getL()});
        int length = bArrEncode3.length + bArr.length + bArrEncode.length + bArr2.length;
        if (bArrEncode2.length + length < bandAnalysisResults.encodedBand.length) {
            BandAnalysisResults.access$612(bandAnalysisResults, bandAnalysisResults.encodedBand.length - (bArrEncode2.length + length));
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArrEncode3, 0, bArr3, 0, bArrEncode3.length);
            System.arraycopy(bArr, 0, bArr3, bArrEncode3.length, bArr.length);
            System.arraycopy(bArrEncode, 0, bArr3, bArrEncode3.length + bArr.length, bArrEncode.length);
            System.arraycopy(bArr2, 0, bArr3, bArrEncode3.length + bArr.length + bArrEncode.length, bArr2.length);
            bandAnalysisResults.encodedBand = bArr3;
            bandAnalysisResults.extraMetadata = array2;
            if (l2 != 0) {
                bandAnalysisResults.betterCodec = new PopulationCodec(codec4, l2, codec5);
            } else {
                bandAnalysisResults.betterCodec = new PopulationCodec(codec4, codec2, codec5);
            }
        }
    }

    private long[] flatten(long[][] jArr) {
        int length = 0;
        for (long[] jArr2 : jArr) {
            length += jArr2.length;
        }
        long[] jArr3 = new long[length];
        int i7 = 0;
        for (long[] jArr4 : jArr) {
            for (long j : jArr4) {
                jArr3[i7] = j;
                i7++;
            }
        }
        return jArr3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$encodeFlags$0(long[] jArr, int i7) {
        return (int) jArr[i7];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$encodeWithPopulationCodec$1(Map map, List list, Integer num, Integer num2) {
        if (num2.intValue() > 2 || map.size() < 256) {
            list.add(num);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$encodeWithPopulationCodec$2(Map map, Integer num, Integer num2) {
        return ((Integer) map.get(num2)).compareTo((Integer) map.get(num));
    }

    private boolean timeToStop(BandAnalysisResults bandAnalysisResults) {
        if (this.effort > 6) {
            return bandAnalysisResults.numCodecsTried >= this.effort * 2;
        }
        return bandAnalysisResults.numCodecsTried >= this.effort;
    }

    private void tryCodecs(String str, int[] iArr, BHSDCodec bHSDCodec, BandData bandData, BandAnalysisResults bandAnalysisResults, byte[] bArr, BHSDCodec[] bHSDCodecArr) {
        for (BHSDCodec bHSDCodec2 : bHSDCodecArr) {
            if (bHSDCodec2.equals(bHSDCodec)) {
                return;
            }
            if (bHSDCodec2.isDelta()) {
                if (bHSDCodec2.largest() >= bandData.largestDelta && bHSDCodec2.smallest() <= bandData.smallestDelta && bHSDCodec2.largest() >= bandData.largest && bHSDCodec2.smallest() <= bandData.smallest) {
                    byte[] bArrEncode = bHSDCodec2.encode(iArr);
                    BandAnalysisResults.access$408(bandAnalysisResults);
                    int length = (bArr.length - bArrEncode.length) - bHSDCodec.encode(CodecEncoding.getSpecifier(bHSDCodec2, null)).length;
                    if (length > bandAnalysisResults.saved) {
                        bandAnalysisResults.betterCodec = bHSDCodec2;
                        bandAnalysisResults.encodedBand = bArrEncode;
                        bandAnalysisResults.saved = length;
                    }
                }
            } else if (bHSDCodec2.largest() >= bandData.largest && bHSDCodec2.smallest() <= bandData.smallest) {
                byte[] bArrEncode2 = bHSDCodec2.encode(iArr);
                BandAnalysisResults.access$408(bandAnalysisResults);
                int length2 = (bArr.length - bArrEncode2.length) - bHSDCodec.encode(CodecEncoding.getSpecifier(bHSDCodec2, null)).length;
                if (length2 > bandAnalysisResults.saved) {
                    bandAnalysisResults.betterCodec = bHSDCodec2;
                    bandAnalysisResults.encodedBand = bArrEncode2;
                    bandAnalysisResults.saved = length2;
                }
            }
            if (timeToStop(bandAnalysisResults)) {
                return;
            }
        }
    }

    public int[] cpEntryListToArray(List<? extends ConstantPoolEntry> list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i7 = 0; i7 < size; i7++) {
            int index = list.get(i7).getIndex();
            iArr[i7] = index;
            if (index < 0) {
                throw new IllegalArgumentException("Index should be > 0");
            }
        }
        return iArr;
    }

    public int[] cpEntryOrNullListToArray(List<? extends ConstantPoolEntry> list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i7 = 0; i7 < size; i7++) {
            ConstantPoolEntry constantPoolEntry = list.get(i7);
            iArr[i7] = constantPoolEntry == null ? 0 : constantPoolEntry.getIndex() + 1;
            if (constantPoolEntry != null && constantPoolEntry.getIndex() < 0) {
                throw new IllegalArgumentException("Index should be > 0");
            }
        }
        return iArr;
    }

    public byte[] encodeBandInt(String str, int[] iArr, BHSDCodec bHSDCodec) {
        byte[] bArrEncode;
        int i7 = this.effort;
        if (i7 <= 1 || iArr.length < effortThresholds[i7]) {
            bArrEncode = null;
        } else {
            BandAnalysisResults bandAnalysisResultsAnalyseBand = analyseBand(str, iArr, bHSDCodec);
            Codec codec = bandAnalysisResultsAnalyseBand.betterCodec;
            bArrEncode = bandAnalysisResultsAnalyseBand.encodedBand;
            if (codec != null) {
                if (codec instanceof BHSDCodec) {
                    int[] specifier = CodecEncoding.getSpecifier(codec, bHSDCodec);
                    int i10 = specifier[0];
                    if (specifier.length > 1) {
                        for (int i11 = 1; i11 < specifier.length; i11++) {
                            this.segmentHeader.appendBandCodingSpecifier(specifier[i11]);
                        }
                    }
                    byte[] bArrEncode2 = bHSDCodec.encode(new int[]{bHSDCodec.isSigned() ? (-1) - i10 : bHSDCodec.getL() + i10});
                    byte[] bArr = new byte[bArrEncode2.length + bArrEncode.length];
                    System.arraycopy(bArrEncode2, 0, bArr, 0, bArrEncode2.length);
                    System.arraycopy(bArrEncode, 0, bArr, bArrEncode2.length, bArrEncode.length);
                    return bArr;
                }
                if (codec instanceof PopulationCodec) {
                    IntStream intStreamOf = IntStream.of(bandAnalysisResultsAnalyseBand.extraMetadata);
                    SegmentHeader segmentHeader = this.segmentHeader;
                    Objects.requireNonNull(segmentHeader);
                    intStreamOf.forEach(new f(1, segmentHeader));
                    return bArrEncode;
                }
                boolean z10 = codec instanceof RunCodec;
            }
        }
        if (iArr.length <= 0) {
            return EMPTY_BYTE_ARRAY;
        }
        if (bArrEncode == null) {
            bArrEncode = bHSDCodec.encode(iArr);
        }
        int i12 = iArr[0];
        if (bHSDCodec.getB() != 1) {
            if (bHSDCodec.isSigned() && i12 >= -256 && i12 <= -1) {
                byte[] bArrEncode3 = bHSDCodec.encode(new int[]{(-1) - CodecEncoding.getSpecifierForDefaultCodec(bHSDCodec)});
                byte[] bArr2 = new byte[bArrEncode3.length + bArrEncode.length];
                System.arraycopy(bArrEncode3, 0, bArr2, 0, bArrEncode3.length);
                System.arraycopy(bArrEncode, 0, bArr2, bArrEncode3.length, bArrEncode.length);
                return bArr2;
            }
            if (!bHSDCodec.isSigned() && i12 >= bHSDCodec.getL() && i12 <= bHSDCodec.getL() + 255) {
                byte[] bArrEncode4 = bHSDCodec.encode(new int[]{bHSDCodec.getL() + CodecEncoding.getSpecifierForDefaultCodec(bHSDCodec)});
                byte[] bArr3 = new byte[bArrEncode4.length + bArrEncode.length];
                System.arraycopy(bArrEncode4, 0, bArr3, 0, bArrEncode4.length);
                System.arraycopy(bArrEncode, 0, bArr3, bArrEncode4.length, bArrEncode.length);
                return bArr3;
            }
        }
        return bArrEncode;
    }

    public byte[] encodeFlags(String str, long[] jArr, BHSDCodec bHSDCodec, BHSDCodec bHSDCodec2, boolean z10) {
        if (!z10) {
            int[] iArr = new int[jArr.length];
            Arrays.setAll(iArr, new h(0, jArr));
            return encodeBandInt(str, iArr, bHSDCodec);
        }
        int[] iArr2 = new int[jArr.length];
        int[] iArr3 = new int[jArr.length];
        for (int i7 = 0; i7 < jArr.length; i7++) {
            long j = jArr[i7];
            iArr2[i7] = (int) (j >> 32);
            iArr3[i7] = (int) j;
        }
        byte[] bArrEncodeBandInt = encodeBandInt(str, iArr2, bHSDCodec2);
        byte[] bArrEncodeBandInt2 = encodeBandInt(str, iArr3, bHSDCodec);
        byte[] bArr = new byte[bArrEncodeBandInt.length + bArrEncodeBandInt2.length];
        System.arraycopy(bArrEncodeBandInt, 0, bArr, 0, bArrEncodeBandInt.length);
        System.arraycopy(bArrEncodeBandInt2, 0, bArr, bArrEncodeBandInt.length + 1, bArrEncodeBandInt2.length);
        return bArr;
    }

    public byte[] encodeScalar(int i7, BHSDCodec bHSDCodec) {
        return bHSDCodec.encode(i7);
    }

    public int[] integerListToArray(List<Integer> list) {
        return list.stream().mapToInt(new a(2)).toArray();
    }

    public long[] longListToArray(List<Long> list) {
        return list.stream().mapToLong(new g()).toArray();
    }

    public abstract void pack(OutputStream outputStream);

    public byte[] encodeScalar(int[] iArr, BHSDCodec bHSDCodec) {
        return bHSDCodec.encode(iArr);
    }

    public byte[] encodeFlags(String str, long[][] jArr, BHSDCodec bHSDCodec, BHSDCodec bHSDCodec2, boolean z10) {
        return encodeFlags(str, flatten(jArr), bHSDCodec, bHSDCodec2, z10);
    }
}

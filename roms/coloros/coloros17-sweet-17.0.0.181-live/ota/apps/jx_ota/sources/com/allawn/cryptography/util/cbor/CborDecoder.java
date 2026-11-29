package com.allawn.cryptography.util.cbor;

import androidx.view.e;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CborDecoder {
    private final InputStream mInputStream;
    private int mLastTag = -1;

    /* JADX INFO: renamed from: com.allawn.cryptography.util.cbor.CborDecoder$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$allawn$cryptography$util$cbor$AdditionalInformationEnum;

        static {
            int[] iArr = new int[AdditionalInformationEnum.values().length];
            $SwitchMap$com$allawn$cryptography$util$cbor$AdditionalInformationEnum = iArr;
            try {
                iArr[AdditionalInformationEnum.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$AdditionalInformationEnum[AdditionalInformationEnum.ONE_BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$AdditionalInformationEnum[AdditionalInformationEnum.TWO_BYTES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$AdditionalInformationEnum[AdditionalInformationEnum.FOUR_BYTES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$AdditionalInformationEnum[AdditionalInformationEnum.EIGHT_BYTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$AdditionalInformationEnum[AdditionalInformationEnum.INDEFINITE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$AdditionalInformationEnum[AdditionalInformationEnum.RESERVED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public CborDecoder(InputStream inputStream) {
        this.mInputStream = inputStream;
    }

    private CborArray decodeArray(int i9, long j2) throws CborException {
        long jLongValue = getDecodeLength(i9).longValue();
        CborArray cborArray = new CborArray(j2);
        if (jLongValue == -1) {
            cborArray.setChunked(true);
            while (true) {
                CborObject cborObjectDecodeNext = decodeNext();
                if (cborObjectDecodeNext == null) {
                    throw new CborException("Unexpected end of stream");
                }
                if (!new CborOther(CborOtherEnum.BREAK).equals(cborObjectDecodeNext)) {
                    cborArray.add(cborObjectDecodeNext);
                }
            }
        } else {
            for (long j3 = 0; j3 < jLongValue; j3++) {
                CborObject cborObjectDecodeNext2 = decodeNext();
                if (cborObjectDecodeNext2 == null) {
                    throw new CborException("Unexpected end of stream");
                }
                cborArray.add(cborObjectDecodeNext2);
            }
        }
        return cborArray;
    }

    private CborByteString decodeByteString(int i9, long j2) throws CborException {
        long jLongValue = getDecodeLength(i9).longValue();
        if (jLongValue != -1) {
            return new CborByteString(read(jLongValue), j2);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            CborObject cborObjectDecodeNext = decodeNext();
            if (cborObjectDecodeNext == null) {
                throw new CborException("Unexpected end of stream");
            }
            int majorType = cborObjectDecodeNext.getMajorType();
            if (new CborOther(CborOtherEnum.BREAK).equals(cborObjectDecodeNext)) {
                return new CborByteString(byteArrayOutputStream.toByteArray(), j2);
            }
            if (majorType != 2) {
                throw new CborException(e.f(majorType, "Unexpected major type "));
            }
            byte[] value = ((CborByteString) cborObjectDecodeNext).getValue();
            if (value != null) {
                byteArrayOutputStream.write(value, 0, value.length);
            }
        }
    }

    private CborDoublePrecisionFloat decodeDoublePrecisionFloat(long j2) throws CborException {
        byte[] bArr = read(8L);
        return new CborDoublePrecisionFloat(Double.longBitsToDouble((((((((((((((((long) (bArr[0] & 255)) << 8) | ((long) (bArr[1] & 255))) << 8) | ((long) (bArr[2] & 255))) << 8) | ((long) (bArr[3] & 255))) << 8) | ((long) (bArr[4] & 255))) << 8) | ((long) (bArr[5] & 255))) << 8) | ((long) (bArr[6] & 255))) << 8) | ((long) (bArr[7] & 255))), j2);
    }

    private CborHalfPrecisionFloat decodeHalfPrecisionFloat(long j2) throws CborException {
        byte[] bArr = read(2L);
        return new CborHalfPrecisionFloat(shortBitsToFloat((short) (((short) (bArr[1] & 255)) | ((short) ((bArr[0] & 255) << 8)))), j2);
    }

    private CborMap decodeMap(int i9, long j2) throws CborException {
        long jLongValue = getDecodeLength(i9).longValue();
        CborMap cborMap = new CborMap(j2);
        if (jLongValue == -1) {
            cborMap.setChunked(true);
            while (true) {
                CborObject cborObjectDecodeNext = decodeNext();
                if (new CborOther(CborOtherEnum.BREAK).equals(cborObjectDecodeNext)) {
                    break;
                }
                CborObject cborObjectDecodeNext2 = decodeNext();
                if (cborObjectDecodeNext == null || cborObjectDecodeNext2 == null) {
                    throw new CborException("Unexpected end of stream");
                }
                if (cborMap.containsKey(cborObjectDecodeNext)) {
                    throw new CborException("Duplicate key found in map");
                }
                cborMap.put(cborObjectDecodeNext, cborObjectDecodeNext2);
            }
        } else {
            for (long j3 = 0; j3 < jLongValue; j3++) {
                CborObject cborObjectDecodeNext3 = decodeNext();
                CborObject cborObjectDecodeNext4 = decodeNext();
                if (cborObjectDecodeNext3 == null || cborObjectDecodeNext4 == null) {
                    throw new CborException("Unexpected end of stream");
                }
                if (cborMap.containsKey(cborObjectDecodeNext3)) {
                    throw new CborException("Duplicate key found in map");
                }
                cborMap.put(cborObjectDecodeNext3, cborObjectDecodeNext4);
            }
        }
        return cborMap;
    }

    private CborNegativeInteger decodeNegativeInteger(int i9, long j2) throws CborException {
        return new CborNegativeInteger(BigInteger.valueOf(-1L).subtract(getDecodeLength(i9)), j2);
    }

    private CborOther decodeOther(int i9, long j2) throws CborException {
        CborOtherEnum type = CborOtherEnum.getType(i9);
        if (type != CborOtherEnum.SIMPLE_VALUE) {
            if (type == CborOtherEnum.SIMPLE_VALUE_FOLLOWING_BYTE) {
                return new CborSimpleValue(read());
            }
            if (type == CborOtherEnum.IEEE_754_HALF_PRECISION_FLOAT) {
                return decodeHalfPrecisionFloat(j2);
            }
            if (type == CborOtherEnum.IEEE_754_SINGLE_PRECISION_FLOAT) {
                return decodeSimplePrecisionFloat(j2);
            }
            if (type == CborOtherEnum.IEEE_754_DOUBLE_PRECISION_FLOAT) {
                return decodeDoublePrecisionFloat(j2);
            }
            CborOtherEnum cborOtherEnum = CborOtherEnum.BREAK;
            if (type == cborOtherEnum) {
                return new CborOther(cborOtherEnum, j2);
            }
            throw new CborException("Not implemented");
        }
        CborSimpleValueEnum type2 = CborSimpleValueEnum.getType(i9);
        CborSimpleValueEnum cborSimpleValueEnum = CborSimpleValueEnum.FALSE;
        if (type2 == cborSimpleValueEnum) {
            return new CborSimpleValue(cborSimpleValueEnum, j2);
        }
        CborSimpleValueEnum cborSimpleValueEnum2 = CborSimpleValueEnum.TRUE;
        if (type2 == cborSimpleValueEnum2) {
            return new CborSimpleValue(cborSimpleValueEnum2, j2);
        }
        CborSimpleValueEnum cborSimpleValueEnum3 = CborSimpleValueEnum.NULL;
        if (type2 == cborSimpleValueEnum3) {
            return new CborSimpleValue(cborSimpleValueEnum3, j2);
        }
        CborSimpleValueEnum cborSimpleValueEnum4 = CborSimpleValueEnum.UNDEFINED;
        if (type2 == cborSimpleValueEnum4) {
            return new CborSimpleValue(cborSimpleValueEnum4, j2);
        }
        if (type2 == CborSimpleValueEnum.UNASSIGNED) {
            return new CborSimpleValue(i9 & 31, j2);
        }
        throw new CborException("Not implemented");
    }

    private CborSimplePrecisionFloat decodeSimplePrecisionFloat(long j2) throws CborException {
        byte[] bArr = read(4L);
        return new CborSimplePrecisionFloat(Float.intBitsToFloat((bArr[3] & 255) | ((((((bArr[0] & 255) << 8) | (bArr[1] & 255)) << 8) | (bArr[2] & 255)) << 8)), j2);
    }

    private CborTextString decodeTextString(int i9, long j2) throws CborException {
        long jLongValue = getDecodeLength(i9).longValue();
        if (jLongValue != -1) {
            return new CborTextString(new String(read(jLongValue), StandardCharsets.UTF_8), j2);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            CborObject cborObjectDecodeNext = decodeNext();
            if (cborObjectDecodeNext == null) {
                throw new CborException("Unexpected end of stream");
            }
            int majorType = cborObjectDecodeNext.getMajorType();
            if (new CborOther(CborOtherEnum.BREAK).equals(cborObjectDecodeNext)) {
                return new CborTextString(new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8), j2);
            }
            if (majorType != 3) {
                throw new CborException(e.f(majorType, "Unexpected major type "));
            }
            byte[] bytes = ((CborTextString) cborObjectDecodeNext).getValue().getBytes(StandardCharsets.UTF_8);
            byteArrayOutputStream.write(bytes, 0, bytes.length);
        }
    }

    private CborUnsignedInteger decodeUnsignedInteger(int i9, int i10) throws CborException {
        return new CborUnsignedInteger(getDecodeLength(i9), i10);
    }

    private BigInteger getDecodeLength(int i9) throws CborException {
        switch (AnonymousClass1.$SwitchMap$com$allawn$cryptography$util$cbor$AdditionalInformationEnum[AdditionalInformationEnum.getAdditionalInfo(i9).ordinal()]) {
            case 1:
                return BigInteger.valueOf(i9 & 31);
            case 2:
                return BigInteger.valueOf(read());
            case 3:
                byte[] bArr = read(2L);
                return BigInteger.valueOf(((long) (bArr[1] & 255)) | ((long) ((bArr[0] & 255) << 8)));
            case 4:
                byte[] bArr2 = read(4L);
                return BigInteger.valueOf(((long) (bArr2[3] & 255)) | ((long) ((bArr2[1] & 255) << 16)) | (((long) (bArr2[0] & 255)) << 24) | ((long) ((bArr2[2] & 255) << 8)));
            case 5:
                BigInteger bigInteger = BigInteger.ZERO;
                byte[] bArr3 = read(8L);
                return bigInteger.or(BigInteger.valueOf(bArr3[0] & 255).shiftLeft(56)).or(BigInteger.valueOf(bArr3[1] & 255).shiftLeft(48)).or(BigInteger.valueOf(bArr3[2] & 255).shiftLeft(40)).or(BigInteger.valueOf(bArr3[3] & 255).shiftLeft(32)).or(BigInteger.valueOf(bArr3[4] & 255).shiftLeft(24)).or(BigInteger.valueOf(bArr3[5] & 255).shiftLeft(16)).or(BigInteger.valueOf(bArr3[6] & 255).shiftLeft(8)).or(BigInteger.valueOf(bArr3[7] & 255));
            case 6:
                return BigInteger.valueOf(-1L);
            default:
                throw new CborException("Reserved additional information");
        }
    }

    private int read() throws CborException {
        try {
            int i9 = this.mInputStream.read();
            if (i9 != -1) {
                return i9;
            }
            throw new IOException("Unexpected end of stream");
        } catch (IOException e3) {
            throw new CborException(e3);
        }
    }

    private float shortBitsToFloat(short s3) {
        int i9;
        int i10;
        int i11 = Short.MIN_VALUE & s3;
        int i12 = ((65535 & s3) >>> 10) & 31;
        int i13 = s3 & 1023;
        if (i12 != 0) {
            i9 = i13 << 13;
            i10 = i12 == 31 ? 255 : i12 + 112;
        } else {
            if (i13 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i13 + 1056964608) - Float.intBitsToFloat(1056964608);
                return i11 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i10 = 0;
            i9 = 0;
        }
        return Float.intBitsToFloat((i10 << 23) | (i11 << 16) | i9);
    }

    public List<CborObject> decode() throws CborException {
        LinkedList linkedList = new LinkedList();
        while (true) {
            CborObject cborObjectDecodeNext = decodeNext();
            if (cborObjectDecodeNext == null) {
                return linkedList;
            }
            linkedList.add(cborObjectDecodeNext);
        }
    }

    public CborObject decodeNext() throws CborException {
        int i9 = this.mLastTag;
        this.mLastTag = -1;
        try {
            int i10 = this.mInputStream.read();
            if (i10 == -1) {
                return null;
            }
            int majorType = CborMajorType.getMajorType(i10);
            if (majorType == 0) {
                return decodeUnsignedInteger(i10, i9);
            }
            if (majorType == 1) {
                return decodeNegativeInteger(i10, i9);
            }
            if (majorType == 2) {
                return decodeByteString(i10, i9);
            }
            if (majorType == 3) {
                return decodeTextString(i10, i9);
            }
            if (majorType == 4) {
                return decodeArray(i10, i9);
            }
            if (majorType == 5) {
                return decodeMap(i10, i9);
            }
            if (majorType == 6) {
                long jLongValue = getDecodeLength(i10).longValue();
                if (CborTagType.isValid(jLongValue)) {
                    this.mLastTag = (int) jLongValue;
                }
                return decodeNext();
            }
            if (majorType == 7) {
                return decodeOther(i10, i9);
            }
            throw new CborException("Not implemented major type " + i10);
        } catch (IOException e3) {
            throw new CborException(e3);
        }
    }

    private byte[] read(long j2) throws CborException {
        if (j2 <= 2147483647L) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i9 = (int) j2;
            byte[] bArr = new byte[Math.min(i9, 4096)];
            while (i9 > 0) {
                try {
                    int i10 = this.mInputStream.read(bArr, 0, Math.min(i9, 4096));
                    if (i10 != -1) {
                        byteArrayOutputStream.write(bArr, 0, i10);
                        i9 -= i10;
                    } else {
                        throw new IOException("Unexpected end of stream");
                    }
                } catch (IOException e3) {
                    throw new CborException(e3);
                }
            }
            return byteArrayOutputStream.toByteArray();
        }
        throw new CborException("Decoding fixed size items is limited to Integer.MAX_VALUE");
    }
}

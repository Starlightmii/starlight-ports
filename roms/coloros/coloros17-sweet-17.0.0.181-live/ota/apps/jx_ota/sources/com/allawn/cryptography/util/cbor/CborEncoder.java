package com.allawn.cryptography.util.cbor;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class CborEncoder {
    private final OutputStream mOutputStream;

    /* JADX INFO: renamed from: com.allawn.cryptography.util.cbor.CborEncoder$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$allawn$cryptography$util$cbor$CborOtherEnum;
        static final /* synthetic */ int[] $SwitchMap$com$allawn$cryptography$util$cbor$CborSimpleValueEnum;

        static {
            int[] iArr = new int[CborSimpleValueEnum.values().length];
            $SwitchMap$com$allawn$cryptography$util$cbor$CborSimpleValueEnum = iArr;
            try {
                iArr[CborSimpleValueEnum.FALSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$CborSimpleValueEnum[CborSimpleValueEnum.NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$CborSimpleValueEnum[CborSimpleValueEnum.TRUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$CborSimpleValueEnum[CborSimpleValueEnum.UNDEFINED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$CborSimpleValueEnum[CborSimpleValueEnum.UNASSIGNED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$CborSimpleValueEnum[CborSimpleValueEnum.RESERVED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[CborOtherEnum.values().length];
            $SwitchMap$com$allawn$cryptography$util$cbor$CborOtherEnum = iArr2;
            try {
                iArr2[CborOtherEnum.BREAK.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$CborOtherEnum[CborOtherEnum.SIMPLE_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$CborOtherEnum[CborOtherEnum.RESERVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$CborOtherEnum[CborOtherEnum.IEEE_754_HALF_PRECISION_FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$CborOtherEnum[CborOtherEnum.IEEE_754_SINGLE_PRECISION_FLOAT.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$CborOtherEnum[CborOtherEnum.IEEE_754_DOUBLE_PRECISION_FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$allawn$cryptography$util$cbor$CborOtherEnum[CborOtherEnum.SIMPLE_VALUE_FOLLOWING_BYTE.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public CborEncoder(OutputStream outputStream) {
        this.mOutputStream = outputStream;
    }

    private void encodeNonCanonical(CborMap cborMap) throws CborException {
        for (CborObject cborObject : cborMap.keySet()) {
            encode(cborObject);
            encode(cborMap.get(cborObject));
        }
    }

    private void encodeSimpleValue(CborSimpleValue cborSimpleValue) throws CborException {
        switch (AnonymousClass1.$SwitchMap$com$allawn$cryptography$util$cbor$CborSimpleValueEnum[cborSimpleValue.getSimpleValueType().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                write(cborSimpleValue.getSimpleValueType().getValue() | 224);
                return;
            case 5:
                write(cborSimpleValue.getValue() | 224);
                return;
            case 6:
                return;
            default:
                throw new CborException("Encode invalid simple type: " + cborSimpleValue.getSimpleValueType());
        }
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1013)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:967)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    private void encodeTypeAndLength(int i9, long j2) throws CborException {
        encodeTypeAndLength(i9, BigInteger.valueOf(j2));
    }

    private void encodeTypeChunked(int i9) throws CborException {
        write((i9 << 5) | AdditionalInformationEnum.INDEFINITE.getValue());
    }

    private int halfFloatToIntBits(float f3) {
        int iFloatToIntBits = Float.floatToIntBits(f3);
        int i9 = (iFloatToIntBits >>> 16) & 32768;
        int i10 = (iFloatToIntBits + 4096) & CborTagType.MAX_VALUE;
        if (i10 >= 1199570944) {
            if ((Integer.MAX_VALUE & iFloatToIntBits) < 1199570944) {
                return i9 | 31743;
            }
            if (i10 < 2139095040) {
                return i9 | 31744;
            }
            return ((iFloatToIntBits & 8388607) >>> 13) | i9 | 31744;
        }
        if (i10 >= 947912704) {
            return ((i10 - 939524096) >>> 13) | i9;
        }
        if (i10 < 855638016) {
            return i9;
        }
        int i11 = (iFloatToIntBits & CborTagType.MAX_VALUE) >>> 23;
        return ((((iFloatToIntBits & 8388607) | 8388608) + (8388608 >>> (i11 - 102))) >>> (126 - i11)) | i9;
    }

    private void write(int i9) throws CborException {
        try {
            this.mOutputStream.write(i9);
        } catch (IOException e3) {
            throw new CborException(e3);
        }
    }

    public void encode(List<CborObject> list) throws CborException {
        Iterator<CborObject> it = list.iterator();
        while (it.hasNext()) {
            encode(it.next());
        }
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1013)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:967)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    private void encodeTypeAndLength(int i9, BigInteger bigInteger) throws CborException {
        int i10 = i9 << 5;
        if (bigInteger.compareTo(BigInteger.valueOf(24L)) < 0) {
            write(bigInteger.intValue() | i10);
            return;
        }
        if (bigInteger.compareTo(BigInteger.valueOf(256L)) < 0) {
            write((byte) (AdditionalInformationEnum.ONE_BYTE.getValue() | i10), (byte) bigInteger.intValue());
            return;
        }
        if (bigInteger.compareTo(BigInteger.valueOf(65536L)) < 0) {
            int value = AdditionalInformationEnum.TWO_BYTES.getValue() | i10;
            long jLongValue = bigInteger.longValue();
            write((byte) value, (byte) (jLongValue >> 8), (byte) (jLongValue & 255));
        } else if (bigInteger.compareTo(BigInteger.valueOf(4294967296L)) < 0) {
            int value2 = AdditionalInformationEnum.FOUR_BYTES.getValue() | i10;
            long jLongValue2 = bigInteger.longValue();
            write((byte) value2, (byte) ((jLongValue2 >> 24) & 255), (byte) ((jLongValue2 >> 16) & 255), (byte) ((jLongValue2 >> 8) & 255), (byte) (jLongValue2 & 255));
        } else if (bigInteger.compareTo(new BigInteger("18446744073709551616")) < 0) {
            int value3 = AdditionalInformationEnum.EIGHT_BYTES.getValue() | i10;
            BigInteger bigIntegerValueOf = BigInteger.valueOf(255L);
            write((byte) value3, bigInteger.shiftRight(56).and(bigIntegerValueOf).byteValue(), bigInteger.shiftRight(48).and(bigIntegerValueOf).byteValue(), bigInteger.shiftRight(40).and(bigIntegerValueOf).byteValue(), bigInteger.shiftRight(32).and(bigIntegerValueOf).byteValue(), bigInteger.shiftRight(24).and(bigIntegerValueOf).byteValue(), bigInteger.shiftRight(16).and(bigIntegerValueOf).byteValue(), bigInteger.shiftRight(8).and(bigIntegerValueOf).byteValue(), bigInteger.and(bigIntegerValueOf).byteValue());
        } else {
            if (i9 == 1) {
                encode(new CborTag(3L));
            } else {
                encode(new CborTag(2L));
            }
            encode(new CborByteString(bigInteger.toByteArray()));
        }
    }

    private void write(byte... bArr) throws CborException {
        try {
            this.mOutputStream.write(bArr);
        } catch (IOException e3) {
            throw new CborException(e3);
        }
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1013)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:967)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    public void encode(CborObject cborObject) throws CborException {
        if (cborObject == null) {
            cborObject = new CborSimpleValue(CborSimpleValueEnum.NULL);
        }
        if (cborObject.hasTag()) {
            encode(new CborTag(cborObject.getTag()));
        }
        if (cborObject instanceof CborArray) {
            encode((CborArray) cborObject);
            return;
        }
        if (cborObject instanceof CborByteString) {
            encode((CborByteString) cborObject);
            return;
        }
        if (cborObject instanceof CborMap) {
            encode((CborMap) cborObject);
            return;
        }
        if (cborObject instanceof CborOther) {
            encode((CborOther) cborObject);
            return;
        }
        if (cborObject instanceof CborNegativeInteger) {
            encode((CborNegativeInteger) cborObject);
            return;
        }
        if (cborObject instanceof CborTextString) {
            encode((CborTextString) cborObject);
            return;
        }
        if (cborObject instanceof CborUnsignedInteger) {
            encode((CborUnsignedInteger) cborObject);
            return;
        }
        if (cborObject instanceof CborTag) {
            encode((CborTag) cborObject);
            return;
        }
        throw new CborException("Can't encode \"" + cborObject + "\" of type " + cborObject.getClass());
    }

    private void encode(CborArray cborArray) throws CborException {
        List<CborObject> arrayList = cborArray.getArrayList();
        if (cborArray.isChunked()) {
            encodeTypeChunked(4);
        } else {
            encodeTypeAndLength(4, arrayList.size());
        }
        Iterator<CborObject> it = arrayList.iterator();
        while (it.hasNext()) {
            encode(it.next());
        }
        if (cborArray.isChunked()) {
            encode(new CborOther(CborOtherEnum.BREAK));
        }
    }

    private void encode(CborMap cborMap) throws CborException {
        Set<CborObject> setKeySet = cborMap.keySet();
        if (cborMap.isChunked()) {
            encodeTypeChunked(5);
        } else {
            encodeTypeAndLength(5, setKeySet.size());
        }
        if (setKeySet.isEmpty()) {
            return;
        }
        if (cborMap.isChunked()) {
            encodeNonCanonical(cborMap);
            encode(new CborOther(CborOtherEnum.BREAK));
        } else {
            encodeNonCanonical(cborMap);
        }
    }

    private void encode(CborByteString cborByteString) throws CborException {
        byte[] value = cborByteString.getValue();
        if (cborByteString.isChunked()) {
            encodeTypeChunked(2);
            if (value != null) {
                encodeTypeAndLength(2, value.length);
                write(value);
            }
        } else if (value == null) {
            encode((CborOther) new CborSimpleValue(CborSimpleValueEnum.NULL));
        } else {
            encodeTypeAndLength(2, value.length);
            write(value);
        }
        if (cborByteString.isChunked()) {
            encode(new CborOther(CborOtherEnum.BREAK));
        }
    }

    private void encode(CborNegativeInteger cborNegativeInteger) throws CborException {
        encodeTypeAndLength(1, BigInteger.valueOf(-1L).subtract(cborNegativeInteger.getValue()).abs());
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1013)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:967)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    private void encode(CborTag cborTag) throws CborException {
        encodeTypeAndLength(6, cborTag.getValue());
    }

    private void encode(CborTextString cborTextString) throws CborException {
        String value = cborTextString.getValue();
        if (cborTextString.isChunked()) {
            encodeTypeChunked(3);
            if (value != null) {
                byte[] bytes = value.getBytes(StandardCharsets.UTF_8);
                encodeTypeAndLength(3, bytes.length);
                write(bytes);
            }
        } else if (value == null) {
            encode((CborOther) new CborSimpleValue(CborSimpleValueEnum.NULL));
        } else {
            byte[] bytes2 = value.getBytes(StandardCharsets.UTF_8);
            encodeTypeAndLength(3, bytes2.length);
            write(bytes2);
        }
        if (cborTextString.isChunked()) {
            encode(new CborOther(CborOtherEnum.BREAK));
        }
    }

    private void encode(CborUnsignedInteger cborUnsignedInteger) throws CborException {
        encodeTypeAndLength(0, cborUnsignedInteger.getValue());
    }

    private void encode(CborOther cborOther) throws CborException {
        switch (AnonymousClass1.$SwitchMap$com$allawn$cryptography$util$cbor$CborOtherEnum[cborOther.getOtherType().ordinal()]) {
            case 1:
                write(255);
                return;
            case 2:
                encodeSimpleValue((CborSimpleValue) cborOther);
                return;
            case 3:
                throw new CborException("Reserved special type");
            case 4:
                if (cborOther instanceof CborHalfPrecisionFloat) {
                    encode((CborHalfPrecisionFloat) cborOther);
                    return;
                }
                throw new CborException("Wrong data item type");
            case 5:
                if (cborOther instanceof CborSimplePrecisionFloat) {
                    encode((CborSimplePrecisionFloat) cborOther);
                    return;
                }
                throw new CborException("Wrong data item type");
            case 6:
                if (cborOther instanceof CborDoublePrecisionFloat) {
                    encode((CborDoublePrecisionFloat) cborOther);
                    return;
                }
                throw new CborException("Wrong data item type");
            case 7:
                if (cborOther instanceof CborSimpleValue) {
                    write(-8, (byte) ((CborSimpleValue) cborOther).getValue());
                    return;
                }
                throw new CborException("Wrong data item type");
            default:
                throw new CborException("Encode invalid other type: " + cborOther.getOtherType());
        }
    }

    private void encode(CborSimplePrecisionFloat cborSimplePrecisionFloat) throws CborException {
        int iFloatToRawIntBits = Float.floatToRawIntBits(cborSimplePrecisionFloat.getValue());
        write(-6, (byte) ((iFloatToRawIntBits >> 24) & 255), (byte) ((iFloatToRawIntBits >> 16) & 255), (byte) ((iFloatToRawIntBits >> 8) & 255), (byte) (iFloatToRawIntBits & 255));
    }

    private void encode(CborDoublePrecisionFloat cborDoublePrecisionFloat) throws CborException {
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(cborDoublePrecisionFloat.getValue());
        write(-5, (byte) ((jDoubleToRawLongBits >> 56) & 255), (byte) ((jDoubleToRawLongBits >> 48) & 255), (byte) ((jDoubleToRawLongBits >> 40) & 255), (byte) ((jDoubleToRawLongBits >> 32) & 255), (byte) ((jDoubleToRawLongBits >> 24) & 255), (byte) ((jDoubleToRawLongBits >> 16) & 255), (byte) ((jDoubleToRawLongBits >> 8) & 255), (byte) (jDoubleToRawLongBits & 255));
    }

    private void encode(CborHalfPrecisionFloat cborHalfPrecisionFloat) throws CborException {
        int iHalfFloatToIntBits = halfFloatToIntBits(cborHalfPrecisionFloat.getValue());
        write(-7, (byte) ((iHalfFloatToIntBits >> 8) & 255), (byte) (iHalfFloatToIntBits & 255));
    }
}

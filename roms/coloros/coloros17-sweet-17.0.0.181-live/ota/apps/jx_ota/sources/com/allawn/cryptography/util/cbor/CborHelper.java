package com.allawn.cryptography.util.cbor;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CborHelper {
    private static final String TAG = "CborHelper";

    private static CborObject convertInteger(long j2) {
        return j2 >= 0 ? new CborUnsignedInteger(j2) : new CborNegativeInteger(j2);
    }

    public static CborMap createCborMapFromCborByteArray(byte[] bArr) throws CborException {
        List<CborObject> listCreateFromCborByteArray = createFromCborByteArray(bArr);
        if (listCreateFromCborByteArray.size() != 1) {
            throw new CborException("Contains an inappropriate amount of data items " + listCreateFromCborByteArray.size());
        }
        CborObject cborObject = listCreateFromCborByteArray.get(0);
        if (cborObject instanceof CborMap) {
            return (CborMap) cborObject;
        }
        throw new CborException("Invalid major type value " + cborObject.getMajorType());
    }

    public static List<CborObject> createFromCborByteArray(byte[] bArr) throws CborException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                List<CborObject> listDecode = new CborDecoder(byteArrayInputStream).decode();
                byteArrayInputStream.close();
                return listDecode;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e3) {
            throw new CborException(e3);
        }
    }

    public static CborObject createFromJavaObject(Object obj) throws CborException {
        int i9;
        if (obj == null) {
            return new CborSimpleValue(CborSimpleValueEnum.NULL);
        }
        if (obj instanceof CborObject) {
            return (CborObject) obj;
        }
        if (obj instanceof Integer) {
            return convertInteger(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            return convertInteger(((Long) obj).longValue());
        }
        if (obj instanceof Short) {
            return convertInteger(((Short) obj).shortValue());
        }
        if (obj instanceof Float) {
            return new CborSimplePrecisionFloat(((Float) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new CborDoublePrecisionFloat(((Double) obj).doubleValue());
        }
        if (obj instanceof byte[]) {
            return new CborByteString((byte[]) obj);
        }
        if (obj instanceof String) {
            return new CborTextString((String) obj);
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? new CborSimpleValue(CborSimpleValueEnum.TRUE) : new CborSimpleValue(CborSimpleValueEnum.FALSE);
        }
        if (obj instanceof Map) {
            return new CborMap((Map<?, ?>) obj);
        }
        if (obj instanceof Object[]) {
            return new CborArray((Object[]) obj);
        }
        if (!(obj instanceof BigInteger)) {
            throw new CborException("Unable to convert java type \"" + obj.getClass().getCanonicalName() + "\" to CborObject");
        }
        BigInteger bigIntegerAbs = (BigInteger) obj;
        if (bigIntegerAbs.signum() < 0) {
            bigIntegerAbs = BigInteger.valueOf(-1L).subtract(bigIntegerAbs).abs();
            i9 = 3;
        } else {
            i9 = 2;
        }
        byte[] byteArray = bigIntegerAbs.toByteArray();
        if (byteArray.length <= 0 || byteArray[0] != 0) {
            return new CborByteString(byteArray, i9);
        }
        byte[] bArr = new byte[byteArray.length - 1];
        System.arraycopy(byteArray, 1, bArr, 0, byteArray.length - 1);
        return new CborByteString(bArr, i9);
    }
}

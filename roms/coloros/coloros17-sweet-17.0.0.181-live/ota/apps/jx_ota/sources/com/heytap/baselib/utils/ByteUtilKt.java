package com.heytap.baselib.utils;

import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import java.nio.charset.Charset;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0003\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0003\u001a\u0016\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0001\u001a\u0010\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0001\u001a\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e\u001a\u000e\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0001¨\u0006\u0011"}, d2 = {"binToHex", "", "buf", "", "byte2utf8", "by", "getHmacSHA1", ClientDataEntity.COL_DATA, "key", "hexToBin", "src", "isHexDigit", "", "character", "", "replaceNonHexChar", "string", "lib_utils_release"}, k = 2, mv = {1, 1, 15})
public final class ByteUtilKt {
    public static final String binToHex(byte[] buf) {
        j.h(buf, "buf");
        StringBuffer stringBuffer = new StringBuffer(buf.length * 2);
        for (int i9 = 0; i9 < buf.length; i9++) {
            if ((buf[i9] & 255) < 16) {
                stringBuffer.append("0");
            }
            stringBuffer.append(Long.toString(buf[i9] & 255, 16));
        }
        String string = stringBuffer.toString();
        j.c(string, "strbuf.toString()");
        return string;
    }

    public static final String byte2utf8(byte[] by) {
        j.h(by, "by");
        Charset charsetForName = Charset.forName(UCHeaderHelperV2.UTF_8);
        j.c(charsetForName, "Charset.forName(\"utf-8\")");
        return new String(by, charsetForName);
    }

    public static final String getHmacSHA1(byte[] data, String key) {
        j.h(data, "data");
        j.h(key, "key");
        try {
            Mac mac = Mac.getInstance("HmacSHA1");
            Charset charsetForName = Charset.forName("UTF-8");
            j.c(charsetForName, "Charset.forName(charsetName)");
            byte[] bytes = key.getBytes(charsetForName);
            j.c(bytes, "(this as java.lang.String).getBytes(charset)");
            mac.init(new SecretKeySpec(bytes, mac.getAlgorithm()));
            byte[] bArrDoFinal = mac.doFinal(data);
            j.c(bArrDoFinal, "mac.doFinal(data)");
            return binToHex(bArrDoFinal);
        } catch (Exception e3) {
            throw new RuntimeException("HMAC-SHA1 encode error", e3);
        }
    }

    public static final byte[] hexToBin(String src) {
        j.h(src, "src");
        if (src.length() < 1) {
            return null;
        }
        byte[] bArr = new byte[src.length() / 2];
        int length = src.length() / 2;
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 2;
            int i11 = i10 + 1;
            String strSubstring = src.substring(i10, i11);
            j.c(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            int i12 = Integer.parseInt(strSubstring, 16);
            String strSubstring2 = src.substring(i11, i10 + 2);
            j.c(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            bArr[i9] = (byte) ((i12 * 16) + Integer.parseInt(strSubstring2, 16));
        }
        return bArr;
    }

    public static final boolean isHexDigit(byte b4) {
        return (b4 >= ((byte) 48) && b4 <= ((byte) 57)) || (b4 >= ((byte) 97) && b4 <= ((byte) 122)) || (b4 >= ((byte) 65) && b4 <= ((byte) 90));
    }

    public static final String replaceNonHexChar(String string) {
        j.h(string, "string");
        byte[] bytes = string.getBytes(c.f10965a);
        j.c(bytes, "(this as java.lang.String).getBytes(charset)");
        int length = bytes.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (!isHexDigit(bytes[i9])) {
                bytes[i9] = (byte) 48;
            }
        }
        return new String(bytes, c.f10965a);
    }
}

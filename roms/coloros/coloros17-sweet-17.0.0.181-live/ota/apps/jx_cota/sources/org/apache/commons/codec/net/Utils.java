package org.apache.commons.codec.net;

import okio.a;
import org.apache.commons.codec.DecoderException;

/* JADX INFO: loaded from: classes.dex */
class Utils {
    public static int digit16(byte b10) throws DecoderException {
        int iDigit = Character.digit((char) b10, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        throw new DecoderException(a.f(b10, "Invalid URL encoding: not a valid digit (radix 16): "));
    }
}

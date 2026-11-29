package com.oplus.pantanal.log.printer;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import kotlin.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class EncryptUtilsKt {
    public static final String decodeBase64String(String msg, EncryptConfig encryptConfig) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (encryptConfig == null) {
            return decodeBase64String(msg);
        }
        if (encryptConfig.getBase64FinalResultShouldReverse()) {
            msg = StringsKt___StringsKt.reversed((CharSequence) msg).toString();
        }
        String base64EncodeMsgHead = encryptConfig.getBase64EncodeMsgHead();
        if (base64EncodeMsgHead != null && StringsKt__StringsJVMKt.startsWith$default(msg, base64EncodeMsgHead, false, 2, null)) {
            msg = msg.substring(base64EncodeMsgHead.length());
            Intrinsics.checkNotNullExpressionValue(msg, "this as java.lang.String).substring(startIndex)");
        }
        String base64EncodeMsgTail = encryptConfig.getBase64EncodeMsgTail();
        if (base64EncodeMsgTail != null && StringsKt__StringsJVMKt.endsWith$default(msg, base64EncodeMsgTail, false, 2, null)) {
            msg = msg.substring(0, msg.length() - base64EncodeMsgTail.length());
            Intrinsics.checkNotNullExpressionValue(msg, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        String base64PaddingChar = encryptConfig.getBase64PaddingChar();
        if (base64PaddingChar != null) {
            msg = StringsKt.B(msg, base64PaddingChar, "=");
        }
        return decodeBase64String(msg);
    }

    public static final String decryptedMsgViaRsa(String encryptedMsg, String privateKeyString, String rsaTransformation) {
        Intrinsics.checkNotNullParameter(encryptedMsg, "encryptedMsg");
        Intrinsics.checkNotNullParameter(privateKeyString, "privateKeyString");
        Intrinsics.checkNotNullParameter(rsaTransformation, "rsaTransformation");
        return RSAUtilsKt.decryptMessageWithRsaPrivateKey(encryptedMsg, RSAUtilsKt.convertStringToPrivateKey(privateKeyString), rsaTransformation);
    }

    public static final String encodeToBase64String(String msg, EncryptConfig encryptConfig) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Base64.Encoder encoder = Base64.getEncoder();
        byte[] bytes = msg.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        String encodeString = encoder.encodeToString(bytes);
        if (encryptConfig == null) {
            Intrinsics.checkNotNullExpressionValue(encodeString, "encodeString");
            return encodeString;
        }
        String base64PaddingChar = encryptConfig.getBase64PaddingChar();
        if (base64PaddingChar != null) {
            Intrinsics.checkNotNullExpressionValue(encodeString, "encodeString");
            encodeString = StringsKt.B(encodeString, "=", base64PaddingChar);
        }
        String base64EncodeMsgHead = encryptConfig.getBase64EncodeMsgHead();
        if (base64EncodeMsgHead != null) {
            encodeString = base64EncodeMsgHead + ((Object) encodeString);
        }
        String base64EncodeMsgTail = encryptConfig.getBase64EncodeMsgTail();
        if (base64EncodeMsgTail != null) {
            encodeString = ((Object) encodeString) + base64EncodeMsgTail;
        }
        if (encryptConfig.getBase64FinalResultShouldReverse()) {
            Intrinsics.checkNotNullExpressionValue(encodeString, "encodeString");
            encodeString = StringsKt___StringsKt.reversed((CharSequence) encodeString).toString();
        }
        Intrinsics.checkNotNullExpressionValue(encodeString, "encodeString");
        return encodeString;
    }

    public static final String encryptedMsgViaRsa(String msg, String pubKeyString, String rsaTransformation) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(pubKeyString, "pubKeyString");
        Intrinsics.checkNotNullParameter(rsaTransformation, "rsaTransformation");
        try {
            return RSAUtilsKt.encryptMessageWithRsaPubkey(msg, RSAUtilsKt.convertStringToPublicKey(pubKeyString), rsaTransformation);
        } catch (Throwable th) {
            b.a(th);
            return msg;
        }
    }

    public static final String decodeBase64String(String encodedMsg) {
        Intrinsics.checkNotNullParameter(encodedMsg, "encodedMsg");
        try {
            Base64.Decoder decoder = Base64.getDecoder();
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            byte[] bytes = encodedMsg.getBytes(UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bArrDecode = decoder.decode(bytes);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "getDecoder().decode(enco…(StandardCharsets.UTF_8))");
            return new String(bArrDecode, Charsets.UTF_8);
        } catch (IllegalArgumentException unused) {
            return encodedMsg;
        }
    }
}

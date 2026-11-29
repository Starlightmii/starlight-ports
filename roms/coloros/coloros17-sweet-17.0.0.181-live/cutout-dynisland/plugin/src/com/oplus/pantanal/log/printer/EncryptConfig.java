package com.oplus.pantanal.log.printer;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class EncryptConfig {
    private String base64EncodeMsgHead;
    private String base64EncodeMsgTail;
    private boolean base64FinalResultShouldReverse;
    private String base64PaddingChar;
    private String rsaPubKeyString;
    private String rsaTransformation;

    public EncryptConfig() {
        this(null, null, null, false, null, null, 63, null);
    }

    public static /* synthetic */ EncryptConfig copy$default(EncryptConfig encryptConfig, String str, String str2, String str3, boolean z, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = encryptConfig.base64EncodeMsgHead;
        }
        if ((i & 2) != 0) {
            str2 = encryptConfig.base64EncodeMsgTail;
        }
        if ((i & 4) != 0) {
            str3 = encryptConfig.base64PaddingChar;
        }
        if ((i & 8) != 0) {
            z = encryptConfig.base64FinalResultShouldReverse;
        }
        if ((i & 16) != 0) {
            str4 = encryptConfig.rsaPubKeyString;
        }
        if ((i & 32) != 0) {
            str5 = encryptConfig.rsaTransformation;
        }
        String str6 = str4;
        String str7 = str5;
        return encryptConfig.copy(str, str2, str3, z, str6, str7);
    }

    public final String component1() {
        return this.base64EncodeMsgHead;
    }

    public final String component2() {
        return this.base64EncodeMsgTail;
    }

    public final String component3() {
        return this.base64PaddingChar;
    }

    public final boolean component4() {
        return this.base64FinalResultShouldReverse;
    }

    public final String component5() {
        return this.rsaPubKeyString;
    }

    public final String component6() {
        return this.rsaTransformation;
    }

    public final EncryptConfig copy(String str, String str2, String str3, boolean z, String str4, String str5) {
        return new EncryptConfig(str, str2, str3, z, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EncryptConfig)) {
            return false;
        }
        EncryptConfig encryptConfig = (EncryptConfig) obj;
        return Intrinsics.areEqual(this.base64EncodeMsgHead, encryptConfig.base64EncodeMsgHead) && Intrinsics.areEqual(this.base64EncodeMsgTail, encryptConfig.base64EncodeMsgTail) && Intrinsics.areEqual(this.base64PaddingChar, encryptConfig.base64PaddingChar) && this.base64FinalResultShouldReverse == encryptConfig.base64FinalResultShouldReverse && Intrinsics.areEqual(this.rsaPubKeyString, encryptConfig.rsaPubKeyString) && Intrinsics.areEqual(this.rsaTransformation, encryptConfig.rsaTransformation);
    }

    public final String getBase64EncodeMsgHead() {
        return this.base64EncodeMsgHead;
    }

    public final String getBase64EncodeMsgTail() {
        return this.base64EncodeMsgTail;
    }

    public final boolean getBase64FinalResultShouldReverse() {
        return this.base64FinalResultShouldReverse;
    }

    public final String getBase64PaddingChar() {
        return this.base64PaddingChar;
    }

    public final String getRsaPubKeyString() {
        return this.rsaPubKeyString;
    }

    public final String getRsaTransformation() {
        return this.rsaTransformation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    public int hashCode() {
        String str = this.base64EncodeMsgHead;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.base64EncodeMsgTail;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.base64PaddingChar;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        boolean z = this.base64FinalResultShouldReverse;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode3 + r2) * 31;
        String str4 = this.rsaPubKeyString;
        int iHashCode4 = (i + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.rsaTransformation;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setBase64EncodeMsgHead(String str) {
        this.base64EncodeMsgHead = str;
    }

    public final void setBase64EncodeMsgTail(String str) {
        this.base64EncodeMsgTail = str;
    }

    public final void setBase64FinalResultShouldReverse(boolean z) {
        this.base64FinalResultShouldReverse = z;
    }

    public final void setBase64PaddingChar(String str) {
        this.base64PaddingChar = str;
    }

    public final void setRsaPubKeyString(String str) {
        this.rsaPubKeyString = str;
    }

    public final void setRsaTransformation(String str) {
        this.rsaTransformation = str;
    }

    public String toString() {
        String str = this.base64EncodeMsgHead;
        String str2 = this.base64EncodeMsgTail;
        String str3 = this.base64PaddingChar;
        boolean z = this.base64FinalResultShouldReverse;
        String str4 = this.rsaPubKeyString;
        String str5 = this.rsaTransformation;
        StringBuilder sbM = AbstractC0517rj.m("EncryptConfig(base64EncodeMsgHead=", str, ", base64EncodeMsgTail=", str2, ", base64PaddingChar=");
        sbM.append(str3);
        sbM.append(", base64FinalResultShouldReverse=");
        sbM.append(z);
        sbM.append(", rsaPubKeyString=");
        sbM.append(str4);
        sbM.append(", rsaTransformation=");
        sbM.append(str5);
        sbM.append(")");
        return sbM.toString();
    }

    public EncryptConfig(String str, String str2, String str3, boolean z, String str4, String str5) {
        this.base64EncodeMsgHead = str;
        this.base64EncodeMsgTail = str2;
        this.base64PaddingChar = str3;
        this.base64FinalResultShouldReverse = z;
        this.rsaPubKeyString = str4;
        this.rsaTransformation = str5;
    }

    public /* synthetic */ EncryptConfig(String str, String str2, String str3, boolean z, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5);
    }
}

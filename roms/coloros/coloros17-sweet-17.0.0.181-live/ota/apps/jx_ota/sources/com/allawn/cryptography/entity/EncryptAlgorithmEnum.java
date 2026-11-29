package com.allawn.cryptography.entity;

import com.allawn.cryptography.algorithm.AesUtil;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'AES_CTR_NOPADDING_256' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class EncryptAlgorithmEnum {
    private static final /* synthetic */ EncryptAlgorithmEnum[] $VALUES;
    public static final EncryptAlgorithmEnum AES_CBC_PKCS5PADDING_128;
    public static final EncryptAlgorithmEnum AES_CBC_PKCS5PADDING_192;
    public static final EncryptAlgorithmEnum AES_CBC_PKCS5PADDING_256;
    public static final EncryptAlgorithmEnum AES_CTR_NOPADDING_128;
    public static final EncryptAlgorithmEnum AES_CTR_NOPADDING_192;
    public static final EncryptAlgorithmEnum AES_CTR_NOPADDING_256;
    public static final EncryptAlgorithmEnum AES_GCM_NOPADDING_128;
    public static final EncryptAlgorithmEnum AES_GCM_NOPADDING_192;
    public static final EncryptAlgorithmEnum AES_GCM_NOPADDING_256;
    private final EncryptEnum algorithm;
    private final int keyLength;
    private final String method;

    static {
        EncryptEnum encryptEnum = EncryptEnum.AES;
        EncryptAlgorithmEnum encryptAlgorithmEnum = new EncryptAlgorithmEnum("AES_CTR_NOPADDING_256", 0, AesUtil.TRANSFORMATION, 256, encryptEnum);
        AES_CTR_NOPADDING_256 = encryptAlgorithmEnum;
        EncryptAlgorithmEnum encryptAlgorithmEnum2 = new EncryptAlgorithmEnum("AES_CTR_NOPADDING_192", 1, AesUtil.TRANSFORMATION, 192, encryptEnum);
        AES_CTR_NOPADDING_192 = encryptAlgorithmEnum2;
        EncryptAlgorithmEnum encryptAlgorithmEnum3 = new EncryptAlgorithmEnum("AES_CTR_NOPADDING_128", 2, AesUtil.TRANSFORMATION, 128, encryptEnum);
        AES_CTR_NOPADDING_128 = encryptAlgorithmEnum3;
        EncryptAlgorithmEnum encryptAlgorithmEnum4 = new EncryptAlgorithmEnum("AES_CBC_PKCS5PADDING_256", 3, "AES/CBC/PKCS5Padding", 256, encryptEnum);
        AES_CBC_PKCS5PADDING_256 = encryptAlgorithmEnum4;
        EncryptAlgorithmEnum encryptAlgorithmEnum5 = new EncryptAlgorithmEnum("AES_CBC_PKCS5PADDING_192", 4, "AES/CBC/PKCS5Padding", 192, encryptEnum);
        AES_CBC_PKCS5PADDING_192 = encryptAlgorithmEnum5;
        EncryptAlgorithmEnum encryptAlgorithmEnum6 = new EncryptAlgorithmEnum("AES_CBC_PKCS5PADDING_128", 5, "AES/CBC/PKCS5Padding", 128, encryptEnum);
        AES_CBC_PKCS5PADDING_128 = encryptAlgorithmEnum6;
        EncryptAlgorithmEnum encryptAlgorithmEnum7 = new EncryptAlgorithmEnum("AES_GCM_NOPADDING_256", 6, "AES/GCM/NoPadding", 256, encryptEnum);
        AES_GCM_NOPADDING_256 = encryptAlgorithmEnum7;
        EncryptAlgorithmEnum encryptAlgorithmEnum8 = new EncryptAlgorithmEnum("AES_GCM_NOPADDING_192", 7, "AES/GCM/NoPadding", 192, encryptEnum);
        AES_GCM_NOPADDING_192 = encryptAlgorithmEnum8;
        EncryptAlgorithmEnum encryptAlgorithmEnum9 = new EncryptAlgorithmEnum("AES_GCM_NOPADDING_128", 8, "AES/GCM/NoPadding", 128, encryptEnum);
        AES_GCM_NOPADDING_128 = encryptAlgorithmEnum9;
        $VALUES = new EncryptAlgorithmEnum[]{encryptAlgorithmEnum, encryptAlgorithmEnum2, encryptAlgorithmEnum3, encryptAlgorithmEnum4, encryptAlgorithmEnum5, encryptAlgorithmEnum6, encryptAlgorithmEnum7, encryptAlgorithmEnum8, encryptAlgorithmEnum9};
    }

    private EncryptAlgorithmEnum(String str, int i9, String str2, int i10, EncryptEnum encryptEnum) {
        super(str, i9);
        this.method = str2;
        this.keyLength = i10;
        this.algorithm = encryptEnum;
    }

    public static EncryptAlgorithmEnum getType(String str) {
        str.getClass();
        switch (str) {
            case "AES_GCM_NOPADDING_128":
                return AES_GCM_NOPADDING_128;
            case "AES_GCM_NOPADDING_192":
                return AES_GCM_NOPADDING_192;
            case "AES_GCM_NOPADDING_256":
                return AES_GCM_NOPADDING_256;
            case "AES_CTR_NOPADDING_128":
                return AES_CTR_NOPADDING_128;
            case "AES_CTR_NOPADDING_192":
                return AES_CTR_NOPADDING_192;
            case "AES_CTR_NOPADDING_256":
                return AES_CTR_NOPADDING_256;
            case "AES_CBC_PKCS5PADDING_128":
                return AES_CBC_PKCS5PADDING_128;
            case "AES_CBC_PKCS5PADDING_192":
                return AES_CBC_PKCS5PADDING_192;
            case "AES_CBC_PKCS5PADDING_256":
                return AES_CBC_PKCS5PADDING_256;
            default:
                throw new IllegalStateException("Unexpected value: ".concat(str));
        }
    }

    public static EncryptAlgorithmEnum valueOf(String str) {
        return (EncryptAlgorithmEnum) Enum.valueOf(EncryptAlgorithmEnum.class, str);
    }

    public static EncryptAlgorithmEnum[] values() {
        return (EncryptAlgorithmEnum[]) $VALUES.clone();
    }

    public EncryptEnum getAlgorithm() {
        return this.algorithm;
    }

    public int getKeyLength() {
        return this.keyLength;
    }

    public String getMethod() {
        return this.method;
    }
}

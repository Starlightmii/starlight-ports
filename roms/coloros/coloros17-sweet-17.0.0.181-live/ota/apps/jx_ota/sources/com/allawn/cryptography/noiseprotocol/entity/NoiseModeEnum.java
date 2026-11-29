package com.allawn.cryptography.noiseprotocol.entity;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NOISE_NN_SECP256R1_AESGCM_SHA256' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class NoiseModeEnum {
    private static final /* synthetic */ NoiseModeEnum[] $VALUES;
    public static final NoiseModeEnum NOISE_IK_SECP256R1_AESCTR_SHA256;
    public static final NoiseModeEnum NOISE_IK_SECP256R1_AESGCM_SHA256;
    public static final NoiseModeEnum NOISE_IX_SECP256R1_AESCTR_SHA256;
    public static final NoiseModeEnum NOISE_IX_SECP256R1_AESGCM_SHA256;
    public static final NoiseModeEnum NOISE_KK_SECP256R1_AESCTR_SHA256;
    public static final NoiseModeEnum NOISE_KK_SECP256R1_AESGCM_SHA256;
    public static final NoiseModeEnum NOISE_NK_SECP256R1_AESCTR_SHA256;
    public static final NoiseModeEnum NOISE_NK_SECP256R1_AESGCM_SHA256;
    public static final NoiseModeEnum NOISE_NNPSK0_SECP256R1_AESCTR_SHA256;
    public static final NoiseModeEnum NOISE_NNPSK0_SECP256R1_AESGCM_SHA256;
    public static final NoiseModeEnum NOISE_NN_SECP256R1_AESCTR_SHA256;
    public static final NoiseModeEnum NOISE_NN_SECP256R1_AESGCM_SHA256;
    private final NoiseCipherEnum mCipherMode;
    private final NoiseDHEnum mCurve;
    private final NoiseHandshakeEnum mHandshakeMode;
    private final NoiseHashEnum mHashMode;

    static {
        NoiseHandshakeEnum noiseHandshakeEnum = NoiseHandshakeEnum.NN;
        NoiseDHEnum noiseDHEnum = NoiseDHEnum.SECP256R1;
        NoiseCipherEnum noiseCipherEnum = NoiseCipherEnum.AESGCM;
        NoiseHashEnum noiseHashEnum = NoiseHashEnum.SHA256;
        NoiseModeEnum noiseModeEnum = new NoiseModeEnum("NOISE_NN_SECP256R1_AESGCM_SHA256", 0, noiseHandshakeEnum, noiseDHEnum, noiseCipherEnum, noiseHashEnum);
        NOISE_NN_SECP256R1_AESGCM_SHA256 = noiseModeEnum;
        NoiseCipherEnum noiseCipherEnum2 = NoiseCipherEnum.AESCTR;
        NoiseModeEnum noiseModeEnum2 = new NoiseModeEnum("NOISE_NN_SECP256R1_AESCTR_SHA256", 1, noiseHandshakeEnum, noiseDHEnum, noiseCipherEnum2, noiseHashEnum);
        NOISE_NN_SECP256R1_AESCTR_SHA256 = noiseModeEnum2;
        NoiseHandshakeEnum noiseHandshakeEnum2 = NoiseHandshakeEnum.NK;
        NoiseModeEnum noiseModeEnum3 = new NoiseModeEnum("NOISE_NK_SECP256R1_AESGCM_SHA256", 2, noiseHandshakeEnum2, noiseDHEnum, noiseCipherEnum, noiseHashEnum);
        NOISE_NK_SECP256R1_AESGCM_SHA256 = noiseModeEnum3;
        NoiseModeEnum noiseModeEnum4 = new NoiseModeEnum("NOISE_NK_SECP256R1_AESCTR_SHA256", 3, noiseHandshakeEnum2, noiseDHEnum, noiseCipherEnum2, noiseHashEnum);
        NOISE_NK_SECP256R1_AESCTR_SHA256 = noiseModeEnum4;
        NoiseHandshakeEnum noiseHandshakeEnum3 = NoiseHandshakeEnum.KK;
        NoiseModeEnum noiseModeEnum5 = new NoiseModeEnum("NOISE_KK_SECP256R1_AESGCM_SHA256", 4, noiseHandshakeEnum3, noiseDHEnum, noiseCipherEnum, noiseHashEnum);
        NOISE_KK_SECP256R1_AESGCM_SHA256 = noiseModeEnum5;
        NoiseModeEnum noiseModeEnum6 = new NoiseModeEnum("NOISE_KK_SECP256R1_AESCTR_SHA256", 5, noiseHandshakeEnum3, noiseDHEnum, noiseCipherEnum2, noiseHashEnum);
        NOISE_KK_SECP256R1_AESCTR_SHA256 = noiseModeEnum6;
        NoiseHandshakeEnum noiseHandshakeEnum4 = NoiseHandshakeEnum.IK;
        NoiseModeEnum noiseModeEnum7 = new NoiseModeEnum("NOISE_IK_SECP256R1_AESGCM_SHA256", 6, noiseHandshakeEnum4, noiseDHEnum, noiseCipherEnum, noiseHashEnum);
        NOISE_IK_SECP256R1_AESGCM_SHA256 = noiseModeEnum7;
        NoiseModeEnum noiseModeEnum8 = new NoiseModeEnum("NOISE_IK_SECP256R1_AESCTR_SHA256", 7, noiseHandshakeEnum4, noiseDHEnum, noiseCipherEnum2, noiseHashEnum);
        NOISE_IK_SECP256R1_AESCTR_SHA256 = noiseModeEnum8;
        NoiseHandshakeEnum noiseHandshakeEnum5 = NoiseHandshakeEnum.IX;
        NoiseModeEnum noiseModeEnum9 = new NoiseModeEnum("NOISE_IX_SECP256R1_AESGCM_SHA256", 8, noiseHandshakeEnum5, noiseDHEnum, noiseCipherEnum, noiseHashEnum);
        NOISE_IX_SECP256R1_AESGCM_SHA256 = noiseModeEnum9;
        NoiseModeEnum noiseModeEnum10 = new NoiseModeEnum("NOISE_IX_SECP256R1_AESCTR_SHA256", 9, noiseHandshakeEnum5, noiseDHEnum, noiseCipherEnum2, noiseHashEnum);
        NOISE_IX_SECP256R1_AESCTR_SHA256 = noiseModeEnum10;
        NoiseHandshakeEnum noiseHandshakeEnum6 = NoiseHandshakeEnum.NN_PSK0;
        NoiseModeEnum noiseModeEnum11 = new NoiseModeEnum("NOISE_NNPSK0_SECP256R1_AESGCM_SHA256", 10, noiseHandshakeEnum6, noiseDHEnum, noiseCipherEnum, noiseHashEnum);
        NOISE_NNPSK0_SECP256R1_AESGCM_SHA256 = noiseModeEnum11;
        NoiseModeEnum noiseModeEnum12 = new NoiseModeEnum("NOISE_NNPSK0_SECP256R1_AESCTR_SHA256", 11, noiseHandshakeEnum6, noiseDHEnum, noiseCipherEnum2, noiseHashEnum);
        NOISE_NNPSK0_SECP256R1_AESCTR_SHA256 = noiseModeEnum12;
        $VALUES = new NoiseModeEnum[]{noiseModeEnum, noiseModeEnum2, noiseModeEnum3, noiseModeEnum4, noiseModeEnum5, noiseModeEnum6, noiseModeEnum7, noiseModeEnum8, noiseModeEnum9, noiseModeEnum10, noiseModeEnum11, noiseModeEnum12};
    }

    private NoiseModeEnum(String str, int i9, NoiseHandshakeEnum noiseHandshakeEnum, NoiseDHEnum noiseDHEnum, NoiseCipherEnum noiseCipherEnum, NoiseHashEnum noiseHashEnum) {
        super(str, i9);
        this.mHandshakeMode = noiseHandshakeEnum;
        this.mCurve = noiseDHEnum;
        this.mCipherMode = noiseCipherEnum;
        this.mHashMode = noiseHashEnum;
    }

    public static NoiseModeEnum valueOf(String str) {
        return (NoiseModeEnum) Enum.valueOf(NoiseModeEnum.class, str);
    }

    public static NoiseModeEnum[] values() {
        return (NoiseModeEnum[]) $VALUES.clone();
    }

    public NoiseCipherEnum getCipherMode() {
        return this.mCipherMode;
    }

    public NoiseDHEnum getCurve() {
        return this.mCurve;
    }

    public NoiseHandshakeEnum getHandshakeMode() {
        return this.mHandshakeMode;
    }

    public NoiseHashEnum getHashMode() {
        return this.mHashMode;
    }
}

package com.google.crypto.tink.subtle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class EllipticCurves$EcdsaEncoding {
    public static final EllipticCurves$EcdsaEncoding DER;
    public static final EllipticCurves$EcdsaEncoding IEEE_P1363;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EllipticCurves$EcdsaEncoding[] f6919a;

    static {
        EllipticCurves$EcdsaEncoding ellipticCurves$EcdsaEncoding = new EllipticCurves$EcdsaEncoding("IEEE_P1363", 0);
        IEEE_P1363 = ellipticCurves$EcdsaEncoding;
        EllipticCurves$EcdsaEncoding ellipticCurves$EcdsaEncoding2 = new EllipticCurves$EcdsaEncoding("DER", 1);
        DER = ellipticCurves$EcdsaEncoding2;
        f6919a = new EllipticCurves$EcdsaEncoding[]{ellipticCurves$EcdsaEncoding, ellipticCurves$EcdsaEncoding2};
    }

    public static EllipticCurves$EcdsaEncoding valueOf(String str) {
        return (EllipticCurves$EcdsaEncoding) Enum.valueOf(EllipticCurves$EcdsaEncoding.class, str);
    }

    public static EllipticCurves$EcdsaEncoding[] values() {
        return (EllipticCurves$EcdsaEncoding[]) f6919a.clone();
    }
}

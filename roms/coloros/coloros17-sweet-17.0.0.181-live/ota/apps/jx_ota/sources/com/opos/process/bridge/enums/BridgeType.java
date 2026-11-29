package com.opos.process.bridge.enums;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class BridgeType {
    public static final BridgeType CONTENT_PROVIDER;
    public static final BridgeType SERVICE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ BridgeType[] f8399a;

    static {
        BridgeType bridgeType = new BridgeType("CONTENT_PROVIDER", 0);
        CONTENT_PROVIDER = bridgeType;
        BridgeType bridgeType2 = new BridgeType("SERVICE", 1);
        SERVICE = bridgeType2;
        f8399a = new BridgeType[]{bridgeType, bridgeType2};
    }

    public static BridgeType valueOf(String str) {
        return (BridgeType) Enum.valueOf(BridgeType.class, str);
    }

    public static BridgeType[] values() {
        return (BridgeType[]) f8399a.clone();
    }
}

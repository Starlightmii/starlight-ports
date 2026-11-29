package com.oplus.drs.core.upload;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class UploadBatchAssembler$ProtocolType {
    public static final UploadBatchAssembler$ProtocolType LEGACY_TRIPLET;
    public static final UploadBatchAssembler$ProtocolType TRACK;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ UploadBatchAssembler$ProtocolType[] f7543a;

    static {
        UploadBatchAssembler$ProtocolType uploadBatchAssembler$ProtocolType = new UploadBatchAssembler$ProtocolType("TRACK", 0);
        TRACK = uploadBatchAssembler$ProtocolType;
        UploadBatchAssembler$ProtocolType uploadBatchAssembler$ProtocolType2 = new UploadBatchAssembler$ProtocolType("LEGACY_TRIPLET", 1);
        LEGACY_TRIPLET = uploadBatchAssembler$ProtocolType2;
        f7543a = new UploadBatchAssembler$ProtocolType[]{uploadBatchAssembler$ProtocolType, uploadBatchAssembler$ProtocolType2};
    }

    public static UploadBatchAssembler$ProtocolType valueOf(String str) {
        return (UploadBatchAssembler$ProtocolType) Enum.valueOf(UploadBatchAssembler$ProtocolType.class, str);
    }

    public static UploadBatchAssembler$ProtocolType[] values() {
        return (UploadBatchAssembler$ProtocolType[]) f7543a.clone();
    }
}

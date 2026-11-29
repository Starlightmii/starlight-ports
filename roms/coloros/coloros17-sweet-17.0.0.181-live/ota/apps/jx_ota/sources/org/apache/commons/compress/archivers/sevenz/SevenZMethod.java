package org.apache.commons.compress.archivers.sevenz;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public enum SevenZMethod {
    COPY("COPY"),
    LZMA("LZMA"),
    LZMA2("LZMA2"),
    DEFLATE("DEFLATE"),
    DEFLATE64("DEFLATE64"),
    BZIP2("BZIP2"),
    AES256SHA256("AES256SHA256"),
    BCJ_X86_FILTER("BCJ_X86_FILTER"),
    BCJ_PPC_FILTER("BCJ_PPC_FILTER"),
    BCJ_IA64_FILTER("BCJ_IA64_FILTER"),
    BCJ_ARM_FILTER("BCJ_ARM_FILTER"),
    BCJ_ARM_THUMB_FILTER("BCJ_ARM_THUMB_FILTER"),
    BCJ_SPARC_FILTER("BCJ_SPARC_FILTER"),
    DELTA_FILTER("DELTA_FILTER");


    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final byte[] f12270id;

    SevenZMethod(String str) {
        this.f12270id = bArr;
    }

    public static SevenZMethod byId(byte[] bArr) {
        for (SevenZMethod sevenZMethod : (SevenZMethod[]) SevenZMethod.class.getEnumConstants()) {
            if (Arrays.equals(sevenZMethod.f12270id, bArr)) {
                return sevenZMethod;
            }
        }
        return null;
    }

    public byte[] getId() {
        byte[] bArr = this.f12270id;
        return Arrays.copyOf(bArr, bArr.length);
    }
}

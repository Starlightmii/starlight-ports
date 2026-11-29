package j2;

import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
public enum d {
    /* JADX INFO: Fake field, exist only in values array */
    AES_CTR_NOPADDING_256("AES/CTR/NoPadding", CpioConstants.C_IRUSR),
    /* JADX INFO: Fake field, exist only in values array */
    AES_CTR_NOPADDING_192("AES/CTR/NoPadding", 192),
    /* JADX INFO: Fake field, exist only in values array */
    AES_CTR_NOPADDING_128("AES/CTR/NoPadding", 128),
    /* JADX INFO: Fake field, exist only in values array */
    AES_CBC_PKCS5PADDING_256("AES/CBC/PKCS5Padding", CpioConstants.C_IRUSR),
    /* JADX INFO: Fake field, exist only in values array */
    AES_CBC_PKCS5PADDING_192("AES/CBC/PKCS5Padding", 192),
    /* JADX INFO: Fake field, exist only in values array */
    AES_CBC_PKCS5PADDING_128("AES/CBC/PKCS5Padding", 128),
    AES_GCM_NOPADDING_256("AES/GCM/NoPadding", CpioConstants.C_IRUSR),
    /* JADX INFO: Fake field, exist only in values array */
    AES_GCM_NOPADDING_192("AES/GCM/NoPadding", 192),
    /* JADX INFO: Fake field, exist only in values array */
    AES_GCM_NOPADDING_128("AES/GCM/NoPadding", 128);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6449b;

    d(String str, int i7) {
        this.f6448a = str;
        this.f6449b = i7;
    }
}

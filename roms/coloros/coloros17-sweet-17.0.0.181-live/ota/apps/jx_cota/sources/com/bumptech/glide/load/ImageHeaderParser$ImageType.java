package com.bumptech.glide.load;

import x2.d;

/* JADX INFO: loaded from: classes.dex */
public enum ImageHeaderParser$ImageType {
    GIF(true),
    JPEG(false),
    RAW(false),
    PNG_A(true),
    PNG(false),
    WEBP_A(true),
    WEBP(false),
    ANIMATED_WEBP(true),
    AVIF(true),
    ANIMATED_AVIF(true),
    UNKNOWN(false);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2948a;

    ImageHeaderParser$ImageType(boolean z10) {
        this.f2948a = z10;
    }

    public boolean hasAlpha() {
        return this.f2948a;
    }

    public boolean isWebp() {
        int i7 = d.f10407a[ordinal()];
        return i7 == 1 || i7 == 2 || i7 == 3;
    }
}

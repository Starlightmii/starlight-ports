package org.apache.commons.compress.archivers.zip;

import java.util.Collections;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes2.dex */
public enum ZipMethod {
    STORED(0),
    UNSHRINKING(1),
    EXPANDING_LEVEL_1(2),
    EXPANDING_LEVEL_2(3),
    EXPANDING_LEVEL_3(4),
    EXPANDING_LEVEL_4(5),
    IMPLODING(6),
    TOKENIZATION(7),
    DEFLATED(8),
    ENHANCED_DEFLATED(9),
    PKWARE_IMPLODING(10),
    BZIP2(12),
    LZMA(14),
    ZSTD_DEPRECATED(20),
    ZSTD(93),
    XZ(95),
    JPEG(96),
    WAVPACK(97),
    PPMD(98),
    AES_ENCRYPTED(99),
    UNKNOWN(-1);

    static final int UNKNOWN_CODE = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f12282a = Collections.unmodifiableMap((Map) Stream.of((Object[]) values()).collect(Collectors.toMap(new com.google.common.math.o(2), Function.identity())));
    private final int code;

    ZipMethod(int i9) {
        this.code = i9;
    }

    public static ZipMethod getMethodByCode(int i9) {
        return (ZipMethod) f12282a.get(Integer.valueOf(i9));
    }

    public static boolean isZstd(int i9) {
        return i9 == ZSTD.getCode() || i9 == ZSTD_DEPRECATED.getCode();
    }

    public int getCode() {
        return this.code;
    }
}

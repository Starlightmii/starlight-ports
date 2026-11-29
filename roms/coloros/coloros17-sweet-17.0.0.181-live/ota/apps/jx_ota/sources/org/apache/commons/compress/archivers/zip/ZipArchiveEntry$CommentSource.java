package org.apache.commons.compress.archivers.zip;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ZipArchiveEntry$CommentSource {
    public static final ZipArchiveEntry$CommentSource COMMENT;
    public static final ZipArchiveEntry$CommentSource UNICODE_EXTRA_FIELD;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ZipArchiveEntry$CommentSource[] f12278a;

    static {
        ZipArchiveEntry$CommentSource zipArchiveEntry$CommentSource = new ZipArchiveEntry$CommentSource("COMMENT", 0);
        COMMENT = zipArchiveEntry$CommentSource;
        ZipArchiveEntry$CommentSource zipArchiveEntry$CommentSource2 = new ZipArchiveEntry$CommentSource("UNICODE_EXTRA_FIELD", 1);
        UNICODE_EXTRA_FIELD = zipArchiveEntry$CommentSource2;
        f12278a = new ZipArchiveEntry$CommentSource[]{zipArchiveEntry$CommentSource, zipArchiveEntry$CommentSource2};
    }

    public static ZipArchiveEntry$CommentSource valueOf(String str) {
        return (ZipArchiveEntry$CommentSource) Enum.valueOf(ZipArchiveEntry$CommentSource.class, str);
    }

    public static ZipArchiveEntry$CommentSource[] values() {
        return (ZipArchiveEntry$CommentSource[]) f12278a.clone();
    }
}

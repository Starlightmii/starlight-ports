package org.apache.commons.compress.archivers.zip;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ZipArchiveEntry$NameSource {
    public static final ZipArchiveEntry$NameSource NAME;
    public static final ZipArchiveEntry$NameSource NAME_WITH_EFS_FLAG;
    public static final ZipArchiveEntry$NameSource UNICODE_EXTRA_FIELD;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ZipArchiveEntry$NameSource[] f12280a;

    static {
        ZipArchiveEntry$NameSource zipArchiveEntry$NameSource = new ZipArchiveEntry$NameSource("NAME", 0);
        NAME = zipArchiveEntry$NameSource;
        ZipArchiveEntry$NameSource zipArchiveEntry$NameSource2 = new ZipArchiveEntry$NameSource("NAME_WITH_EFS_FLAG", 1);
        NAME_WITH_EFS_FLAG = zipArchiveEntry$NameSource2;
        ZipArchiveEntry$NameSource zipArchiveEntry$NameSource3 = new ZipArchiveEntry$NameSource("UNICODE_EXTRA_FIELD", 2);
        UNICODE_EXTRA_FIELD = zipArchiveEntry$NameSource3;
        f12280a = new ZipArchiveEntry$NameSource[]{zipArchiveEntry$NameSource, zipArchiveEntry$NameSource2, zipArchiveEntry$NameSource3};
    }

    public static ZipArchiveEntry$NameSource valueOf(String str) {
        return (ZipArchiveEntry$NameSource) Enum.valueOf(ZipArchiveEntry$NameSource.class, str);
    }

    public static ZipArchiveEntry$NameSource[] values() {
        return (ZipArchiveEntry$NameSource[]) f12280a.clone();
    }
}

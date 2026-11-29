package org.apache.commons.compress.archivers.zip;

import java.util.Arrays;
import java.util.function.Supplier;
import java.util.zip.ZipException;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'BEST_EFFORT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public class ZipArchiveEntry$ExtraFieldParsingMode {
    public static final ZipArchiveEntry$ExtraFieldParsingMode BEST_EFFORT;
    public static final ZipArchiveEntry$ExtraFieldParsingMode DRACONIC;
    public static final ZipArchiveEntry$ExtraFieldParsingMode ONLY_PARSEABLE_LENIENT;
    public static final ZipArchiveEntry$ExtraFieldParsingMode ONLY_PARSEABLE_STRICT;
    public static final ZipArchiveEntry$ExtraFieldParsingMode STRICT_FOR_KNOW_EXTRA_FIELDS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ZipArchiveEntry$ExtraFieldParsingMode[] f12279a;
    private final c onUnparseableData;

    static {
        c cVar = c.d;
        ZipArchiveEntry$ExtraFieldParsingMode zipArchiveEntry$ExtraFieldParsingMode = new ZipArchiveEntry$ExtraFieldParsingMode("BEST_EFFORT", 0, cVar) { // from class: org.apache.commons.compress.archivers.zip.ZipArchiveEntry$ExtraFieldParsingMode.1
            {
                s sVar = null;
            }

            @Override // org.apache.commons.compress.archivers.zip.ZipArchiveEntry$ExtraFieldParsingMode
            public u fill(u uVar, byte[] bArr, int i9, int i10, boolean z10) {
                return ZipArchiveEntry$ExtraFieldParsingMode.access$100(uVar, bArr, i9, i10, z10);
            }
        };
        BEST_EFFORT = zipArchiveEntry$ExtraFieldParsingMode;
        ZipArchiveEntry$ExtraFieldParsingMode zipArchiveEntry$ExtraFieldParsingMode2 = new ZipArchiveEntry$ExtraFieldParsingMode("STRICT_FOR_KNOW_EXTRA_FIELDS", 1, cVar);
        STRICT_FOR_KNOW_EXTRA_FIELDS = zipArchiveEntry$ExtraFieldParsingMode2;
        c cVar2 = c.c;
        ZipArchiveEntry$ExtraFieldParsingMode zipArchiveEntry$ExtraFieldParsingMode3 = new ZipArchiveEntry$ExtraFieldParsingMode("ONLY_PARSEABLE_LENIENT", 2, cVar2) { // from class: org.apache.commons.compress.archivers.zip.ZipArchiveEntry$ExtraFieldParsingMode.2
            {
                s sVar = null;
            }

            @Override // org.apache.commons.compress.archivers.zip.ZipArchiveEntry$ExtraFieldParsingMode
            public u fill(u uVar, byte[] bArr, int i9, int i10, boolean z10) {
                return ZipArchiveEntry$ExtraFieldParsingMode.access$100(uVar, bArr, i9, i10, z10);
            }
        };
        ONLY_PARSEABLE_LENIENT = zipArchiveEntry$ExtraFieldParsingMode3;
        ZipArchiveEntry$ExtraFieldParsingMode zipArchiveEntry$ExtraFieldParsingMode4 = new ZipArchiveEntry$ExtraFieldParsingMode("ONLY_PARSEABLE_STRICT", 3, cVar2);
        ONLY_PARSEABLE_STRICT = zipArchiveEntry$ExtraFieldParsingMode4;
        ZipArchiveEntry$ExtraFieldParsingMode zipArchiveEntry$ExtraFieldParsingMode5 = new ZipArchiveEntry$ExtraFieldParsingMode("DRACONIC", 4, c.f12287b);
        DRACONIC = zipArchiveEntry$ExtraFieldParsingMode5;
        f12279a = new ZipArchiveEntry$ExtraFieldParsingMode[]{zipArchiveEntry$ExtraFieldParsingMode, zipArchiveEntry$ExtraFieldParsingMode2, zipArchiveEntry$ExtraFieldParsingMode3, zipArchiveEntry$ExtraFieldParsingMode4, zipArchiveEntry$ExtraFieldParsingMode5};
    }

    public /* synthetic */ ZipArchiveEntry$ExtraFieldParsingMode(String str, int i9, c cVar, s sVar) {
        this(str, i9, cVar);
    }

    public static u access$100(u uVar, byte[] bArr, int i9, int i10, boolean z10) {
        try {
            d.a(uVar, bArr, i9, i10, z10);
            return uVar;
        } catch (ZipException unused) {
            k kVar = new k();
            kVar.f12298a = uVar.getHeaderId();
            if (z10) {
                kVar.f12299b = w.a(Arrays.copyOfRange(bArr, i9, i10 + i9));
            } else {
                w.a(Arrays.copyOfRange(bArr, i9, i10 + i9));
            }
            return kVar;
        }
    }

    public static ZipArchiveEntry$ExtraFieldParsingMode valueOf(String str) {
        return (ZipArchiveEntry$ExtraFieldParsingMode) Enum.valueOf(ZipArchiveEntry$ExtraFieldParsingMode.class, str);
    }

    public static ZipArchiveEntry$ExtraFieldParsingMode[] values() {
        return (ZipArchiveEntry$ExtraFieldParsingMode[]) f12279a.clone();
    }

    public u createExtraField(ZipShort zipShort) {
        Supplier supplier = (Supplier) d.f12289a.get(zipShort);
        u uVar = supplier != null ? (u) supplier.get() : null;
        if (uVar != null) {
            return uVar;
        }
        k kVar = new k();
        kVar.f12298a = zipShort;
        return kVar;
    }

    public u fill(u uVar, byte[] bArr, int i9, int i10, boolean z10) throws ZipException {
        d.a(uVar, bArr, i9, i10, z10);
        return uVar;
    }

    public u onUnparseableExtraField(byte[] bArr, int i9, int i10, boolean z10, int i11) throws ZipException {
        int i12 = this.onUnparseableData.f12288a;
        if (i12 == 0) {
            StringBuilder sbT = androidx.view.e.t("Bad extra field starting at ", i9, ".  Block length of ", i11, " bytes exceeds remaining data of ");
            sbT.append(i10 - 4);
            sbT.append(" bytes.");
            throw new ZipException(sbT.toString());
        }
        if (i12 == 1) {
            return null;
        }
        if (i12 != 2) {
            throw new ZipException(androidx.view.e.f(i12, "Unknown UnparseableExtraField key: "));
        }
        j jVar = new j();
        if (z10) {
            jVar.parseFromLocalFileData(bArr, i9, i10);
            return jVar;
        }
        jVar.parseFromCentralDirectoryData(bArr, i9, i10);
        return jVar;
    }

    public ZipArchiveEntry$ExtraFieldParsingMode(String str, int i9, c cVar) {
        super(str, i9);
        this.onUnparseableData = cVar;
    }
}

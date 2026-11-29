package org.apache.commons.compress.archivers.zip;

/* JADX INFO: loaded from: classes.dex */
public interface ExtraFieldParsingBehavior extends UnparseableExtraFieldBehavior {
    ZipExtraField createExtraField(ZipShort zipShort);

    ZipExtraField fill(ZipExtraField zipExtraField, byte[] bArr, int i7, int i10, boolean z10);
}

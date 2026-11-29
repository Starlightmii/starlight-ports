package org.apache.commons.compress.archivers.zip;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes.dex */
public class ExtraFieldUtils {
    static final ZipExtraField[] EMPTY_ZIP_EXTRA_FIELD_ARRAY;
    private static final ConcurrentMap<ZipShort, Supplier<ZipExtraField>> IMPLEMENTATIONS;
    private static final int WORD = 4;

    public static final class UnparseableExtraField implements UnparseableExtraFieldBehavior {
        public static final int READ_KEY = 2;
        public static final int SKIP_KEY = 1;
        public static final int THROW_KEY = 0;
        private final int key;
        public static final UnparseableExtraField THROW = new UnparseableExtraField(0);
        public static final UnparseableExtraField SKIP = new UnparseableExtraField(1);
        public static final UnparseableExtraField READ = new UnparseableExtraField(2);

        private UnparseableExtraField(int i7) {
            this.key = i7;
        }

        public int getKey() {
            return this.key;
        }

        @Override // org.apache.commons.compress.archivers.zip.UnparseableExtraFieldBehavior
        public ZipExtraField onUnparseableExtraField(byte[] bArr, int i7, int i10, boolean z10, int i11) throws ZipException {
            int i12 = this.key;
            if (i12 == 0) {
                StringBuilder sbR = a0.c.r("Bad extra field starting at ", i7, i11, ".  Block length of ", " bytes exceeds remaining data of ");
                sbR.append(i10 - 4);
                sbR.append(" bytes.");
                throw new ZipException(sbR.toString());
            }
            if (i12 == 1) {
                return null;
            }
            if (i12 != 2) {
                throw new ZipException("Unknown UnparseableExtraField key: " + this.key);
            }
            UnparseableExtraFieldData unparseableExtraFieldData = new UnparseableExtraFieldData();
            if (z10) {
                unparseableExtraFieldData.parseFromLocalFileData(bArr, i7, i10);
                return unparseableExtraFieldData;
            }
            unparseableExtraFieldData.parseFromCentralDirectoryData(bArr, i7, i10);
            return unparseableExtraFieldData;
        }
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        IMPLEMENTATIONS = concurrentHashMap;
        concurrentHashMap.put(AsiExtraField.HEADER_ID, new a(0));
        concurrentHashMap.put(X5455_ExtendedTimestamp.HEADER_ID, new a(9));
        concurrentHashMap.put(X7875_NewUnix.HEADER_ID, new a(10));
        concurrentHashMap.put(JarMarker.ID, new a(11));
        concurrentHashMap.put(UnicodePathExtraField.UPATH_ID, new a(12));
        concurrentHashMap.put(UnicodeCommentExtraField.UCOM_ID, new a(13));
        concurrentHashMap.put(Zip64ExtendedInformationExtraField.HEADER_ID, new a(1));
        concurrentHashMap.put(X000A_NTFS.HEADER_ID, new a(2));
        concurrentHashMap.put(X0014_X509Certificates.HEADER_ID, new a(3));
        concurrentHashMap.put(X0015_CertificateIdForFile.HEADER_ID, new a(4));
        concurrentHashMap.put(X0016_CertificateIdForCentralDirectory.HEADER_ID, new a(5));
        concurrentHashMap.put(X0017_StrongEncryptionHeader.HEADER_ID, new a(6));
        concurrentHashMap.put(X0019_EncryptionRecipientCertificateList.HEADER_ID, new a(7));
        concurrentHashMap.put(ResourceAlignmentExtraField.ID, new a(8));
        EMPTY_ZIP_EXTRA_FIELD_ARRAY = new ZipExtraField[0];
    }

    public static ZipExtraField createExtraField(ZipShort zipShort) {
        ZipExtraField zipExtraFieldCreateExtraFieldNoDefault = createExtraFieldNoDefault(zipShort);
        if (zipExtraFieldCreateExtraFieldNoDefault != null) {
            return zipExtraFieldCreateExtraFieldNoDefault;
        }
        UnrecognizedExtraField unrecognizedExtraField = new UnrecognizedExtraField();
        unrecognizedExtraField.setHeaderId(zipShort);
        return unrecognizedExtraField;
    }

    public static ZipExtraField createExtraFieldNoDefault(ZipShort zipShort) {
        Supplier<ZipExtraField> supplier = IMPLEMENTATIONS.get(zipShort);
        if (supplier != null) {
            return supplier.get();
        }
        return null;
    }

    public static ZipExtraField fillExtraField(ZipExtraField zipExtraField, byte[] bArr, int i7, int i10, boolean z10) throws ZipException {
        try {
            if (z10) {
                zipExtraField.parseFromLocalFileData(bArr, i7, i10);
                return zipExtraField;
            }
            zipExtraField.parseFromCentralDirectoryData(bArr, i7, i10);
            return zipExtraField;
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ((ZipException) new ZipException("Failed to parse corrupt ZIP extra field of type " + Integer.toHexString(zipExtraField.getHeaderId().getValue())).initCause(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ZipExtraField lambda$register$0(Constructor constructor, Class cls) {
        try {
            return (ZipExtraField) constructor.newInstance(null);
        } catch (ReflectiveOperationException e10) {
            throw new IllegalStateException(cls.toString(), e10);
        }
    }

    public static byte[] mergeCentralDirectoryData(ZipExtraField[] zipExtraFieldArr) {
        byte[] centralDirectoryData;
        int length = zipExtraFieldArr.length;
        boolean z10 = length > 0 && (zipExtraFieldArr[length + (-1)] instanceof UnparseableExtraFieldData);
        int i7 = z10 ? length - 1 : length;
        int value = i7 * 4;
        for (ZipExtraField zipExtraField : zipExtraFieldArr) {
            value += zipExtraField.getCentralDirectoryLength().getValue();
        }
        byte[] bArr = new byte[value];
        int length2 = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            System.arraycopy(zipExtraFieldArr[i10].getHeaderId().getBytes(), 0, bArr, length2, 2);
            System.arraycopy(zipExtraFieldArr[i10].getCentralDirectoryLength().getBytes(), 0, bArr, length2 + 2, 2);
            length2 += 4;
            byte[] centralDirectoryData2 = zipExtraFieldArr[i10].getCentralDirectoryData();
            if (centralDirectoryData2 != null) {
                System.arraycopy(centralDirectoryData2, 0, bArr, length2, centralDirectoryData2.length);
                length2 += centralDirectoryData2.length;
            }
        }
        if (z10 && (centralDirectoryData = zipExtraFieldArr[length - 1].getCentralDirectoryData()) != null) {
            System.arraycopy(centralDirectoryData, 0, bArr, length2, centralDirectoryData.length);
        }
        return bArr;
    }

    public static byte[] mergeLocalFileDataData(ZipExtraField[] zipExtraFieldArr) {
        byte[] localFileDataData;
        int length = zipExtraFieldArr.length;
        boolean z10 = length > 0 && (zipExtraFieldArr[length + (-1)] instanceof UnparseableExtraFieldData);
        int i7 = z10 ? length - 1 : length;
        int value = i7 * 4;
        for (ZipExtraField zipExtraField : zipExtraFieldArr) {
            value += zipExtraField.getLocalFileDataLength().getValue();
        }
        byte[] bArr = new byte[value];
        int length2 = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            System.arraycopy(zipExtraFieldArr[i10].getHeaderId().getBytes(), 0, bArr, length2, 2);
            System.arraycopy(zipExtraFieldArr[i10].getLocalFileDataLength().getBytes(), 0, bArr, length2 + 2, 2);
            length2 += 4;
            byte[] localFileDataData2 = zipExtraFieldArr[i10].getLocalFileDataData();
            if (localFileDataData2 != null) {
                System.arraycopy(localFileDataData2, 0, bArr, length2, localFileDataData2.length);
                length2 += localFileDataData2.length;
            }
        }
        if (z10 && (localFileDataData = zipExtraFieldArr[length - 1].getLocalFileDataData()) != null) {
            System.arraycopy(localFileDataData, 0, bArr, length2, localFileDataData.length);
        }
        return bArr;
    }

    public static ZipExtraField[] parse(byte[] bArr) {
        return parse(bArr, true, UnparseableExtraField.THROW);
    }

    @Deprecated
    public static void register(Class<?> cls) {
        try {
            Constructor constructor = cls.asSubclass(ZipExtraField.class).getConstructor(null);
            IMPLEMENTATIONS.put(((ZipExtraField) cls.asSubclass(ZipExtraField.class).getConstructor(null).newInstance(null)).getHeaderId(), new b(constructor, cls, 0));
        } catch (ReflectiveOperationException e10) {
            throw new IllegalArgumentException(cls.toString(), e10);
        }
    }

    public static ZipExtraField[] parse(byte[] bArr, boolean z10) {
        return parse(bArr, z10, UnparseableExtraField.THROW);
    }

    public static ZipExtraField[] parse(byte[] bArr, boolean z10, ExtraFieldParsingBehavior extraFieldParsingBehavior) throws ZipException {
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i7 = 0;
        while (i7 <= length - 4) {
            ZipShort zipShort = new ZipShort(bArr, i7);
            int value = new ZipShort(bArr, i7 + 2).getValue();
            int i10 = i7 + 4;
            if (i10 + value > length) {
                ZipExtraField zipExtraFieldOnUnparseableExtraField = extraFieldParsingBehavior.onUnparseableExtraField(bArr, i7, length - i7, z10, value);
                if (zipExtraFieldOnUnparseableExtraField == null) {
                    break;
                }
                arrayList.add(zipExtraFieldOnUnparseableExtraField);
                break;
            }
            byte[] bArr2 = bArr;
            boolean z11 = z10;
            ExtraFieldParsingBehavior extraFieldParsingBehavior2 = extraFieldParsingBehavior;
            try {
                ZipExtraField zipExtraFieldCreateExtraField = extraFieldParsingBehavior2.createExtraField(zipShort);
                Objects.requireNonNull(zipExtraFieldCreateExtraField, "createExtraField must not return null");
                ZipExtraField zipExtraFieldFill = extraFieldParsingBehavior2.fill(zipExtraFieldCreateExtraField, bArr2, i10, value, z11);
                Objects.requireNonNull(zipExtraFieldFill, "fill must not return null");
                arrayList.add(zipExtraFieldFill);
                i7 += value + 4;
                extraFieldParsingBehavior = extraFieldParsingBehavior2;
                bArr = bArr2;
                z10 = z11;
            } catch (IllegalAccessException | InstantiationException e10) {
                throw ((ZipException) new ZipException(e10.getMessage()).initCause(e10));
            }
        }
        return (ZipExtraField[]) arrayList.toArray(EMPTY_ZIP_EXTRA_FIELD_ARRAY);
    }

    public static ZipExtraField[] parse(byte[] bArr, boolean z10, final UnparseableExtraField unparseableExtraField) {
        return parse(bArr, z10, new ExtraFieldParsingBehavior() { // from class: org.apache.commons.compress.archivers.zip.ExtraFieldUtils.1
            @Override // org.apache.commons.compress.archivers.zip.ExtraFieldParsingBehavior
            public ZipExtraField createExtraField(ZipShort zipShort) {
                return ExtraFieldUtils.createExtraField(zipShort);
            }

            @Override // org.apache.commons.compress.archivers.zip.ExtraFieldParsingBehavior
            public ZipExtraField fill(ZipExtraField zipExtraField, byte[] bArr2, int i7, int i10, boolean z11) {
                return ExtraFieldUtils.fillExtraField(zipExtraField, bArr2, i7, i10, z11);
            }

            @Override // org.apache.commons.compress.archivers.zip.UnparseableExtraFieldBehavior
            public ZipExtraField onUnparseableExtraField(byte[] bArr2, int i7, int i10, boolean z11, int i11) {
                return unparseableExtraField.onUnparseableExtraField(bArr2, i7, i10, z11, i11);
            }
        });
    }
}

package org.apache.commons.compress.archivers.zip;

import defpackage.t6;
import defpackage.u6;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ExtraFieldUtils {
    static final ZipExtraField[] EMPTY_ZIP_EXTRA_FIELD_ARRAY;
    private static final ConcurrentMap<ZipShort, Supplier<ZipExtraField>> IMPLEMENTATIONS;
    private static final int WORD = 4;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class UnparseableExtraField implements UnparseableExtraFieldBehavior {
        public static final int READ_KEY = 2;
        public static final int SKIP_KEY = 1;
        public static final int THROW_KEY = 0;
        private final int key;
        public static final UnparseableExtraField THROW = new UnparseableExtraField(0);
        public static final UnparseableExtraField SKIP = new UnparseableExtraField(1);
        public static final UnparseableExtraField READ = new UnparseableExtraField(2);

        private UnparseableExtraField(int i) {
            this.key = i;
        }

        public int getKey() {
            return this.key;
        }

        @Override // org.apache.commons.compress.archivers.zip.UnparseableExtraFieldBehavior
        public ZipExtraField onUnparseableExtraField(byte[] bArr, int i, int i2, boolean z, int i3) throws ZipException {
            int i4 = this.key;
            if (i4 == 0) {
                StringBuilder sb = new StringBuilder("Bad extra field starting at ");
                sb.append(i);
                sb.append(".  Block length of ");
                sb.append(i3);
                sb.append(" bytes exceeds remaining data of ");
                sb.append(i2 - 4);
                sb.append(" bytes.");
                throw new ZipException(sb.toString());
            }
            if (i4 == 1) {
                return null;
            }
            if (i4 != 2) {
                throw new ZipException("Unknown UnparseableExtraField key: " + this.key);
            }
            UnparseableExtraFieldData unparseableExtraFieldData = new UnparseableExtraFieldData();
            if (z) {
                unparseableExtraFieldData.parseFromLocalFileData(bArr, i, i2);
                return unparseableExtraFieldData;
            }
            unparseableExtraFieldData.parseFromCentralDirectoryData(bArr, i, i2);
            return unparseableExtraFieldData;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public class a implements ExtraFieldParsingBehavior {
        final /* synthetic */ UnparseableExtraField val$onUnparseableData;

        public a(UnparseableExtraField unparseableExtraField) {
            this.val$onUnparseableData = unparseableExtraField;
        }

        @Override // org.apache.commons.compress.archivers.zip.ExtraFieldParsingBehavior
        public ZipExtraField createExtraField(ZipShort zipShort) {
            return ExtraFieldUtils.createExtraField(zipShort);
        }

        @Override // org.apache.commons.compress.archivers.zip.ExtraFieldParsingBehavior
        public ZipExtraField fill(ZipExtraField zipExtraField, byte[] bArr, int i, int i2, boolean z) {
            return ExtraFieldUtils.fillExtraField(zipExtraField, bArr, i, i2, z);
        }

        @Override // org.apache.commons.compress.archivers.zip.UnparseableExtraFieldBehavior
        public ZipExtraField onUnparseableExtraField(byte[] bArr, int i, int i2, boolean z, int i3) {
            return this.val$onUnparseableData.onUnparseableExtraField(bArr, i, i2, z, i3);
        }
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        IMPLEMENTATIONS = concurrentHashMap;
        concurrentHashMap.put(AsiExtraField.HEADER_ID, new t6(0));
        concurrentHashMap.put(X5455_ExtendedTimestamp.HEADER_ID, new t6(9));
        concurrentHashMap.put(X7875_NewUnix.HEADER_ID, new t6(10));
        concurrentHashMap.put(JarMarker.ID, new t6(11));
        concurrentHashMap.put(UnicodePathExtraField.UPATH_ID, new t6(12));
        concurrentHashMap.put(UnicodeCommentExtraField.UCOM_ID, new t6(13));
        concurrentHashMap.put(Zip64ExtendedInformationExtraField.HEADER_ID, new t6(1));
        concurrentHashMap.put(X000A_NTFS.HEADER_ID, new t6(2));
        concurrentHashMap.put(X0014_X509Certificates.HEADER_ID, new t6(3));
        concurrentHashMap.put(X0015_CertificateIdForFile.HEADER_ID, new t6(4));
        concurrentHashMap.put(X0016_CertificateIdForCentralDirectory.HEADER_ID, new t6(5));
        concurrentHashMap.put(X0017_StrongEncryptionHeader.HEADER_ID, new t6(6));
        concurrentHashMap.put(X0019_EncryptionRecipientCertificateList.HEADER_ID, new t6(7));
        concurrentHashMap.put(ResourceAlignmentExtraField.ID, new t6(8));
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

    public static ZipExtraField fillExtraField(ZipExtraField zipExtraField, byte[] bArr, int i, int i2, boolean z) throws ZipException {
        try {
            if (z) {
                zipExtraField.parseFromLocalFileData(bArr, i, i2);
                return zipExtraField;
            }
            zipExtraField.parseFromCentralDirectoryData(bArr, i, i2);
            return zipExtraField;
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ((ZipException) new ZipException("Failed to parse corrupt ZIP extra field of type " + Integer.toHexString(zipExtraField.getHeaderId().getValue())).initCause(e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ZipExtraField lambda$register$0(Constructor constructor, Class cls) {
        try {
            return (ZipExtraField) constructor.newInstance(null);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(cls.toString(), e);
        }
    }

    public static byte[] mergeCentralDirectoryData(ZipExtraField[] zipExtraFieldArr) {
        byte[] centralDirectoryData;
        int length = zipExtraFieldArr.length;
        boolean z = length > 0 && (zipExtraFieldArr[length + (-1)] instanceof UnparseableExtraFieldData);
        int i = z ? length - 1 : length;
        int value = i * 4;
        for (ZipExtraField zipExtraField : zipExtraFieldArr) {
            value += zipExtraField.getCentralDirectoryLength().getValue();
        }
        byte[] bArr = new byte[value];
        int length2 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            System.arraycopy(zipExtraFieldArr[i2].getHeaderId().getBytes(), 0, bArr, length2, 2);
            System.arraycopy(zipExtraFieldArr[i2].getCentralDirectoryLength().getBytes(), 0, bArr, length2 + 2, 2);
            length2 += 4;
            byte[] centralDirectoryData2 = zipExtraFieldArr[i2].getCentralDirectoryData();
            if (centralDirectoryData2 != null) {
                System.arraycopy(centralDirectoryData2, 0, bArr, length2, centralDirectoryData2.length);
                length2 += centralDirectoryData2.length;
            }
        }
        if (z && (centralDirectoryData = zipExtraFieldArr[length - 1].getCentralDirectoryData()) != null) {
            System.arraycopy(centralDirectoryData, 0, bArr, length2, centralDirectoryData.length);
        }
        return bArr;
    }

    public static byte[] mergeLocalFileDataData(ZipExtraField[] zipExtraFieldArr) {
        byte[] localFileDataData;
        int length = zipExtraFieldArr.length;
        boolean z = length > 0 && (zipExtraFieldArr[length + (-1)] instanceof UnparseableExtraFieldData);
        int i = z ? length - 1 : length;
        int value = i * 4;
        for (ZipExtraField zipExtraField : zipExtraFieldArr) {
            value += zipExtraField.getLocalFileDataLength().getValue();
        }
        byte[] bArr = new byte[value];
        int length2 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            System.arraycopy(zipExtraFieldArr[i2].getHeaderId().getBytes(), 0, bArr, length2, 2);
            System.arraycopy(zipExtraFieldArr[i2].getLocalFileDataLength().getBytes(), 0, bArr, length2 + 2, 2);
            length2 += 4;
            byte[] localFileDataData2 = zipExtraFieldArr[i2].getLocalFileDataData();
            if (localFileDataData2 != null) {
                System.arraycopy(localFileDataData2, 0, bArr, length2, localFileDataData2.length);
                length2 += localFileDataData2.length;
            }
        }
        if (z && (localFileDataData = zipExtraFieldArr[length - 1].getLocalFileDataData()) != null) {
            System.arraycopy(localFileDataData, 0, bArr, length2, localFileDataData.length);
        }
        return bArr;
    }

    public static ZipExtraField[] parse(byte[] bArr, boolean z, ExtraFieldParsingBehavior extraFieldParsingBehavior) throws ZipException {
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i = 0;
        while (i <= length - 4) {
            ZipShort zipShort = new ZipShort(bArr, i);
            int value = new ZipShort(bArr, i + 2).getValue();
            int i2 = i + 4;
            if (i2 + value > length) {
                ZipExtraField zipExtraFieldOnUnparseableExtraField = extraFieldParsingBehavior.onUnparseableExtraField(bArr, i, length - i, z, value);
                if (zipExtraFieldOnUnparseableExtraField == null) {
                    break;
                }
                arrayList.add(zipExtraFieldOnUnparseableExtraField);
                break;
            }
            byte[] bArr2 = bArr;
            boolean z2 = z;
            ExtraFieldParsingBehavior extraFieldParsingBehavior2 = extraFieldParsingBehavior;
            try {
                ZipExtraField zipExtraFieldCreateExtraField = extraFieldParsingBehavior2.createExtraField(zipShort);
                Objects.requireNonNull(zipExtraFieldCreateExtraField, "createExtraField must not return null");
                ZipExtraField zipExtraFieldFill = extraFieldParsingBehavior2.fill(zipExtraFieldCreateExtraField, bArr2, i2, value, z2);
                Objects.requireNonNull(zipExtraFieldFill, "fill must not return null");
                arrayList.add(zipExtraFieldFill);
                i += value + 4;
                extraFieldParsingBehavior = extraFieldParsingBehavior2;
                bArr = bArr2;
                z = z2;
            } catch (IllegalAccessException | InstantiationException e) {
                throw ((ZipException) new ZipException(e.getMessage()).initCause(e));
            }
        }
        return (ZipExtraField[]) arrayList.toArray(EMPTY_ZIP_EXTRA_FIELD_ARRAY);
    }

    @Deprecated
    public static void register(Class<?> cls) {
        try {
            Constructor constructor = cls.asSubclass(ZipExtraField.class).getConstructor(null);
            ZipExtraField zipExtraField = (ZipExtraField) cls.asSubclass(ZipExtraField.class).getConstructor(null).newInstance(null);
            ConcurrentMap<ZipShort, Supplier<ZipExtraField>> concurrentMap = IMPLEMENTATIONS;
            ZipShort headerId = zipExtraField.getHeaderId();
            u6 u6Var = new u6();
            u6Var.a = constructor;
            u6Var.b = cls;
            VarHandle.storeStoreFence();
            concurrentMap.put(headerId, u6Var);
        } catch (ReflectiveOperationException e) {
            throw new IllegalArgumentException(cls.toString(), e);
        }
    }

    public static ZipExtraField[] parse(byte[] bArr, boolean z) {
        return parse(bArr, z, UnparseableExtraField.THROW);
    }

    public static ZipExtraField[] parse(byte[] bArr) {
        return parse(bArr, true, UnparseableExtraField.THROW);
    }

    public static ZipExtraField[] parse(byte[] bArr, boolean z, UnparseableExtraField unparseableExtraField) {
        return parse(bArr, z, new a(unparseableExtraField));
    }
}

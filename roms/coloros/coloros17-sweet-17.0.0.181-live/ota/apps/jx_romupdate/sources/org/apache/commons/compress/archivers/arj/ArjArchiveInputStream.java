package org.apache.commons.compress.archivers.arj;

import defpackage.c8;
import defpackage.k3;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.zip.CRC32;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveException;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.utils.BoundedInputStream;
import org.apache.commons.compress.utils.CRC32VerifyingInputStream;
import org.apache.commons.compress.utils.IOUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ArjArchiveInputStream extends ArchiveInputStream<ArjArchiveEntry> {
    private static final int ARJ_MAGIC_1 = 96;
    private static final int ARJ_MAGIC_2 = 234;
    private static final String ENCODING_NAME = "CP437";
    private InputStream currentInputStream;
    private a currentLocalFileHeader;
    private final DataInputStream dis;
    private final b mainHeader;

    public ArjArchiveInputStream(InputStream inputStream, String str) throws ArchiveException {
        super(inputStream, str);
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.dis = dataInputStream;
        ((FilterInputStream) this).in = dataInputStream;
        try {
            b mainHeader = readMainHeader();
            this.mainHeader = mainHeader;
            int i = mainHeader.arjFlags;
            if ((i & 1) != 0) {
                throw new ArchiveException("Encrypted ARJ files are unsupported");
            }
            if ((i & 4) != 0) {
                throw new ArchiveException("Multi-volume ARJ files are unsupported");
            }
        } catch (IOException e) {
            throw new ArchiveException(e.getMessage(), e);
        }
    }

    public static boolean matches(byte[] bArr, int i) {
        return i >= 2 && (bArr[0] & 255) == 96 && (bArr[1] & 255) == ARJ_MAGIC_2;
    }

    private int read16(DataInputStream dataInputStream) throws IOException {
        int unsignedShort = dataInputStream.readUnsignedShort();
        count(2);
        return Integer.reverseBytes(unsignedShort) >>> 16;
    }

    private int read32(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        count(4);
        return Integer.reverseBytes(i);
    }

    private int read8(DataInputStream dataInputStream) throws IOException {
        int unsignedByte = dataInputStream.readUnsignedByte();
        count(1);
        return unsignedByte;
    }

    private void readExtraData(int i, DataInputStream dataInputStream, a aVar) {
        if (i >= 33) {
            aVar.extendedFilePosition = read32(dataInputStream);
            if (i >= 45) {
                aVar.dateTimeAccessed = read32(dataInputStream);
                aVar.dateTimeCreated = read32(dataInputStream);
                aVar.originalSizeEvenForVolumes = read32(dataInputStream);
                pushedBackBytes(12L);
            }
            pushedBackBytes(4L);
        }
    }

    private byte[] readHeader() throws IOException {
        boolean z = false;
        byte[] range = null;
        do {
            int i = read8(this.dis);
            while (true) {
                int i2 = read8(this.dis);
                if (i == 96 || i2 == ARJ_MAGIC_2) {
                    break;
                }
                i = i2;
            }
            int i3 = read16(this.dis);
            if (i3 == 0) {
                return null;
            }
            if (i3 <= 2600) {
                range = readRange(this.dis, i3);
                long j = ((long) read32(this.dis)) & 4294967295L;
                CRC32 crc32 = new CRC32();
                crc32.update(range);
                if (j == crc32.getValue()) {
                    z = true;
                }
            }
        } while (!z);
        return range;
    }

    private a readLocalFileHeader() throws IOException {
        byte[] header = readHeader();
        if (header == null) {
            return null;
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(header));
        try {
            int unsignedByte = dataInputStream.readUnsignedByte();
            byte[] range = readRange(dataInputStream, unsignedByte - 1);
            pushedBackBytes(range.length);
            DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream(range));
            try {
                a aVar = new a();
                aVar.archiverVersionNumber = dataInputStream2.readUnsignedByte();
                aVar.minVersionToExtract = dataInputStream2.readUnsignedByte();
                aVar.hostOS = dataInputStream2.readUnsignedByte();
                aVar.arjFlags = dataInputStream2.readUnsignedByte();
                aVar.method = dataInputStream2.readUnsignedByte();
                aVar.fileType = dataInputStream2.readUnsignedByte();
                aVar.reserved = dataInputStream2.readUnsignedByte();
                aVar.dateTimeModified = read32(dataInputStream2);
                aVar.compressedSize = ((long) read32(dataInputStream2)) & 4294967295L;
                aVar.originalSize = ((long) read32(dataInputStream2)) & 4294967295L;
                aVar.originalCrc32 = ((long) read32(dataInputStream2)) & 4294967295L;
                aVar.fileSpecPosition = read16(dataInputStream2);
                aVar.fileAccessMode = read16(dataInputStream2);
                pushedBackBytes(20L);
                aVar.firstChapter = dataInputStream2.readUnsignedByte();
                aVar.lastChapter = dataInputStream2.readUnsignedByte();
                readExtraData(unsignedByte, dataInputStream2, aVar);
                aVar.name = readString(dataInputStream);
                aVar.comment = readString(dataInputStream);
                ArrayList arrayList = new ArrayList();
                while (true) {
                    int i = read16(this.dis);
                    if (i <= 0) {
                        aVar.extendedHeaders = (byte[][]) arrayList.toArray(new byte[0][]);
                        dataInputStream2.close();
                        dataInputStream.close();
                        return aVar;
                    }
                    byte[] range2 = readRange(this.dis, i);
                    long j = ((long) read32(this.dis)) & 4294967295L;
                    CRC32 crc32 = new CRC32();
                    crc32.update(range2);
                    if (j != crc32.getValue()) {
                        throw new IOException("Extended header CRC32 verification failure");
                    }
                    arrayList.add(range2);
                }
            } catch (Throwable th) {
                try {
                    dataInputStream2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                dataInputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    private b readMainHeader() throws IOException {
        byte[] header = readHeader();
        if (header == null) {
            k3.y("Archive ends without any headers");
            return null;
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(header));
        int unsignedByte = dataInputStream.readUnsignedByte();
        byte[] range = readRange(dataInputStream, unsignedByte - 1);
        pushedBackBytes(range.length);
        DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream(range));
        b bVar = new b();
        bVar.archiverVersionNumber = dataInputStream2.readUnsignedByte();
        bVar.minVersionToExtract = dataInputStream2.readUnsignedByte();
        bVar.hostOS = dataInputStream2.readUnsignedByte();
        bVar.arjFlags = dataInputStream2.readUnsignedByte();
        bVar.securityVersion = dataInputStream2.readUnsignedByte();
        bVar.fileType = dataInputStream2.readUnsignedByte();
        bVar.reserved = dataInputStream2.readUnsignedByte();
        bVar.dateTimeCreated = read32(dataInputStream2);
        bVar.dateTimeModified = read32(dataInputStream2);
        bVar.archiveSize = ((long) read32(dataInputStream2)) & 4294967295L;
        bVar.securityEnvelopeFilePosition = read32(dataInputStream2);
        bVar.fileSpecPosition = read16(dataInputStream2);
        bVar.securityEnvelopeLength = read16(dataInputStream2);
        pushedBackBytes(20L);
        bVar.encryptionVersion = dataInputStream2.readUnsignedByte();
        bVar.lastChapter = dataInputStream2.readUnsignedByte();
        if (unsignedByte >= 33) {
            bVar.arjProtectionFactor = dataInputStream2.readUnsignedByte();
            bVar.arjFlags2 = dataInputStream2.readUnsignedByte();
            dataInputStream2.readUnsignedByte();
            dataInputStream2.readUnsignedByte();
        }
        bVar.name = readString(dataInputStream);
        bVar.comment = readString(dataInputStream);
        int i = read16(this.dis);
        if (i > 0) {
            bVar.extendedHeaderBytes = readRange(this.dis, i);
            long j = ((long) read32(this.dis)) & 4294967295L;
            CRC32 crc32 = new CRC32();
            crc32.update(bVar.extendedHeaderBytes);
            if (j != crc32.getValue()) {
                k3.y("Extended header CRC32 verification failure");
                return null;
            }
        }
        return bVar;
    }

    private byte[] readRange(InputStream inputStream, int i) throws EOFException {
        byte[] range = IOUtils.readRange(inputStream, i);
        count(range.length);
        if (range.length >= i) {
            return range;
        }
        k3.d();
        return null;
    }

    private String readString(DataInputStream dataInputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int unsignedByte = dataInputStream.readUnsignedByte();
                if (unsignedByte == 0) {
                    String string = byteArrayOutputStream.toString(getCharset().name());
                    byteArrayOutputStream.close();
                    return string;
                }
                byteArrayOutputStream.write(unsignedByte);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // org.apache.commons.compress.archivers.ArchiveInputStream
    public boolean canReadEntryData(ArchiveEntry archiveEntry) {
        return (archiveEntry instanceof ArjArchiveEntry) && ((ArjArchiveEntry) archiveEntry).getMethod() == 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.dis.close();
    }

    public String getArchiveComment() {
        return this.mainHeader.comment;
    }

    public String getArchiveName() {
        return this.mainHeader.name;
    }

    @Override // org.apache.commons.compress.archivers.ArchiveInputStream
    public ArjArchiveEntry getNextEntry() throws IOException {
        InputStream inputStream = this.currentInputStream;
        if (inputStream != null) {
            c8.f(inputStream, Long.MAX_VALUE);
            this.currentInputStream.close();
            this.currentLocalFileHeader = null;
            this.currentInputStream = null;
        }
        a localFileHeader = readLocalFileHeader();
        this.currentLocalFileHeader = localFileHeader;
        if (localFileHeader == null) {
            this.currentInputStream = null;
            return null;
        }
        this.currentInputStream = new BoundedInputStream(this.dis, localFileHeader.compressedSize);
        if (this.currentLocalFileHeader.method == 0) {
            InputStream inputStream2 = this.currentInputStream;
            a aVar = this.currentLocalFileHeader;
            this.currentInputStream = new CRC32VerifyingInputStream(inputStream2, aVar.originalSize, aVar.originalCrc32);
        }
        return new ArjArchiveEntry(this.currentLocalFileHeader);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        a aVar = this.currentLocalFileHeader;
        if (aVar == null) {
            k3.k("No current arj entry");
            return 0;
        }
        if (aVar.method == 0) {
            return this.currentInputStream.read(bArr, i, i2);
        }
        k3.e(this.currentLocalFileHeader.method, "Unsupported compression method ");
        return 0;
    }

    public ArjArchiveInputStream(InputStream inputStream) {
        this(inputStream, ENCODING_NAME);
    }
}

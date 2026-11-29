package org.apache.commons.io.filefilter;

import androidx.view.e;
import androidx.window.area.c;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import java.util.Objects;
import og.h;
import org.apache.commons.io.RandomAccessFileMode;
import sg.a;

/* JADX INFO: loaded from: classes2.dex */
public class MagicNumberFileFilter extends a implements Serializable {
    private static final long serialVersionUID = -547733176983104172L;
    private final long byteOffset;
    private final byte[] magicNumbers;

    public MagicNumberFileFilter(byte[] bArr) {
        this(bArr, 0L);
    }

    public static Boolean a(MagicNumberFileFilter magicNumberFileFilter, RandomAccessFile randomAccessFile) throws IOException {
        byte[] bArr;
        byte[] bArr2 = magicNumberFileFilter.magicNumbers;
        long j2 = magicNumberFileFilter.byteOffset;
        int length = bArr2.length;
        randomAccessFile.seek(j2);
        byte[] bArr3 = h.f12065a;
        if (length < 0) {
            throw new IllegalArgumentException(e.f(length, "Size must be equal or greater than zero: "));
        }
        if (length == 0) {
            bArr = h.f12065a;
        } else {
            byte[] bArr4 = new byte[length];
            int i9 = 0;
            while (i9 < length) {
                int i10 = randomAccessFile.read(bArr4, i9, length - i9);
                if (i10 == -1) {
                    break;
                }
                i9 += i10;
            }
            if (i9 != length) {
                throw new IOException(e.g(i9, "Unexpected read size, current: ", length, ", expected: "));
            }
            bArr = bArr4;
        }
        return Boolean.valueOf(Arrays.equals(bArr2, bArr));
    }

    @Override // sg.a, sg.e, java.io.FileFilter
    public boolean accept(File file) {
        if (!isFile(file) || !file.canRead()) {
            return false;
        }
        try {
            return ((Boolean) RandomAccessFileMode.READ_ONLY.apply(file.toPath(), new c(this, 16))).booleanValue();
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // sg.e
    public sg.e and(sg.e eVar) {
        return new AndFileFilter(this, eVar);
    }

    @Override // sg.e, java.nio.file.PathMatcher
    public /* bridge */ /* synthetic */ boolean matches(Path path) {
        return super.matches(path);
    }

    @Override // sg.e
    public sg.e negate() {
        return new NotFileFilter(this);
    }

    public sg.e or(sg.e eVar) {
        return new OrFileFilter(this, eVar);
    }

    @Override // sg.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder(super.toString());
        sb2.append("(");
        sb2.append(new String(this.magicNumbers, Charset.defaultCharset()));
        sb2.append(",");
        return e.n(sb2, this.byteOffset, ")");
    }

    public MagicNumberFileFilter(byte[] bArr, long j2) {
        Objects.requireNonNull(bArr, "magicNumbers");
        if (bArr.length == 0) {
            throw new IllegalArgumentException("The magic number must contain at least one byte");
        }
        if (j2 < 0) {
            throw new IllegalArgumentException("The offset cannot be negative");
        }
        this.magicNumbers = (byte[]) bArr.clone();
        this.byteOffset = j2;
    }

    @Override // sg.e
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        if (path != null && Files.isRegularFile(path, new LinkOption[0]) && Files.isReadable(path)) {
            try {
                FileChannel fileChannelOpen = FileChannel.open(path, new OpenOption[0]);
                try {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.magicNumbers.length);
                    fileChannelOpen.position(this.byteOffset);
                    int i9 = fileChannelOpen.read(byteBufferAllocate);
                    byte[] bArr = this.magicNumbers;
                    if (i9 != bArr.length) {
                        FileVisitResult fileVisitResult = FileVisitResult.TERMINATE;
                        fileChannelOpen.close();
                        return fileVisitResult;
                    }
                    FileVisitResult fileVisitResult2 = toFileVisitResult(Arrays.equals(bArr, byteBufferAllocate.array()));
                    fileChannelOpen.close();
                    return fileVisitResult2;
                } catch (Throwable th) {
                    if (fileChannelOpen != null) {
                        try {
                            fileChannelOpen.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException unused) {
            }
        }
        return FileVisitResult.TERMINATE;
    }

    public MagicNumberFileFilter(String str) {
        this(str, 0L);
    }

    public MagicNumberFileFilter(String str, long j2) {
        this(str.getBytes(Charset.defaultCharset()), j2);
    }
}

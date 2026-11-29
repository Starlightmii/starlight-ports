package org.apache.commons.io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Objects;
import og.g;
import og.i;
import tg.b;
import tg.c;

/* JADX INFO: loaded from: classes2.dex */
public enum RandomAccessFileMode {
    READ_ONLY("r", 1),
    READ_WRITE("rw", 2),
    READ_WRITE_SYNC_ALL("rws", 4),
    READ_WRITE_SYNC_CONTENT("rwd", 3);

    private final int level;
    private final String mode;

    RandomAccessFileMode(String str, int i9) {
        this.mode = str;
        this.level = i9;
    }

    public static RandomAccessFileMode valueOfMode(String str) {
        str.getClass();
        switch (str) {
            case "r":
                return READ_ONLY;
            case "rw":
                return READ_WRITE;
            case "rwd":
                return READ_WRITE_SYNC_CONTENT;
            case "rws":
                return READ_WRITE_SYNC_ALL;
            default:
                throw new IllegalArgumentException(str);
        }
    }

    public void accept(Path path, b bVar) throws IOException {
        RandomAccessFile randomAccessFileCreate = create(path);
        try {
            bVar.accept(randomAccessFileCreate);
            if (randomAccessFileCreate != null) {
                randomAccessFileCreate.close();
            }
        } catch (Throwable th) {
            if (randomAccessFileCreate != null) {
                try {
                    randomAccessFileCreate.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public <T> T apply(Path path, c cVar) throws IOException {
        RandomAccessFile randomAccessFileCreate = create(path);
        try {
            T t4 = (T) cVar.b(randomAccessFileCreate);
            if (randomAccessFileCreate != null) {
                randomAccessFileCreate.close();
            }
            return t4;
        } catch (Throwable th) {
            if (randomAccessFileCreate != null) {
                try {
                    randomAccessFileCreate.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public RandomAccessFile create(File file) throws FileNotFoundException {
        return new g(file, this.mode);
    }

    public String getMode() {
        return this.mode;
    }

    public boolean implies(RandomAccessFileMode randomAccessFileMode) {
        return this.level >= randomAccessFileMode.level;
    }

    public g io(String str) throws FileNotFoundException {
        return new g(str, this.mode);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028 A[PHI: r3
      0x0028: PHI (r3v5 org.apache.commons.io.RandomAccessFileMode) = 
      (r3v4 org.apache.commons.io.RandomAccessFileMode)
      (r3v6 org.apache.commons.io.RandomAccessFileMode)
      (r3v7 org.apache.commons.io.RandomAccessFileMode)
     binds: [B:20:0x0039, B:17:0x0030, B:14:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    public static RandomAccessFileMode valueOf(OpenOption... openOptionArr) {
        RandomAccessFileMode randomAccessFileMode;
        RandomAccessFileMode randomAccessFileMode2 = READ_ONLY;
        for (OpenOption openOption : openOptionArr) {
            if (openOption instanceof StandardOpenOption) {
                int i9 = i.f12066a[((StandardOpenOption) openOption).ordinal()];
                if (i9 == 1) {
                    randomAccessFileMode = READ_WRITE;
                    if (!randomAccessFileMode2.implies(randomAccessFileMode)) {
                        randomAccessFileMode2 = randomAccessFileMode;
                    }
                } else if (i9 == 2) {
                    randomAccessFileMode = READ_WRITE_SYNC_CONTENT;
                    if (!randomAccessFileMode2.implies(randomAccessFileMode)) {
                        randomAccessFileMode2 = randomAccessFileMode;
                    }
                } else if (i9 == 3) {
                    randomAccessFileMode = READ_WRITE_SYNC_ALL;
                    if (!randomAccessFileMode2.implies(randomAccessFileMode)) {
                        randomAccessFileMode2 = randomAccessFileMode;
                    }
                }
            }
        }
        return randomAccessFileMode2;
    }

    public RandomAccessFile create(Path path) throws FileNotFoundException {
        File file = path.toFile();
        Objects.requireNonNull(file, "file");
        return create(file);
    }

    public RandomAccessFile create(String str) throws FileNotFoundException {
        return new g(str, this.mode);
    }
}

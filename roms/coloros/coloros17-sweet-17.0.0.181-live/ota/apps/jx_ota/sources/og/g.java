package og;

import java.io.File;
import java.io.RandomAccessFile;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends RandomAccessFile {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f12064a;

    public g(File file, String str) {
        super(file, str);
        this.f12064a = file;
    }

    public final String toString() {
        return Objects.toString(this.f12064a);
    }

    public g(String str, String str2) {
        super(str, str2);
        this.f12064a = str != null ? new File(str) : null;
    }
}

package qg;

import com.heytap.backup.sdk.common.utils.Constants;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final OpenOption[] f12689a;

    static {
        StandardOpenOption standardOpenOption = StandardOpenOption.CREATE;
        StandardOpenOption standardOpenOption2 = StandardOpenOption.TRUNCATE_EXISTING;
        StandardOpenOption standardOpenOption3 = StandardOpenOption.APPEND;
        LinkOption linkOption = LinkOption.NOFOLLOW_LINKS;
        f12689a = new OpenOption[0];
    }

    public static String a(Path path) {
        Path fileName = path != null ? path.getFileName() : null;
        if (fileName != null) {
            return fileName.toString();
        }
        return null;
    }

    public static boolean b(Path path, Instant instant, LinkOption... linkOptionArr) {
        FileTime fileTimeFrom = FileTime.from(instant);
        Objects.requireNonNull(path, Constants.MessagerConstants.PATH_KEY);
        return !Files.notExists(path, new LinkOption[0]) && Files.getLastModifiedTime(path, linkOptionArr).compareTo(fileTimeFrom) > 0;
    }
}

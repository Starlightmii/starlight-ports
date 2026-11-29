package defpackage;

import com.heytap.mcssdk.constant.a;
import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class y6 {
    public static final long a;
    public static final long b;
    public static final /* synthetic */ int c = 0;

    static {
        FileTime.from(Instant.EPOCH);
        a = 10000000L;
        b = a.q;
    }

    public static FileTime a(long j) {
        long jAddExact = Math.addExact(j, -116444736000000000L);
        long j2 = a;
        return FileTime.from(Instant.ofEpochSecond(Math.floorDiv(jAddExact, j2), Math.floorMod(jAddExact, j2) * 100));
    }

    public static Date b(FileTime fileTime) {
        if (fileTime != null) {
            return new Date(fileTime.toMillis());
        }
        return null;
    }

    public static long c(FileTime fileTime) {
        Instant instant = fileTime.toInstant();
        return Math.subtractExact((instant.getEpochSecond() * a) + ((long) (instant.getNano() / 100)), -116444736000000000L);
    }
}

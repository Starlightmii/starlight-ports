package okio.internal;

import ja.l;
import ka.i;
import ka.j;

/* JADX INFO: loaded from: classes.dex */
public final class ResourceFileSystem$toJarRoot$zip$1 extends j implements l {
    public static final ResourceFileSystem$toJarRoot$zip$1 INSTANCE = new ResourceFileSystem$toJarRoot$zip$1();

    public ResourceFileSystem$toJarRoot$zip$1() {
        super(1);
    }

    @Override // ja.l
    public final Boolean invoke(ZipEntry zipEntry) {
        i.e(zipEntry, "entry");
        return Boolean.valueOf(ResourceFileSystem.Companion.keepPath(zipEntry.getCanonicalPath()));
    }
}

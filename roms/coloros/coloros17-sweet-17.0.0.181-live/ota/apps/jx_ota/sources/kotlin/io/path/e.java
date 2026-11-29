package kotlin.io.path;

import java.nio.file.FileVisitOption;
import java.nio.file.LinkOption;
import kotlin.collections.EmptySet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkOption[] f10910a = {LinkOption.NOFOLLOW_LINKS};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkOption[] f10911b = new LinkOption[0];

    static {
        EmptySet emptySet = EmptySet.INSTANCE;
        s4.a.R(FileVisitOption.FOLLOW_LINKS);
    }
}

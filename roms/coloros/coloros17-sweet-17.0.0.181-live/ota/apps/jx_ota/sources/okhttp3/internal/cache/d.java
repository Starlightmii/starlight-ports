package okhttp3.internal.cache;

import java.io.Closeable;
import java.io.Flushable;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d implements Closeable, Flushable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f12130a = 0;

    static {
        new Regex("[a-z0-9_-]{1,120}");
    }
}

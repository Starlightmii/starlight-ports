package h;

import android.os.Handler;
import java.util.concurrent.Executors;
import v1.h;

/* JADX INFO: loaded from: classes.dex */
public final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6113a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Handler f6114b;

    public c() {
        Executors.newFixedThreadPool(4, new b());
    }
}

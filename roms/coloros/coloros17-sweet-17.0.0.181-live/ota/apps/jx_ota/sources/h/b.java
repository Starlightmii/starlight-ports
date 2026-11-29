package h;

import android.os.Handler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import u4.d;

/* JADX INFO: loaded from: classes.dex */
public final class b extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f9359i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ExecutorService f9360j = Executors.newFixedThreadPool(4, new com.oplus.drs.rom.sdk.comm.util.d(1));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile Handler f9361k;
}

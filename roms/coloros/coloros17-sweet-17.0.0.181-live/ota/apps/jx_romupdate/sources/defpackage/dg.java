package defpackage;

import java.util.concurrent.ThreadFactory;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dg implements ThreadFactory {
    public /* synthetic */ String a;
    public /* synthetic */ boolean b;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return Util.lambda$threadFactory$0(this.a, this.b, runnable);
    }
}

package cg;

import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2946b;

    public /* synthetic */ a(String str, boolean z10) {
        this.f2945a = str;
        this.f2946b = z10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String name = this.f2945a;
        j.g(name, "$name");
        Thread thread = new Thread(runnable, name);
        thread.setDaemon(this.f2946b);
        return thread;
    }
}

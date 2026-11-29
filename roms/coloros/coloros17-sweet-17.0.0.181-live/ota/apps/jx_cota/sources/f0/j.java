package f0;

import a8.m;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class j implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5658a;

    public /* synthetic */ j(int i7) {
        this.f5658a = i7;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f5658a) {
            case 0:
                return new i(runnable);
            default:
                return new Thread(new m(21, runnable), "glide-active-resources");
        }
    }
}

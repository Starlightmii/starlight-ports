package z7;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public final class f extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f11100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11101b;

    public f(String str, h hVar) {
        this.f11100a = hVar;
        this.f11101b = str;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        r8.a.j1(this.f11100a.f11102a, r8.a.T(), 0, this.f11101b, "", 0L, 6);
    }
}

package y8;

import com.google.common.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f13657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f13658b;
    public final /* synthetic */ w c;

    public a(w wVar, String str, long j2) {
        this.c = wVar;
        this.f13657a = str;
        this.f13658b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((w8.b) this.c.f6708b).e(this.f13657a, this.f13658b);
    }
}

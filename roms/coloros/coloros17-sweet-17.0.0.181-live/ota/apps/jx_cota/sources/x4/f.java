package x4;

import android.view.View;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10525a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10527c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f(r7.c cVar, int i7, Serializable serializable) {
        this.f10527c = cVar;
        this.f10526b = i7;
        this.d = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10525a) {
            case 0:
                ((j) ((g) this.f10527c).f10538b).r((View) this.d, this.f10526b);
                break;
            default:
                ((y0.c) ((r7.c) this.f10527c).f8511a).d(this.f10526b, (Serializable) this.d);
                break;
        }
    }

    public /* synthetic */ f(g gVar, View view, int i7) {
        this.f10527c = gVar;
        this.d = view;
        this.f10526b = i7;
    }
}

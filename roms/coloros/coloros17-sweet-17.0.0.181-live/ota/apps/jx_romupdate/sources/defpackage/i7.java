package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class i7 implements Callable {
    public /* synthetic */ Context a;
    public /* synthetic */ c7 b;
    public /* synthetic */ int c;
    public /* synthetic */ String d;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        n7 n7VarB = o7.b(this.a, this.b, this.c);
        Typeface typeface = n7VarB.a;
        if (typeface != null) {
            o7.a.b(this.d, typeface);
        }
        return n7VarB;
    }
}

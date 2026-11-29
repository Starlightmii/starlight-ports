package f5;

import android.graphics.Path;
import com.oplus.graphics.OplusPathAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OplusPathAdapter f5681b;

    public h(Path path) {
        this.f5681b = null;
        int iB = ra.i.b();
        this.f5680a = iB;
        if (iB == 1) {
            this.f5681b = new OplusPathAdapter(path, iB);
        }
    }
}

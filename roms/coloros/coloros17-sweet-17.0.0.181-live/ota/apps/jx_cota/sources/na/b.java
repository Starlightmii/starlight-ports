package na;

import android.graphics.Path;
import android.graphics.PathMeasure;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class b extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7363a;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f7363a) {
            case 0:
                return new Random();
            case 1:
                return new PathMeasure();
            case 2:
                return new Path();
            case 3:
                return new Path();
            case 4:
                return new float[4];
            case 5:
                return new PathMeasure();
            case 6:
                return new Path();
            case 7:
                return new Path();
            default:
                return new float[4];
        }
    }
}

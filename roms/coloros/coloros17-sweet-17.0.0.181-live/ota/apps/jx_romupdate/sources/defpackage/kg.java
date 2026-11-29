package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class kg {
    public static ih a(@NonNull View view, @NonNull ih ihVar, @NonNull Rect rect) {
        WindowInsets windowInsetsE = ihVar.e();
        if (windowInsetsE != null) {
            return ih.f(view.computeSystemWindowInsets(windowInsetsE, rect));
        }
        rect.setEmpty();
        return ihVar;
    }
}

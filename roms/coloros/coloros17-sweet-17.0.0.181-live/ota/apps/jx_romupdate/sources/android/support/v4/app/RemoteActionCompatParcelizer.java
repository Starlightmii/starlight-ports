package android.support.v4.app;

import androidx.annotation.RestrictTo;
import androidx.core.app.RemoteActionCompat;
import defpackage.gg;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class RemoteActionCompatParcelizer extends androidx.core.app.RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(gg ggVar) {
        return androidx.core.app.RemoteActionCompatParcelizer.read(ggVar);
    }

    public static void write(RemoteActionCompat remoteActionCompat, gg ggVar) {
        androidx.core.app.RemoteActionCompatParcelizer.write(remoteActionCompat, ggVar);
    }
}

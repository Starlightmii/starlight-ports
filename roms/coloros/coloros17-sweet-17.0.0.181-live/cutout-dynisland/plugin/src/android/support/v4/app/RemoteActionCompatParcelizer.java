package android.support.v4.app;

import androidx.core.app.RemoteActionCompat;
import com.oplus.systemui.plugins.r8.Hp;

/* JADX INFO: loaded from: classes2.dex */
public final class RemoteActionCompatParcelizer extends androidx.core.app.RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(Hp hp) {
        return androidx.core.app.RemoteActionCompatParcelizer.read(hp);
    }

    public static void write(RemoteActionCompat remoteActionCompat, Hp hp) {
        androidx.core.app.RemoteActionCompatParcelizer.write(remoteActionCompat, hp);
    }
}

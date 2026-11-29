package q;

import android.content.ComponentName;
import android.support.v4.app.INotificationSideChannel;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComponentName f12597a;
    public INotificationSideChannel c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12598b = false;
    public final ArrayDeque d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12599e = 0;

    public l(ComponentName componentName) {
        this.f12597a = componentName;
    }
}

package q;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static String c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static m f12604f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationManager f12605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f12602b = new Object();
    public static HashSet d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f12603e = new Object();

    public n(Context context) {
        this.f12605a = (NotificationManager) context.getSystemService("notification");
    }
}

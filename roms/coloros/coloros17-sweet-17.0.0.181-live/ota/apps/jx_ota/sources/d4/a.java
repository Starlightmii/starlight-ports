package d4;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final ReentrantLock c = new ReentrantLock();
    public static a d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f8480a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f8481b;

    public a(Context context) {
        this.f8481b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public final String a(String str) {
        ReentrantLock reentrantLock = this.f8480a;
        reentrantLock.lock();
        try {
            return this.f8481b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}

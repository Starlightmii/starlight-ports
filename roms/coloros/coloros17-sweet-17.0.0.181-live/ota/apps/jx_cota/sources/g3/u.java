package g3;

import android.util.Log;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class u {
    public static final File d = new File("/proc/self/fd");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile u f6041e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6044c = true;

    public u() {
        new AtomicBoolean(false);
        this.f6042a = 20000;
    }

    public static u a() {
        if (f6041e == null) {
            synchronized (u.class) {
                try {
                    if (f6041e == null) {
                        f6041e = new u();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f6041e;
    }

    public final boolean b(int i7, int i10, boolean z10, boolean z11) {
        boolean z12;
        if (z10) {
            if (z11) {
                if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
                    return false;
                }
            } else if (i7 >= 0 && i10 >= 0) {
                synchronized (this) {
                    try {
                        int i11 = this.f6043b + 1;
                        this.f6043b = i11;
                        if (i11 >= 50) {
                            this.f6043b = 0;
                            int length = d.list().length;
                            long j = this.f6042a;
                            boolean z13 = ((long) length) < j;
                            this.f6044c = z13;
                            if (!z13 && Log.isLoggable("Downsampler", 5)) {
                                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + j);
                            }
                        }
                        z12 = this.f6044c;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z12) {
                    return true;
                }
                if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
                    return false;
                }
            } else if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because of invalid dimensions");
            }
        } else if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed by caller");
            return false;
        }
        return false;
    }
}

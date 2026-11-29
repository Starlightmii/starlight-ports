package x3;

import com.oplus.wrapper.os.SystemProperties;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10416a;

    public a() {
        this.f10416a = false;
        try {
            this.f10416a = SystemProperties.getBoolean("debug.sys.animtrace.enable", false);
        } catch (Error | Exception unused) {
        }
    }
}

package retrofit2;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f12828a;

    static {
        g0 g0Var;
        try {
            Class.forName("android.os.Build");
            g0Var = new f0();
        } catch (ClassNotFoundException unused) {
            g0Var = new g0();
        }
        f12828a = g0Var;
    }

    public Executor a() {
        return null;
    }
}

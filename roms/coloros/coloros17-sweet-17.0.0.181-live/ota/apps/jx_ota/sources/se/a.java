package se;

import com.platform.account.net.netrequest.annotation.NoIntercept;
import java.util.Arrays;
import okhttp3.f0;
import okhttp3.z;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements z {
    public final boolean a(f0 f0Var) {
        Class<? extends z>[] clsArrValue;
        NoIntercept noIntercept = (NoIntercept) com.platform.account.net.utils.d.c(f0Var, NoIntercept.class);
        if (noIntercept == null || (clsArrValue = noIntercept.value()) == null || clsArrValue.length == 0) {
            return true;
        }
        return !Arrays.asList(clsArrValue).contains(getClass());
    }
}

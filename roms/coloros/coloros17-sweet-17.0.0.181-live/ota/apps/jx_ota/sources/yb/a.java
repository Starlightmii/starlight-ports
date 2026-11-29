package yb;

import com.nearx.env.TestEnv;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static String a() {
        String strCloudConfigUrl = TestEnv.cloudConfigUrl();
        j.c(strCloudConfigUrl, "com.nearx.env.TestEnv.cloudConfigUrl()");
        return strCloudConfigUrl;
    }
}

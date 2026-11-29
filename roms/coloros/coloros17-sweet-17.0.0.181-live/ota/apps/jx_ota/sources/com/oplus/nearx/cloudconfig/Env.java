package com.oplus.nearx.cloudconfig;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/nearx/cloudconfig/Env;", "", "", "testUpdateUrl", "()Ljava/lang/String;", "", "isDebug", "()Z", "RELEASE", "TEST", "DEV", "com.oplus.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
public final class Env {
    public static final Env DEV;
    public static final Env RELEASE;
    public static final Env TEST;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Env[] f7885a;

    static {
        Env env = new Env("RELEASE", 0);
        RELEASE = env;
        Env env2 = new Env("TEST", 1);
        TEST = env2;
        Env env3 = new Env("DEV", 2);
        DEV = env3;
        f7885a = new Env[]{env, env2, env3};
    }

    public static Env valueOf(String str) {
        return (Env) Enum.valueOf(Env.class, str);
    }

    public static Env[] values() {
        return (Env[]) f7885a.clone();
    }

    public final boolean isDebug() {
        int i9 = c.$EnumSwitchMapping$0[ordinal()];
        return i9 == 1 || i9 == 2;
    }

    public final String testUpdateUrl() {
        return yb.a.a().concat("/v2/checkUpdate");
    }
}

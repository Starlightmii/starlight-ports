package com.pantanal.server.content.sdk;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface IStaticSdk$RecommendType {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int DEFAULT = 3;
    public static final int NORMAL = 1;
    public static final int OPT_REC = 4;
    public static final int SYSTEM = 2;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int DEFAULT = 3;
        public static final int NORMAL = 1;
        public static final int OPT_REC = 4;
        public static final int SYSTEM = 2;

        private Companion() {
        }
    }
}

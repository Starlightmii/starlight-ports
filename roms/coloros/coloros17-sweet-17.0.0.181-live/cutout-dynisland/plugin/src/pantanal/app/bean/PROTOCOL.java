package pantanal.app.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface PROTOCOL {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int JSON = 2;
    public static final int NONE = -1;
    public static final int PROTOBUF = 1;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int JSON = 2;
        public static final int NONE = -1;
        public static final int PROTOBUF = 1;

        private Companion() {
        }
    }
}

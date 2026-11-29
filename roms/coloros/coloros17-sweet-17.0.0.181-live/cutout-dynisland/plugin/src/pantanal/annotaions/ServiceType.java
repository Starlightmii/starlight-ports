package pantanal.annotaions;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a;

/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface ServiceType {
    public static final int APP = 2;
    public static final int CONTENT_OPERATION = 3;
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int INSTANT = 1;
    public static final int OPERATION_WIDGET = 5;
    public static final int SEEDLING = 100;
    public static final int SERVICE = 4;

    public static final class Companion {
        public static final int APP = 2;
        public static final int CONTENT_OPERATION = 3;
        public static final int INSTANT = 1;
        public static final int OPERATION_WIDGET = 5;
        public static final int SEEDLING = 100;
        public static final int SERVICE = 4;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Map<Integer, String> DES_SERVICE_TYPE = a.J(new Pair(1, "instant"), new Pair(2, "assistant"), new Pair(3, "content_operation"), new Pair(4, "service"), new Pair(5, "widget"), new Pair(100, "seedling"));

        private Companion() {
        }

        public final Map<Integer, String> getDES_SERVICE_TYPE() {
            return DES_SERVICE_TYPE;
        }
    }
}

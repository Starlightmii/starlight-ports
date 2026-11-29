package pantanal.app.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a;

/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface CardCreateType {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int RECOMMEND = 2;
    public static final int SUBSCRIBE = 1;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Map<Integer, String> DES_CARD_CREATE_TYPE = a.J(new Pair(1, "subscribe"), new Pair(2, "recommend"));
        public static final int RECOMMEND = 2;
        public static final int SUBSCRIBE = 1;

        private Companion() {
        }

        public final Map<Integer, String> getDES_CARD_CREATE_TYPE$pantanal_interface_release() {
            return DES_CARD_CREATE_TYPE;
        }
    }
}

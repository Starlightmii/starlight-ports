package pantanal.internal.datachannel;

import com.oplus.systemui.plugins.r8.F5;
import com.oplus.systemui.plugins.r8.Hc;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class CardAction {
    public static final String CONFIGURATION_LIST_KEY = "configuration_list_key";
    public static final String CONFIGURATION_OBSERVER_ID = "configuration_observer_id";
    public static final String LIFE_CIRCLE_KEY = "life_circle";
    public static final String LIFE_CIRCLE_VALUE_DESTROY = "destroy";
    public static final String LIFE_CIRCLE_VALUE_PAUSE = "pause";
    public static final String LIFE_CIRCLE_VALUE_SUBSCRIBED = "subscribed";
    public static final String LIFE_CIRCLE_VALUE_UNSUBSCRIBED = "unsubscribed";
    public static final String PUBLISH_CONFIGURATION_LIST = "publish_configuration_list";
    private final int action;
    private final ConcurrentHashMap<String, String> param;
    private final boolean shouldForceFetch;
    private final boolean shouldNotify;
    public static final F5 Companion = new F5();
    public static final String LIFE_CIRCLE_VALUE_CREATE = "create";
    public static final String ACTION_EXTRA_KEY = "extra_key";
    public static final String EXTRA_FORCE_UPDATE = "force_update";
    private static final CardAction ACTION_CREATE_FORCE_UPDATE = new CardAction(2, Hc.f(new Pair("life_circle", LIFE_CIRCLE_VALUE_CREATE), new Pair(ACTION_EXTRA_KEY, EXTRA_FORCE_UPDATE)), false, false, 12, null);
    private static final CardAction ACTION_CREATE = new CardAction(2, Hc.f(new Pair("life_circle", LIFE_CIRCLE_VALUE_CREATE)), false, false);
    private static final CardAction ACTION_DESTROY = new CardAction(2, Hc.f(new Pair("life_circle", "destroy")), false, false, 12, null);
    public static final String LIFE_CIRCLE_VALUE_RESUME = "resume";
    private static final CardAction ACTION_RESUME = new CardAction(2, Hc.f(new Pair("life_circle", LIFE_CIRCLE_VALUE_RESUME)), false, false, 12, null);
    private static final CardAction ACTION_RESUME_FORCE_UPDATE = new CardAction(2, Hc.f(new Pair("life_circle", LIFE_CIRCLE_VALUE_RESUME), new Pair(ACTION_EXTRA_KEY, EXTRA_FORCE_UPDATE)), false, false, 12, null);
    private static final CardAction ACTION_PAUSE = new CardAction(2, Hc.f(new Pair("life_circle", "pause")), false, false, 12, null);
    private static final CardAction ACTION_SUBSCRIBED = new CardAction(2, Hc.f(new Pair("life_circle", "subscribed")), false, false);
    private static final CardAction ACTION_UNSUBSCRIBED = new CardAction(2, Hc.f(new Pair("life_circle", "unsubscribed")), false, false, 12, null);
    public static final String LIFE_CIRCLE_VALUE_SHOW = "show";
    private static final CardAction ACTION_SHOW = new CardAction(2, Hc.f(new Pair("life_circle", LIFE_CIRCLE_VALUE_SHOW)), false, false, 12, null);
    public static final String LIFE_CIRCLE_VALUE_HIDE = "hide";
    private static final CardAction ACTION_HIDE = new CardAction(2, Hc.f(new Pair("life_circle", LIFE_CIRCLE_VALUE_HIDE)), false, false, 12, null);
    public static final String LIFE_CIRCLE_VALUE_RENDER_FAIL = "render_fail";
    private static final CardAction ACTION_RENDER_FAIL = new CardAction(2, Hc.f(new Pair("life_circle", LIFE_CIRCLE_VALUE_RENDER_FAIL)), false, false, 12, null);
    public static final String LIFE_CIRCLE_VALUE_UPDATE_DATA = "update_data";
    private static final CardAction ACTION_UPDATE_DATA = new CardAction(2, Hc.f(new Pair("life_circle", LIFE_CIRCLE_VALUE_UPDATE_DATA)), false, false, 12, null);
    public static final String LIFE_CIRCLE_VALUE_HOST_CHANGE = "host_change";
    private static final CardAction ACTION_HOST_CHANGE = new CardAction(2, Hc.f(new Pair("life_circle", LIFE_CIRCLE_VALUE_HOST_CHANGE)), false, false, 12, null);
    public static final String LIFE_CIRCLE_VALUE_SIZE_CHANGE = "size_change";
    private static final CardAction ACTION_SIZE_CHANGE = new CardAction(2, Hc.f(new Pair("life_circle", LIFE_CIRCLE_VALUE_SIZE_CHANGE)), false, false, 12, null);

    public CardAction(int i, ConcurrentHashMap<String, String> concurrentHashMap, boolean z, boolean z2) {
        this.action = i;
        this.param = concurrentHashMap;
        this.shouldForceFetch = z;
        this.shouldNotify = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardAction copy$default(CardAction cardAction, int i, ConcurrentHashMap concurrentHashMap, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = cardAction.action;
        }
        if ((i2 & 2) != 0) {
            concurrentHashMap = cardAction.param;
        }
        if ((i2 & 4) != 0) {
            z = cardAction.shouldForceFetch;
        }
        if ((i2 & 8) != 0) {
            z2 = cardAction.shouldNotify;
        }
        return cardAction.copy(i, concurrentHashMap, z, z2);
    }

    public final int component1() {
        return this.action;
    }

    public final ConcurrentHashMap<String, String> component2() {
        return this.param;
    }

    public final boolean component3() {
        return this.shouldForceFetch;
    }

    public final boolean component4() {
        return this.shouldNotify;
    }

    public final CardAction copy(int i, ConcurrentHashMap<String, String> concurrentHashMap, boolean z, boolean z2) {
        return new CardAction(i, concurrentHashMap, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardAction)) {
            return false;
        }
        CardAction cardAction = (CardAction) obj;
        return this.action == cardAction.action && Intrinsics.areEqual(this.param, cardAction.param) && this.shouldForceFetch == cardAction.shouldForceFetch && this.shouldNotify == cardAction.shouldNotify;
    }

    public final int getAction() {
        return this.action;
    }

    public final ConcurrentHashMap<String, String> getParam() {
        return this.param;
    }

    public final boolean getShouldForceFetch() {
        return this.shouldForceFetch;
    }

    public final boolean getShouldNotify() {
        return this.shouldNotify;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = Integer.hashCode(this.action) * 31;
        ConcurrentHashMap<String, String> concurrentHashMap = this.param;
        int iHashCode2 = (iHashCode + (concurrentHashMap == null ? 0 : concurrentHashMap.hashCode())) * 31;
        boolean z = this.shouldForceFetch;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode2 + r1) * 31;
        boolean z2 = this.shouldNotify;
        return i + (z2 ? 1 : z2);
    }

    public String toString() {
        return "CardAction(action=" + this.action + ", param=" + this.param + ", shouldForceFetch=" + this.shouldForceFetch + ", shouldNotify=" + this.shouldNotify + ")";
    }

    public /* synthetic */ CardAction(int i, ConcurrentHashMap concurrentHashMap, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, concurrentHashMap, (i2 & 4) != 0 ? true : z, (i2 & 8) != 0 ? true : z2);
    }
}

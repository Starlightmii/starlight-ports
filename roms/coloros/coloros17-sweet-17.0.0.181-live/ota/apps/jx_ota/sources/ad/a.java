package ad;

import com.heytap.msp.v2.result.BaseAppError;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f232a;

    static {
        HashMap map = new HashMap();
        f232a = map;
        map.put(0, BaseAppError.CODE_SUCCESS_INFO);
        map.put(-10, "msg_type_not_suit");
        map.put(-20, "msg_parse_exception");
        map.put(-30, "msg_empty");
        map.put(-40, "expect_otaVersion_empty");
        map.put(-50, "imei_not_suit");
        map.put(-60, "product_name_not_suit");
        map.put(-70, "expect_version_not_suit");
    }
}

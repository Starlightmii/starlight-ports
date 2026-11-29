package p000if;

import android.text.TextUtils;
import androidx.view.b;
import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.feedbacka;
import com.customer.feedback.sdk.model.RequestData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.j;
import kotlin.n;
import org.json.JSONObject;
import p000if.g;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f9967a = new g();

    public static final void a(final JSONObject jSONObject) {
        h.f9968a.post(new b(new sf.b() { // from class: feedbackf.feedbackh$feedbacka
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // sf.b
            public final Object invoke(Object obj) {
                g ktxRunOnUi = (g) obj;
                j.g(ktxRunOnUi, "$this$ktxRunOnUi");
                FeedbackHelper.RequestMadeCallback requestMadeCallback = feedbacka.f4909h;
                if (requestMadeCallback != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String key = itKeys.next();
                        String value = jSONObject.optString(key);
                        if (!TextUtils.isEmpty(value)) {
                            RequestData.Companion companion = RequestData.INSTANCE;
                            j.f(key, "key");
                            j.f(value, "value");
                            RequestData requestDataFromString = companion.fromString(key, value);
                            if (requestDataFromString != null) {
                                arrayList.add(requestDataFromString);
                            }
                        }
                    }
                    requestMadeCallback.onRequestMade(arrayList);
                }
                return n.f10928a;
            }
        }, 22));
    }
}

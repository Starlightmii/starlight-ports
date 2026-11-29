package kf;

import android.text.TextUtils;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import kf.a;
import kf.c;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f10841a;

    static {
        LazyKt.lazy(new sf.a() { // from class: feedbackh.feedbackc$feedbackd
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Object mo43invoke() {
                return c.a("ro.product.name");
            }
        });
        LazyKt.lazy(new sf.a() { // from class: feedbackh.feedbackc$feedbacke
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Object mo43invoke() {
                return c.a("ro.build.version.ota");
            }
        });
        LazyKt.lazy(new sf.a() { // from class: feedbackh.feedbackc$feedbackf
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Object mo43invoke() {
                return c.a(HeaderInfoHelper.RO_BUILD_ID);
            }
        });
        LazyKt.lazy(new sf.a() { // from class: feedbackh.feedbackc$feedbackb
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Object mo43invoke() {
                return c.a("ro.build.version.release");
            }
        });
        LazyKt.lazy(new sf.a() { // from class: feedbackh.feedbackc$feedbackc
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Object mo43invoke() {
                Lazy lazy = c.f10841a;
                String strA = a.a("ro.build.version.oplusrom", "");
                if (TextUtils.isEmpty(strA)) {
                    strA = a.a(a.f10838a, "");
                }
                return strA == null ? "" : strA;
            }
        });
        f10841a = LazyKt.lazy(new sf.a() { // from class: feedbackh.feedbackc$feedbacka
            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Object mo43invoke() {
                return Boolean.valueOf("true".equalsIgnoreCase(c.a("persist.sys.assert.panic")) || "true".equalsIgnoreCase(c.a("persist.sys.assert.enable")));
            }
        });
    }

    public static String a(String str) {
        String strA = a.a(str, "");
        return strA == null ? "" : strA;
    }
}

package defpackage;

import android.content.Context;
import com.heytap.msp.push.callback.ICallBackResultService;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class g0 implements jb, ICallBackResultService {
    public final /* synthetic */ int a;
    public Object b;

    public g0(ah ahVar) {
        this.a = 8;
        this.b = ahVar;
    }

    @Override // defpackage.jb
    public Object d() {
        switch (this.a) {
            case 2:
                Class cls = (Class) this.b;
                try {
                    return xf.a.a(cls);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e);
                }
            default:
                Constructor constructor = (Constructor) this.b;
                try {
                    return constructor.newInstance(null);
                } catch (IllegalAccessException e2) {
                    g8 g8Var = lc.a;
                    throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
                } catch (InstantiationException e3) {
                    throw new RuntimeException("Failed to invoke constructor '" + lc.b(constructor) + "' with no args", e3);
                } catch (InvocationTargetException e4) {
                    throw new RuntimeException("Failed to invoke constructor '" + lc.b(constructor) + "' with no args", e4.getCause());
                }
        }
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public void onError(int i, String str) {
        nb.b("PushUtils", "onError: code=" + i + ", msg=" + str);
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public void onGetNotificationStatus(int i, int i2) {
        nb.a("PushUtils", "onGetNotificationStatus: code=" + i + ", status=" + i2);
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public void onGetPushStatus(int i, int i2) {
        nb.a("PushUtils", "onSetPushTime: code=" + i + ", status=" + i2);
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public void onRegister(int i, String str) {
        if ("1".equals(g8.r())) {
            nb.a("PushUtils", "code = " + i + ", register id is: " + str);
        }
        if (i != 0) {
            nb.a("PushUtils", "register fails and will register next time alarm trigger.");
        } else {
            g8.J((Context) this.b, "pref.register_id", str);
        }
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public void onSetPushTime(int i, String str) {
        nb.a("PushUtils", "onSetPushTime: responseCode=" + i + ", time=" + str);
    }

    @Override // com.heytap.msp.push.callback.ICallBackResultService
    public void onUnRegister(int i) {
        nb.d("PushUtils", "onUnRegister: code=" + i);
    }

    public /* synthetic */ g0(int i) {
        this.a = i;
    }
}

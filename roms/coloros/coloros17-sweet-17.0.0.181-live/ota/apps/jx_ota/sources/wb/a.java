package wb;

import com.oplus.nearx.cloudconfig.receiver.NetStateReceiver;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13544a = new a();

    @Override // java.lang.Runnable
    public final void run() {
        NetStateReceiver.d = false;
        WeakHashMap weakHashMap = NetStateReceiver.f7895b;
        if (weakHashMap == null || weakHashMap.isEmpty()) {
            return;
        }
        for (Map.Entry entry : weakHashMap.entrySet()) {
            try {
                if (entry.getKey() != null) {
                    throw new ClassCastException();
                }
                if (entry.getValue() != null) {
                    throw new ClassCastException();
                }
                String str = NetStateReceiver.f7894a;
                throw null;
            } catch (Exception e3) {
                xb.a.a(NetStateReceiver.f7894a, "工作任务检查出现问题  " + e3.getMessage() + "  ", new Object[0]);
            }
        }
    }
}

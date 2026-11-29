package he;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import androidx.view.e;
import com.opos.process.bridge.IBridgeInterface;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.provider.BundleUtil;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import com.opos.process.bridge.provider.ThreadLocalUtil;
import com.opos.process.bridge.server.ProcessBridgeProvider;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends IBridgeInterface.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f9710b;

    public a(Context context, HashMap map) {
        this.f9709a = context;
        this.f9710b = map;
    }

    @Override // com.opos.process.bridge.IBridgeInterface
    public final Bundle executeSync(Bundle bundle) {
        String str;
        HashMap map = this.f9710b;
        String[] packagesForUid = this.f9709a.getPackageManager().getPackagesForUid(Binder.getCallingUid());
        if (packagesForUid == null || packagesForUid.length != 1) {
            ProcessBridgeLog.e("ProcessBridgeBinder", "could not find correct package name");
            str = "";
        } else {
            str = packagesForUid[0];
            ProcessBridgeLog.d("ProcessBridgeBinder", "callingPackage:" + str);
        }
        bundle.setClassLoader(ProcessBridgeProvider.class.getClassLoader());
        bundle.getBundle("extras");
        String strDecodeParamsGetTargetClass = BundleUtil.decodeParamsGetTargetClass(bundle);
        b bVar = b.f9711g;
        bVar.getClass();
        ProcessBridgeLog.d("ProcessBridgeServer", "getServerInterceptors:");
        Iterator it = bVar.f9713b.iterator();
        if (it.hasNext()) {
            throw e.e(it);
        }
        IBridgeTargetIdentify iBridgeTargetIdentifyDecodeParamsGetIdentify = BundleUtil.decodeParamsGetIdentify(bundle);
        int iDecodeParamsGetMethodId = BundleUtil.decodeParamsGetMethodId(bundle);
        ProcessBridgeLog.d("ProcessBridgeServer", "getServerMethodInterceptors:");
        Iterator it2 = bVar.c.iterator();
        if (it2.hasNext()) {
            throw e.e(it2);
        }
        try {
            Object[] objArrDecodeParamsGetArgs = BundleUtil.decodeParamsGetArgs(bundle);
            ThreadLocalUtil.put(map);
            Bundle bundleD = fe.a.f8937a.d(this.f9709a, str, strDecodeParamsGetTargetClass, iBridgeTargetIdentifyDecodeParamsGetIdentify, iDecodeParamsGetMethodId, objArrDecodeParamsGetArgs);
            ThreadLocalUtil.remove((Set<String>) map.keySet());
            return bundleD;
        } catch (Exception e3) {
            b.f9711g.a(101008, strDecodeParamsGetTargetClass, str, e3.getMessage());
            return BundleUtil.makeExceptionBundle(e3);
        }
    }
}

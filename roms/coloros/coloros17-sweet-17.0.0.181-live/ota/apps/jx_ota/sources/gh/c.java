package gh;

import android.app.OplusNotificationManager;
import android.content.Context;
import android.os.Binder;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.a0;
import com.android.id.impl.IdProviderImpl;
import com.platform.usercenter.tools.device.OpenIDHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9342e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i9) {
        super(3);
        this.f9342e = i9;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:64:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // androidx.appcompat.app.a0
    public HashMap h(Context context, ArrayList arrayList) {
        String openid;
        OplusNotificationManager oplusNotificationManager;
        switch (this.f9342e) {
            case 0:
                HashMap map = new HashMap();
                if (((String) this.f377b).equals("OP_APP")) {
                    if (arrayList.contains("OUID_STATUS") && !d.f9343a.f9350i) {
                        map.put("OUID_STATUS", Settings.Secure.getInt(context.getContentResolver(), a.f9340b.equals("phone") ? "openid_toggle" : "stdid_toggle", 1) != 1 ? "FALSE" : "TRUE");
                        arrayList.remove("OUID_STATUS");
                    }
                    if (arrayList.contains(OpenIDHelper.OUID)) {
                        if (a.f9340b.equals("phone")) {
                            com.oplus.drs.core.rt.c cVar = fh.a.f8970a;
                            IdProviderImpl idProviderImpl = (IdProviderImpl) cVar.f7520b;
                            if (idProviderImpl != null) {
                                try {
                                    openid = idProviderImpl.getOpenid(context, OpenIDHelper.OUID);
                                } catch (Error | Exception e3) {
                                    StringBuilder sb2 = new StringBuilder("1086: ");
                                    sb2.append(e3.getMessage() != null ? e3.getMessage() : e3.getLocalizedMessage());
                                    Log.e("IDHelper", sb2.toString());
                                    oplusNotificationManager = (OplusNotificationManager) cVar.c;
                                    if (oplusNotificationManager != null) {
                                        try {
                                            openid = oplusNotificationManager.getStdid(context.getPackageName(), Binder.getCallingUid(), OpenIDHelper.OUID);
                                        } catch (Error | Exception e10) {
                                            StringBuilder sb3 = new StringBuilder("1087: ");
                                            sb3.append(e10.getMessage() != null ? e10.getMessage() : e10.getLocalizedMessage());
                                            Log.e("IDHelper", sb3.toString());
                                            openid = "";
                                        }
                                    } else {
                                        openid = "";
                                    }
                                }
                            } else {
                                oplusNotificationManager = (OplusNotificationManager) cVar.c;
                                if (oplusNotificationManager != null) {
                                    openid = oplusNotificationManager.getStdid(context.getPackageName(), Binder.getCallingUid(), OpenIDHelper.OUID);
                                } else {
                                    openid = "";
                                }
                            }
                            if (TextUtils.isEmpty(openid)) {
                                Log.e("IDHelper", "1088");
                            } else {
                                map.put(OpenIDHelper.OUID, openid);
                                arrayList.remove(OpenIDHelper.OUID);
                            }
                        } else {
                            String string = Settings.Secure.getString(context.getContentResolver(), "oplus_omes_stdid_ouid");
                            if (!TextUtils.isEmpty(string)) {
                                map.put(OpenIDHelper.OUID, string);
                                arrayList.remove(OpenIDHelper.OUID);
                                a.f9339a.execute(new a5.e(22, this, context));
                            }
                        }
                    }
                    break;
                } else if (((String) this.f377b).equals("MCS_APP")) {
                    if (arrayList.contains("OUID_STATUS")) {
                        map.put("OUID_STATUS", "TRUE");
                        arrayList.remove("OUID_STATUS");
                    }
                    if (arrayList.contains(OpenIDHelper.OUID)) {
                        h.f9356a.getClass();
                    }
                }
                return map;
            default:
                return super.h(context, arrayList);
        }
    }

    @Override // androidx.appcompat.app.a0
    public final void j(Context context, ArrayList arrayList, boolean z10) {
        switch (this.f9342e) {
            case 0:
                if (!((String) this.f377b).equals("OP_APP")) {
                    h.f9356a.b(context, arrayList, z10);
                } else {
                    d.f9343a.b(context, arrayList, z10);
                }
                break;
            default:
                boolean zContains = arrayList.contains(OpenIDHelper.OUID);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f376a;
                if (zContains) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ThreadPoolExecutor threadPoolExecutor = a.f9339a;
                    concurrentHashMap.put(OpenIDHelper.OUID, new g("", jCurrentTimeMillis + 7200000));
                    arrayList.remove(OpenIDHelper.OUID);
                }
                if (arrayList.contains("OUID_STATUS")) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    ThreadPoolExecutor threadPoolExecutor2 = a.f9339a;
                    concurrentHashMap.put("OUID_STATUS", new g("FALSE", jCurrentTimeMillis2 + 7200000));
                    arrayList.remove("OUID_STATUS");
                }
                xd.b.f13616a.b(context, arrayList, z10);
                break;
        }
    }
}

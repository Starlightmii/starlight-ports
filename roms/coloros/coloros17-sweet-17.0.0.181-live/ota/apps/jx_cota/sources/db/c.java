package db;

import a8.k;
import android.app.OplusNotificationManager;
import android.content.Context;
import android.os.Binder;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.g0;
import com.android.id.impl.IdProviderImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import r8.y;

/* JADX INFO: loaded from: classes.dex */
public final class c extends g0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5512e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i7) {
        super(1);
        this.f5512e = i7;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:64:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // androidx.appcompat.app.g0
    public HashMap g(Context context, ArrayList arrayList) {
        String openid;
        OplusNotificationManager oplusNotificationManager;
        switch (this.f5512e) {
            case 0:
                HashMap map = new HashMap();
                if (((String) this.f308b).equals("OP_APP")) {
                    if (arrayList.contains("OUID_STATUS") && !e.f5515a.f5523i) {
                        map.put("OUID_STATUS", Settings.Secure.getInt(context.getContentResolver(), a.f5510b.equals("phone") ? "openid_toggle" : "stdid_toggle", 1) != 1 ? "FALSE" : "TRUE");
                        arrayList.remove("OUID_STATUS");
                    }
                    if (arrayList.contains("OUID")) {
                        if (a.f5510b.equals("phone")) {
                            y yVar = cb.a.f2739a;
                            IdProviderImpl idProviderImpl = (IdProviderImpl) yVar.f8691b;
                            if (idProviderImpl != null) {
                                try {
                                    openid = idProviderImpl.getOpenid(context, "OUID");
                                } catch (Error | Exception e10) {
                                    StringBuilder sb = new StringBuilder("1086: ");
                                    sb.append(e10.getMessage() != null ? e10.getMessage() : e10.getLocalizedMessage());
                                    Log.e("IDHelper", sb.toString());
                                    oplusNotificationManager = (OplusNotificationManager) yVar.f8692c;
                                    if (oplusNotificationManager != null) {
                                        try {
                                            openid = oplusNotificationManager.getStdid(context.getPackageName(), Binder.getCallingUid(), "OUID");
                                        } catch (Error | Exception e11) {
                                            StringBuilder sb2 = new StringBuilder("1087: ");
                                            sb2.append(e11.getMessage() != null ? e11.getMessage() : e11.getLocalizedMessage());
                                            Log.e("IDHelper", sb2.toString());
                                            openid = "";
                                        }
                                    } else {
                                        openid = "";
                                    }
                                }
                            } else {
                                oplusNotificationManager = (OplusNotificationManager) yVar.f8692c;
                                if (oplusNotificationManager != null) {
                                    openid = oplusNotificationManager.getStdid(context.getPackageName(), Binder.getCallingUid(), "OUID");
                                } else {
                                    openid = "";
                                }
                            }
                            if (TextUtils.isEmpty(openid)) {
                                Log.e("IDHelper", "1088");
                            } else {
                                map.put("OUID", openid);
                                arrayList.remove("OUID");
                            }
                        } else {
                            String string = Settings.Secure.getString(context.getContentResolver(), "oplus_omes_stdid_ouid");
                            if (!TextUtils.isEmpty(string)) {
                                map.put("OUID", string);
                                arrayList.remove("OUID");
                                a.f5509a.execute(new k(6, this, context));
                            }
                        }
                    }
                    break;
                } else if (((String) this.f308b).equals("MCS_APP")) {
                    if (arrayList.contains("OUID_STATUS")) {
                        map.put("OUID_STATUS", "TRUE");
                        arrayList.remove("OUID_STATUS");
                    }
                    if (arrayList.contains("OUID")) {
                        i.f5528a.getClass();
                    }
                }
                return map;
            default:
                return super.g(context, arrayList);
        }
    }

    @Override // androidx.appcompat.app.g0
    public final void i(Context context, ArrayList arrayList, boolean z10) {
        switch (this.f5512e) {
            case 0:
                if (!((String) this.f308b).equals("OP_APP")) {
                    i.f5528a.b(context, arrayList, z10);
                } else {
                    e.f5515a.b(context, arrayList, z10);
                }
                break;
            default:
                p(arrayList, "OUID", "");
                p(arrayList, "OUID_STATUS", "FALSE");
                q9.b.f8476a.b(context, arrayList, z10);
                break;
        }
    }

    public void p(ArrayList arrayList, String str, String str2) {
        if (arrayList.contains(str)) {
            ((ConcurrentHashMap) this.f307a).put(str, new h(str2, a.f(str) + System.currentTimeMillis()));
            arrayList.remove(str);
        }
    }
}

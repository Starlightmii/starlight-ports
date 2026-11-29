package qe;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.view.e;
import com.platform.account.net.app.AppConfig;
import com.platform.account.net.utils.b;
import com.platform.account.net.utils.d;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    @pe.a
    private static final String ADD = "&";
    private final String bizk;

    @pe.a
    private String sign;
    private final long timestamp;

    public a() {
        Bundle bundle;
        AppConfig appConfig = ke.a.f10836b;
        if (appConfig == null || TextUtils.isEmpty(appConfig.getRequestBizKey())) {
            Context context = ke.a.f10835a;
            String strC = b.c("ikkg}f|&kdamf|&ixxcmq");
            int i9 = com.platform.account.net.utils.a.f8410a;
            try {
                bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException e3) {
                ne.a.a("ApkInfoHelper", "getMetaData = " + e3);
                bundle = null;
            }
            String str = "";
            if (bundle == null) {
                ne.a.a("PackageSignUtil", "APP SDK could not found <meta-data>");
            } else {
                String string = bundle.getString(strC);
                if (TextUtils.isEmpty(string)) {
                    ne.a.a("PackageSignUtil", "APP SDK found an invalid " + strC + ": null.");
                } else {
                    str = string;
                }
            }
            this.bizk = str;
        } else {
            this.bizk = ke.a.f10836b.getRequestBizKey();
        }
        this.timestamp = System.currentTimeMillis();
    }

    public String getBizk() {
        return this.bizk;
    }

    public String getSign() {
        return this.sign;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void sign(a aVar) {
        Object string;
        String strConcat = null;
        if (aVar != null) {
            ArrayList arrayList = new ArrayList();
            try {
                ArrayList<Field> arrayList2 = new ArrayList();
                for (Class<?> superclass = aVar.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
                    arrayList2.addAll(Arrays.asList(superclass.getDeclaredFields()));
                }
                for (Field field : arrayList2) {
                    field.setAccessible(true);
                    if (field.getAnnotation(pe.a.class) == null && (string = field.get(aVar)) != null && string != "" && !TextUtils.isEmpty(string.toString())) {
                        if (string instanceof String[]) {
                            string = Arrays.toString((String[]) string);
                        }
                        String name = field.getName();
                        if (!TextUtils.isEmpty(null)) {
                            throw null;
                        }
                        if (!"$jacocoData".equals(name)) {
                            arrayList.add(name + "=" + string + ADD);
                        }
                    }
                }
            } catch (IllegalAccessException e3) {
                ne.a.a("UCSignHelper", "filterSourceList 2" + e3.getMessage());
            } catch (IllegalArgumentException e10) {
                ne.a.a("UCSignHelper", "filterSourceList 1" + e10.getMessage());
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                String[] strArr = (String[]) arrayList.toArray(new String[size]);
                Arrays.sort(strArr, String.CASE_INSENSITIVE_ORDER);
                StringBuilder sb2 = new StringBuilder();
                for (int i9 = 0; i9 < size; i9++) {
                    sb2.append(strArr[i9]);
                }
                strConcat = sb2.toString();
            }
        }
        if (!TextUtils.isEmpty(strConcat) && !strConcat.endsWith(ADD)) {
            strConcat = strConcat.concat(ADD);
        }
        StringBuilder sbU = e.u(strConcat, "key=");
        sbU.append(b.c(">KqnAXCMLCN8ZAZ;nl|N{Y55"));
        this.sign = d.f(sbU.toString());
    }
}

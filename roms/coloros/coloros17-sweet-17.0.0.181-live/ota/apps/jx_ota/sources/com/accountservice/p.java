package com.accountservice;

import android.content.Context;
import android.text.TextUtils;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.tools.io.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<l0> f3013a;

    public p(Context context, List<l0> list) {
        this.f3013a = list;
    }

    public String a(String str) {
        for (l0 l0Var : this.f3013a) {
            if (l0Var.b(str)) {
                StringBuilder sbU = androidx.view.e.u(str, " request is interrupted by ");
                sbU.append(l0Var.a());
                AcLogUtil.i("AcFreqController", sbU.toString());
                return l0Var.a();
            }
        }
        Iterator<l0> it = this.f3013a.iterator();
        while (it.hasNext()) {
            it.next().a(str);
        }
        return null;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f3014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public JSONObject f3015b;
        public List<l0> c;

        public a(Context context, String str) {
            this.f3014a = context;
            try {
                String stringFromAssert = (String) j0.a(context).a(AcConstants.SP_KEY_SDK_CONFIG, "");
                if (TextUtils.isEmpty(stringFromAssert)) {
                    AcLogUtil.i("AcFreqController", "read default json");
                    stringFromAssert = FileUtils.readStringFromAssert(context, "app_req_feq_config.json");
                }
                if (!TextUtils.isEmpty(stringFromAssert)) {
                    AcLogUtil.i("AcFreqController", "parse config json");
                    this.f3015b = new JSONObject(stringFromAssert).getJSONObject(str);
                }
            } catch (Exception e3) {
                AcLogUtil.e("AcFreqController", "parse config error! " + e3);
            }
            if (this.f3015b == null) {
                this.f3015b = new JSONObject();
            }
            this.c = new ArrayList();
        }

        public a a(String str) {
            if (str.equals("STRATEGY_ERROR")) {
                this.c.add(new n(this.f3015b, this.f3014a));
            } else if (str.equals("STRATEGY_SUCCESS")) {
                this.c.add(new k0(this.f3015b, this.f3014a));
            } else {
                AcLogUtil.e("AcFreqController", "addStrategy error! no strategy: ".concat(str));
            }
            return this;
        }

        public p a() {
            return new p(this.f3014a, this.c);
        }
    }

    public void a(String str, AcApiResponse<?> acApiResponse) {
        Iterator<l0> it = this.f3013a.iterator();
        while (it.hasNext()) {
            it.next().a(str, acApiResponse);
        }
    }
}

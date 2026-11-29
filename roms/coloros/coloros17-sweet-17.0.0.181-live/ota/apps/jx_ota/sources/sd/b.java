package sd;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.oplus.ota.shelf.s;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import n8.l;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f13069a;

    public b(d dVar) {
        this.f13069a = dVar;
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        l.c("WebViewWrapper", "getDefaultVideoPoster: ");
        try {
            return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        } catch (Exception unused) {
            return super.getDefaultVideoPoster();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        String strReplace;
        String host;
        String str4;
        String strP;
        String[] strArrSplit;
        String[] strArrSplit2;
        l.h("WebViewWrapper", "onJsPrompt() message = " + str2, null);
        d dVar = this.f13069a;
        s sVar = dVar.f13074g;
        sVar.getClass();
        String strP2 = "";
        String str5 = "{}";
        if (TextUtils.isEmpty(str2) || !str2.startsWith("rainbow")) {
            strReplace = "";
            host = strReplace;
            str4 = host;
        } else {
            Uri uri = Uri.parse(str2);
            host = uri.getHost();
            String query = uri.getQuery();
            str4 = (TextUtils.isEmpty(str2) || (strArrSplit = str2.split(":")) == null || strArrSplit.length < 3 || (strArrSplit2 = strArrSplit[2].split("/")) == null || strArrSplit2.length <= 1) ? null : strArrSplit2[0];
            String path = uri.getPath();
            strReplace = !TextUtils.isEmpty(path) ? path.replace("/", "") : "";
            if (!TextUtils.isEmpty(query)) {
                str5 = query;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            strP2 = s.p("call data empty", str2);
        } else {
            try {
                ArrayMap arrayMap = (ArrayMap) ((ArrayMap) sVar.f8189a).get(host);
                JSONObject jSONObject = new JSONObject(str5);
                com.oplus.otaui.web.js.b bVar = new com.oplus.otaui.web.js.b();
                bVar.f8335a = new WeakReference(dVar);
                bVar.f8336b = str4;
                Object[] objArr = {dVar, jSONObject, bVar};
                Method method = (arrayMap == null || TextUtils.isEmpty(strReplace)) ? null : (Method) arrayMap.get(strReplace);
                if (method == null) {
                    strP = s.p("not found method(" + strReplace + ") with valid parameters", str2);
                } else {
                    strP = s.p(method.invoke(null, objArr), str2);
                }
                strP2 = strP;
            } catch (JSONException e3) {
                l.c("JSCallJava", e3.getMessage());
            } catch (Exception e10) {
                l.c("JSCallJava", e10.getMessage());
            }
        }
        jsPromptResult.confirm(strP2);
        return true;
    }
}

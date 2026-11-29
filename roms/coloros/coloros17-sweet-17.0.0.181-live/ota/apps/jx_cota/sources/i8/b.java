package i8;

import com.oplus.cota.statistics.ReportEventJobService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import okhttp3.FormBody;
import okhttp3.Request;
import org.json.JSONArray;
import org.json.JSONObject;
import r8.g0;
import r8.y;
import z2.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static Request a(ReportEventJobService reportEventJobService, String str, ArrayList arrayList) {
        JSONArray jSONArray = new JSONArray();
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            p8.a aVar = (p8.a) obj;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("logTag", aVar.f8289b);
                jSONObject.putOpt("eventID", aVar.f8290c);
                jSONObject.putOpt("map2JsonObject", aVar.d);
            } catch (Exception e10) {
                g0.d("CommonUtil", e10.getMessage());
            }
            jSONArray.put(jSONObject);
        }
        HashMap mapA = j8.a.a(reportEventJobService);
        try {
            y yVarG = y.g(reportEventJobService);
            String string = jSONArray.toString();
            yVarG.getClass();
            String strB = y.b(string);
            g0.a("RequestBuilder", "buildReportEventRq encryptbody=" + strB);
            FormBody formBodyBuild = new FormBody.Builder().add("json", strB).build();
            Request.Builder builder = new Request.Builder();
            for (Map.Entry entry : mapA.entrySet()) {
                builder.addHeader((String) entry.getKey(), (String) entry.getValue());
            }
            return builder.url(str).post(formBodyBuild).build();
        } catch (Exception e11) {
            i.a(e11, new StringBuilder(" buildReportEventRq Exception."), "RequestBuilder");
            return null;
        }
    }
}

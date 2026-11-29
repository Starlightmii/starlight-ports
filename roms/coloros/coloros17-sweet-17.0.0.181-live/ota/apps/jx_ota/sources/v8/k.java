package v8;

import android.text.TextUtils;
import com.allawn.cryptography.security.attestation.AttestationProperties;
import com.heytap.nearx.tangramconfig.AreaHostServiceKt;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile String f13406a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f13407b;
    public static final ArrayList c;

    static {
        ArrayList arrayList = new ArrayList();
        f13407b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        c = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        arrayList.add("EUEX");
        arrayList.add("EUEX-ALL-CUST");
        arrayList.add("AT");
        arrayList.add("BE");
        arrayList.add("DK");
        arrayList.add("FI");
        arrayList.add("PL");
        arrayList.add("EE");
        arrayList.add("FR");
        arrayList.add("NL");
        arrayList.add("IE");
        arrayList.add("BG");
        arrayList.add("DE");
        arrayList.add("LV");
        arrayList.add(AttestationProperties.SE);
        arrayList.add("GR");
        arrayList.add("SI");
        arrayList.add("LU");
        arrayList.add("IT");
        arrayList.add("PT");
        arrayList.add("ES");
        arrayList.add("HU");
        arrayList.add("SK");
        arrayList.add("CY");
        arrayList.add("CZ");
        arrayList.add("LT");
        arrayList.add("RO");
        arrayList.add("HR");
        arrayList.add("MT");
        arrayList.add("TR");
        arrayList.add("CH");
        arrayList.add("GB");
        arrayList.add("NO");
        arrayList.add("MD");
        arrayList.add("IS");
        arrayList.add("LI");
        arrayList2.add("US");
        arrayList2.add("CA");
        arrayList5.addAll(arrayList);
        arrayList5.add("IN");
        arrayList5.add("VN");
        arrayList5.add("TH");
        arrayList5.add("MY");
        arrayList5.add("PH");
        arrayList5.add("ID");
        arrayList5.add("BR");
        arrayList5.add("MX");
        arrayList5.add("CO");
        arrayList5.add("EG");
        arrayList6.add("RU");
        arrayList3.add("EG");
        arrayList3.add("DZ");
        arrayList3.add("AE");
        arrayList3.add("OM");
        arrayList3.add("QA");
        arrayList3.add("KW");
        arrayList3.add("BH");
        arrayList3.add("SA");
        arrayList3.add("LB");
        arrayList3.add("SY");
        arrayList3.add("IQ");
        arrayList3.add("JO");
        arrayList3.add("PS");
        arrayList4.add("TR");
        arrayList4.add("RU");
        arrayList4.add("US");
        arrayList4.add("BY");
        arrayList4.add("KZ");
    }

    public static String a() {
        String strC = c();
        if (!TextUtils.isEmpty(strC)) {
            String strU = dc.a.u("==== getRegion【", strC, "】 from RegionMark");
            if (d.f13390f) {
                d.d(d.d ? 1 : 3, "Track.RegionUtil", strU, null);
            }
            return strC;
        }
        String strB = b();
        if (TextUtils.isEmpty(strB)) {
            return "";
        }
        String strU2 = dc.a.u("==== getRegion【", strB, "】 from UserRegionCode");
        if (d.f13390f) {
            d.d(d.d ? 1 : 3, "Track.RegionUtil", strU2, null);
        }
        return strB;
    }

    public static String b() {
        String strB = l.b(s8.a.f13045m);
        if (TextUtils.isEmpty(strB)) {
            strB = l.b(s8.a.f13044l);
        }
        return TextUtils.isEmpty(strB) ? l.b(s8.a.f13046n) : strB;
    }

    public static String c() {
        String strB = l.b(s8.a.f13042j);
        if (!TextUtils.isEmpty(strB)) {
            return strB;
        }
        String strB2 = l.b(s8.a.f13039g);
        if (!TextUtils.isEmpty(strB2)) {
            return strB2;
        }
        String strB3 = l.b(s8.a.f13038f);
        if (!TextUtils.isEmpty(strB3)) {
            return strB3;
        }
        String strB4 = l.b(s8.a.f13040h);
        if (!TextUtils.isEmpty(strB4)) {
            return strB4;
        }
        String strB5 = l.b(s8.a.f13041i);
        if (!TextUtils.isEmpty(strB5)) {
            return strB5;
        }
        String str = a.f13374a;
        try {
            Class.forName("com.color.os.ColorBuild");
        } catch (ClassNotFoundException unused) {
            if (a.d == 0) {
                try {
                    Class.forName("com.oplus.os.OplusBuild");
                    a.d = 1;
                } catch (ClassNotFoundException unused2) {
                    a.d = 2;
                }
            }
            if (a.d != 1) {
                String strB6 = l.b(s8.a.f13043k);
                if (!TextUtils.isEmpty(strB6)) {
                    return strB6;
                }
            }
        }
        return l.b(s8.a.f13046n);
    }

    public static boolean d() {
        String strA = a();
        return AreaHostServiceKt.OC.equalsIgnoreCase(strA) || "CN".equalsIgnoreCase(strA);
    }
}

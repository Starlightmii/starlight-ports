package r8;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8648a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f8654h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8649b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8650c = "";
    public HashMap d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8651e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f8652f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f8653g = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f8655i = "";
    public String j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8656k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f8657l = new ArrayList();

    public v(int i7) {
        this.f8654h = "";
        this.f8648a = i7;
        this.f8654h = "full";
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final v clone() {
        v vVar = new v(this.f8648a);
        vVar.f8649b = this.f8649b;
        vVar.f8650c = this.f8650c;
        HashMap map = this.d;
        for (String str : map.keySet()) {
            vVar.d.put(str, (String) map.get(str));
        }
        vVar.f8651e = this.f8651e;
        vVar.f8652f = this.f8652f;
        vVar.f8653g = this.f8653g;
        vVar.f8654h = this.f8654h;
        vVar.f8655i = this.f8655i;
        vVar.j = this.j;
        vVar.f8656k = this.f8656k;
        return vVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{domain info{");
        sb.append("domainType=" + this.f8648a + ";");
        sb.append("channeInfo=" + this.d + ";");
        StringBuilder sbO = okio.a.o(okio.a.o(okio.a.o(okio.a.o(okio.a.o(new StringBuilder("componentName="), this.f8651e, ";", sb, "cotaVersion="), this.f8652f, ";", sb, "cotaVersionName="), this.f8653g, ";", sb, "reqCotaType="), this.f8654h, ";", sb, "androidApi="), this.f8655i, ";", sb, "colorosApi=");
        sbO.append(this.j);
        sbO.append(";");
        sb.append(sbO.toString());
        sb.append("} module info{");
        ArrayList arrayList = this.f8657l;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            f8.d dVar = (f8.d) obj;
            sb.append(" {");
            StringBuilder sbO2 = okio.a.o(okio.a.o(okio.a.o(new StringBuilder("moduleName="), dVar.f5735e, ";", sb, "moduleType="), dVar.d, ";", sb, "moduleVersion="), dVar.f5737g, ";", sb, "moduleVersionName=");
            sbO2.append(dVar.f5738h);
            sbO2.append(";");
            sb.append(sbO2.toString());
            sb.append("} ");
        }
        sb.append("} ");
        return sb.toString();
    }
}

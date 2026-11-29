package je;

import com.heytap.msp.okipc.Constants;
import io.protostuff.t;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @t(1)
    @o7.b("$custom_client_id")
    private String f10512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @t(2)
    @o7.b("$custom_head")
    private Map<String, Object> f10513b;

    @t(3)
    @o7.b(Constants.BODY)
    private a c;

    public b(String str, Map map, a aVar) {
        this.f10512a = str;
        this.f10513b = map;
        this.c = aVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        bVar.getClass();
        String str = this.f10512a;
        String str2 = bVar.f10512a;
        if (str != null ? !str.equals(str2) : str2 != null) {
            return false;
        }
        Map<String, Object> map = this.f10513b;
        Map<String, Object> map2 = bVar.f10513b;
        if (map != null ? !map.equals(map2) : map2 != null) {
            return false;
        }
        a aVar = this.c;
        a aVar2 = bVar.c;
        return aVar != null ? aVar.equals(aVar2) : aVar2 == null;
    }

    public final int hashCode() {
        String str = this.f10512a;
        int iHashCode = str == null ? 43 : str.hashCode();
        Map<String, Object> map = this.f10513b;
        int i9 = (iHashCode + 59) * 59;
        int iHashCode2 = map == null ? 43 : map.hashCode();
        a aVar = this.c;
        return ((i9 + iHashCode2) * 59) + (aVar != null ? aVar.hashCode() : 43);
    }

    public final String toString() {
        return "DataItem(customClientId=" + this.f10512a + ", customHead=" + this.f10513b + ", body=" + this.c + ")";
    }
}

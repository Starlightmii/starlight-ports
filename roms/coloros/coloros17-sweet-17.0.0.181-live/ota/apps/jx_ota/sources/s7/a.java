package s7;

import com.google.gson.i;
import com.google.gson.internal.bind.e;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f13011a;

    public static void a(b bVar) throws IOException {
        if (bVar instanceof e) {
            e eVar = (e) bVar;
            eVar.F(JsonToken.NAME);
            Map.Entry entry = (Map.Entry) ((Iterator) eVar.J()).next();
            eVar.L(entry.getValue());
            eVar.L(new i((String) entry.getKey()));
            return;
        }
        int iD = bVar.f13017h;
        if (iD == 0) {
            iD = bVar.d();
        }
        if (iD == 13) {
            bVar.f13017h = 9;
            return;
        }
        if (iD == 12) {
            bVar.f13017h = 8;
        } else {
            if (iD == 14) {
                bVar.f13017h = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + bVar.x() + bVar.m());
        }
    }
}

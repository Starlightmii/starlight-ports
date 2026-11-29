package gg;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b[] f9259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f9260b;

    static {
        b bVar = new b(b.f9241i, "");
        ByteString byteString = b.f9238f;
        b bVar2 = new b(byteString, "GET");
        b bVar3 = new b(byteString, "POST");
        ByteString byteString2 = b.f9239g;
        b bVar4 = new b(byteString2, "/");
        b bVar5 = new b(byteString2, "/index.html");
        ByteString byteString3 = b.f9240h;
        b bVar6 = new b(byteString3, "http");
        b bVar7 = new b(byteString3, "https");
        ByteString byteString4 = b.f9237e;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, new b(byteString4, "200"), new b(byteString4, "204"), new b(byteString4, "206"), new b(byteString4, "304"), new b(byteString4, "400"), new b(byteString4, "404"), new b(byteString4, "500"), new b("accept-charset", ""), new b("accept-encoding", "gzip, deflate"), new b("accept-language", ""), new b("accept-ranges", ""), new b("accept", ""), new b("access-control-allow-origin", ""), new b("age", ""), new b("allow", ""), new b("authorization", ""), new b("cache-control", ""), new b("content-disposition", ""), new b("content-encoding", ""), new b("content-language", ""), new b("content-length", ""), new b("content-location", ""), new b("content-range", ""), new b("content-type", ""), new b("cookie", ""), new b("date", ""), new b("etag", ""), new b("expect", ""), new b("expires", ""), new b("from", ""), new b("host", ""), new b("if-match", ""), new b("if-modified-since", ""), new b("if-none-match", ""), new b("if-range", ""), new b("if-unmodified-since", ""), new b("last-modified", ""), new b("link", ""), new b("location", ""), new b("max-forwards", ""), new b("proxy-authenticate", ""), new b("proxy-authorization", ""), new b("range", ""), new b("referer", ""), new b("refresh", ""), new b("retry-after", ""), new b("server", ""), new b("set-cookie", ""), new b("strict-transport-security", ""), new b("transfer-encoding", ""), new b("user-agent", ""), new b("vary", ""), new b("via", ""), new b("www-authenticate", "")};
        f9259a = bVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i9 = 0; i9 < 61; i9++) {
            if (!linkedHashMap.containsKey(bVarArr[i9].f9242a)) {
                linkedHashMap.put(bVarArr[i9].f9242a, Integer.valueOf(i9));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        kotlin.jvm.internal.j.f(mapUnmodifiableMap, "unmodifiableMap(result)");
        f9260b = mapUnmodifiableMap;
    }

    public static void a(ByteString name) throws IOException {
        kotlin.jvm.internal.j.g(name, "name");
        int size = name.size();
        for (int i9 = 0; i9 < size; i9++) {
            byte b4 = name.getByte(i9);
            if (65 <= b4 && b4 < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + name.utf8());
            }
        }
    }
}

package com.heytap.nearx.tangramconfig.bean;

import com.heytap.nearx.protobuff.wire.ProtoAdapter;
import com.heytap.nearx.protobuff.wire.ProtoReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p;
import kotlin.collections.x;
import kotlin.jvm.internal.j;
import okio.ByteString;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001aC\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u0007*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0004\u0010\t\u001a%\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0014\u001a\u00020\u0013*\u00020\n2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"T", "", "Lcom/heytap/nearx/protobuff/wire/ProtoAdapter;", "adapter", "redactElements", "(Ljava/util/List;Lcom/heytap/nearx/protobuff/wire/ProtoAdapter;)Ljava/util/List;", "K", "V", "", "(Ljava/util/Map;Lcom/heytap/nearx/protobuff/wire/ProtoAdapter;)Ljava/util/Map;", "Lcom/heytap/nearx/protobuff/wire/ProtoReader;", "Lkotlin/Function1;", "", "", "tagHandler", "Lokio/ByteString;", "forEachTag", "(Lcom/heytap/nearx/protobuff/wire/ProtoReader;Lsf/b;)Lokio/ByteString;", "tag", "Lkotlin/n;", "readUnknownField", "(Lcom/heytap/nearx/protobuff/wire/ProtoReader;I)V", "cloudconfig-proto"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class WireUtilKt {
    public static final ByteString forEachTag(ProtoReader protoReader, b tagHandler) throws IOException {
        j.g(protoReader, "<this>");
        j.g(tagHandler, "tagHandler");
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                protoReader.endMessage(jBeginMessage);
                return ByteString.EMPTY;
            }
            tagHandler.invoke(Integer.valueOf(iNextTag));
        }
    }

    public static final void readUnknownField(ProtoReader protoReader, int i9) {
        j.g(protoReader, "<this>");
    }

    public static final <T> List<T> redactElements(List<? extends T> list, ProtoAdapter<T> adapter) {
        j.g(list, "<this>");
        j.g(adapter, "adapter");
        List<? extends T> list2 = list;
        ArrayList arrayList = new ArrayList(p.u0(list2));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(adapter.redact(it.next()));
        }
        return arrayList;
    }

    public static final <K, V> Map<K, V> redactElements(Map<K, ? extends V> map, ProtoAdapter<V> adapter) {
        j.g(map, "<this>");
        j.g(adapter, "adapter");
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), adapter.redact(entry.getValue())));
        }
        return x.t0(arrayList);
    }
}

package x1;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class v implements f0, w1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f10373a = new v();

    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) {
        n0 n0Var = xVar.j;
        if (obj instanceof Multimap) {
            xVar.m(((Multimap) obj).asMap());
        }
    }

    @Override // w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        if (type instanceof ParameterizedType) {
            type = ((ParameterizedType) type).getRawType();
        }
        if (type != ArrayListMultimap.class) {
            return null;
        }
        ArrayListMultimap arrayListMultimapCreate = ArrayListMultimap.create();
        for (Map.Entry entry : bVar.O().f8783i.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Collection) {
                arrayListMultimapCreate.putAll(entry.getKey(), (List) value);
            } else {
                arrayListMultimapCreate.put(entry.getKey(), value);
            }
        }
        return arrayListMultimapCreate;
    }

    @Override // w1.r
    public final int d() {
        return 0;
    }
}

package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.EnumSet;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class l5 implements jb {
    public final /* synthetic */ int a;
    public /* synthetic */ Type b;

    @Override // defpackage.jb
    public final Object d() {
        switch (this.a) {
            case 0:
                Type type = this.b;
                if (!(type instanceof ParameterizedType)) {
                    k3.s(type, "Invalid EnumSet type: ");
                    return null;
                }
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                k3.s(type, "Invalid EnumSet type: ");
                return null;
            default:
                Type type3 = this.b;
                if (!(type3 instanceof ParameterizedType)) {
                    k3.s(type3, "Invalid EnumMap type: ");
                    return null;
                }
                Type type4 = ((ParameterizedType) type3).getActualTypeArguments()[0];
                if (type4 instanceof Class) {
                    return new EnumMap((Class) type4);
                }
                k3.s(type3, "Invalid EnumMap type: ");
                return null;
        }
    }
}

package defpackage;

import java.lang.invoke.VarHandle;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class g5 implements kf {
    public final /* synthetic */ int a;
    public i1 b;

    public /* synthetic */ g5(int i) {
        this.a = i;
    }

    public static jf b(i1 i1Var, bc bcVar, pf pfVar, n8 n8Var) {
        jf jfVarA;
        Object objD = i1Var.h(new pf(n8Var.value())).d();
        boolean zNullSafe = n8Var.nullSafe();
        if (objD instanceof jf) {
            jfVarA = (jf) objD;
        } else {
            if (!(objD instanceof kf)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objD.getClass().getName() + " as a @JsonAdapter for " + g8.K(pfVar.b) + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            jfVarA = ((kf) objD).a(bcVar, pfVar);
        }
        return (jfVarA == null || !zNullSafe) ? jfVarA : jfVarA.a();
    }

    @Override // defpackage.kf
    public final jf a(bc bcVar, pf pfVar) {
        Type[] actualTypeArguments;
        Type type = Object.class;
        switch (this.a) {
            case 0:
                Type type2 = pfVar.b;
                Class cls = pfVar.a;
                if (!Collection.class.isAssignableFrom(cls)) {
                    return null;
                }
                if (type2 instanceof WildcardType) {
                    type2 = ((WildcardType) type2).getUpperBounds()[0];
                }
                g8.b(Collection.class.isAssignableFrom(cls));
                Type typeG = g8.G(type2, cls, g8.m(type2, cls, Collection.class), new HashMap());
                type = typeG instanceof ParameterizedType ? ((ParameterizedType) typeG).getActualTypeArguments()[0] : Object.class;
                jf jfVarE = bcVar.e(new pf(type));
                jb jbVarH = this.b.h(pfVar);
                t3 t3Var = new t3(1);
                t3Var.b = new x9(bcVar, jfVarE, type);
                t3Var.c = jbVarH;
                VarHandle.storeStoreFence();
                return t3Var;
            case 1:
                n8 n8Var = (n8) pfVar.a.getAnnotation(n8.class);
                if (n8Var == null) {
                    return null;
                }
                return b(this.b, bcVar, pfVar, n8Var);
            default:
                Type type3 = pfVar.b;
                Class cls2 = pfVar.a;
                if (!Map.class.isAssignableFrom(cls2)) {
                    return null;
                }
                if (type3 == Properties.class) {
                    actualTypeArguments = new Type[]{String.class, String.class};
                } else {
                    if (type3 instanceof WildcardType) {
                        type3 = ((WildcardType) type3).getUpperBounds()[0];
                    }
                    g8.b(Map.class.isAssignableFrom(cls2));
                    Type typeG2 = g8.G(type3, cls2, g8.m(type3, cls2, Map.class), new HashMap());
                    actualTypeArguments = typeG2 instanceof ParameterizedType ? ((ParameterizedType) typeG2).getActualTypeArguments() : new Type[]{type, type};
                }
                Type type4 = actualTypeArguments[0];
                jf jfVarE2 = (type4 == Boolean.TYPE || type4 == Boolean.class) ? of.c : bcVar.e(new pf(type4));
                jf jfVarE3 = bcVar.e(new pf(actualTypeArguments[1]));
                jb jbVarH2 = this.b.h(pfVar);
                Type type5 = actualTypeArguments[0];
                Type type6 = actualTypeArguments[1];
                x9 x9Var = new x9(0);
                x9Var.b = new x9(bcVar, jfVarE2, type5);
                x9Var.c = new x9(bcVar, jfVarE3, type6);
                x9Var.d = jbVarH2;
                VarHandle.storeStoreFence();
                return x9Var;
        }
    }
}

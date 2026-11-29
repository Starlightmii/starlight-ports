package defpackage;

import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class x9 extends jf {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public x9(bc bcVar, jf jfVar, Type type) {
        this.a = 1;
        this.b = bcVar;
        this.c = jfVar;
        this.d = type;
    }

    @Override // defpackage.jf
    public final Object b(v8 v8Var) throws IOException {
        switch (this.a) {
            case 0:
                x9 x9Var = (x9) this.c;
                x9 x9Var2 = (x9) this.b;
                int iS = v8Var.S();
                if (iS == 9) {
                    v8Var.O();
                    return null;
                }
                Map map = (Map) ((jb) this.d).d();
                if (iS == 1) {
                    v8Var.x();
                    while (v8Var.F()) {
                        v8Var.x();
                        Object objB = ((jf) x9Var2.c).b(v8Var);
                        if (map.put(objB, ((jf) x9Var.c).b(v8Var)) != null) {
                            throw new q8("duplicate key: " + objB);
                        }
                        v8Var.B();
                    }
                    v8Var.B();
                } else {
                    v8Var.y();
                    while (v8Var.F()) {
                        i1.c.getClass();
                        int iA = v8Var.h;
                        if (iA == 0) {
                            iA = v8Var.A();
                        }
                        if (iA == 13) {
                            v8Var.h = 9;
                        } else if (iA == 12) {
                            v8Var.h = 8;
                        } else {
                            if (iA != 14) {
                                k3.n("Expected a name but was ", a9.n(v8Var.S()), v8Var.H());
                                return null;
                            }
                            v8Var.h = 10;
                        }
                        Object objB2 = ((jf) x9Var2.c).b(v8Var);
                        if (map.put(objB2, ((jf) x9Var.c).b(v8Var)) != null) {
                            throw new q8("duplicate key: " + objB2);
                        }
                    }
                    v8Var.C();
                }
                return map;
            case 1:
                return ((jf) this.c).b(v8Var);
            default:
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                String strQ = v8Var.Q();
                Enum r2 = (Enum) ((HashMap) this.b).get(strQ);
                return r2 == null ? (Enum) ((HashMap) this.c).get(strQ) : r2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    @Override // defpackage.jf
    public final void c(w8 w8Var, Object obj) {
        switch (this.a) {
            case 0:
                Map map = (Map) obj;
                x9 x9Var = (x9) this.c;
                if (map == null) {
                    w8Var.F();
                } else {
                    w8Var.z();
                    for (Map.Entry entry : map.entrySet()) {
                        w8Var.D(String.valueOf(entry.getKey()));
                        x9Var.c(w8Var, entry.getValue());
                    }
                    w8Var.C();
                }
                break;
            case 1:
                jf jfVar = (jf) this.c;
                Type type = (Type) this.d;
                Type type2 = (obj == null || !((type instanceof Class) || (type instanceof TypeVariable))) ? type : obj.getClass();
                if (type2 != type) {
                    jf jfVarE = ((bc) this.b).e(new pf(type2));
                    if (jfVarE instanceof nc) {
                        jf jfVar2 = jfVar;
                        while (jfVar2 instanceof s7) {
                            jf jfVar3 = ((s7) jfVar2).a;
                            if (jfVar3 == null) {
                                k3.k("Adapter for type with cyclic dependency has been used before dependency has been resolved");
                                break;
                            } else if (jfVar3 != jfVar2) {
                                jfVar2 = jfVar3;
                            } else if (jfVar2 instanceof nc) {
                                jfVar = jfVarE;
                            }
                        }
                        if (jfVar2 instanceof nc) {
                            jfVar = jfVarE;
                        }
                    } else {
                        jfVar = jfVarE;
                    }
                }
                jfVar.c(w8Var, obj);
                break;
            default:
                Enum r5 = (Enum) obj;
                w8Var.L(r5 == null ? null : (String) ((HashMap) this.d).get(r5));
                break;
        }
    }

    public /* synthetic */ x9(int i) {
        this.a = i;
    }
}

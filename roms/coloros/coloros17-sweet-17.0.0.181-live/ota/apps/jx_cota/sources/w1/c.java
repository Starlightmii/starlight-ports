package w1;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.HashMap;
import s1.n0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Type f9898c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r f9899e;

    public c(Class cls, b2.d dVar) {
        super(cls, dVar);
        Type type = dVar.f2445f;
        if (!(type instanceof ParameterizedType)) {
            this.f9898c = Object.class;
            return;
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
            if (upperBounds.length == 1) {
                type2 = upperBounds[0];
            }
        }
        this.f9898c = type2;
    }

    @Override // w1.l
    public final int b() {
        return 14;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00f6  */
    @Override // w1.l
    public final void c(v1.b bVar, Object obj, Type type, HashMap map) {
        int i7;
        ParameterizedType parameterizedType;
        ParameterizedType parameterizedType2;
        int i10;
        ParameterizedType parameterizedType3;
        int i11;
        v1.g gVar = bVar.f9718e;
        int i12 = gVar.f9751a;
        b2.d dVar = this.f9906a;
        if (i12 == 8 || (i12 == 4 && gVar.s0().length() == 0)) {
            if (obj == null) {
                map.put(dVar.f2441a, null);
                return;
            } else {
                d(obj, null);
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        v1.i iVar = bVar.f9719f;
        bVar.T(iVar, obj, dVar.f2441a);
        r rVarC = this.f9899e;
        boolean z10 = type instanceof ParameterizedType;
        v1.l lVar = bVar.f9716b;
        Type typeA = this.f9898c;
        if (z10) {
            i7 = 0;
            if (typeA instanceof TypeVariable) {
                TypeVariable typeVariable = (TypeVariable) typeA;
                ParameterizedType parameterizedType4 = (ParameterizedType) type;
                Class cls = parameterizedType4.getRawType() instanceof Class ? (Class) parameterizedType4.getRawType() : null;
                if (cls == null) {
                    parameterizedType3 = parameterizedType4;
                    i11 = -1;
                    break;
                }
                int length = cls.getTypeParameters().length;
                i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        parameterizedType3 = parameterizedType4;
                        i11 = -1;
                        break;
                    } else {
                        parameterizedType3 = parameterizedType4;
                        if (cls.getTypeParameters()[i11].getName().equals(typeVariable.getName())) {
                            break;
                        }
                        i11++;
                        parameterizedType4 = parameterizedType3;
                    }
                }
                if (i11 != -1) {
                    Type type2 = parameterizedType3.getActualTypeArguments()[i11];
                    if (!type2.equals(typeA)) {
                        rVarC = lVar.c(type2);
                    }
                    typeA = type2;
                }
            } else if (typeA instanceof ParameterizedType) {
                ParameterizedType parameterizedType5 = (ParameterizedType) typeA;
                Type[] actualTypeArguments = parameterizedType5.getActualTypeArguments();
                if (actualTypeArguments.length == 1) {
                    Type type3 = actualTypeArguments[0];
                    if (type3 instanceof TypeVariable) {
                        TypeVariable typeVariable2 = (TypeVariable) type3;
                        ParameterizedType parameterizedType6 = (ParameterizedType) type;
                        Class cls2 = parameterizedType6.getRawType() instanceof Class ? (Class) parameterizedType6.getRawType() : null;
                        if (cls2 != null) {
                            int length2 = cls2.getTypeParameters().length;
                            parameterizedType = parameterizedType6;
                            int i13 = 0;
                            while (true) {
                                if (i13 < length2) {
                                    int i14 = i13;
                                    parameterizedType2 = parameterizedType5;
                                    if (cls2.getTypeParameters()[i13].getName().equals(typeVariable2.getName())) {
                                        i10 = i14;
                                    } else {
                                        i13 = i14 + 1;
                                        parameterizedType5 = parameterizedType2;
                                    }
                                }
                                if (i10 != -1) {
                                    actualTypeArguments[0] = parameterizedType.getActualTypeArguments()[i10];
                                    typeA = n0.a(new b2.k(actualTypeArguments, parameterizedType2.getOwnerType(), parameterizedType2.getRawType()));
                                }
                            }
                        } else {
                            parameterizedType = parameterizedType6;
                        }
                        parameterizedType2 = parameterizedType5;
                        i10 = -1;
                        if (i10 != -1) {
                            actualTypeArguments[0] = parameterizedType.getActualTypeArguments()[i10];
                            typeA = n0.a(new b2.k(actualTypeArguments, parameterizedType2.getOwnerType(), parameterizedType2.getRawType()));
                        }
                    }
                }
            }
        } else {
            i7 = 0;
            if ((typeA instanceof TypeVariable) && (type instanceof Class)) {
                Class cls3 = (Class) type;
                TypeVariable typeVariable3 = (TypeVariable) typeA;
                cls3.getTypeParameters();
                int length3 = cls3.getTypeParameters().length;
                int i15 = 0;
                while (i15 < length3) {
                    TypeVariable typeVariable4 = cls3.getTypeParameters()[i15];
                    Class cls4 = cls3;
                    if (typeVariable4.getName().equals(typeVariable3.getName())) {
                        Type[] bounds = typeVariable4.getBounds();
                        if (bounds.length != 1) {
                            break;
                        }
                        typeA = bounds[0];
                        break;
                    }
                    i15++;
                    cls3 = cls4;
                }
            }
        }
        v1.g gVar2 = bVar.f9718e;
        int i16 = gVar2.f9751a;
        if (i16 == 14) {
            if (rVarC == null) {
                rVarC = lVar.c(typeA);
                this.f9899e = rVarC;
                this.d = rVarC.d();
            }
            r rVar = rVarC;
            gVar2.Q(this.d);
            int i17 = i7;
            while (true) {
                if (gVar2.J(v1.c.AllowArbitraryCommas.f9748a)) {
                    while (gVar2.f9751a == 16) {
                        gVar2.P();
                    }
                }
                if (gVar2.f9751a == 15) {
                    break;
                }
                arrayList.add(rVar.b(bVar, typeA, Integer.valueOf(i17)));
                bVar.n(arrayList);
                if (gVar2.f9751a == 16) {
                    gVar2.Q(this.d);
                }
                i17++;
            }
            gVar2.Q(16);
        } else if (i16 == 4 && dVar.f2454p) {
            String strS0 = gVar2.s0();
            gVar2.P();
            new v1.b(strS0).J(null, arrayList);
        } else {
            if (rVarC == null) {
                rVarC = lVar.c(typeA);
                this.f9899e = rVarC;
            }
            arrayList.add(rVarC.b(bVar, typeA, Integer.valueOf(i7)));
            bVar.n(arrayList);
        }
        bVar.U(iVar);
        if (obj == null) {
            map.put(dVar.f2441a, arrayList);
        } else {
            d(obj, arrayList);
        }
    }
}

package w1;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import x1.f0;

/* JADX INFO: loaded from: classes.dex */
public final class s implements f0, r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f9940a = new s();

    @Override // x1.f0
    public final void a(x1.x xVar, Object obj, Object obj2, Type type, int i7) {
        if (obj == null) {
            xVar.o();
            return;
        }
        if (obj instanceof Optional) {
            Optional optional = (Optional) obj;
            xVar.m(optional.isPresent() ? optional.get() : null);
            return;
        }
        if (obj instanceof OptionalDouble) {
            OptionalDouble optionalDouble = (OptionalDouble) obj;
            if (optionalDouble.isPresent()) {
                xVar.m(Double.valueOf(optionalDouble.getAsDouble()));
                return;
            } else {
                xVar.o();
                return;
            }
        }
        if (obj instanceof OptionalInt) {
            OptionalInt optionalInt = (OptionalInt) obj;
            if (optionalInt.isPresent()) {
                xVar.j.L(optionalInt.getAsInt());
                return;
            } else {
                xVar.o();
                return;
            }
        }
        if (!(obj instanceof OptionalLong)) {
            throw new s1.d("not support optional : " + obj.getClass());
        }
        OptionalLong optionalLong = (OptionalLong) obj;
        if (optionalLong.isPresent()) {
            xVar.j.M(optionalLong.getAsLong());
        } else {
            xVar.o();
        }
    }

    @Override // w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        if (type == OptionalInt.class) {
            Integer numM = b2.q.m(bVar.M(null, Integer.class));
            return numM == null ? OptionalInt.empty() : OptionalInt.of(numM.intValue());
        }
        if (type == OptionalLong.class) {
            Long lO = b2.q.o(bVar.M(null, Long.class));
            return lO == null ? OptionalLong.empty() : OptionalLong.of(lO.longValue());
        }
        if (type == OptionalDouble.class) {
            Double dK = b2.q.k(bVar.M(null, Double.class));
            return dK == null ? OptionalDouble.empty() : OptionalDouble.of(dK.doubleValue());
        }
        if (!b2.q.f2506i) {
            try {
                b2.q.j = Class.forName("java.util.Optional");
            } catch (Exception unused) {
            } finally {
                b2.q.f2506i = true;
            }
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            if (parameterizedType.getRawType() == b2.q.j) {
                type = parameterizedType.getActualTypeArguments()[0];
            }
        }
        Object objM = bVar.M(null, type);
        return objM == null ? Optional.empty() : Optional.of(objM);
    }

    @Override // w1.r
    public final int d() {
        return 12;
    }
}

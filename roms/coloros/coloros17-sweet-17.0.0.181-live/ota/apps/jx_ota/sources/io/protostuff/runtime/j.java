package io.protostuff.runtime;

import io.protostuff.CollectionSchema$MessageFactories;
import io.protostuff.MapSchema$MessageFactories;
import io.protostuff.ProtobufException;
import io.protostuff.ProtostuffException;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends n0 {
    public final ConcurrentHashMap T;
    public final ConcurrentHashMap U;
    public final ConcurrentHashMap V;
    public final ConcurrentHashMap W;
    public final ConcurrentHashMap X;

    public j() {
        super(n0.S);
        this.T = new ConcurrentHashMap();
        this.U = new ConcurrentHashMap();
        this.V = new ConcurrentHashMap();
        this.W = new ConcurrentHashMap();
        this.X = new ConcurrentHashMap();
    }

    public static Class s(String str) {
        p1 p1Var = (p1) p1.f10145b.get(str);
        if (p1Var == null) {
            return n1.a(str);
        }
        if (str.indexOf(46) != -1) {
            return p1Var.b();
        }
        switch (p1Var.f10165a) {
            case 1:
                return Boolean.TYPE;
            case 2:
                return Byte.TYPE;
            case 3:
                return Character.TYPE;
            case 4:
                return Short.TYPE;
            case 5:
                return Integer.TYPE;
            case 6:
                return Long.TYPE;
            case 7:
                return Float.TYPE;
            case 8:
                return Double.TYPE;
            default:
                throw new RuntimeException("Should never happen.");
        }
    }

    @Override // io.protostuff.runtime.n0
    public final io.protostuff.e a(Class cls) {
        String name = cls.getName();
        ConcurrentHashMap concurrentHashMap = this.V;
        io.protostuff.e eVar = (io.protostuff.e) concurrentHashMap.get(name);
        if (eVar != null) {
            return eVar;
        }
        if (name.startsWith("java.util") && CollectionSchema$MessageFactories.accept(cls.getSimpleName())) {
            return CollectionSchema$MessageFactories.valueOf(cls.getSimpleName());
        }
        h hVar = new h(cls);
        io.protostuff.e eVar2 = (io.protostuff.e) concurrentHashMap.putIfAbsent(name, hVar);
        return eVar2 != null ? eVar2 : hVar;
    }

    @Override // io.protostuff.runtime.n0
    public final void b(Class cls) {
        if (this.X.get(cls.getName()) != null) {
            throw new ClassCastException();
        }
    }

    @Override // io.protostuff.runtime.n0
    public final n c(Class cls) {
        ConcurrentHashMap concurrentHashMap = this.U;
        n nVar = (n) concurrentHashMap.get(cls.getName());
        if (nVar != null) {
            return nVar;
        }
        Field field = n.f10094j;
        n mVar = (this.f10103a & 1) == 0 ? new m(cls, this) : new l(cls, this);
        n nVar2 = (n) concurrentHashMap.putIfAbsent(cls.getName(), mVar);
        return nVar2 != null ? nVar2 : mVar;
    }

    @Override // io.protostuff.runtime.n0
    public final g d(Class cls, boolean z10) {
        ConcurrentHashMap concurrentHashMap = this.T;
        g gVar = (g) concurrentHashMap.get(cls.getName());
        if (gVar != null || !z10) {
            return gVar;
        }
        g gVar2 = new g(cls, this);
        g gVar3 = (g) concurrentHashMap.putIfAbsent(cls.getName(), gVar2);
        return gVar3 != null ? gVar3 : gVar2;
    }

    @Override // io.protostuff.runtime.n0
    public final void e(Class cls) {
    }

    @Override // io.protostuff.runtime.n0
    public final Class g(io.protostuff.b bVar) {
        return s(bVar.q());
    }

    @Override // io.protostuff.runtime.n0
    public final io.protostuff.e h(io.protostuff.b bVar) throws ProtobufException {
        String strQ = bVar.q();
        ConcurrentHashMap concurrentHashMap = this.V;
        io.protostuff.e eVar = (io.protostuff.e) concurrentHashMap.get(strQ);
        if (eVar != null) {
            return eVar;
        }
        if (strQ.indexOf(46) == -1 && CollectionSchema$MessageFactories.accept(strQ)) {
            return CollectionSchema$MessageFactories.valueOf(strQ);
        }
        h hVar = new h(n1.a(strQ));
        io.protostuff.e eVar2 = (io.protostuff.e) concurrentHashMap.putIfAbsent(strQ, hVar);
        return eVar2 != null ? eVar2 : hVar;
    }

    @Override // io.protostuff.runtime.n0
    public final void i(io.protostuff.b bVar) throws ProtobufException {
        String strQ = bVar.q();
        if (this.X.get(strQ) != null) {
            throw new ClassCastException();
        }
        final String strU = dc.a.u("delegate: ", strQ, " (Outdated registry)");
        throw new RuntimeException(strU) { // from class: io.protostuff.runtime.IdStrategy$UnknownTypeException
            private static final long serialVersionUID = 1;
        };
    }

    @Override // io.protostuff.runtime.n0
    public final n j(io.protostuff.b bVar) throws ProtobufException {
        String strQ = bVar.q();
        ConcurrentHashMap concurrentHashMap = this.U;
        n nVar = (n) concurrentHashMap.get(strQ);
        if (nVar != null) {
            return nVar;
        }
        Class clsA = n1.a(strQ);
        Field field = n.f10094j;
        n mVar = (this.f10103a & 1) == 0 ? new m(clsA, this) : new l(clsA, this);
        n nVar2 = (n) concurrentHashMap.putIfAbsent(clsA.getName(), mVar);
        return nVar2 != null ? nVar2 : mVar;
    }

    @Override // io.protostuff.runtime.n0
    public final io.protostuff.l k(io.protostuff.b bVar) throws ProtobufException {
        String strQ = bVar.q();
        ConcurrentHashMap concurrentHashMap = this.W;
        io.protostuff.l lVar = (io.protostuff.l) concurrentHashMap.get(strQ);
        if (lVar != null) {
            return lVar;
        }
        if (strQ.indexOf(46) == -1 && MapSchema$MessageFactories.accept(strQ)) {
            return MapSchema$MessageFactories.valueOf(strQ);
        }
        i iVar = new i(n1.a(strQ));
        io.protostuff.l lVar2 = (io.protostuff.l) concurrentHashMap.putIfAbsent(strQ, iVar);
        return lVar2 != null ? lVar2 : iVar;
    }

    @Override // io.protostuff.runtime.n0
    public final g l(io.protostuff.b bVar) throws ProtostuffException {
        g gVar;
        String strQ = bVar.q();
        boolean z10 = (this.f10103a & 2) != 0;
        ConcurrentHashMap concurrentHashMap = this.T;
        g gVar2 = (g) concurrentHashMap.get(strQ);
        if (gVar2 != null) {
            gVar = gVar2;
        } else if (z10) {
            Class clsA = n1.a(strQ);
            gVar2 = new g(clsA, this);
            g gVar3 = (g) concurrentHashMap.putIfAbsent(clsA.getName(), gVar2);
            if (gVar3 != null) {
                gVar2 = gVar3;
            }
            gVar = gVar2;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            return gVar;
        }
        throw new ProtostuffException("polymorphic pojo not registered: ".concat(strQ));
    }

    @Override // io.protostuff.runtime.n0
    public final g m(io.protostuff.p pVar, int i9, Class cls, boolean z10) {
        g gVarD = d(cls, false);
        if (gVarD == null || z10) {
            return null;
        }
        pVar.j(i9, cls.getName());
        return gVarD;
    }

    @Override // io.protostuff.runtime.n0
    public final void n(io.protostuff.p pVar, Class cls, boolean z10) {
        pVar.j(z10 ? 20 : 18, cls.getName());
    }

    @Override // io.protostuff.runtime.n0
    public final void o(io.protostuff.p pVar, Class cls) {
        if (((io.protostuff.e) this.V.get(cls.getName())) == null && cls.getName().startsWith("java.util") && CollectionSchema$MessageFactories.accept(cls.getSimpleName())) {
            pVar.j(25, cls.getSimpleName());
        } else {
            pVar.j(25, cls.getName());
        }
    }

    @Override // io.protostuff.runtime.n0
    public final void p(io.protostuff.p pVar, int i9, Class cls) {
        pVar.j(i9, cls.getName());
    }

    @Override // io.protostuff.runtime.n0
    public final void q(io.protostuff.p pVar, Class cls) {
        if (((io.protostuff.l) this.W.get(cls)) == null && cls.getName().startsWith("java.util") && MapSchema$MessageFactories.accept(cls.getSimpleName())) {
            pVar.j(26, cls.getSimpleName());
        } else {
            pVar.j(26, cls.getName());
        }
    }

    @Override // io.protostuff.runtime.n0
    public final g r(io.protostuff.p pVar, int i9, Class cls) {
        pVar.j(i9, cls.getName());
        return d(cls, true);
    }
}

package c7;

import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.w0;
import io.protostuff.ProtostuffException;
import io.protostuff.q;
import io.protostuff.runtime.n0;
import java.io.IOException;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements g8.e, q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2749b;

    public /* synthetic */ g(Object obj, int i9) {
        this.f2748a = i9;
        this.f2749b = obj;
    }

    @Override // io.protostuff.q
    public void a(Object obj) {
    }

    @Override // io.protostuff.q
    public Class b() {
        return Object.class;
    }

    @Override // io.protostuff.q
    public void d(io.protostuff.b bVar, Object obj) throws ProtostuffException {
        if (bVar.i() != 127) {
            throw new ProtostuffException("order not preserved.");
        }
        j(bVar, ((n0) this.f2749b).l(bVar).a(), obj);
    }

    @Override // g8.e
    public List e() {
        return (List) this.f2749b;
    }

    @Override // io.protostuff.q
    public void f(io.protostuff.p pVar, Object obj) {
        ((n0) this.f2749b).r(pVar, 127, obj.getClass()).a().f(pVar, obj);
    }

    @Override // g8.e
    public boolean g() {
        List list = (List) this.f2749b;
        if (list.isEmpty()) {
            return true;
        }
        return list.size() == 1 && ((m8.b) list.get(0)).c();
    }

    public Object h(String str, AttributeSet attributeSet) {
        try {
            return m(str, attributeSet);
        } catch (InflateException e3) {
            throw e3;
        } catch (Exception e10) {
            throw new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str, e10);
        }
    }

    public abstract Object i(w0 w0Var);

    public abstract void j(io.protostuff.b bVar, q qVar, Object obj);

    public abstract Object k(Object obj);

    public Object l(XmlResourceParser xmlResourceParser) {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        do {
            try {
                next = xmlResourceParser.next();
                if (next == 2) {
                    break;
                }
            } catch (IOException e3) {
                throw new InflateException(xmlResourceParser.getPositionDescription() + ": " + e3.getMessage(), e3);
            } catch (XmlPullParserException e10) {
                throw new InflateException(e10.getMessage(), e10);
            }
        } while (next != 1);
        if (next == 2) {
            Object objH = h(xmlResourceParser.getName(), attributeSetAsAttributeSet);
            o(xmlResourceParser, objH, attributeSetAsAttributeSet);
            return objH;
        }
        throw new InflateException(xmlResourceParser.getPositionDescription() + ": No start tag found!");
    }

    public abstract Object m(String str, AttributeSet attributeSet);

    public abstract w0 n(ByteString byteString);

    @Override // io.protostuff.q
    public Object newMessage() {
        throw new UnsupportedOperationException();
    }

    public void o(XmlResourceParser xmlResourceParser, Object obj, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int next;
        int depth = xmlResourceParser.getDepth();
        do {
            next = xmlResourceParser.next();
            if ((next == 3 && xmlResourceParser.getDepth() <= depth) || next == 1) {
                return;
            }
        } while (next != 2);
        Object objH = h(xmlResourceParser.getName(), attributeSet);
        if (obj != null) {
            throw new ClassCastException();
        }
        if (objH != null) {
            throw new ClassCastException();
        }
        throw new IllegalArgumentException("Cannot add child item to null");
    }

    public abstract void p(Object obj, Object obj2);

    public abstract void q(w0 w0Var);

    public void r(Type... typeArr) {
        for (Type type : typeArr) {
            if (type != null) {
                HashSet hashSet = (HashSet) this.f2749b;
                if (hashSet.add(type)) {
                    try {
                        if (type instanceof TypeVariable) {
                            v((TypeVariable) type);
                        } else if (type instanceof WildcardType) {
                            w((WildcardType) type);
                        } else if (type instanceof ParameterizedType) {
                            u((ParameterizedType) type);
                        } else if (type instanceof Class) {
                            s((Class) type);
                        } else {
                            if (!(type instanceof GenericArrayType)) {
                                throw new AssertionError("Unknown type: " + type);
                            }
                            t((GenericArrayType) type);
                        }
                    } catch (Throwable th) {
                        hashSet.remove(type);
                        throw th;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public void s(Class cls) {
    }

    public void t(GenericArrayType genericArrayType) {
    }

    public String toString() {
        switch (this.f2748a) {
            case 3:
                StringBuilder sb2 = new StringBuilder();
                List list = (List) this.f2749b;
                if (!list.isEmpty()) {
                    sb2.append("values=");
                    sb2.append(Arrays.toString(list.toArray()));
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public void u(ParameterizedType parameterizedType) {
    }

    public abstract void v(TypeVariable typeVariable);

    public abstract void w(WildcardType wildcardType);

    public g(n0 n0Var) {
        this.f2748a = 5;
        new io.protostuff.j(this, this);
        this.f2749b = n0Var;
    }

    public g() {
        this.f2748a = 2;
        this.f2749b = new HashSet();
    }
}

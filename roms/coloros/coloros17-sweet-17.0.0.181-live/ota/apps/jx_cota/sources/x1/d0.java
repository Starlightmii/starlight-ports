package x1;

import java.io.File;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Currency;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements f0, w1.r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f10262c = null;
    public static boolean d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f10261b = new d0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f10260a = "true".equals(b2.g.e("fastjson.deserializer.fileRelativePathSupport"));

    public static void e(x xVar, n0 n0Var, Iterator it) {
        n0Var.write(91);
        int i7 = 0;
        while (it.hasNext()) {
            if (i7 != 0) {
                n0Var.write(44);
            }
            xVar.m(it.next());
            i7++;
        }
        n0Var.write(93);
    }

    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) {
        String string;
        n0 n0Var = xVar.j;
        if (obj == null) {
            n0Var.N();
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls == SimpleDateFormat.class) {
            string = ((SimpleDateFormat) obj).toPattern();
            if (n0Var.o(o0.WriteClassName) && obj.getClass() != type) {
                n0Var.write(123);
                n0Var.F(s1.a.f8770c);
                xVar.n(obj.getClass().getName());
                n0Var.H(',', "val", string);
                n0Var.write(125);
                return;
            }
        } else if (cls == Class.class) {
            string = ((Class) obj).getName();
        } else {
            if (cls == InetSocketAddress.class) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) obj;
                InetAddress address = inetSocketAddress.getAddress();
                n0Var.write(123);
                if (address != null) {
                    n0Var.F("address");
                    xVar.m(address);
                    n0Var.write(44);
                }
                n0Var.F("port");
                n0Var.L(inetSocketAddress.getPort());
                n0Var.write(125);
                return;
            }
            if (obj instanceof File) {
                string = ((File) obj).getPath();
            } else if (obj instanceof InetAddress) {
                string = ((InetAddress) obj).getHostAddress();
            } else if (obj instanceof TimeZone) {
                string = ((TimeZone) obj).getID();
            } else if (obj instanceof Currency) {
                string = ((Currency) obj).getCurrencyCode();
            } else {
                if (obj instanceof s1.j0) {
                    s1.a aVar = (s1.a) ((s1.j0) obj);
                    n0 n0Var2 = new n0();
                    try {
                        try {
                            new x(n0Var2).m(aVar);
                            n0Var.b(n0Var2.toString());
                            n0Var2.close();
                            return;
                        } catch (IOException e10) {
                            throw new s1.d(e10.getMessage(), e10);
                        }
                    } catch (Throwable th) {
                        n0Var2.close();
                        throw th;
                    }
                }
                if (obj instanceof Iterator) {
                    e(xVar, n0Var, (Iterator) obj);
                    return;
                }
                if (obj instanceof Iterable) {
                    e(xVar, n0Var, ((Iterable) obj).iterator());
                    return;
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (key instanceof String) {
                        String str = (String) key;
                        if (value instanceof String) {
                            n0Var.J('{', str, (String) value);
                        } else {
                            n0Var.write(123);
                            n0Var.F(str);
                            xVar.m(value);
                        }
                    } else {
                        n0Var.write(123);
                        xVar.m(key);
                        n0Var.write(58);
                        xVar.m(value);
                    }
                    n0Var.write(125);
                    return;
                }
                if (obj.getClass().getName().equals("net.sf.json.JSONNull")) {
                    n0Var.N();
                    return;
                }
                if (!(obj instanceof Node)) {
                    throw new s1.d("not support class : " + cls);
                }
                Node node = (Node) obj;
                try {
                    Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
                    DOMSource dOMSource = new DOMSource(node);
                    StringWriter stringWriter = new StringWriter();
                    transformerNewTransformer.transform(dOMSource, new StreamResult(stringWriter));
                    string = stringWriter.toString();
                } catch (TransformerException e11) {
                    throw new s1.d("xml node to string error", e11);
                }
            }
        }
        n0Var.Q(string);
    }

    @Override // w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        Object objI;
        String str;
        v1.g gVar = bVar.f9718e;
        int i7 = 0;
        if (type != InetSocketAddress.class) {
            if (bVar.j == 2) {
                bVar.j = 0;
                bVar.b(16);
                if (gVar.f9751a != 4) {
                    throw new s1.d("syntax error");
                }
                if (!"val".equals(gVar.s0())) {
                    throw new s1.d("syntax error");
                }
                gVar.P();
                bVar.b(17);
                objI = bVar.I(null);
                bVar.b(13);
            } else {
                objI = bVar.I(null);
            }
            if (objI == null) {
                str = null;
            } else {
                if (!(objI instanceof String)) {
                    if (!(objI instanceof s1.e)) {
                        throw new s1.d("expect string");
                    }
                    s1.e eVar = (s1.e) objI;
                    if (type == Currency.class) {
                        String strN = eVar.n("currency");
                        if (strN != null) {
                            return Currency.getInstance(strN);
                        }
                        String strN2 = eVar.n("currencyCode");
                        if (strN2 != null) {
                            return Currency.getInstance(strN2);
                        }
                    }
                    return type == Map.Entry.class ? eVar.f8783i.entrySet().iterator().next() : b2.q.d(eVar, type, v1.l.f9776p);
                }
                str = (String) objI;
            }
            if (str == null || str.length() == 0) {
                return null;
            }
            if (type == UUID.class) {
                return UUID.fromString(str);
            }
            if (type == URI.class) {
                return URI.create(str);
            }
            if (type == URL.class) {
                try {
                    return new URL(str);
                } catch (MalformedURLException e10) {
                    throw new s1.d("create url error", e10);
                }
            }
            if (type == Pattern.class) {
                return Pattern.compile(str);
            }
            if (type == Locale.class) {
                return b2.q.e0(str);
            }
            if (type == SimpleDateFormat.class) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, gVar.f9760l);
                simpleDateFormat.setTimeZone(gVar.f9759k);
                return simpleDateFormat;
            }
            if (type == InetAddress.class || type == Inet4Address.class || type == Inet6Address.class) {
                try {
                    return InetAddress.getByName(str);
                } catch (UnknownHostException e11) {
                    throw new s1.d("deserialize inet adress error", e11);
                }
            }
            if (type == File.class) {
                if (str.indexOf("..") < 0 || f10260a) {
                    return new File(str);
                }
                throw new s1.d("file relative path not support.");
            }
            if (type == TimeZone.class) {
                return TimeZone.getTimeZone(str);
            }
            if (type instanceof ParameterizedType) {
                type = ((ParameterizedType) type).getRawType();
            }
            if (type == Class.class) {
                bVar.f9716b.getClass();
                return b2.q.Y(str);
            }
            if (type == Charset.class) {
                return Charset.forName(str);
            }
            if (type == Currency.class) {
                return Currency.getInstance(str);
            }
            if (type == s1.g0.class) {
                return new s1.g0(str);
            }
            if (!(type instanceof Class)) {
                throw new s1.d("MiscCodec not support " + type.toString());
            }
            String name = ((Class) type).getName();
            if (name.equals("java.nio.file.Path")) {
                try {
                    if (f10262c == null && !d) {
                        f10262c = b2.q.Y("java.nio.file.Paths").getMethod("get", String.class, String[].class);
                    }
                    Method method = f10262c;
                    if (method != null) {
                        return method.invoke(null, str, new String[0]);
                    }
                    throw new s1.d("Path deserialize erorr");
                } catch (IllegalAccessException e12) {
                    throw new s1.d("Path deserialize erorr", e12);
                } catch (NoSuchMethodException unused) {
                    d = true;
                } catch (InvocationTargetException e13) {
                    throw new s1.d("Path deserialize erorr", e13);
                }
            }
            throw new s1.d("MiscCodec not support ".concat(name));
        }
        if (gVar.f9751a == 8) {
            gVar.P();
            return null;
        }
        bVar.b(12);
        InetAddress inetAddress = null;
        while (true) {
            String strS0 = gVar.s0();
            gVar.Q(17);
            if (strS0.equals("address")) {
                bVar.b(17);
                inetAddress = (InetAddress) bVar.M(null, InetAddress.class);
            } else if (strS0.equals("port")) {
                bVar.b(17);
                if (gVar.f9751a != 2) {
                    throw new s1.d("port is not int");
                }
                int iG = gVar.G();
                gVar.P();
                i7 = iG;
            } else {
                bVar.b(17);
                bVar.I(null);
            }
            if (gVar.f9751a != 16) {
                bVar.b(13);
                return new InetSocketAddress(inetAddress, i7);
            }
            gVar.P();
        }
    }

    @Override // w1.r
    public final int d() {
        return 4;
    }
}

package x1;

import java.awt.Color;
import java.awt.Font;
import java.awt.Point;
import java.awt.Rectangle;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f0, w1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f10274a = new h();

    public static Color e(v1.b bVar) {
        v1.g gVar = bVar.f9718e;
        int i7 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = gVar.f9751a;
            if (i13 == 13) {
                gVar.P();
                return new Color(i7, i10, i11, i12);
            }
            if (i13 != 4) {
                throw new s1.d("syntax error");
            }
            String strS0 = gVar.s0();
            gVar.R();
            if (gVar.f9751a != 2) {
                throw new s1.d("syntax error");
            }
            int iG = gVar.G();
            gVar.P();
            if (strS0.equalsIgnoreCase("r")) {
                i7 = iG;
            } else if (strS0.equalsIgnoreCase("g")) {
                i10 = iG;
            } else if (strS0.equalsIgnoreCase("b")) {
                i11 = iG;
            } else {
                if (!strS0.equalsIgnoreCase("alpha")) {
                    throw new s1.d("syntax error, ".concat(strS0));
                }
                i12 = iG;
            }
            if (gVar.f9751a == 16) {
                gVar.Q(4);
            }
        }
    }

    public static Font f(v1.b bVar) {
        v1.g gVar = bVar.f9718e;
        int iG = 0;
        String strS0 = null;
        int iG2 = 0;
        while (true) {
            int i7 = gVar.f9751a;
            if (i7 == 13) {
                gVar.P();
                return new Font(strS0, iG, iG2);
            }
            if (i7 != 4) {
                throw new s1.d("syntax error");
            }
            String strS1 = gVar.s0();
            gVar.R();
            if (strS1.equalsIgnoreCase("name")) {
                if (gVar.f9751a != 4) {
                    throw new s1.d("syntax error");
                }
                strS0 = gVar.s0();
                gVar.P();
            } else if (strS1.equalsIgnoreCase("style")) {
                if (gVar.f9751a != 2) {
                    throw new s1.d("syntax error");
                }
                iG = gVar.G();
                gVar.P();
            } else {
                if (!strS1.equalsIgnoreCase("size")) {
                    throw new s1.d("syntax error, ".concat(strS1));
                }
                if (gVar.f9751a != 2) {
                    throw new s1.d("syntax error");
                }
                iG2 = gVar.G();
                gVar.P();
            }
            if (gVar.f9751a == 16) {
                gVar.Q(4);
            }
        }
    }

    public static Point g(v1.b bVar, Object obj) {
        int iD;
        v1.g gVar = bVar.f9718e;
        int i7 = 0;
        int i10 = 0;
        while (true) {
            int i11 = gVar.f9751a;
            if (i11 == 13) {
                gVar.P();
                return new Point(i7, i10);
            }
            if (i11 != 4) {
                throw new s1.d("syntax error");
            }
            String strS0 = gVar.s0();
            boolean zEquals = s1.a.f8770c.equals(strS0);
            v1.g gVar2 = bVar.f9718e;
            if (zEquals) {
                gVar2.R();
                if (gVar2.f9751a != 4) {
                    throw new s1.d("type not match error");
                }
                if (!"java.awt.Point".equals(gVar2.s0())) {
                    throw new s1.d("type not match error");
                }
                gVar2.P();
                if (gVar2.f9751a == 16) {
                    gVar2.P();
                }
            } else {
                if ("$ref".equals(strS0)) {
                    gVar2.R();
                    String strS1 = gVar2.s0();
                    bVar.S(bVar.f9719f, obj);
                    bVar.j(new v1.a(bVar.f9719f, strS1));
                    bVar.Q();
                    bVar.j = 1;
                    gVar2.Q(13);
                    bVar.b(13);
                    return null;
                }
                gVar.R();
                int i12 = gVar.f9751a;
                if (i12 == 2) {
                    iD = gVar.G();
                    gVar.P();
                } else {
                    if (i12 != 3) {
                        throw new s1.d("syntax error : ".concat(v1.h.h(gVar.f9751a)));
                    }
                    iD = (int) gVar.D();
                    gVar.P();
                }
                if (strS0.equalsIgnoreCase("x")) {
                    i7 = iD;
                } else {
                    if (!strS0.equalsIgnoreCase("y")) {
                        throw new s1.d("syntax error, ".concat(strS0));
                    }
                    i10 = iD;
                }
                if (gVar.f9751a == 16) {
                    gVar.Q(4);
                }
            }
        }
    }

    public static Rectangle h(v1.b bVar) {
        int iD;
        v1.g gVar = bVar.f9718e;
        int i7 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = gVar.f9751a;
            if (i13 == 13) {
                gVar.P();
                return new Rectangle(i7, i10, i11, i12);
            }
            if (i13 != 4) {
                throw new s1.d("syntax error");
            }
            String strS0 = gVar.s0();
            gVar.R();
            int i14 = gVar.f9751a;
            if (i14 == 2) {
                iD = gVar.G();
                gVar.P();
            } else {
                if (i14 != 3) {
                    throw new s1.d("syntax error");
                }
                iD = (int) gVar.D();
                gVar.P();
            }
            if (strS0.equalsIgnoreCase("x")) {
                i7 = iD;
            } else if (strS0.equalsIgnoreCase("y")) {
                i10 = iD;
            } else if (strS0.equalsIgnoreCase("width")) {
                i11 = iD;
            } else {
                if (!strS0.equalsIgnoreCase("height")) {
                    throw new s1.d("syntax error, ".concat(strS0));
                }
                i12 = iD;
            }
            if (gVar.f9751a == 16) {
                gVar.Q(4);
            }
        }
    }

    public static boolean i(Class cls) {
        return cls == Point.class || cls == Rectangle.class || cls == Font.class || cls == Color.class;
    }

    public static char j(n0 n0Var, Class cls) {
        if (!n0Var.o(o0.WriteClassName)) {
            return '{';
        }
        n0Var.write(123);
        n0Var.F(s1.a.f8770c);
        n0Var.Q(cls.getName());
        return ',';
    }

    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) {
        n0 n0Var = xVar.j;
        if (obj == null) {
            n0Var.N();
            return;
        }
        if (obj instanceof Point) {
            Point point = (Point) obj;
            n0Var.I("x", point.x, j(n0Var, Point.class));
            n0Var.I("y", point.y, ',');
        } else if (obj instanceof Font) {
            Font font = (Font) obj;
            n0Var.H(j(n0Var, Font.class), "name", font.getName());
            n0Var.I("style", font.getStyle(), ',');
            n0Var.I("size", font.getSize(), ',');
        } else if (obj instanceof Rectangle) {
            Rectangle rectangle = (Rectangle) obj;
            n0Var.I("x", rectangle.x, j(n0Var, Rectangle.class));
            n0Var.I("y", rectangle.y, ',');
            n0Var.I("width", rectangle.width, ',');
            n0Var.I("height", rectangle.height, ',');
        } else {
            if (!(obj instanceof Color)) {
                throw new s1.d("not support awt class : ".concat(obj.getClass().getName()));
            }
            Color color = (Color) obj;
            n0Var.I("r", color.getRed(), j(n0Var, Color.class));
            n0Var.I("g", color.getGreen(), ',');
            n0Var.I("b", color.getBlue(), ',');
            if (color.getAlpha() > 0) {
                n0Var.I("alpha", color.getAlpha(), ',');
            }
        }
        n0Var.write(125);
    }

    @Override // w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        Point pointF;
        v1.g gVar = bVar.f9718e;
        int i7 = gVar.f9751a;
        if (i7 == 8) {
            gVar.Q(16);
            return null;
        }
        if (i7 != 12 && i7 != 16) {
            throw new s1.d("syntax error");
        }
        gVar.P();
        if (type == Point.class) {
            pointF = g(bVar, obj);
        } else if (type == Rectangle.class) {
            pointF = h(bVar);
        } else if (type == Color.class) {
            pointF = e(bVar);
        } else {
            if (type != Font.class) {
                throw new s1.d("not support awt class : " + type);
            }
            pointF = f(bVar);
        }
        v1.i iVar = bVar.f9719f;
        bVar.S(pointF, obj);
        bVar.U(iVar);
        return pointF;
    }

    @Override // w1.r
    public final int d() {
        return 12;
    }
}

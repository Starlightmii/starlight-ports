package com.oplus.systemui.plugins.seedling.statemachine;

import com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0751b;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.r;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.B;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0828b;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0830d;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0834h;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0835i;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0837k;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0838l;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0842p;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0843q;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.D;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.E;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.FluidEvents$InstantCardModel;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.H;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.I;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0839m;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.J;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.L;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.M;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.N;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.s;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.y;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.z;
import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function {
    public final /* synthetic */ int a;

    public /* synthetic */ d(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0140  */
    /* JADX WARN: Code duplicated, block: B:104:0x0152  */
    /* JADX WARN: Code duplicated, block: B:106:0x0157  */
    /* JADX WARN: Code duplicated, block: B:126:0x0191  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:135:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:139:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:145:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:149:0x01de  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:159:0x0200  */
    /* JADX WARN: Code duplicated, block: B:163:0x020c  */
    /* JADX WARN: Code duplicated, block: B:167:0x0218  */
    /* JADX WARN: Code duplicated, block: B:169:0x021c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0227  */
    /* JADX WARN: Code duplicated, block: B:204:0x0298  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:218:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:260:0x036e  */
    /* JADX WARN: Code duplicated, block: B:272:0x039f  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:82:0x0103  */
    /* JADX WARN: Code duplicated, block: B:84:0x0107  */
    /* JADX WARN: Code duplicated, block: B:86:0x0112  */
    /* JADX WARN: Code duplicated, block: B:88:0x0118  */
    /* JADX WARN: Code duplicated, block: B:90:0x011c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0127  */
    /* JADX WARN: Code duplicated, block: B:94:0x012d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0131  */
    /* JADX WARN: Code duplicated, block: B:98:0x013c  */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        InterfaceC0831e interfaceC0831e;
        InterfaceC0831e interfaceC0831e2;
        InterfaceC0831e interfaceC0831e3;
        o oVar;
        boolean z6;
        q qVar;
        q qVar2;
        InterfaceC0839m interfaceC0839m;
        InterfaceC0839m interfaceC0839m2;
        r arg = (r) obj;
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(arg, "arg");
                C0822a c0822a = arg.b;
                if (!(c0822a instanceof N) || ((N) c0822a).e.e()) {
                    z = false;
                } else {
                    N n = (N) arg.b;
                    if (n.e.d() > 0 || n.e.a() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                Intrinsics.checkNotNullParameter(arg, "arg");
                C0822a c0822a2 = arg.b;
                if ((c0822a2 instanceof B) && ((B) c0822a2).e.a() == 0) {
                    C c = ((B) arg.b).e;
                    if (c.b()) {
                        Enum enumW = c.w();
                        FluidEvents$InstantCardModel fluidEvents$InstantCardModel = FluidEvents$InstantCardModel.b;
                        if (enumW != fluidEvents$InstantCardModel || (c.w() == fluidEvents$InstantCardModel && !c.n())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 2:
                Intrinsics.checkNotNullParameter(arg, "arg");
                C0822a c0822a3 = arg.b;
                return Boolean.valueOf((c0822a3 instanceof C0838l) && ((C0838l) c0822a3).e.u() == 0 && ((C0838l) arg.b).e.o() == 0);
            case 3:
                Intrinsics.checkNotNullParameter(arg, "arg");
                C0822a c0822a4 = arg.b;
                if ((c0822a4 instanceof z) && ((z) c0822a4).e.v() == 0) {
                    if (!com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                        if (!com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                            C c2 = ((z) arg.b).e;
                            if (c2.r() || c2.a() != 0) {
                            }
                        }
                        z3 = false;
                    }
                    z3 = true;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case 4:
                Intrinsics.checkNotNullParameter(arg, "arg");
                C0822a c0822a5 = arg.b;
                if (!(c0822a5 instanceof C0838l) || ((C0838l) c0822a5).e.c() <= 0) {
                    z4 = false;
                } else {
                    InterfaceC0839m interfaceC0839m3 = ((C0838l) arg.b).e;
                    if ((interfaceC0839m3.d() > 0 || interfaceC0839m3.e()) && !com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
                return Boolean.valueOf(z4);
            case 5:
                Intrinsics.checkNotNullParameter(arg, "arg");
                C0822a c0822a6 = arg.b;
                if (!(c0822a6 instanceof z) || ((z) c0822a6).e.a() <= 0) {
                    z5 = false;
                } else {
                    C c3 = ((z) arg.b).e;
                    if (c3.v() != 0 || c3.r() || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                }
                return Boolean.valueOf(z5);
            case 6:
                Intrinsics.checkNotNullParameter(arg, "it");
                return Boolean.FALSE;
            case 7:
                Intrinsics.checkNotNullParameter(arg, "arg");
                C0822a c0822a7 = arg.b;
                boolean z7 = c0822a7 instanceof C0829c;
                boolean z8 = true;
                if (z7) {
                    o oVar2 = ((C0829c) c0822a7).e;
                    if ((oVar2.a() <= 1 || !oVar2.a) && (oVar2.a() <= 0 || oVar2.a || oVar2.b)) {
                        oVar2.a();
                        if (z7) {
                            oVar = ((C0829c) c0822a7).e;
                            if (oVar.a() >= 1 || !oVar.a) {
                                if (c0822a7 instanceof C0832f) {
                                    interfaceC0831e3 = ((C0832f) c0822a7).e;
                                    if (interfaceC0831e3.a() > 0 || interfaceC0831e3.f()) {
                                        if (c0822a7 instanceof C0834h) {
                                            interfaceC0831e2 = ((C0834h) c0822a7).e;
                                            if ((interfaceC0831e2.a() > 0 || interfaceC0831e2.g() || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) && (interfaceC0831e2.a() <= 0 || !com.oplus.systemui.plugins.seedling.statemachine.event.b.b())) {
                                                if (!(c0822a7 instanceof C0833g) && (!(c0822a7 instanceof M) || ((M) c0822a7).e.a() <= 0)) {
                                                    if (c0822a7 instanceof C0830d) {
                                                        interfaceC0831e = ((C0830d) c0822a7).e;
                                                        if ((interfaceC0831e.a() > 0 || interfaceC0831e.g() || com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) && (interfaceC0831e.a() <= 0 || !com.oplus.systemui.plugins.seedling.statemachine.event.b.b())) {
                                                            if (((c0822a7 instanceof L) || ((L) c0822a7).e.a() <= 0) && !(c0822a7 instanceof C0835i) && ((!(c0822a7 instanceof C0828b) || ((C0828b) c0822a7).e.a() <= 0) && ((!AbstractC0751b.a() || !(c0822a7 instanceof y)) && (!AbstractC0751b.a() || !(c0822a7 instanceof N) || ((N) c0822a7).e.a.u())))) {
                                                            }
                                                        }
                                                    } else {
                                                        z8 = c0822a7 instanceof L ? false : false;
                                                    }
                                                }
                                            }
                                        } else if (!(c0822a7 instanceof C0833g)) {
                                            if (c0822a7 instanceof C0830d) {
                                                interfaceC0831e = ((C0830d) c0822a7).e;
                                                if (interfaceC0831e.a() > 0) {
                                                    if (c0822a7 instanceof L) {
                                                    }
                                                } else if (c0822a7 instanceof L) {
                                                }
                                            } else if (c0822a7 instanceof L) {
                                            }
                                        }
                                    }
                                } else if (c0822a7 instanceof C0834h) {
                                    interfaceC0831e2 = ((C0834h) c0822a7).e;
                                    if (interfaceC0831e2.a() > 0) {
                                        if (!(c0822a7 instanceof C0833g)) {
                                            if (c0822a7 instanceof C0830d) {
                                                interfaceC0831e = ((C0830d) c0822a7).e;
                                                if (interfaceC0831e.a() > 0) {
                                                    if (c0822a7 instanceof L) {
                                                    }
                                                } else if (c0822a7 instanceof L) {
                                                }
                                            } else if (c0822a7 instanceof L) {
                                            }
                                        }
                                    } else if (!(c0822a7 instanceof C0833g)) {
                                        if (c0822a7 instanceof C0830d) {
                                            interfaceC0831e = ((C0830d) c0822a7).e;
                                            if (interfaceC0831e.a() > 0) {
                                                if (c0822a7 instanceof L) {
                                                }
                                            } else if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    }
                                } else if (!(c0822a7 instanceof C0833g)) {
                                    if (c0822a7 instanceof C0830d) {
                                        interfaceC0831e = ((C0830d) c0822a7).e;
                                        if (interfaceC0831e.a() > 0) {
                                            if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                }
                            }
                        } else if (c0822a7 instanceof C0832f) {
                            interfaceC0831e3 = ((C0832f) c0822a7).e;
                            if (interfaceC0831e3.a() > 0) {
                                if (c0822a7 instanceof C0834h) {
                                    interfaceC0831e2 = ((C0834h) c0822a7).e;
                                    if (interfaceC0831e2.a() > 0) {
                                        if (!(c0822a7 instanceof C0833g)) {
                                            if (c0822a7 instanceof C0830d) {
                                                interfaceC0831e = ((C0830d) c0822a7).e;
                                                if (interfaceC0831e.a() > 0) {
                                                    if (c0822a7 instanceof L) {
                                                    }
                                                } else if (c0822a7 instanceof L) {
                                                }
                                            } else if (c0822a7 instanceof L) {
                                            }
                                        }
                                    } else if (!(c0822a7 instanceof C0833g)) {
                                        if (c0822a7 instanceof C0830d) {
                                            interfaceC0831e = ((C0830d) c0822a7).e;
                                            if (interfaceC0831e.a() > 0) {
                                                if (c0822a7 instanceof L) {
                                                }
                                            } else if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    }
                                } else if (!(c0822a7 instanceof C0833g)) {
                                    if (c0822a7 instanceof C0830d) {
                                        interfaceC0831e = ((C0830d) c0822a7).e;
                                        if (interfaceC0831e.a() > 0) {
                                            if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                }
                            } else if (c0822a7 instanceof C0834h) {
                                interfaceC0831e2 = ((C0834h) c0822a7).e;
                                if (interfaceC0831e2.a() > 0) {
                                    if (!(c0822a7 instanceof C0833g)) {
                                        if (c0822a7 instanceof C0830d) {
                                            interfaceC0831e = ((C0830d) c0822a7).e;
                                            if (interfaceC0831e.a() > 0) {
                                                if (c0822a7 instanceof L) {
                                                }
                                            } else if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    }
                                } else if (!(c0822a7 instanceof C0833g)) {
                                    if (c0822a7 instanceof C0830d) {
                                        interfaceC0831e = ((C0830d) c0822a7).e;
                                        if (interfaceC0831e.a() > 0) {
                                            if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                }
                            } else if (!(c0822a7 instanceof C0833g)) {
                                if (c0822a7 instanceof C0830d) {
                                    interfaceC0831e = ((C0830d) c0822a7).e;
                                    if (interfaceC0831e.a() > 0) {
                                        if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            }
                        } else if (c0822a7 instanceof C0834h) {
                            interfaceC0831e2 = ((C0834h) c0822a7).e;
                            if (interfaceC0831e2.a() > 0) {
                                if (!(c0822a7 instanceof C0833g)) {
                                    if (c0822a7 instanceof C0830d) {
                                        interfaceC0831e = ((C0830d) c0822a7).e;
                                        if (interfaceC0831e.a() > 0) {
                                            if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                }
                            } else if (!(c0822a7 instanceof C0833g)) {
                                if (c0822a7 instanceof C0830d) {
                                    interfaceC0831e = ((C0830d) c0822a7).e;
                                    if (interfaceC0831e.a() > 0) {
                                        if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            }
                        } else if (!(c0822a7 instanceof C0833g)) {
                            if (c0822a7 instanceof C0830d) {
                                interfaceC0831e = ((C0830d) c0822a7).e;
                                if (interfaceC0831e.a() > 0) {
                                    if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            } else if (c0822a7 instanceof L) {
                            }
                        }
                    }
                } else if (z7) {
                    oVar = ((C0829c) c0822a7).e;
                    if (oVar.a() >= 1) {
                        if (c0822a7 instanceof C0832f) {
                            interfaceC0831e3 = ((C0832f) c0822a7).e;
                            if (interfaceC0831e3.a() > 0) {
                                if (c0822a7 instanceof C0834h) {
                                    interfaceC0831e2 = ((C0834h) c0822a7).e;
                                    if (interfaceC0831e2.a() > 0) {
                                        if (!(c0822a7 instanceof C0833g)) {
                                            if (c0822a7 instanceof C0830d) {
                                                interfaceC0831e = ((C0830d) c0822a7).e;
                                                if (interfaceC0831e.a() > 0) {
                                                    if (c0822a7 instanceof L) {
                                                    }
                                                } else if (c0822a7 instanceof L) {
                                                }
                                            } else if (c0822a7 instanceof L) {
                                            }
                                        }
                                    } else if (!(c0822a7 instanceof C0833g)) {
                                        if (c0822a7 instanceof C0830d) {
                                            interfaceC0831e = ((C0830d) c0822a7).e;
                                            if (interfaceC0831e.a() > 0) {
                                                if (c0822a7 instanceof L) {
                                                }
                                            } else if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    }
                                } else if (!(c0822a7 instanceof C0833g)) {
                                    if (c0822a7 instanceof C0830d) {
                                        interfaceC0831e = ((C0830d) c0822a7).e;
                                        if (interfaceC0831e.a() > 0) {
                                            if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                }
                            } else if (c0822a7 instanceof C0834h) {
                                interfaceC0831e2 = ((C0834h) c0822a7).e;
                                if (interfaceC0831e2.a() > 0) {
                                    if (!(c0822a7 instanceof C0833g)) {
                                        if (c0822a7 instanceof C0830d) {
                                            interfaceC0831e = ((C0830d) c0822a7).e;
                                            if (interfaceC0831e.a() > 0) {
                                                if (c0822a7 instanceof L) {
                                                }
                                            } else if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    }
                                } else if (!(c0822a7 instanceof C0833g)) {
                                    if (c0822a7 instanceof C0830d) {
                                        interfaceC0831e = ((C0830d) c0822a7).e;
                                        if (interfaceC0831e.a() > 0) {
                                            if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                }
                            } else if (!(c0822a7 instanceof C0833g)) {
                                if (c0822a7 instanceof C0830d) {
                                    interfaceC0831e = ((C0830d) c0822a7).e;
                                    if (interfaceC0831e.a() > 0) {
                                        if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            }
                        } else if (c0822a7 instanceof C0834h) {
                            interfaceC0831e2 = ((C0834h) c0822a7).e;
                            if (interfaceC0831e2.a() > 0) {
                                if (!(c0822a7 instanceof C0833g)) {
                                    if (c0822a7 instanceof C0830d) {
                                        interfaceC0831e = ((C0830d) c0822a7).e;
                                        if (interfaceC0831e.a() > 0) {
                                            if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                }
                            } else if (!(c0822a7 instanceof C0833g)) {
                                if (c0822a7 instanceof C0830d) {
                                    interfaceC0831e = ((C0830d) c0822a7).e;
                                    if (interfaceC0831e.a() > 0) {
                                        if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            }
                        } else if (!(c0822a7 instanceof C0833g)) {
                            if (c0822a7 instanceof C0830d) {
                                interfaceC0831e = ((C0830d) c0822a7).e;
                                if (interfaceC0831e.a() > 0) {
                                    if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            } else if (c0822a7 instanceof L) {
                            }
                        }
                    } else if (c0822a7 instanceof C0832f) {
                        interfaceC0831e3 = ((C0832f) c0822a7).e;
                        if (interfaceC0831e3.a() > 0) {
                            if (c0822a7 instanceof C0834h) {
                                interfaceC0831e2 = ((C0834h) c0822a7).e;
                                if (interfaceC0831e2.a() > 0) {
                                    if (!(c0822a7 instanceof C0833g)) {
                                        if (c0822a7 instanceof C0830d) {
                                            interfaceC0831e = ((C0830d) c0822a7).e;
                                            if (interfaceC0831e.a() > 0) {
                                                if (c0822a7 instanceof L) {
                                                }
                                            } else if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    }
                                } else if (!(c0822a7 instanceof C0833g)) {
                                    if (c0822a7 instanceof C0830d) {
                                        interfaceC0831e = ((C0830d) c0822a7).e;
                                        if (interfaceC0831e.a() > 0) {
                                            if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                }
                            } else if (!(c0822a7 instanceof C0833g)) {
                                if (c0822a7 instanceof C0830d) {
                                    interfaceC0831e = ((C0830d) c0822a7).e;
                                    if (interfaceC0831e.a() > 0) {
                                        if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            }
                        } else if (c0822a7 instanceof C0834h) {
                            interfaceC0831e2 = ((C0834h) c0822a7).e;
                            if (interfaceC0831e2.a() > 0) {
                                if (!(c0822a7 instanceof C0833g)) {
                                    if (c0822a7 instanceof C0830d) {
                                        interfaceC0831e = ((C0830d) c0822a7).e;
                                        if (interfaceC0831e.a() > 0) {
                                            if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                }
                            } else if (!(c0822a7 instanceof C0833g)) {
                                if (c0822a7 instanceof C0830d) {
                                    interfaceC0831e = ((C0830d) c0822a7).e;
                                    if (interfaceC0831e.a() > 0) {
                                        if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            }
                        } else if (!(c0822a7 instanceof C0833g)) {
                            if (c0822a7 instanceof C0830d) {
                                interfaceC0831e = ((C0830d) c0822a7).e;
                                if (interfaceC0831e.a() > 0) {
                                    if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            } else if (c0822a7 instanceof L) {
                            }
                        }
                    } else if (c0822a7 instanceof C0834h) {
                        interfaceC0831e2 = ((C0834h) c0822a7).e;
                        if (interfaceC0831e2.a() > 0) {
                            if (!(c0822a7 instanceof C0833g)) {
                                if (c0822a7 instanceof C0830d) {
                                    interfaceC0831e = ((C0830d) c0822a7).e;
                                    if (interfaceC0831e.a() > 0) {
                                        if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            }
                        } else if (!(c0822a7 instanceof C0833g)) {
                            if (c0822a7 instanceof C0830d) {
                                interfaceC0831e = ((C0830d) c0822a7).e;
                                if (interfaceC0831e.a() > 0) {
                                    if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            } else if (c0822a7 instanceof L) {
                            }
                        }
                    } else if (!(c0822a7 instanceof C0833g)) {
                        if (c0822a7 instanceof C0830d) {
                            interfaceC0831e = ((C0830d) c0822a7).e;
                            if (interfaceC0831e.a() > 0) {
                                if (c0822a7 instanceof L) {
                                }
                            } else if (c0822a7 instanceof L) {
                            }
                        } else if (c0822a7 instanceof L) {
                        }
                    }
                } else if (c0822a7 instanceof C0832f) {
                    interfaceC0831e3 = ((C0832f) c0822a7).e;
                    if (interfaceC0831e3.a() > 0) {
                        if (c0822a7 instanceof C0834h) {
                            interfaceC0831e2 = ((C0834h) c0822a7).e;
                            if (interfaceC0831e2.a() > 0) {
                                if (!(c0822a7 instanceof C0833g)) {
                                    if (c0822a7 instanceof C0830d) {
                                        interfaceC0831e = ((C0830d) c0822a7).e;
                                        if (interfaceC0831e.a() > 0) {
                                            if (c0822a7 instanceof L) {
                                            }
                                        } else if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                }
                            } else if (!(c0822a7 instanceof C0833g)) {
                                if (c0822a7 instanceof C0830d) {
                                    interfaceC0831e = ((C0830d) c0822a7).e;
                                    if (interfaceC0831e.a() > 0) {
                                        if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            }
                        } else if (!(c0822a7 instanceof C0833g)) {
                            if (c0822a7 instanceof C0830d) {
                                interfaceC0831e = ((C0830d) c0822a7).e;
                                if (interfaceC0831e.a() > 0) {
                                    if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            } else if (c0822a7 instanceof L) {
                            }
                        }
                    } else if (c0822a7 instanceof C0834h) {
                        interfaceC0831e2 = ((C0834h) c0822a7).e;
                        if (interfaceC0831e2.a() > 0) {
                            if (!(c0822a7 instanceof C0833g)) {
                                if (c0822a7 instanceof C0830d) {
                                    interfaceC0831e = ((C0830d) c0822a7).e;
                                    if (interfaceC0831e.a() > 0) {
                                        if (c0822a7 instanceof L) {
                                        }
                                    } else if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            }
                        } else if (!(c0822a7 instanceof C0833g)) {
                            if (c0822a7 instanceof C0830d) {
                                interfaceC0831e = ((C0830d) c0822a7).e;
                                if (interfaceC0831e.a() > 0) {
                                    if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            } else if (c0822a7 instanceof L) {
                            }
                        }
                    } else if (!(c0822a7 instanceof C0833g)) {
                        if (c0822a7 instanceof C0830d) {
                            interfaceC0831e = ((C0830d) c0822a7).e;
                            if (interfaceC0831e.a() > 0) {
                                if (c0822a7 instanceof L) {
                                }
                            } else if (c0822a7 instanceof L) {
                            }
                        } else if (c0822a7 instanceof L) {
                        }
                    }
                } else if (c0822a7 instanceof C0834h) {
                    interfaceC0831e2 = ((C0834h) c0822a7).e;
                    if (interfaceC0831e2.a() > 0) {
                        if (!(c0822a7 instanceof C0833g)) {
                            if (c0822a7 instanceof C0830d) {
                                interfaceC0831e = ((C0830d) c0822a7).e;
                                if (interfaceC0831e.a() > 0) {
                                    if (c0822a7 instanceof L) {
                                    }
                                } else if (c0822a7 instanceof L) {
                                }
                            } else if (c0822a7 instanceof L) {
                            }
                        }
                    } else if (!(c0822a7 instanceof C0833g)) {
                        if (c0822a7 instanceof C0830d) {
                            interfaceC0831e = ((C0830d) c0822a7).e;
                            if (interfaceC0831e.a() > 0) {
                                if (c0822a7 instanceof L) {
                                }
                            } else if (c0822a7 instanceof L) {
                            }
                        } else if (c0822a7 instanceof L) {
                        }
                    }
                } else if (!(c0822a7 instanceof C0833g)) {
                    if (c0822a7 instanceof C0830d) {
                        interfaceC0831e = ((C0830d) c0822a7).e;
                        if (interfaceC0831e.a() > 0) {
                            if (c0822a7 instanceof L) {
                            }
                        } else if (c0822a7 instanceof L) {
                        }
                    } else if (c0822a7 instanceof L) {
                    }
                }
                return Boolean.valueOf(z8);
            case 8:
                Intrinsics.checkNotNullParameter(arg, "arg");
                C0822a c0822a8 = arg.b;
                if (c0822a8 instanceof C0837k) {
                    InterfaceC0839m interfaceC0839m4 = ((C0837k) c0822a8).e;
                    if (!interfaceC0839m4.b() && interfaceC0839m4.c() > 0) {
                        z6 = true;
                    } else if (c0822a8 instanceof s) {
                        interfaceC0839m2 = ((s) c0822a8).e;
                        if (interfaceC0839m2.c() <= 0 && interfaceC0839m2.o() > 0) {
                            z6 = true;
                        } else if (c0822a8 instanceof C0838l) {
                            interfaceC0839m = ((C0838l) c0822a8).e;
                            if (interfaceC0839m.c() <= 0 && interfaceC0839m.o() > 0) {
                                z6 = true;
                            } else if (c0822a8 instanceof y) {
                                qVar2 = ((y) c0822a8).e;
                                if (!qVar2.e() || qVar2.d() > 0) {
                                    z6 = true;
                                } else if (c0822a8 instanceof N) {
                                    qVar = ((N) c0822a8).e;
                                    if (!qVar.e() || qVar.d() > 0) {
                                        z6 = true;
                                    } else if ((c0822a8 instanceof C0843q) || !((C0843q) c0822a8).e.e()) {
                                        if ((c0822a8 instanceof C0842p) && ((C0842p) c0822a8).e.e()) {
                                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar = arg.a;
                                            if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b() && bVar.i == 2) {
                                                z6 = true;
                                            }
                                        }
                                        z6 = false;
                                    } else {
                                        z6 = true;
                                    }
                                } else if (c0822a8 instanceof C0843q) {
                                    if (c0822a8 instanceof C0842p) {
                                        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar2 = arg.a;
                                        if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                        }
                                    }
                                    z6 = false;
                                } else {
                                    if (c0822a8 instanceof C0842p) {
                                        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar3 = arg.a;
                                        if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                        }
                                    }
                                    z6 = false;
                                }
                            } else if (c0822a8 instanceof N) {
                                qVar = ((N) c0822a8).e;
                                if (qVar.e()) {
                                }
                                z6 = true;
                            } else if (c0822a8 instanceof C0843q) {
                                if (c0822a8 instanceof C0842p) {
                                    com.oplus.systemui.plugins.seedling.statemachine.event.b bVar4 = arg.a;
                                    if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                    }
                                }
                                z6 = false;
                            } else {
                                if (c0822a8 instanceof C0842p) {
                                    com.oplus.systemui.plugins.seedling.statemachine.event.b bVar5 = arg.a;
                                    if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                    }
                                }
                                z6 = false;
                            }
                        } else if (c0822a8 instanceof y) {
                            qVar2 = ((y) c0822a8).e;
                            if (qVar2.e()) {
                            }
                            z6 = true;
                        } else if (c0822a8 instanceof N) {
                            qVar = ((N) c0822a8).e;
                            if (qVar.e()) {
                            }
                            z6 = true;
                        } else if (c0822a8 instanceof C0843q) {
                            if (c0822a8 instanceof C0842p) {
                                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar6 = arg.a;
                                if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                }
                            }
                            z6 = false;
                        } else {
                            if (c0822a8 instanceof C0842p) {
                                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar7 = arg.a;
                                if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                }
                            }
                            z6 = false;
                        }
                    } else if (c0822a8 instanceof C0838l) {
                        interfaceC0839m = ((C0838l) c0822a8).e;
                        if (interfaceC0839m.c() <= 0) {
                            if (c0822a8 instanceof y) {
                                qVar2 = ((y) c0822a8).e;
                                if (qVar2.e()) {
                                }
                                z6 = true;
                            } else if (c0822a8 instanceof N) {
                                qVar = ((N) c0822a8).e;
                                if (qVar.e()) {
                                }
                                z6 = true;
                            } else if (c0822a8 instanceof C0843q) {
                                if (c0822a8 instanceof C0842p) {
                                    com.oplus.systemui.plugins.seedling.statemachine.event.b bVar8 = arg.a;
                                    if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                    }
                                }
                                z6 = false;
                            } else {
                                if (c0822a8 instanceof C0842p) {
                                    com.oplus.systemui.plugins.seedling.statemachine.event.b bVar9 = arg.a;
                                    if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                    }
                                }
                                z6 = false;
                            }
                        } else if (c0822a8 instanceof y) {
                            qVar2 = ((y) c0822a8).e;
                            if (qVar2.e()) {
                            }
                            z6 = true;
                        } else if (c0822a8 instanceof N) {
                            qVar = ((N) c0822a8).e;
                            if (qVar.e()) {
                            }
                            z6 = true;
                        } else if (c0822a8 instanceof C0843q) {
                            if (c0822a8 instanceof C0842p) {
                                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar10 = arg.a;
                                if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                }
                            }
                            z6 = false;
                        } else {
                            if (c0822a8 instanceof C0842p) {
                                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar11 = arg.a;
                                if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                }
                            }
                            z6 = false;
                        }
                    } else if (c0822a8 instanceof y) {
                        qVar2 = ((y) c0822a8).e;
                        if (qVar2.e()) {
                        }
                        z6 = true;
                    } else if (c0822a8 instanceof N) {
                        qVar = ((N) c0822a8).e;
                        if (qVar.e()) {
                        }
                        z6 = true;
                    } else if (c0822a8 instanceof C0843q) {
                        if (c0822a8 instanceof C0842p) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar12 = arg.a;
                            if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                            }
                        }
                        z6 = false;
                    } else {
                        if (c0822a8 instanceof C0842p) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar13 = arg.a;
                            if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                            }
                        }
                        z6 = false;
                    }
                } else if (c0822a8 instanceof s) {
                    interfaceC0839m2 = ((s) c0822a8).e;
                    if (interfaceC0839m2.c() <= 0) {
                        if (c0822a8 instanceof C0838l) {
                            interfaceC0839m = ((C0838l) c0822a8).e;
                            if (interfaceC0839m.c() <= 0) {
                                if (c0822a8 instanceof y) {
                                    qVar2 = ((y) c0822a8).e;
                                    if (qVar2.e()) {
                                    }
                                    z6 = true;
                                } else if (c0822a8 instanceof N) {
                                    qVar = ((N) c0822a8).e;
                                    if (qVar.e()) {
                                    }
                                    z6 = true;
                                } else if (c0822a8 instanceof C0843q) {
                                    if (c0822a8 instanceof C0842p) {
                                        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar14 = arg.a;
                                        if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                        }
                                    }
                                    z6 = false;
                                } else {
                                    if (c0822a8 instanceof C0842p) {
                                        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar15 = arg.a;
                                        if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                        }
                                    }
                                    z6 = false;
                                }
                            } else if (c0822a8 instanceof y) {
                                qVar2 = ((y) c0822a8).e;
                                if (qVar2.e()) {
                                }
                                z6 = true;
                            } else if (c0822a8 instanceof N) {
                                qVar = ((N) c0822a8).e;
                                if (qVar.e()) {
                                }
                                z6 = true;
                            } else if (c0822a8 instanceof C0843q) {
                                if (c0822a8 instanceof C0842p) {
                                    com.oplus.systemui.plugins.seedling.statemachine.event.b bVar16 = arg.a;
                                    if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                    }
                                }
                                z6 = false;
                            } else {
                                if (c0822a8 instanceof C0842p) {
                                    com.oplus.systemui.plugins.seedling.statemachine.event.b bVar17 = arg.a;
                                    if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                    }
                                }
                                z6 = false;
                            }
                        } else if (c0822a8 instanceof y) {
                            qVar2 = ((y) c0822a8).e;
                            if (qVar2.e()) {
                            }
                            z6 = true;
                        } else if (c0822a8 instanceof N) {
                            qVar = ((N) c0822a8).e;
                            if (qVar.e()) {
                            }
                            z6 = true;
                        } else if (c0822a8 instanceof C0843q) {
                            if (c0822a8 instanceof C0842p) {
                                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar18 = arg.a;
                                if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                }
                            }
                            z6 = false;
                        } else {
                            if (c0822a8 instanceof C0842p) {
                                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar19 = arg.a;
                                if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                }
                            }
                            z6 = false;
                        }
                    } else if (c0822a8 instanceof C0838l) {
                        interfaceC0839m = ((C0838l) c0822a8).e;
                        if (interfaceC0839m.c() <= 0) {
                            if (c0822a8 instanceof y) {
                                qVar2 = ((y) c0822a8).e;
                                if (qVar2.e()) {
                                }
                                z6 = true;
                            } else if (c0822a8 instanceof N) {
                                qVar = ((N) c0822a8).e;
                                if (qVar.e()) {
                                }
                                z6 = true;
                            } else if (c0822a8 instanceof C0843q) {
                                if (c0822a8 instanceof C0842p) {
                                    com.oplus.systemui.plugins.seedling.statemachine.event.b bVar110 = arg.a;
                                    if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                    }
                                }
                                z6 = false;
                            } else {
                                if (c0822a8 instanceof C0842p) {
                                    com.oplus.systemui.plugins.seedling.statemachine.event.b bVar111 = arg.a;
                                    if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                    }
                                }
                                z6 = false;
                            }
                        } else if (c0822a8 instanceof y) {
                            qVar2 = ((y) c0822a8).e;
                            if (qVar2.e()) {
                            }
                            z6 = true;
                        } else if (c0822a8 instanceof N) {
                            qVar = ((N) c0822a8).e;
                            if (qVar.e()) {
                            }
                            z6 = true;
                        } else if (c0822a8 instanceof C0843q) {
                            if (c0822a8 instanceof C0842p) {
                                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar112 = arg.a;
                                if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                }
                            }
                            z6 = false;
                        } else {
                            if (c0822a8 instanceof C0842p) {
                                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar113 = arg.a;
                                if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                }
                            }
                            z6 = false;
                        }
                    } else if (c0822a8 instanceof y) {
                        qVar2 = ((y) c0822a8).e;
                        if (qVar2.e()) {
                        }
                        z6 = true;
                    } else if (c0822a8 instanceof N) {
                        qVar = ((N) c0822a8).e;
                        if (qVar.e()) {
                        }
                        z6 = true;
                    } else if (c0822a8 instanceof C0843q) {
                        if (c0822a8 instanceof C0842p) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar114 = arg.a;
                            if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                            }
                        }
                        z6 = false;
                    } else {
                        if (c0822a8 instanceof C0842p) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar115 = arg.a;
                            if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                            }
                        }
                        z6 = false;
                    }
                } else if (c0822a8 instanceof C0838l) {
                    interfaceC0839m = ((C0838l) c0822a8).e;
                    if (interfaceC0839m.c() <= 0) {
                        if (c0822a8 instanceof y) {
                            qVar2 = ((y) c0822a8).e;
                            if (qVar2.e()) {
                            }
                            z6 = true;
                        } else if (c0822a8 instanceof N) {
                            qVar = ((N) c0822a8).e;
                            if (qVar.e()) {
                            }
                            z6 = true;
                        } else if (c0822a8 instanceof C0843q) {
                            if (c0822a8 instanceof C0842p) {
                                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar116 = arg.a;
                                if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                }
                            }
                            z6 = false;
                        } else {
                            if (c0822a8 instanceof C0842p) {
                                com.oplus.systemui.plugins.seedling.statemachine.event.b bVar117 = arg.a;
                                if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                                }
                            }
                            z6 = false;
                        }
                    } else if (c0822a8 instanceof y) {
                        qVar2 = ((y) c0822a8).e;
                        if (qVar2.e()) {
                        }
                        z6 = true;
                    } else if (c0822a8 instanceof N) {
                        qVar = ((N) c0822a8).e;
                        if (qVar.e()) {
                        }
                        z6 = true;
                    } else if (c0822a8 instanceof C0843q) {
                        if (c0822a8 instanceof C0842p) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar118 = arg.a;
                            if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                            }
                        }
                        z6 = false;
                    } else {
                        if (c0822a8 instanceof C0842p) {
                            com.oplus.systemui.plugins.seedling.statemachine.event.b bVar119 = arg.a;
                            if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                            }
                        }
                        z6 = false;
                    }
                } else if (c0822a8 instanceof y) {
                    qVar2 = ((y) c0822a8).e;
                    if (qVar2.e()) {
                    }
                    z6 = true;
                } else if (c0822a8 instanceof N) {
                    qVar = ((N) c0822a8).e;
                    if (qVar.e()) {
                    }
                    z6 = true;
                } else if (c0822a8 instanceof C0843q) {
                    if (c0822a8 instanceof C0842p) {
                        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar1110 = arg.a;
                        if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                        }
                    }
                    z6 = false;
                } else {
                    if (c0822a8 instanceof C0842p) {
                        com.oplus.systemui.plugins.seedling.statemachine.event.b bVar1111 = arg.a;
                        if (com.oplus.systemui.plugins.seedling.statemachine.event.b.b()) {
                        }
                    }
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            default:
                Intrinsics.checkNotNullParameter(arg, "arg");
                C0822a c0822a9 = arg.b;
                boolean z9 = false;
                if (c0822a9 instanceof B) {
                    C c4 = ((B) c0822a9).e;
                    Enum enumW2 = c4.w();
                    FluidEvents$InstantCardModel fluidEvents$InstantCardModel2 = FluidEvents$InstantCardModel.b;
                    if ((enumW2 == fluidEvents$InstantCardModel2 && c4.n()) || ((c4.w() == fluidEvents$InstantCardModel2 && !c4.n() && !c4.b()) || (c4.w() != fluidEvents$InstantCardModel2 && !c4.b()))) {
                        z9 = true;
                    }
                } else if (c0822a9 instanceof D) {
                    C c5 = ((D) c0822a9).e;
                    if (c5.w() == FluidEvents$InstantCardModel.b && c5.n()) {
                        z9 = true;
                    }
                } else if (c0822a9 instanceof I) {
                    z9 = true;
                } else if (c0822a9 instanceof z) {
                    if (((z) c0822a9).e.v() > 0) {
                        z9 = true;
                    }
                } else if ((c0822a9 instanceof y) || (c0822a9 instanceof H)) {
                    z9 = true;
                } else if (c0822a9 instanceof J) {
                    C c6 = ((J) c0822a9).e;
                    if (c6.w() == FluidEvents$InstantCardModel.b || c6.w() == FluidEvents$InstantCardModel.c) {
                        z9 = true;
                    }
                } else if ((c0822a9 instanceof N) || (c0822a9 instanceof L)) {
                    z9 = true;
                } else if (c0822a9 instanceof E) {
                    C c7 = ((E) c0822a9).e;
                    if (c7.w() == FluidEvents$InstantCardModel.b || c7.w() == FluidEvents$InstantCardModel.c) {
                        z9 = true;
                    }
                }
                return Boolean.valueOf(z9);
        }
    }
}

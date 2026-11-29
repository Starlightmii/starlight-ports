package com.oplus.systemui.plugins.shared.template.section.media;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O0 implements View.OnClickListener {
    public final /* synthetic */ int b;
    public final /* synthetic */ T0 c;

    public /* synthetic */ O0(T0 t0, int i) {
        this.b = i;
        this.c = t0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        s1 s1Var;
        com.oplus.systemui.plugins.shared.data.media.model.A a;
        switch (this.b) {
            case 0:
                T0 t0 = this.c;
                Object value = ((kotlinx.coroutines.flow.p) t0.c.O.b).getValue();
                K0 k0 = t0.c;
                Object value2 = ((kotlinx.coroutines.flow.p) k0.P.b).getValue();
                boolean z = t0.g;
                StringBuilder sb = new StringBuilder("albumArtIcon clicked, keyguardShowing=");
                sb.append(value);
                sb.append(" lockImmersiveEnable=");
                sb.append(value2);
                sb.append(", ");
                sb.append(z);
                sb.append(", ");
                com.oplus.systemui.plugins.shared.template.animator.page.d dVar = t0.d;
                sb.append(dVar);
                bitmap = null;
                Bitmap bitmap = null;
                com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveAdapter[section]", sb.toString(), null, 8);
                if (((com.oplus.systemui.plugins.shared.data.model.h) k0.b.getValue()).w == 2 || !((Boolean) ((kotlinx.coroutines.flow.p) k0.P.b).getValue()).booleanValue()) {
                    k0.q();
                    break;
                } else if (!t0.g) {
                    com.oplus.systemui.plugins.shared.data.media.model.y yVar = (com.oplus.systemui.plugins.shared.data.media.model.y) ((kotlinx.coroutines.flow.p) k0.k.b).getValue();
                    com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveAdapter[section]", "notifyAlbumArtUpdate", null, 8);
                    if (yVar != null && (a = yVar.a) != null) {
                        bitmap = a.b;
                    }
                    if (bitmap != null) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("from", 241);
                        bundle.putParcelable("albumArtIcon", bitmap);
                        if (dVar != null) {
                            dVar.onStatusChanged("onExtensionClick", bundle);
                        }
                    }
                    if (dVar != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("from", 201);
                        dVar.onStatusChanged("onExtensionClick", bundle2);
                    }
                    break;
                } else {
                    boolean zBooleanValue = ((Boolean) ((kotlinx.coroutines.flow.p) k0.Y.b).getValue()).booleanValue();
                    C0894g c0894g = t0.h;
                    s1 s1Var2 = c0894g.c;
                    com.oplus.systemui.plugins.common.util.o.t("Template", "MPImmersiveManager", "updateSupportLyricModeWithAlbumArtIcon isSupportLyricMode=" + (s1Var2 != null ? Boolean.valueOf(s1Var2.D()) : null));
                    if (zBooleanValue && (s1Var = c0894g.c) != null && s1Var.D()) {
                        s1 s1Var3 = c0894g.c;
                        if (s1Var3 != null) {
                            s1Var3.Q(false);
                        }
                        Y0 y0 = c0894g.b;
                        if (y0 != null) {
                            y0.y(false);
                        }
                        c0894g.a(1);
                        break;
                    }
                }
                break;
            default:
                T0 t1 = this.c;
                Object value3 = ((kotlinx.coroutines.flow.p) t1.c.h.b).getValue();
                K0 k1 = t1.c;
                com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveAdapter[section]", "[topRightIconClicked], pkg=" + value3 + " lockImmersiveMode=" + ((kotlinx.coroutines.flow.p) k1.Q.b).getValue() + " isLyricSupport=" + ((kotlinx.coroutines.flow.p) k1.Z.b).getValue(), null, 8);
                if (((Boolean) ((kotlinx.coroutines.flow.p) k1.Q.b).getValue()).booleanValue()) {
                    boolean zBooleanValue2 = ((Boolean) ((kotlinx.coroutines.flow.p) k1.W.b).getValue()).booleanValue();
                    C0894g c0894g2 = t1.h;
                    if (!zBooleanValue2) {
                        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveAdapter[section]", "no lyrics", null, 8);
                        boolean zBooleanValue3 = ((Boolean) k1.d.getValue()).booleanValue();
                        s1 s1Var4 = c0894g2.c;
                        if (s1Var4 != null && s1Var4.D() && !zBooleanValue3) {
                            s1 s1Var5 = c0894g2.c;
                            if (s1Var5 != null) {
                                s1Var5.Q(true);
                            }
                            Y0 y1 = c0894g2.b;
                            if (y1 != null) {
                                y1.y(true);
                            }
                            c0894g2.a(2);
                            break;
                        } else {
                            s1 s1Var6 = c0894g2.c;
                            if (s1Var6 != null && s1Var6.D() && zBooleanValue3) {
                                s1 s1Var7 = c0894g2.c;
                                if (s1Var7 != null) {
                                    s1Var7.Q(false);
                                }
                                Y0 y2 = c0894g2.b;
                                if (y2 != null) {
                                    y2.y(false);
                                }
                                c0894g2.a(1);
                                break;
                            }
                        }
                    } else {
                        boolean zBooleanValue4 = ((Boolean) ((kotlinx.coroutines.flow.p) k1.Y.b).getValue()).booleanValue();
                        s1 s1Var8 = c0894g2.c;
                        com.oplus.systemui.plugins.common.util.o.t("Template", "MPImmersiveManager", "updateSupportLyricModeWithAppIcon isSupportLyricMode=" + (s1Var8 != null ? Boolean.valueOf(s1Var8.D()) : null));
                        s1 s1Var9 = c0894g2.c;
                        if (s1Var9 != null && s1Var9.D()) {
                            int i = !zBooleanValue4 ? 2 : 1;
                            s1 s1Var10 = c0894g2.c;
                            if (s1Var10 != null) {
                                s1Var10.Q(i == 2);
                            }
                            Y0 y3 = c0894g2.b;
                            if (y3 != null) {
                                y3.y(i == 2);
                            }
                            c0894g2.a(i);
                            break;
                        }
                    }
                }
                break;
        }
    }
}

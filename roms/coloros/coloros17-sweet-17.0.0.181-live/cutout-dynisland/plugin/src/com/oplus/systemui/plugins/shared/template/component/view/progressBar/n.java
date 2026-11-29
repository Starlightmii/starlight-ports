package com.oplus.systemui.plugins.shared.template.component.view.progressBar;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class n {
    public final int a;
    public final int b;
    public final int c;

    public n(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public static void a(List list, float f) {
        if (f == 0.0f) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            aVar.a += f;
            aVar.b += f;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList b(java.util.ArrayList r18, int r19, int r20, float r21) {
        /*
            r0 = r20
            r1 = r21
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r18.size()
            r4 = 0
            r5 = r4
            r6 = r5
        L10:
            if (r5 >= r3) goto Lc0
            r7 = r18
            java.lang.Object r8 = r7.get(r5)
            com.oplus.systemui.plugins.shared.template.component.view.progressBar.a r8 = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.a) r8
            boolean r9 = r8 instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.b
            r10 = 1
            r11 = -1
            if (r9 == 0) goto L46
            if (r0 != r11) goto L2c
            float r9 = r8.a
            int r9 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r9 > 0) goto L2a
        L28:
            r9 = r10
            goto L2f
        L2a:
            r9 = r4
            goto L2f
        L2c:
            if (r6 != 0) goto L2a
            goto L28
        L2f:
            com.oplus.systemui.plugins.shared.template.component.view.progressBar.b r12 = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.b
            float r13 = r8.a
            float r14 = r8.b
            r16 = r9 ^ 1
            r9 = r8
            com.oplus.systemui.plugins.shared.template.component.view.progressBar.b r9 = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.b) r9
            int r15 = r8.c
            android.graphics.drawable.Drawable r9 = r9.e
            r17 = r9
            r12.<init>(r13, r14, r15, r16, r17)
            r2.add(r12)
        L46:
            boolean r9 = r8 instanceof com.oplus.systemui.plugins.shared.template.component.view.progressBar.c
            if (r9 == 0) goto L66
            if (r0 != r11) goto L69
            float r6 = r8.b
            r9 = 1056964608(0x3f000000, float:0.5)
            float r9 = r9 + r1
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 > 0) goto L57
            r9 = r10
            goto L58
        L57:
            r9 = r4
        L58:
            com.oplus.systemui.plugins.shared.template.component.view.progressBar.c r11 = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.c
            float r12 = r8.a
            r9 = r9 ^ r10
            int r8 = r8.c
            r11.<init>(r12, r6, r8, r9)
            r2.add(r11)
            r6 = r9
        L66:
            r9 = r19
            goto Lbc
        L69:
            r9 = r19
            if (r5 != r9) goto L6e
            r6 = r10
        L6e:
            com.oplus.systemui.plugins.shared.template.component.view.progressBar.c r8 = (com.oplus.systemui.plugins.shared.template.component.view.progressBar.c) r8
            if (r5 != r0) goto Lae
            float r6 = r8.a
            int r11 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            int r12 = r8.c
            if (r11 > 0) goto L86
            com.oplus.systemui.plugins.shared.template.component.view.progressBar.c r11 = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.c
            float r8 = r8.b
            r11.<init>(r6, r8, r12, r10)
            r2.add(r11)
        L84:
            r6 = r10
            goto Lbc
        L86:
            int r11 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r11 >= 0) goto La3
            float r11 = r8.b
            int r11 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r11 >= 0) goto La3
            com.oplus.systemui.plugins.shared.template.component.view.progressBar.c r11 = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.c
            r11.<init>(r6, r1, r12, r4)
            r2.add(r11)
            com.oplus.systemui.plugins.shared.template.component.view.progressBar.c r6 = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.c
            float r8 = r8.b
            r6.<init>(r1, r8, r12, r10)
            r2.add(r6)
            goto L84
        La3:
            com.oplus.systemui.plugins.shared.template.component.view.progressBar.c r11 = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.c
            float r8 = r8.b
            r11.<init>(r6, r8, r12, r4)
            r2.add(r11)
            goto L84
        Lae:
            com.oplus.systemui.plugins.shared.template.component.view.progressBar.c r10 = new com.oplus.systemui.plugins.shared.template.component.view.progressBar.c
            float r11 = r8.a
            float r12 = r8.b
            int r8 = r8.c
            r10.<init>(r11, r12, r8, r6)
            r2.add(r10)
        Lbc:
            int r5 = r5 + 1
            goto L10
        Lc0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.shared.template.component.view.progressBar.n.b(java.util.ArrayList, int, int, float):java.util.ArrayList");
    }
}

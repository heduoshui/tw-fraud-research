package h;

import android.app.Dialog;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import net.nimbus.note.app.CalendarProvider;
import r0.e0;
import r0.u;
import r0.x;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class n extends b0.g implements i0.p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CalendarProvider f283h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(CalendarProvider calendarProvider, z.d dVar, int i2) {
        super(2, dVar);
        this.f281f = i2;
        this.f283h = calendarProvider;
    }

    @Override // b0.b
    public final z.d a(Object obj, z.d dVar) {
        switch (this.f281f) {
            case 0:
                return new n(this.f283h, dVar, 0);
            default:
                return new n(this.f283h, dVar, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x018e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0209  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // b0.b
    public final Object c(Object obj) throws Throwable {
        Object objN;
        String str;
        Object objN2;
        String str2;
        String str3;
        switch (this.f281f) {
            case 0:
                int i2 = this.f282g;
                Object[] objArr = 0;
                CalendarProvider calendarProvider = this.f283h;
                if (i2 == 0) {
                    a.j.e0(obj);
                    kotlinx.coroutines.scheduling.d dVar = e0.f699b;
                    m mVar = new m(calendarProvider, objArr == true ? 1 : 0, 0);
                    this.f282g = 1;
                    objN = x.n(dVar, mVar, this);
                    a0.a aVar = a0.a.f34b;
                    if (objN == aVar) {
                        return aVar;
                    }
                } else {
                    if (i2 != 1) {
                        g0.j.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a.j.e0(obj);
                    objN = obj;
                }
                Object obj2 = ((v.f) objN).f873b;
                boolean zIsFinishing = calendarProvider.isFinishing();
                v.k kVar = v.k.f884a;
                if (!zIsFinishing && !calendarProvider.isDestroyed()) {
                    calendarProvider.f(false, null);
                    if (!(obj2 instanceof v.e)) {
                        calendarProvider.c(q.f294d, "已保存到系统下载：".concat((String) obj2));
                    }
                    Throwable thA = v.f.a(obj2);
                    if (thA != null) {
                        String message = thA.getMessage();
                        if (message == null) {
                            str = "未知原因";
                        } else {
                            str = q0.k.p0(message) ? null : message;
                            if (str == null) {
                                str = "未知原因";
                            }
                        }
                        calendarProvider.c(q.f295e, "导出子包失败：".concat(str));
                    }
                }
                return kVar;
            default:
                int i3 = this.f282g;
                z.d dVar2 = null;
                CalendarProvider calendarProvider2 = this.f283h;
                if (i3 == 0) {
                    a.j.e0(obj);
                    kotlinx.coroutines.scheduling.d dVar3 = e0.f699b;
                    m mVar2 = new m(calendarProvider2, dVar2, 2);
                    this.f282g = 1;
                    objN2 = x.n(dVar3, mVar2, this);
                    a0.a aVar2 = a0.a.f34b;
                    if (objN2 == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i3 != 1) {
                        g0.j.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a.j.e0(obj);
                    objN2 = obj;
                }
                Object obj3 = ((v.f) objN2).f873b;
                boolean zIsFinishing2 = calendarProvider2.isFinishing();
                v.k kVar2 = v.k.f884a;
                if (!zIsFinishing2 && !calendarProvider2.isDestroyed()) {
                    calendarProvider2.f(false, null);
                    if (obj3 instanceof v.e) {
                        str2 = null;
                    } else {
                        String str4 = (String) obj3;
                        l.b bVar = calendarProvider2.f549s;
                        q qVar = q.f292b;
                        if (bVar != null) {
                            calendarProvider2.c(qVar, "APK 已就绪，可安装或启动 Activity");
                        } else {
                            calendarProvider2.c(qVar, "尚未选择 APK，点下方按钮开始");
                        }
                        c cVar = new c(1, calendarProvider2);
                        LinearLayout linearLayoutP = a.j.p(calendarProvider2);
                        linearLayoutP.addView(a.j.V(calendarProvider2));
                        LinearLayout linearLayoutS = a.j.S(calendarProvider2);
                        linearLayoutS.setPadding(a.j.r(calendarProvider2, 20), 0, a.j.r(calendarProvider2, 12), a.j.r(calendarProvider2, 12));
                        LinearLayout linearLayoutM = a.j.m(calendarProvider2, 0, 3);
                        a.j.a(linearLayoutM, a.j.d0(calendarProvider2, "配置 JSON", 20.0f, -460036, 16), 0, 6);
                        a.j.a(linearLayoutM, a.j.d0(calendarProvider2, "vault-config.json · 可全选或点右上角复制", 13.0f, -7035976, 24), 4, 4);
                        a.j.c(linearLayoutS, linearLayoutM, 0);
                        q.a aVarN = a.j.n(calendarProvider2, "复制", false, q.b.f641i);
                        aVarN.setTextColor(-13058568);
                        aVarN.setOnClickListener(new e(cVar, str4, 2));
                        linearLayoutS.addView(aVarN);
                        linearLayoutP.addView(linearLayoutS, new LinearLayout.LayoutParams(-1, -2));
                        TextView textViewD0 = a.j.d0(calendarProvider2, str4, 12.0f, -460036, 8);
                        textViewD0.setTextIsSelectable(true);
                        textViewD0.setLineSpacing(a.j.s(calendarProvider2, 2.0f), 1.0f);
                        textViewD0.setPadding(a.j.r(calendarProvider2, 14), a.j.r(calendarProvider2, 14), a.j.r(calendarProvider2, 14), a.j.r(calendarProvider2, 14));
                        LinearLayout linearLayoutI = a.j.i(calendarProvider2, 0);
                        linearLayoutI.addView(textViewD0);
                        ScrollView scrollView = new ScrollView(calendarProvider2);
                        scrollView.setOverScrollMode(1);
                        scrollView.setFillViewport(true);
                        scrollView.setPadding(a.j.r(calendarProvider2, 16), 0, a.j.r(calendarProvider2, 16), 0);
                        scrollView.addView(linearLayoutI);
                        linearLayoutP.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                        str2 = null;
                        q.a aVarB0 = a.j.b0(calendarProvider2, "关闭", null);
                        aVarB0.setGravity(17);
                        aVarB0.setTextColor(-7035976);
                        aVarB0.setOnClickListener(new d(1, dialogArr));
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, a.j.r(calendarProvider2, 48));
                        layoutParams.setMargins(a.j.r(calendarProvider2, 12), a.j.r(calendarProvider2, 8), a.j.r(calendarProvider2, 12), a.j.r(calendarProvider2, 8));
                        linearLayoutP.addView(aVarB0, layoutParams);
                        Dialog[] dialogArr = {a.j.W(calendarProvider2, linearLayoutP)};
                    }
                    Throwable thA2 = v.f.a(obj3);
                    if (thA2 != null) {
                        String message2 = thA2.getMessage();
                        if (message2 == null) {
                            str3 = "未知原因";
                        } else {
                            str3 = !q0.k.p0(message2) ? message2 : str2;
                            if (str3 == null) {
                                str3 = "未知原因";
                            }
                        }
                        calendarProvider2.c(q.f295e, "无法读取配置：".concat(str3));
                    }
                }
                return kVar2;
        }
    }

    @Override // i0.p
    public final Object k(Object obj, Object obj2) {
        u uVar = (u) obj;
        z.d dVar = (z.d) obj2;
        switch (this.f281f) {
            case 0:
                break;
        }
        return ((n) a(uVar, dVar)).c(v.k.f884a);
    }
}

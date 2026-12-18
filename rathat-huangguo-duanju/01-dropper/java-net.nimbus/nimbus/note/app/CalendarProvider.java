package net.nimbus.note.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import b.j;
import b.n;
import b0.e;
import c.i;
import h.c;
import h.p;
import h.q;
import j0.g;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.internal.d;
import l.b;
import m.a;
import net.nimbus.note.app.CalendarProvider;
import net.nimbus.note.app.SecureRepository;
import r.f;
import r0.g1;
import r0.x;
import v.h;
import w.r;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class CalendarProvider extends Activity {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f531u = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f532a = x.a(r.c(new g1(), a.f476d));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f533b = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f534c = new h(new a.i(3, this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f535d = new n(this, new b.h(1, this, CalendarProvider.class, "onInstallStateChanged", "onInstallStateChanged(Lcom/shell/template/core/install/InstallState;)V", 1), new j(), new b.h(1, this, CalendarProvider.class, "onInstallCompleted", "onInstallCompleted(Lcom/shell/template/app/install/InstallUiCommand$Completed;)V", 2));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f536e = new c(0, this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q.a f537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q.a f538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q.a f539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public q.a f540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public q.a f541j;
    public ProgressBar k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LinearLayout f542l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f543m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ImageView f544n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f545o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f546p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TextView f547q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextView f548r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public b f549s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f550t;

    public static final r.e a(CalendarProvider calendarProvider) {
        r.e eVar;
        f fVar = a.j.y(calendarProvider).f8g;
        synchronized (fVar) {
            eVar = fVar.k;
            if (eVar == null) {
                eVar = null;
                try {
                    r.b bVar = fVar.f670a;
                    Context context = fVar.f675f;
                    context.getClass();
                    r.e eVarB = fVar.b(fVar.f(bVar.d(context)));
                    if (eVarB != null) {
                        fVar.k = eVarB;
                        eVar = eVarB;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return eVar == null ? a.j.y(calendarProvider).f8g.d() : eVar;
    }

    public static final void b(CalendarProvider calendarProvider, b bVar) {
        if (calendarProvider.isFinishing() || calendarProvider.isDestroyed()) {
            return;
        }
        calendarProvider.f549s = bVar;
        calendarProvider.f(false, null);
        LinearLayout linearLayout = calendarProvider.f542l;
        if (linearLayout == null) {
            g.c("selectedCard");
            throw null;
        }
        linearLayout.setVisibility(0);
        q.a aVar = calendarProvider.f538g;
        if (aVar == null) {
            g.c("installButton");
            throw null;
        }
        aVar.setVisibility(0);
        ImageView imageView = calendarProvider.f544n;
        if (imageView == null) {
            g.c("appIcon");
            throw null;
        }
        imageView.setImageDrawable(bVar.f466g);
        TextView textView = calendarProvider.f545o;
        if (textView == null) {
            g.c("appName");
            throw null;
        }
        textView.setText(bVar.f461b);
        TextView textView2 = calendarProvider.f546p;
        if (textView2 == null) {
            g.c("packageName");
            throw null;
        }
        textView2.setText(bVar.f462c);
        TextView textView3 = calendarProvider.f547q;
        if (textView3 == null) {
            g.c("version");
            throw null;
        }
        String str = bVar.f463d;
        if (str.length() == 0) {
            str = "未知版本";
        }
        textView3.setText(str + "（" + bVar.f464e + "）");
        TextView textView4 = calendarProvider.f548r;
        if (textView4 == null) {
            g.c("fileSize");
            throw null;
        }
        textView4.setText(Formatter.formatFileSize(calendarProvider, bVar.f465f));
        calendarProvider.c(q.f292b, "APK 已就绪，可安装或启动 Activity");
        calendarProvider.h();
    }

    public final void c(q qVar, String str) {
        e eVar = this.f543m;
        if (eVar == null) {
            return;
        }
        a.j.e(eVar, qVar, str);
    }

    public final void d(q qVar, String str) {
        this.f549s = null;
        f(false, null);
        LinearLayout linearLayout = this.f542l;
        if (linearLayout == null) {
            g.c("selectedCard");
            throw null;
        }
        linearLayout.setVisibility(8);
        q.a aVar = this.f538g;
        if (aVar == null) {
            g.c("installButton");
            throw null;
        }
        aVar.setVisibility(8);
        c(qVar, str);
        h();
    }

    public final void e() {
        if (this.f535d.b() || this.f550t) {
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        c cVar = this.f536e;
        if (i2 >= 29) {
            cVar.getClass();
        } else if (((CalendarProvider) cVar.f256b).checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 7302);
            return;
        }
        f(true, "正在导出子包…");
        x.i(this.f532a, new h.n(this, null, 0), 3);
    }

    public final void f(boolean z2, String str) {
        this.f550t = z2;
        ProgressBar progressBar = this.k;
        if (progressBar == null) {
            g.c("progressBar");
            throw null;
        }
        progressBar.setVisibility(z2 ? 0 : 8);
        if (z2) {
            if (str == null) {
                str = "正在解析 APK…";
            }
            c(q.f293c, str);
        }
        h();
    }

    public final void g(String str) {
        c(q.f295e, str);
    }

    public final void h() {
        if (this.f537f == null) {
            return;
        }
        boolean z2 = false;
        boolean z3 = this.f535d.b() || this.f550t;
        q.a aVar = this.f537f;
        if (aVar == null) {
            g.c("selectButton");
            throw null;
        }
        boolean z4 = !z3;
        aVar.setEnabled(z4);
        q.a aVar2 = this.f538g;
        if (aVar2 == null) {
            g.c("installButton");
            throw null;
        }
        aVar2.setEnabled((z3 || this.f549s == null) ? false : true);
        q.a aVar3 = this.f539h;
        if (aVar3 == null) {
            g.c("launchButton");
            throw null;
        }
        if (!z3) {
            b bVar = this.f549s;
            List list = bVar != null ? bVar.f468i : null;
            if (list != null && !list.isEmpty()) {
                z2 = true;
            }
        }
        aVar3.setEnabled(z2);
        q.a aVar4 = this.f540i;
        if (aVar4 == null) {
            g.c("viewConfigButton");
            throw null;
        }
        aVar4.setEnabled(z4);
        q.a aVar5 = this.f541j;
        if (aVar5 != null) {
            aVar5.setEnabled(z4);
        } else {
            g.c("exportChildButton");
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        Uri data;
        super.onActivityResult(i2, i3, intent);
        if (this.f535d.c(i2, i3) || i2 != 7301 || i3 != -1 || intent == null || (data = intent.getData()) == null) {
            return;
        }
        f(true, null);
        c(q.f293c, "");
        x.i(this.f532a, new p(this, data, null, 0), 3);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a.j.g(this);
        LinearLayout linearLayoutM = a.j.m(this, 0, 3);
        linearLayoutM.setBackgroundColor(-15788246);
        LinearLayout linearLayoutS = a.j.S(this);
        linearLayoutS.setPadding(a.j.r(this, 4), 0, a.j.r(this, 20), 0);
        linearLayoutS.setMinimumHeight(a.j.r(this, 56));
        q.a aVarB = a.j.B(this);
        final int i2 = 0;
        aVarB.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CalendarProvider f274b;

            {
                this.f274b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3;
                int i4;
                int i5 = i2;
                int i6 = 1;
                CalendarProvider calendarProvider = this.f274b;
                switch (i5) {
                    case 0:
                        int i7 = CalendarProvider.f531u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        l.b bVar = calendarProvider.f549s;
                        if (bVar == null || calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, null);
                        x.i(calendarProvider.f532a, new p(calendarProvider, bVar, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, "正在读取配置…");
                        x.i(calendarProvider.f532a, new n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i8 = CalendarProvider.f531u;
                        calendarProvider.e();
                        return;
                    case 5:
                        l.b bVar2 = calendarProvider.f549s;
                        if (bVar2 == null) {
                            calendarProvider.g("请先选择 APK");
                            return;
                        }
                        List list = bVar2.f468i;
                        if (list.isEmpty()) {
                            calendarProvider.g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i9 = 0;
                        final b0.e eVar = new b0.e(calendarProvider, new l(calendarProvider, bVar2, i6), new l(calendarProvider, bVar2, i9));
                        Activity activity = (Activity) eVar.f102a;
                        String str = bVar2.f462c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<l.a> listM0 = w.g.m0(list, new i(new h(0), 0));
                        LinearLayout linearLayoutP = a.j.p(calendarProvider);
                        linearLayoutP.addView(a.j.V(calendarProvider));
                        LinearLayout linearLayoutM2 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM2.setPadding(a.j.r(calendarProvider, 20), 0, a.j.r(calendarProvider, 20), a.j.r(calendarProvider, 12));
                        int i10 = -460036;
                        a.j.a(linearLayoutM2, a.j.d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM0.size();
                        if (listM0.isEmpty()) {
                            i3 = 1;
                            i4 = 0;
                        } else {
                            int i11 = 0;
                            for (l.a aVar : listM0) {
                                int i12 = i6;
                                if (aVar.f458b && aVar.f459c && (i11 = i11 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i6 = i12;
                            }
                            i3 = i6;
                            i4 = i11;
                        }
                        a.j.a(linearLayoutM2, a.j.d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i4 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        a.j.a(linearLayoutM2, a.j.d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutP.addView(linearLayoutM2, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM3 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM3.setPadding(a.j.r(calendarProvider, 12), 0, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        Iterator it = listM0.iterator();
                        while (it.hasNext()) {
                            final l.a aVar2 = (l.a) it.next();
                            boolean z2 = aVar2.f458b;
                            String str2 = aVar2.f457a;
                            boolean z3 = aVar2.f459c;
                            int i13 = (z2 && z3) ? i3 : i9;
                            g gVar = (z2 && z3) ? new g("可启动", -11870592, -15445203) : !z3 ? new g("已禁用", -278748, -9355502) : new g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutI = a.j.i(calendarProvider, 14);
                            LinearLayout linearLayoutS2 = a.j.S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, q0.k.l0(str2));
                            TextView textViewD0 = a.j.d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i10, 16);
                            textViewD0.setMaxLines(i3);
                            textViewD0.setEllipsize(TextUtils.TruncateAt.END);
                            a.j.c(linearLayoutS2, textViewD0, 0);
                            TextView textViewD1 = a.j.d0(activity, gVar.f266a, 11.0f, gVar.f267b, 16);
                            Iterator it2 = it;
                            textViewD1.setPadding(a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3), a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3));
                            textViewD1.setBackground(a.j.R(activity, gVar.f268c, 6.0f, null, 12));
                            linearLayoutS2.addView(textViewD1);
                            final int i14 = 0;
                            a.j.a(linearLayoutI, linearLayoutS2, 0, 6);
                            TextView textViewD2 = a.j.d0(activity, str2, 12.0f, -7035976, 24);
                            textViewD2.setTextIsSelectable(true);
                            a.j.a(linearLayoutI, textViewD2, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewN = a.j.n(activity, "复制", false, q.b.f641i);
                            viewN.setOnClickListener(new e(eVar, aVar2, i14));
                            linearLayout.addView(viewN);
                            q.a aVarN = a.j.n(activity, "启动", true, q.b.f637e);
                            final boolean z4 = i13;
                            aVarN.setEnabled(z4);
                            aVarN.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i14) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar.f103b).l(aVar2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar.f103b).l(aVar2);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, a.j.r(calendarProvider, 40));
                            layoutParams.leftMargin = a.j.r(calendarProvider, 4);
                            linearLayout.addView(aVarN, layoutParams);
                            a.j.a(linearLayoutI, linearLayout, 12, 4);
                            final int i15 = 1;
                            linearLayoutI.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i15) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar.f103b).l(aVar2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar.f103b).l(aVar2);
                                            }
                                            break;
                                    }
                                }
                            });
                            a.j.a(linearLayoutM3, linearLayoutI, 0, 2);
                            i3 = 1;
                            i9 = 0;
                            it = it2;
                            i10 = -460036;
                        }
                        int i16 = i9;
                        int i17 = i3;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i17);
                        scrollView.setFillViewport(i17);
                        scrollView.addView(linearLayoutM3);
                        linearLayoutP.addView(scrollView, new LinearLayout.LayoutParams(-1, i16, 1.0f));
                        Dialog[] dialogArr = new Dialog[i17];
                        q.a aVarB0 = a.j.b0(calendarProvider, "关闭", null);
                        aVarB0.setGravity(17);
                        aVarB0.setTextColor(-7035976);
                        aVarB0.setOnClickListener(new d(i16, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, a.j.r(calendarProvider, 48));
                        layoutParams2.setMargins(a.j.r(calendarProvider, 12), i16, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        linearLayoutP.addView(aVarB0, layoutParams2);
                        dialogArr[i16] = a.j.W(calendarProvider, linearLayoutP);
                        return;
                    case 6:
                        int i18 = CalendarProvider.f531u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i19 = CalendarProvider.f531u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        linearLayoutS.addView(aVarB);
        a.j.c(linearLayoutS, a.j.d0(this, "安装调试", 20.0f, -460036, 16), 4);
        linearLayoutM.addView(linearLayoutS, new LinearLayout.LayoutParams(-1, a.j.r(this, 56)));
        LinearLayout linearLayoutM2 = a.j.m(this, 16, 2);
        linearLayoutM2.setPadding(a.j.r(this, 16), a.j.r(this, 8), a.j.r(this, 16), a.j.r(this, 28));
        TextView textViewD0 = a.j.d0(this, "选择本地 APK，解析包信息后可直接安装、启动 Activity，或跳转系统无障碍设置。", 14.0f, -7035976, 24);
        textViewD0.setLineSpacing(a.j.s(this, 2.0f), 1.0f);
        a.j.a(linearLayoutM2, textViewD0, 0, 6);
        e eVarZ = a.j.Z(this, 48);
        ((ProgressBar) eVarZ.f104c).setVisibility(8);
        ((TextView) eVarZ.f103b).setText("尚未选择 APK，点下方按钮开始");
        this.f543m = eVarZ;
        a.j.a(linearLayoutM2, (LinearLayout) eVarZ.f102a, 16, 4);
        e eVar = this.f543m;
        if (eVar == null) {
            g.c("statusBanner");
            throw null;
        }
        this.k = (ProgressBar) eVar.f104c;
        LinearLayout linearLayoutI = a.j.i(this, 16);
        linearLayoutI.setVisibility(8);
        a.j.a(linearLayoutI, a.j.T(this, "当前已选"), 0, 6);
        LinearLayout linearLayoutS2 = a.j.S(this);
        ImageView imageView = new ImageView(linearLayoutS2.getContext());
        imageView.setContentDescription("所选应用图标");
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(a.j.r(this, 8), a.j.r(this, 8), a.j.r(this, 8), a.j.r(this, 8));
        this.f544n = imageView;
        FrameLayout frameLayout = new FrameLayout(linearLayoutS2.getContext());
        frameLayout.setBackground(a.j.R(this, -15788246, 14.0f, -13418155, 8));
        ImageView imageView2 = this.f544n;
        if (imageView2 == null) {
            g.c("appIcon");
            throw null;
        }
        frameLayout.addView(imageView2, new FrameLayout.LayoutParams(-1, -1));
        linearLayoutS2.addView(frameLayout, new LinearLayout.LayoutParams(a.j.r(this, 64), a.j.r(this, 64)));
        LinearLayout linearLayoutM3 = a.j.m(this, 0, 3);
        TextView textViewD1 = a.j.d0(this, "", 17.0f, -460036, 16);
        textViewD1.setMaxLines(2);
        textViewD1.setEllipsize(TextUtils.TruncateAt.END);
        this.f545o = textViewD1;
        TextView textViewD2 = a.j.d0(this, "", 12.0f, -7035976, 24);
        textViewD2.setMaxLines(2);
        textViewD2.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textViewD2.setTextIsSelectable(true);
        this.f546p = textViewD2;
        TextView textView = this.f545o;
        if (textView == null) {
            g.c("appName");
            throw null;
        }
        a.j.a(linearLayoutM3, textView, 0, 6);
        TextView textView2 = this.f546p;
        if (textView2 == null) {
            g.c("packageName");
            throw null;
        }
        a.j.a(linearLayoutM3, textView2, 4, 4);
        a.j.c(linearLayoutS2, linearLayoutM3, 14);
        a.j.a(linearLayoutI, linearLayoutS2, 12, 4);
        a.j.a(linearLayoutI, a.j.q(this), 14, 4);
        LinearLayout linearLayoutS3 = a.j.S(this);
        LinearLayout linearLayoutM4 = a.j.m(this, 0, 3);
        a.j.a(linearLayoutM4, a.j.d0(this, "版本", 11.0f, -7035976, 24), 0, 6);
        TextView textViewD3 = a.j.d0(this, "", 13.0f, -460036, 16);
        this.f547q = textViewD3;
        a.j.a(linearLayoutM4, textViewD3, 2, 4);
        LinearLayout linearLayoutM5 = a.j.m(this, 0, 3);
        a.j.a(linearLayoutM5, a.j.d0(this, "大小", 11.0f, -7035976, 24), 0, 6);
        TextView textViewD4 = a.j.d0(this, "", 13.0f, -460036, 16);
        this.f548r = textViewD4;
        a.j.a(linearLayoutM5, textViewD4, 2, 4);
        a.j.c(linearLayoutS3, linearLayoutM4, 0);
        a.j.c(linearLayoutS3, linearLayoutM5, 0);
        a.j.a(linearLayoutI, linearLayoutS3, 12, 4);
        this.f542l = linearLayoutI;
        a.j.a(linearLayoutM2, linearLayoutI, 16, 4);
        a.j.a(linearLayoutM2, a.j.T(this, "安装"), 24, 4);
        q.a aVarX = a.j.x(this, "选择 APK", 6);
        aVarX.setCompoundDrawablesWithIntrinsicBounds(new q.c(q.b.f635c, -1, a.j.r(this, 20)), (Drawable) null, (Drawable) null, (Drawable) null);
        aVarX.setCompoundDrawablePadding(a.j.r(this, 10));
        final int i3 = 1;
        aVarX.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CalendarProvider f274b;

            {
                this.f274b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4;
                int i5;
                int i6 = i3;
                int i7 = 1;
                CalendarProvider calendarProvider = this.f274b;
                switch (i6) {
                    case 0:
                        int i8 = CalendarProvider.f531u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        l.b bVar = calendarProvider.f549s;
                        if (bVar == null || calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, null);
                        x.i(calendarProvider.f532a, new p(calendarProvider, bVar, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, "正在读取配置…");
                        x.i(calendarProvider.f532a, new n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i9 = CalendarProvider.f531u;
                        calendarProvider.e();
                        return;
                    case 5:
                        l.b bVar2 = calendarProvider.f549s;
                        if (bVar2 == null) {
                            calendarProvider.g("请先选择 APK");
                            return;
                        }
                        List list = bVar2.f468i;
                        if (list.isEmpty()) {
                            calendarProvider.g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i10 = 0;
                        final b0.e eVar2 = new b0.e(calendarProvider, new l(calendarProvider, bVar2, i7), new l(calendarProvider, bVar2, i10));
                        Activity activity = (Activity) eVar2.f102a;
                        String str = bVar2.f462c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<l.a> listM0 = w.g.m0(list, new i(new h(0), 0));
                        LinearLayout linearLayoutP = a.j.p(calendarProvider);
                        linearLayoutP.addView(a.j.V(calendarProvider));
                        LinearLayout linearLayoutM6 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM6.setPadding(a.j.r(calendarProvider, 20), 0, a.j.r(calendarProvider, 20), a.j.r(calendarProvider, 12));
                        int i11 = -460036;
                        a.j.a(linearLayoutM6, a.j.d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM0.size();
                        if (listM0.isEmpty()) {
                            i4 = 1;
                            i5 = 0;
                        } else {
                            int i12 = 0;
                            for (l.a aVar : listM0) {
                                int i13 = i7;
                                if (aVar.f458b && aVar.f459c && (i12 = i12 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i7 = i13;
                            }
                            i4 = i7;
                            i5 = i12;
                        }
                        a.j.a(linearLayoutM6, a.j.d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i5 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        a.j.a(linearLayoutM6, a.j.d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutP.addView(linearLayoutM6, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM7 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM7.setPadding(a.j.r(calendarProvider, 12), 0, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        Iterator it = listM0.iterator();
                        while (it.hasNext()) {
                            final l.a aVar2 = (l.a) it.next();
                            boolean z2 = aVar2.f458b;
                            String str2 = aVar2.f457a;
                            boolean z3 = aVar2.f459c;
                            int i14 = (z2 && z3) ? i4 : i10;
                            g gVar = (z2 && z3) ? new g("可启动", -11870592, -15445203) : !z3 ? new g("已禁用", -278748, -9355502) : new g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutI2 = a.j.i(calendarProvider, 14);
                            LinearLayout linearLayoutS4 = a.j.S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, q0.k.l0(str2));
                            TextView textViewD5 = a.j.d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i11, 16);
                            textViewD5.setMaxLines(i4);
                            textViewD5.setEllipsize(TextUtils.TruncateAt.END);
                            a.j.c(linearLayoutS4, textViewD5, 0);
                            TextView textViewD6 = a.j.d0(activity, gVar.f266a, 11.0f, gVar.f267b, 16);
                            Iterator it2 = it;
                            textViewD6.setPadding(a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3), a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3));
                            textViewD6.setBackground(a.j.R(activity, gVar.f268c, 6.0f, null, 12));
                            linearLayoutS4.addView(textViewD6);
                            final int i15 = 0;
                            a.j.a(linearLayoutI2, linearLayoutS4, 0, 6);
                            TextView textViewD7 = a.j.d0(activity, str2, 12.0f, -7035976, 24);
                            textViewD7.setTextIsSelectable(true);
                            a.j.a(linearLayoutI2, textViewD7, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewN = a.j.n(activity, "复制", false, q.b.f641i);
                            viewN.setOnClickListener(new e(eVar2, aVar2, i15));
                            linearLayout.addView(viewN);
                            q.a aVarN = a.j.n(activity, "启动", true, q.b.f637e);
                            final boolean z4 = i14;
                            aVarN.setEnabled(z4);
                            aVarN.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i15) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, a.j.r(calendarProvider, 40));
                            layoutParams.leftMargin = a.j.r(calendarProvider, 4);
                            linearLayout.addView(aVarN, layoutParams);
                            a.j.a(linearLayoutI2, linearLayout, 12, 4);
                            final int i16 = 1;
                            linearLayoutI2.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i16) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                    }
                                }
                            });
                            a.j.a(linearLayoutM7, linearLayoutI2, 0, 2);
                            i4 = 1;
                            i10 = 0;
                            it = it2;
                            i11 = -460036;
                        }
                        int i17 = i10;
                        int i18 = i4;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i18);
                        scrollView.setFillViewport(i18);
                        scrollView.addView(linearLayoutM7);
                        linearLayoutP.addView(scrollView, new LinearLayout.LayoutParams(-1, i17, 1.0f));
                        Dialog[] dialogArr = new Dialog[i18];
                        q.a aVarB0 = a.j.b0(calendarProvider, "关闭", null);
                        aVarB0.setGravity(17);
                        aVarB0.setTextColor(-7035976);
                        aVarB0.setOnClickListener(new d(i17, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, a.j.r(calendarProvider, 48));
                        layoutParams2.setMargins(a.j.r(calendarProvider, 12), i17, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        linearLayoutP.addView(aVarB0, layoutParams2);
                        dialogArr[i17] = a.j.W(calendarProvider, linearLayoutP);
                        return;
                    case 6:
                        int i19 = CalendarProvider.f531u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i110 = CalendarProvider.f531u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        this.f537f = aVarX;
        a.j.a(linearLayoutM2, aVarX, 10, 4);
        q.a aVarK = a.j.K(this, "安装所选 APK");
        aVarK.setVisibility(8);
        final int i4 = 2;
        aVarK.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CalendarProvider f274b;

            {
                this.f274b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5;
                int i6;
                int i7 = i4;
                int i8 = 1;
                CalendarProvider calendarProvider = this.f274b;
                switch (i7) {
                    case 0:
                        int i9 = CalendarProvider.f531u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        l.b bVar = calendarProvider.f549s;
                        if (bVar == null || calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, null);
                        x.i(calendarProvider.f532a, new p(calendarProvider, bVar, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, "正在读取配置…");
                        x.i(calendarProvider.f532a, new n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i10 = CalendarProvider.f531u;
                        calendarProvider.e();
                        return;
                    case 5:
                        l.b bVar2 = calendarProvider.f549s;
                        if (bVar2 == null) {
                            calendarProvider.g("请先选择 APK");
                            return;
                        }
                        List list = bVar2.f468i;
                        if (list.isEmpty()) {
                            calendarProvider.g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i11 = 0;
                        final b0.e eVar2 = new b0.e(calendarProvider, new l(calendarProvider, bVar2, i8), new l(calendarProvider, bVar2, i11));
                        Activity activity = (Activity) eVar2.f102a;
                        String str = bVar2.f462c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<l.a> listM0 = w.g.m0(list, new i(new h(0), 0));
                        LinearLayout linearLayoutP = a.j.p(calendarProvider);
                        linearLayoutP.addView(a.j.V(calendarProvider));
                        LinearLayout linearLayoutM6 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM6.setPadding(a.j.r(calendarProvider, 20), 0, a.j.r(calendarProvider, 20), a.j.r(calendarProvider, 12));
                        int i12 = -460036;
                        a.j.a(linearLayoutM6, a.j.d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM0.size();
                        if (listM0.isEmpty()) {
                            i5 = 1;
                            i6 = 0;
                        } else {
                            int i13 = 0;
                            for (l.a aVar : listM0) {
                                int i14 = i8;
                                if (aVar.f458b && aVar.f459c && (i13 = i13 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i8 = i14;
                            }
                            i5 = i8;
                            i6 = i13;
                        }
                        a.j.a(linearLayoutM6, a.j.d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i6 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        a.j.a(linearLayoutM6, a.j.d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutP.addView(linearLayoutM6, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM7 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM7.setPadding(a.j.r(calendarProvider, 12), 0, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        Iterator it = listM0.iterator();
                        while (it.hasNext()) {
                            final l.a aVar2 = (l.a) it.next();
                            boolean z2 = aVar2.f458b;
                            String str2 = aVar2.f457a;
                            boolean z3 = aVar2.f459c;
                            int i15 = (z2 && z3) ? i5 : i11;
                            g gVar = (z2 && z3) ? new g("可启动", -11870592, -15445203) : !z3 ? new g("已禁用", -278748, -9355502) : new g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutI2 = a.j.i(calendarProvider, 14);
                            LinearLayout linearLayoutS4 = a.j.S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, q0.k.l0(str2));
                            TextView textViewD5 = a.j.d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i12, 16);
                            textViewD5.setMaxLines(i5);
                            textViewD5.setEllipsize(TextUtils.TruncateAt.END);
                            a.j.c(linearLayoutS4, textViewD5, 0);
                            TextView textViewD6 = a.j.d0(activity, gVar.f266a, 11.0f, gVar.f267b, 16);
                            Iterator it2 = it;
                            textViewD6.setPadding(a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3), a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3));
                            textViewD6.setBackground(a.j.R(activity, gVar.f268c, 6.0f, null, 12));
                            linearLayoutS4.addView(textViewD6);
                            final int i16 = 0;
                            a.j.a(linearLayoutI2, linearLayoutS4, 0, 6);
                            TextView textViewD7 = a.j.d0(activity, str2, 12.0f, -7035976, 24);
                            textViewD7.setTextIsSelectable(true);
                            a.j.a(linearLayoutI2, textViewD7, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewN = a.j.n(activity, "复制", false, q.b.f641i);
                            viewN.setOnClickListener(new e(eVar2, aVar2, i16));
                            linearLayout.addView(viewN);
                            q.a aVarN = a.j.n(activity, "启动", true, q.b.f637e);
                            final boolean z4 = i15;
                            aVarN.setEnabled(z4);
                            aVarN.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i16) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, a.j.r(calendarProvider, 40));
                            layoutParams.leftMargin = a.j.r(calendarProvider, 4);
                            linearLayout.addView(aVarN, layoutParams);
                            a.j.a(linearLayoutI2, linearLayout, 12, 4);
                            final int i17 = 1;
                            linearLayoutI2.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i17) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                    }
                                }
                            });
                            a.j.a(linearLayoutM7, linearLayoutI2, 0, 2);
                            i5 = 1;
                            i11 = 0;
                            it = it2;
                            i12 = -460036;
                        }
                        int i18 = i11;
                        int i19 = i5;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i19);
                        scrollView.setFillViewport(i19);
                        scrollView.addView(linearLayoutM7);
                        linearLayoutP.addView(scrollView, new LinearLayout.LayoutParams(-1, i18, 1.0f));
                        Dialog[] dialogArr = new Dialog[i19];
                        q.a aVarB0 = a.j.b0(calendarProvider, "关闭", null);
                        aVarB0.setGravity(17);
                        aVarB0.setTextColor(-7035976);
                        aVarB0.setOnClickListener(new d(i18, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, a.j.r(calendarProvider, 48));
                        layoutParams2.setMargins(a.j.r(calendarProvider, 12), i18, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        linearLayoutP.addView(aVarB0, layoutParams2);
                        dialogArr[i18] = a.j.W(calendarProvider, linearLayoutP);
                        return;
                    case 6:
                        int i110 = CalendarProvider.f531u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i111 = CalendarProvider.f531u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        this.f538g = aVarK;
        a.j.a(linearLayoutM2, aVarK, 10, 4);
        a.j.a(linearLayoutM2, a.j.T(this, "母包"), 28, 4);
        LinearLayout linearLayoutI2 = a.j.i(this, 8);
        q.a aVarB0 = a.j.b0(this, "查看配置 JSON", q.b.f638f);
        final int i5 = 3;
        aVarB0.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CalendarProvider f274b;

            {
                this.f274b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6;
                int i7;
                int i8 = i5;
                int i9 = 1;
                CalendarProvider calendarProvider = this.f274b;
                switch (i8) {
                    case 0:
                        int i10 = CalendarProvider.f531u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        l.b bVar = calendarProvider.f549s;
                        if (bVar == null || calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, null);
                        x.i(calendarProvider.f532a, new p(calendarProvider, bVar, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, "正在读取配置…");
                        x.i(calendarProvider.f532a, new n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i11 = CalendarProvider.f531u;
                        calendarProvider.e();
                        return;
                    case 5:
                        l.b bVar2 = calendarProvider.f549s;
                        if (bVar2 == null) {
                            calendarProvider.g("请先选择 APK");
                            return;
                        }
                        List list = bVar2.f468i;
                        if (list.isEmpty()) {
                            calendarProvider.g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i12 = 0;
                        final b0.e eVar2 = new b0.e(calendarProvider, new l(calendarProvider, bVar2, i9), new l(calendarProvider, bVar2, i12));
                        Activity activity = (Activity) eVar2.f102a;
                        String str = bVar2.f462c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<l.a> listM0 = w.g.m0(list, new i(new h(0), 0));
                        LinearLayout linearLayoutP = a.j.p(calendarProvider);
                        linearLayoutP.addView(a.j.V(calendarProvider));
                        LinearLayout linearLayoutM6 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM6.setPadding(a.j.r(calendarProvider, 20), 0, a.j.r(calendarProvider, 20), a.j.r(calendarProvider, 12));
                        int i13 = -460036;
                        a.j.a(linearLayoutM6, a.j.d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM0.size();
                        if (listM0.isEmpty()) {
                            i6 = 1;
                            i7 = 0;
                        } else {
                            int i14 = 0;
                            for (l.a aVar : listM0) {
                                int i15 = i9;
                                if (aVar.f458b && aVar.f459c && (i14 = i14 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i9 = i15;
                            }
                            i6 = i9;
                            i7 = i14;
                        }
                        a.j.a(linearLayoutM6, a.j.d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i7 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        a.j.a(linearLayoutM6, a.j.d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutP.addView(linearLayoutM6, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM7 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM7.setPadding(a.j.r(calendarProvider, 12), 0, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        Iterator it = listM0.iterator();
                        while (it.hasNext()) {
                            final l.a aVar2 = (l.a) it.next();
                            boolean z2 = aVar2.f458b;
                            String str2 = aVar2.f457a;
                            boolean z3 = aVar2.f459c;
                            int i16 = (z2 && z3) ? i6 : i12;
                            g gVar = (z2 && z3) ? new g("可启动", -11870592, -15445203) : !z3 ? new g("已禁用", -278748, -9355502) : new g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutI3 = a.j.i(calendarProvider, 14);
                            LinearLayout linearLayoutS4 = a.j.S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, q0.k.l0(str2));
                            TextView textViewD5 = a.j.d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i13, 16);
                            textViewD5.setMaxLines(i6);
                            textViewD5.setEllipsize(TextUtils.TruncateAt.END);
                            a.j.c(linearLayoutS4, textViewD5, 0);
                            TextView textViewD6 = a.j.d0(activity, gVar.f266a, 11.0f, gVar.f267b, 16);
                            Iterator it2 = it;
                            textViewD6.setPadding(a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3), a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3));
                            textViewD6.setBackground(a.j.R(activity, gVar.f268c, 6.0f, null, 12));
                            linearLayoutS4.addView(textViewD6);
                            final int i17 = 0;
                            a.j.a(linearLayoutI3, linearLayoutS4, 0, 6);
                            TextView textViewD7 = a.j.d0(activity, str2, 12.0f, -7035976, 24);
                            textViewD7.setTextIsSelectable(true);
                            a.j.a(linearLayoutI3, textViewD7, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewN = a.j.n(activity, "复制", false, q.b.f641i);
                            viewN.setOnClickListener(new e(eVar2, aVar2, i17));
                            linearLayout.addView(viewN);
                            q.a aVarN = a.j.n(activity, "启动", true, q.b.f637e);
                            final boolean z4 = i16;
                            aVarN.setEnabled(z4);
                            aVarN.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i17) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, a.j.r(calendarProvider, 40));
                            layoutParams.leftMargin = a.j.r(calendarProvider, 4);
                            linearLayout.addView(aVarN, layoutParams);
                            a.j.a(linearLayoutI3, linearLayout, 12, 4);
                            final int i18 = 1;
                            linearLayoutI3.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i18) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                    }
                                }
                            });
                            a.j.a(linearLayoutM7, linearLayoutI3, 0, 2);
                            i6 = 1;
                            i12 = 0;
                            it = it2;
                            i13 = -460036;
                        }
                        int i19 = i12;
                        int i110 = i6;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i110);
                        scrollView.setFillViewport(i110);
                        scrollView.addView(linearLayoutM7);
                        linearLayoutP.addView(scrollView, new LinearLayout.LayoutParams(-1, i19, 1.0f));
                        Dialog[] dialogArr = new Dialog[i110];
                        q.a aVarB1 = a.j.b0(calendarProvider, "关闭", null);
                        aVarB1.setGravity(17);
                        aVarB1.setTextColor(-7035976);
                        aVarB1.setOnClickListener(new d(i19, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, a.j.r(calendarProvider, 48));
                        layoutParams2.setMargins(a.j.r(calendarProvider, 12), i19, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        linearLayoutP.addView(aVarB1, layoutParams2);
                        dialogArr[i19] = a.j.W(calendarProvider, linearLayoutP);
                        return;
                    case 6:
                        int i111 = CalendarProvider.f531u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i112 = CalendarProvider.f531u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        this.f540i = aVarB0;
        q.a aVarB1 = a.j.b0(this, "输出子包到下载", q.b.f636d);
        final int i6 = 4;
        aVarB1.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CalendarProvider f274b;

            {
                this.f274b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7;
                int i8;
                int i9 = i6;
                int i10 = 1;
                CalendarProvider calendarProvider = this.f274b;
                switch (i9) {
                    case 0:
                        int i11 = CalendarProvider.f531u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        l.b bVar = calendarProvider.f549s;
                        if (bVar == null || calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, null);
                        x.i(calendarProvider.f532a, new p(calendarProvider, bVar, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, "正在读取配置…");
                        x.i(calendarProvider.f532a, new n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i12 = CalendarProvider.f531u;
                        calendarProvider.e();
                        return;
                    case 5:
                        l.b bVar2 = calendarProvider.f549s;
                        if (bVar2 == null) {
                            calendarProvider.g("请先选择 APK");
                            return;
                        }
                        List list = bVar2.f468i;
                        if (list.isEmpty()) {
                            calendarProvider.g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i13 = 0;
                        final b0.e eVar2 = new b0.e(calendarProvider, new l(calendarProvider, bVar2, i10), new l(calendarProvider, bVar2, i13));
                        Activity activity = (Activity) eVar2.f102a;
                        String str = bVar2.f462c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<l.a> listM0 = w.g.m0(list, new i(new h(0), 0));
                        LinearLayout linearLayoutP = a.j.p(calendarProvider);
                        linearLayoutP.addView(a.j.V(calendarProvider));
                        LinearLayout linearLayoutM6 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM6.setPadding(a.j.r(calendarProvider, 20), 0, a.j.r(calendarProvider, 20), a.j.r(calendarProvider, 12));
                        int i14 = -460036;
                        a.j.a(linearLayoutM6, a.j.d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM0.size();
                        if (listM0.isEmpty()) {
                            i7 = 1;
                            i8 = 0;
                        } else {
                            int i15 = 0;
                            for (l.a aVar : listM0) {
                                int i16 = i10;
                                if (aVar.f458b && aVar.f459c && (i15 = i15 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i10 = i16;
                            }
                            i7 = i10;
                            i8 = i15;
                        }
                        a.j.a(linearLayoutM6, a.j.d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i8 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        a.j.a(linearLayoutM6, a.j.d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutP.addView(linearLayoutM6, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM7 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM7.setPadding(a.j.r(calendarProvider, 12), 0, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        Iterator it = listM0.iterator();
                        while (it.hasNext()) {
                            final l.a aVar2 = (l.a) it.next();
                            boolean z2 = aVar2.f458b;
                            String str2 = aVar2.f457a;
                            boolean z3 = aVar2.f459c;
                            int i17 = (z2 && z3) ? i7 : i13;
                            g gVar = (z2 && z3) ? new g("可启动", -11870592, -15445203) : !z3 ? new g("已禁用", -278748, -9355502) : new g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutI3 = a.j.i(calendarProvider, 14);
                            LinearLayout linearLayoutS4 = a.j.S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, q0.k.l0(str2));
                            TextView textViewD5 = a.j.d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i14, 16);
                            textViewD5.setMaxLines(i7);
                            textViewD5.setEllipsize(TextUtils.TruncateAt.END);
                            a.j.c(linearLayoutS4, textViewD5, 0);
                            TextView textViewD6 = a.j.d0(activity, gVar.f266a, 11.0f, gVar.f267b, 16);
                            Iterator it2 = it;
                            textViewD6.setPadding(a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3), a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3));
                            textViewD6.setBackground(a.j.R(activity, gVar.f268c, 6.0f, null, 12));
                            linearLayoutS4.addView(textViewD6);
                            final int i18 = 0;
                            a.j.a(linearLayoutI3, linearLayoutS4, 0, 6);
                            TextView textViewD7 = a.j.d0(activity, str2, 12.0f, -7035976, 24);
                            textViewD7.setTextIsSelectable(true);
                            a.j.a(linearLayoutI3, textViewD7, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewN = a.j.n(activity, "复制", false, q.b.f641i);
                            viewN.setOnClickListener(new e(eVar2, aVar2, i18));
                            linearLayout.addView(viewN);
                            q.a aVarN = a.j.n(activity, "启动", true, q.b.f637e);
                            final boolean z4 = i17;
                            aVarN.setEnabled(z4);
                            aVarN.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i18) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, a.j.r(calendarProvider, 40));
                            layoutParams.leftMargin = a.j.r(calendarProvider, 4);
                            linearLayout.addView(aVarN, layoutParams);
                            a.j.a(linearLayoutI3, linearLayout, 12, 4);
                            final int i19 = 1;
                            linearLayoutI3.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i19) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar2);
                                            }
                                            break;
                                    }
                                }
                            });
                            a.j.a(linearLayoutM7, linearLayoutI3, 0, 2);
                            i7 = 1;
                            i13 = 0;
                            it = it2;
                            i14 = -460036;
                        }
                        int i110 = i13;
                        int i111 = i7;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i111);
                        scrollView.setFillViewport(i111);
                        scrollView.addView(linearLayoutM7);
                        linearLayoutP.addView(scrollView, new LinearLayout.LayoutParams(-1, i110, 1.0f));
                        Dialog[] dialogArr = new Dialog[i111];
                        q.a aVarB2 = a.j.b0(calendarProvider, "关闭", null);
                        aVarB2.setGravity(17);
                        aVarB2.setTextColor(-7035976);
                        aVarB2.setOnClickListener(new d(i110, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, a.j.r(calendarProvider, 48));
                        layoutParams2.setMargins(a.j.r(calendarProvider, 12), i110, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        linearLayoutP.addView(aVarB2, layoutParams2);
                        dialogArr[i110] = a.j.W(calendarProvider, linearLayoutP);
                        return;
                    case 6:
                        int i112 = CalendarProvider.f531u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i113 = CalendarProvider.f531u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        this.f541j = aVarB1;
        q.a aVar = this.f540i;
        if (aVar == null) {
            g.c("viewConfigButton");
            throw null;
        }
        a.j.a(linearLayoutI2, aVar, 0, 6);
        View viewQ = a.j.q(this);
        a.j.U(viewQ, 12, 0, 12, 0, 10);
        a.j.a(linearLayoutI2, viewQ, 0, 6);
        q.a aVar2 = this.f541j;
        if (aVar2 == null) {
            g.c("exportChildButton");
            throw null;
        }
        a.j.a(linearLayoutI2, aVar2, 0, 6);
        a.j.a(linearLayoutM2, linearLayoutI2, 10, 4);
        a.j.a(linearLayoutM2, a.j.T(this, "工具"), 28, 4);
        LinearLayout linearLayoutI3 = a.j.i(this, 8);
        q.a aVarB2 = a.j.b0(this, "选择 Activity 启动", q.b.f637e);
        aVarB2.setEnabled(false);
        final int i7 = 5;
        aVarB2.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CalendarProvider f274b;

            {
                this.f274b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8;
                int i9;
                int i10 = i7;
                int i11 = 1;
                CalendarProvider calendarProvider = this.f274b;
                switch (i10) {
                    case 0:
                        int i12 = CalendarProvider.f531u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        l.b bVar = calendarProvider.f549s;
                        if (bVar == null || calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, null);
                        x.i(calendarProvider.f532a, new p(calendarProvider, bVar, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, "正在读取配置…");
                        x.i(calendarProvider.f532a, new n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i13 = CalendarProvider.f531u;
                        calendarProvider.e();
                        return;
                    case 5:
                        l.b bVar2 = calendarProvider.f549s;
                        if (bVar2 == null) {
                            calendarProvider.g("请先选择 APK");
                            return;
                        }
                        List list = bVar2.f468i;
                        if (list.isEmpty()) {
                            calendarProvider.g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i14 = 0;
                        final b0.e eVar2 = new b0.e(calendarProvider, new l(calendarProvider, bVar2, i11), new l(calendarProvider, bVar2, i14));
                        Activity activity = (Activity) eVar2.f102a;
                        String str = bVar2.f462c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<l.a> listM0 = w.g.m0(list, new i(new h(0), 0));
                        LinearLayout linearLayoutP = a.j.p(calendarProvider);
                        linearLayoutP.addView(a.j.V(calendarProvider));
                        LinearLayout linearLayoutM6 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM6.setPadding(a.j.r(calendarProvider, 20), 0, a.j.r(calendarProvider, 20), a.j.r(calendarProvider, 12));
                        int i15 = -460036;
                        a.j.a(linearLayoutM6, a.j.d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM0.size();
                        if (listM0.isEmpty()) {
                            i8 = 1;
                            i9 = 0;
                        } else {
                            int i16 = 0;
                            for (l.a aVar3 : listM0) {
                                int i17 = i11;
                                if (aVar3.f458b && aVar3.f459c && (i16 = i16 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i11 = i17;
                            }
                            i8 = i11;
                            i9 = i16;
                        }
                        a.j.a(linearLayoutM6, a.j.d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i9 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        a.j.a(linearLayoutM6, a.j.d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutP.addView(linearLayoutM6, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM7 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM7.setPadding(a.j.r(calendarProvider, 12), 0, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        Iterator it = listM0.iterator();
                        while (it.hasNext()) {
                            final l.a aVar4 = (l.a) it.next();
                            boolean z2 = aVar4.f458b;
                            String str2 = aVar4.f457a;
                            boolean z3 = aVar4.f459c;
                            int i18 = (z2 && z3) ? i8 : i14;
                            g gVar = (z2 && z3) ? new g("可启动", -11870592, -15445203) : !z3 ? new g("已禁用", -278748, -9355502) : new g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutI4 = a.j.i(calendarProvider, 14);
                            LinearLayout linearLayoutS4 = a.j.S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, q0.k.l0(str2));
                            TextView textViewD5 = a.j.d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i15, 16);
                            textViewD5.setMaxLines(i8);
                            textViewD5.setEllipsize(TextUtils.TruncateAt.END);
                            a.j.c(linearLayoutS4, textViewD5, 0);
                            TextView textViewD6 = a.j.d0(activity, gVar.f266a, 11.0f, gVar.f267b, 16);
                            Iterator it2 = it;
                            textViewD6.setPadding(a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3), a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3));
                            textViewD6.setBackground(a.j.R(activity, gVar.f268c, 6.0f, null, 12));
                            linearLayoutS4.addView(textViewD6);
                            final int i19 = 0;
                            a.j.a(linearLayoutI4, linearLayoutS4, 0, 6);
                            TextView textViewD7 = a.j.d0(activity, str2, 12.0f, -7035976, 24);
                            textViewD7.setTextIsSelectable(true);
                            a.j.a(linearLayoutI4, textViewD7, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewN = a.j.n(activity, "复制", false, q.b.f641i);
                            viewN.setOnClickListener(new e(eVar2, aVar4, i19));
                            linearLayout.addView(viewN);
                            q.a aVarN = a.j.n(activity, "启动", true, q.b.f637e);
                            final boolean z4 = i18;
                            aVarN.setEnabled(z4);
                            aVarN.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i19) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar4);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar4);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, a.j.r(calendarProvider, 40));
                            layoutParams.leftMargin = a.j.r(calendarProvider, 4);
                            linearLayout.addView(aVarN, layoutParams);
                            a.j.a(linearLayoutI4, linearLayout, 12, 4);
                            final int i110 = 1;
                            linearLayoutI4.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i110) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar4);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar4);
                                            }
                                            break;
                                    }
                                }
                            });
                            a.j.a(linearLayoutM7, linearLayoutI4, 0, 2);
                            i8 = 1;
                            i14 = 0;
                            it = it2;
                            i15 = -460036;
                        }
                        int i111 = i14;
                        int i112 = i8;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i112);
                        scrollView.setFillViewport(i112);
                        scrollView.addView(linearLayoutM7);
                        linearLayoutP.addView(scrollView, new LinearLayout.LayoutParams(-1, i111, 1.0f));
                        Dialog[] dialogArr = new Dialog[i112];
                        q.a aVarB3 = a.j.b0(calendarProvider, "关闭", null);
                        aVarB3.setGravity(17);
                        aVarB3.setTextColor(-7035976);
                        aVarB3.setOnClickListener(new d(i111, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, a.j.r(calendarProvider, 48));
                        layoutParams2.setMargins(a.j.r(calendarProvider, 12), i111, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        linearLayoutP.addView(aVarB3, layoutParams2);
                        dialogArr[i111] = a.j.W(calendarProvider, linearLayoutP);
                        return;
                    case 6:
                        int i113 = CalendarProvider.f531u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i114 = CalendarProvider.f531u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        this.f539h = aVarB2;
        a.j.a(linearLayoutI3, aVarB2, 0, 6);
        View viewQ2 = a.j.q(this);
        a.j.U(viewQ2, 12, 0, 12, 0, 10);
        a.j.a(linearLayoutI3, viewQ2, 0, 6);
        q.a aVarB3 = a.j.b0(this, "打开无障碍设置", q.b.f640h);
        final int i8 = 6;
        aVarB3.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CalendarProvider f274b;

            {
                this.f274b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9;
                int i10;
                int i11 = i8;
                int i12 = 1;
                CalendarProvider calendarProvider = this.f274b;
                switch (i11) {
                    case 0:
                        int i13 = CalendarProvider.f531u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        l.b bVar = calendarProvider.f549s;
                        if (bVar == null || calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, null);
                        x.i(calendarProvider.f532a, new p(calendarProvider, bVar, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, "正在读取配置…");
                        x.i(calendarProvider.f532a, new n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i14 = CalendarProvider.f531u;
                        calendarProvider.e();
                        return;
                    case 5:
                        l.b bVar2 = calendarProvider.f549s;
                        if (bVar2 == null) {
                            calendarProvider.g("请先选择 APK");
                            return;
                        }
                        List list = bVar2.f468i;
                        if (list.isEmpty()) {
                            calendarProvider.g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i15 = 0;
                        final b0.e eVar2 = new b0.e(calendarProvider, new l(calendarProvider, bVar2, i12), new l(calendarProvider, bVar2, i15));
                        Activity activity = (Activity) eVar2.f102a;
                        String str = bVar2.f462c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<l.a> listM0 = w.g.m0(list, new i(new h(0), 0));
                        LinearLayout linearLayoutP = a.j.p(calendarProvider);
                        linearLayoutP.addView(a.j.V(calendarProvider));
                        LinearLayout linearLayoutM6 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM6.setPadding(a.j.r(calendarProvider, 20), 0, a.j.r(calendarProvider, 20), a.j.r(calendarProvider, 12));
                        int i16 = -460036;
                        a.j.a(linearLayoutM6, a.j.d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM0.size();
                        if (listM0.isEmpty()) {
                            i9 = 1;
                            i10 = 0;
                        } else {
                            int i17 = 0;
                            for (l.a aVar3 : listM0) {
                                int i18 = i12;
                                if (aVar3.f458b && aVar3.f459c && (i17 = i17 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i12 = i18;
                            }
                            i9 = i12;
                            i10 = i17;
                        }
                        a.j.a(linearLayoutM6, a.j.d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i10 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        a.j.a(linearLayoutM6, a.j.d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutP.addView(linearLayoutM6, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM7 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM7.setPadding(a.j.r(calendarProvider, 12), 0, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        Iterator it = listM0.iterator();
                        while (it.hasNext()) {
                            final l.a aVar4 = (l.a) it.next();
                            boolean z2 = aVar4.f458b;
                            String str2 = aVar4.f457a;
                            boolean z3 = aVar4.f459c;
                            int i19 = (z2 && z3) ? i9 : i15;
                            g gVar = (z2 && z3) ? new g("可启动", -11870592, -15445203) : !z3 ? new g("已禁用", -278748, -9355502) : new g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutI4 = a.j.i(calendarProvider, 14);
                            LinearLayout linearLayoutS4 = a.j.S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, q0.k.l0(str2));
                            TextView textViewD5 = a.j.d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i16, 16);
                            textViewD5.setMaxLines(i9);
                            textViewD5.setEllipsize(TextUtils.TruncateAt.END);
                            a.j.c(linearLayoutS4, textViewD5, 0);
                            TextView textViewD6 = a.j.d0(activity, gVar.f266a, 11.0f, gVar.f267b, 16);
                            Iterator it2 = it;
                            textViewD6.setPadding(a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3), a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3));
                            textViewD6.setBackground(a.j.R(activity, gVar.f268c, 6.0f, null, 12));
                            linearLayoutS4.addView(textViewD6);
                            final int i110 = 0;
                            a.j.a(linearLayoutI4, linearLayoutS4, 0, 6);
                            TextView textViewD7 = a.j.d0(activity, str2, 12.0f, -7035976, 24);
                            textViewD7.setTextIsSelectable(true);
                            a.j.a(linearLayoutI4, textViewD7, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewN = a.j.n(activity, "复制", false, q.b.f641i);
                            viewN.setOnClickListener(new e(eVar2, aVar4, i110));
                            linearLayout.addView(viewN);
                            q.a aVarN = a.j.n(activity, "启动", true, q.b.f637e);
                            final boolean z4 = i19;
                            aVarN.setEnabled(z4);
                            aVarN.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i110) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar4);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar4);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, a.j.r(calendarProvider, 40));
                            layoutParams.leftMargin = a.j.r(calendarProvider, 4);
                            linearLayout.addView(aVarN, layoutParams);
                            a.j.a(linearLayoutI4, linearLayout, 12, 4);
                            final int i111 = 1;
                            linearLayoutI4.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i111) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar4);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar4);
                                            }
                                            break;
                                    }
                                }
                            });
                            a.j.a(linearLayoutM7, linearLayoutI4, 0, 2);
                            i9 = 1;
                            i15 = 0;
                            it = it2;
                            i16 = -460036;
                        }
                        int i112 = i15;
                        int i113 = i9;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i113);
                        scrollView.setFillViewport(i113);
                        scrollView.addView(linearLayoutM7);
                        linearLayoutP.addView(scrollView, new LinearLayout.LayoutParams(-1, i112, 1.0f));
                        Dialog[] dialogArr = new Dialog[i113];
                        q.a aVarB4 = a.j.b0(calendarProvider, "关闭", null);
                        aVarB4.setGravity(17);
                        aVarB4.setTextColor(-7035976);
                        aVarB4.setOnClickListener(new d(i112, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, a.j.r(calendarProvider, 48));
                        layoutParams2.setMargins(a.j.r(calendarProvider, 12), i112, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        linearLayoutP.addView(aVarB4, layoutParams2);
                        dialogArr[i112] = a.j.W(calendarProvider, linearLayoutP);
                        return;
                    case 6:
                        int i114 = CalendarProvider.f531u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i115 = CalendarProvider.f531u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        a.j.a(linearLayoutI3, aVarB3, 0, 6);
        View viewQ3 = a.j.q(this);
        a.j.U(viewQ3, 12, 0, 12, 0, 10);
        a.j.a(linearLayoutI3, viewQ3, 0, 6);
        q.a aVarB4 = a.j.b0(this, "统计上报调试", q.b.f639g);
        final int i9 = 7;
        aVarB4.setOnClickListener(new View.OnClickListener(this) { // from class: h.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CalendarProvider f274b;

            {
                this.f274b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i10;
                int i11;
                int i12 = i9;
                int i13 = 1;
                CalendarProvider calendarProvider = this.f274b;
                switch (i12) {
                    case 0:
                        int i14 = CalendarProvider.f531u;
                        calendarProvider.finish();
                        return;
                    case 1:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("*/*");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/vnd.android.package-archive", "application/octet-stream"});
                        calendarProvider.startActivityForResult(intent, 7301);
                        return;
                    case 2:
                        l.b bVar = calendarProvider.f549s;
                        if (bVar == null || calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, null);
                        x.i(calendarProvider.f532a, new p(calendarProvider, bVar, null, 1), 3);
                        return;
                    case 3:
                        if (calendarProvider.f535d.b() || calendarProvider.f550t) {
                            return;
                        }
                        calendarProvider.f(true, "正在读取配置…");
                        x.i(calendarProvider.f532a, new n(calendarProvider, null, 1), 3);
                        return;
                    case 4:
                        int i15 = CalendarProvider.f531u;
                        calendarProvider.e();
                        return;
                    case 5:
                        l.b bVar2 = calendarProvider.f549s;
                        if (bVar2 == null) {
                            calendarProvider.g("请先选择 APK");
                            return;
                        }
                        List list = bVar2.f468i;
                        if (list.isEmpty()) {
                            calendarProvider.g("所选 APK 未声明 Activity");
                            return;
                        }
                        int i16 = 0;
                        final b0.e eVar2 = new b0.e(calendarProvider, new l(calendarProvider, bVar2, i13), new l(calendarProvider, bVar2, i16));
                        Activity activity = (Activity) eVar2.f102a;
                        String str = bVar2.f462c;
                        if (list.isEmpty()) {
                            return;
                        }
                        List<l.a> listM0 = w.g.m0(list, new i(new h(0), 0));
                        LinearLayout linearLayoutP = a.j.p(calendarProvider);
                        linearLayoutP.addView(a.j.V(calendarProvider));
                        LinearLayout linearLayoutM6 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM6.setPadding(a.j.r(calendarProvider, 20), 0, a.j.r(calendarProvider, 20), a.j.r(calendarProvider, 12));
                        int i17 = -460036;
                        a.j.a(linearLayoutM6, a.j.d0(calendarProvider, "选择 Activity", 20.0f, -460036, 16), 0, 6);
                        int size = listM0.size();
                        if (listM0.isEmpty()) {
                            i10 = 1;
                            i11 = 0;
                        } else {
                            int i18 = 0;
                            for (l.a aVar3 : listM0) {
                                int i19 = i13;
                                if (aVar3.f458b && aVar3.f459c && (i18 = i18 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                                i13 = i19;
                            }
                            i10 = i13;
                            i11 = i18;
                        }
                        a.j.a(linearLayoutM6, a.j.d0(calendarProvider, str + " · 共 " + size + " 个，其中 " + i11 + " 个可启动", 13.0f, -7035976, 24), 4, 4);
                        a.j.a(linearLayoutM6, a.j.d0(activity, "可启动项排在前面。点「启动」直接打开；点「复制」复制完整组件名。", 12.0f, -7035976, 24), 8, 4);
                        linearLayoutP.addView(linearLayoutM6, new LinearLayout.LayoutParams(-1, -2));
                        LinearLayout linearLayoutM7 = a.j.m(calendarProvider, 0, 3);
                        linearLayoutM7.setPadding(a.j.r(calendarProvider, 12), 0, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        Iterator it = listM0.iterator();
                        while (it.hasNext()) {
                            final l.a aVar4 = (l.a) it.next();
                            boolean z2 = aVar4.f458b;
                            String str2 = aVar4.f457a;
                            boolean z3 = aVar4.f459c;
                            int i110 = (z2 && z3) ? i10 : i16;
                            g gVar = (z2 && z3) ? new g("可启动", -11870592, -15445203) : !z3 ? new g("已禁用", -278748, -9355502) : new g("未导出", -1096636, -8446691);
                            LinearLayout linearLayoutI4 = a.j.i(calendarProvider, 14);
                            LinearLayout linearLayoutS4 = a.j.S(calendarProvider);
                            int iLastIndexOf = str2.lastIndexOf(46, q0.k.l0(str2));
                            TextView textViewD5 = a.j.d0(activity, (iLastIndexOf < 0 || iLastIndexOf >= str2.length() + (-1)) ? str2 : str2.substring(iLastIndexOf + 1), 15.0f, i17, 16);
                            textViewD5.setMaxLines(i10);
                            textViewD5.setEllipsize(TextUtils.TruncateAt.END);
                            a.j.c(linearLayoutS4, textViewD5, 0);
                            TextView textViewD6 = a.j.d0(activity, gVar.f266a, 11.0f, gVar.f267b, 16);
                            Iterator it2 = it;
                            textViewD6.setPadding(a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3), a.j.r(calendarProvider, 10), a.j.r(calendarProvider, 3));
                            textViewD6.setBackground(a.j.R(activity, gVar.f268c, 6.0f, null, 12));
                            linearLayoutS4.addView(textViewD6);
                            final int i111 = 0;
                            a.j.a(linearLayoutI4, linearLayoutS4, 0, 6);
                            TextView textViewD7 = a.j.d0(activity, str2, 12.0f, -7035976, 24);
                            textViewD7.setTextIsSelectable(true);
                            a.j.a(linearLayoutI4, textViewD7, 6, 4);
                            LinearLayout linearLayout = new LinearLayout(calendarProvider);
                            linearLayout.setOrientation(0);
                            linearLayout.setGravity(8388613);
                            View viewN = a.j.n(activity, "复制", false, q.b.f641i);
                            viewN.setOnClickListener(new e(eVar2, aVar4, i111));
                            linearLayout.addView(viewN);
                            q.a aVarN = a.j.n(activity, "启动", true, q.b.f637e);
                            final boolean z4 = i110;
                            aVarN.setEnabled(z4);
                            aVarN.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i111) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar4);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar4);
                                            }
                                            break;
                                    }
                                }
                            });
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, a.j.r(calendarProvider, 40));
                            layoutParams.leftMargin = a.j.r(calendarProvider, 4);
                            linearLayout.addView(aVarN, layoutParams);
                            a.j.a(linearLayoutI4, linearLayout, 12, 4);
                            final int i112 = 1;
                            linearLayoutI4.setOnClickListener(new View.OnClickListener() { // from class: h.f
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    switch (i112) {
                                        case 0:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar4);
                                            }
                                            break;
                                        default:
                                            if (z4) {
                                                ((l) eVar2.f103b).l(aVar4);
                                            }
                                            break;
                                    }
                                }
                            });
                            a.j.a(linearLayoutM7, linearLayoutI4, 0, 2);
                            i10 = 1;
                            i16 = 0;
                            it = it2;
                            i17 = -460036;
                        }
                        int i113 = i16;
                        int i114 = i10;
                        ScrollView scrollView = new ScrollView(calendarProvider);
                        scrollView.setOverScrollMode(i114);
                        scrollView.setFillViewport(i114);
                        scrollView.addView(linearLayoutM7);
                        linearLayoutP.addView(scrollView, new LinearLayout.LayoutParams(-1, i113, 1.0f));
                        Dialog[] dialogArr = new Dialog[i114];
                        q.a aVarB5 = a.j.b0(calendarProvider, "关闭", null);
                        aVarB5.setGravity(17);
                        aVarB5.setTextColor(-7035976);
                        aVarB5.setOnClickListener(new d(i113, dialogArr));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, a.j.r(calendarProvider, 48));
                        layoutParams2.setMargins(a.j.r(calendarProvider, 12), i113, a.j.r(calendarProvider, 12), a.j.r(calendarProvider, 8));
                        linearLayoutP.addView(aVarB5, layoutParams2);
                        dialogArr[i113] = a.j.W(calendarProvider, linearLayoutP);
                        return;
                    case 6:
                        int i115 = CalendarProvider.f531u;
                        try {
                            calendarProvider.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                            return;
                        } catch (RuntimeException unused) {
                            calendarProvider.g("无法打开无障碍设置");
                            return;
                        }
                    default:
                        int i116 = CalendarProvider.f531u;
                        calendarProvider.startActivity(new Intent(calendarProvider, (Class<?>) SecureRepository.class));
                        return;
                }
            }
        });
        a.j.a(linearLayoutI3, aVarB4, 0, 6);
        a.j.a(linearLayoutM2, linearLayoutI3, 10, 4);
        TextView textViewD5 = a.j.d0(this, "可查看母包配置 JSON，或将子包导出到系统下载目录。在 Activity 列表中可一键启动或复制组件名。安装权限需在系统设置中授予本应用。", 12.0f, -7035976, 24);
        textViewD5.setLineSpacing(a.j.s(this, 2.0f), 1.0f);
        a.j.a(linearLayoutM2, textViewD5, 16, 4);
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setOverScrollMode(1);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.addView(linearLayoutM2);
        linearLayoutM.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        setContentView(linearLayoutM);
        a.j.f(linearLayoutM);
        h.j jVar = (h.j) this.f534c.getValue();
        jVar.getClass();
        File file = new File(jVar.f272a, "selected.apk");
        if (!file.isFile() || file.length() <= 0) {
            file = null;
        }
        if (file == null) {
            d(q.f292b, "尚未选择 APK，点下方按钮开始");
            return;
        }
        f(true, null);
        x.i(this.f532a, new p(this, file, null, 2), 3);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        x.b(this.f532a);
        this.f535d.d();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i2, strArr, iArr);
        if (i2 != 7302) {
            return;
        }
        Integer numValueOf = iArr.length == 0 ? null : Integer.valueOf(iArr[0]);
        if (numValueOf != null && numValueOf.intValue() == 0) {
            e();
        } else {
            c(q.f295e, "需要存储权限才能写入系统下载目录");
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        a.j.g(this);
        this.f535d.e();
        h();
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        this.f535d.f();
    }

    @Override // android.app.Activity
    public final void onStop() {
        n nVar = this.f535d;
        nVar.a().f55l = false;
        d dVar = nVar.f86f;
        if (dVar != null) {
            x.b(dVar);
        }
        nVar.f86f = null;
        super.onStop();
    }
}

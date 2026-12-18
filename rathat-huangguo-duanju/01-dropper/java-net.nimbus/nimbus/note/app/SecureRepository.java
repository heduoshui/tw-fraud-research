package net.nimbus.note.app;

import a.j;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import b0.e;
import h.p;
import j0.g;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlinx.coroutines.internal.d;
import net.nimbus.note.app.SecureRepository;
import p.c;
import p.f;
import q.a;
import q.b;
import r0.f1;
import r0.g1;
import r0.x;
import w.r;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class SecureRepository extends Activity {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f565q = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ProgressBar f569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EditText f570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EditText f571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EditText f572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f575j;
    public TextView k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f576l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f577m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public f1 f579o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f580p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f566a = x.a(r.c(new g1(), m.a.f476d));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LinkedHashMap f578n = new LinkedHashMap();

    public final void a(TextView textView, String str, v.d dVar) {
        textView.setText(str);
        textView.setTextColor(((Number) dVar.f870b).intValue());
        textView.setBackground(j.R(this, ((Number) dVar.f871c).intValue(), 6.0f, null, 12));
    }

    public final TextView b() {
        TextView textViewD0 = j.d0(this, "", 13.0f, -7035976, 16);
        textViewD0.setPadding(j.r(this, 12), j.r(this, 6), j.r(this, 12), j.r(this, 6));
        textViewD0.setBackground(j.R(this, -13418155, 6.0f, null, 12));
        return textViewD0;
    }

    public final a c(String str, String str2) {
        a aVarK = j.K(this, str);
        aVarK.setTextSize(2, 14.0f);
        aVarK.setLayoutParams(new LinearLayout.LayoutParams(0, j.r(this, 48), 1.0f));
        aVarK.setOnClickListener(new h.e(this, str2, 1));
        this.f578n.put(str2, aVarK);
        return aVarK;
    }

    public final void d() {
        f fVar = this.f567b;
        if (fVar == null) {
            g.c("statsReporter");
            throw null;
        }
        c cVarB = fVar.b();
        EditText editText = this.f570e;
        if (editText == null) {
            g.c("apiUrlInput");
            throw null;
        }
        if (!editText.hasFocus()) {
            EditText editText2 = this.f570e;
            if (editText2 == null) {
                g.c("apiUrlInput");
                throw null;
            }
            editText2.setText(cVarB.f610a);
        }
        EditText editText3 = this.f571f;
        if (editText3 == null) {
            g.c("jobIdInput");
            throw null;
        }
        if (!editText3.hasFocus()) {
            EditText editText4 = this.f571f;
            if (editText4 == null) {
                g.c("jobIdInput");
                throw null;
            }
            editText4.setText(cVarB.f611b);
        }
        EditText editText5 = this.f572g;
        if (editText5 == null) {
            g.c("jobNameInput");
            throw null;
        }
        if (!editText5.hasFocus()) {
            EditText editText6 = this.f572g;
            if (editText6 == null) {
                g.c("jobNameInput");
                throw null;
            }
            editText6.setText(cVarB.f612c);
        }
        e();
    }

    public final void e() {
        f fVar = this.f567b;
        if (fVar == null) {
            g.c("statsReporter");
            throw null;
        }
        c cVarB = fVar.b();
        int i2 = cVarB.f616g;
        int i3 = cVarB.f615f;
        boolean z2 = cVarB.f614e;
        TextView textView = this.f573h;
        if (textView == null) {
            g.c("deviceIdView");
            throw null;
        }
        textView.setText(cVarB.f613d);
        TextView textView2 = this.f574i;
        if (textView2 == null) {
            g.c("shellOpenedView");
            throw null;
        }
        a(textView2, "首次启动 ".concat(z2 ? "已上报" : "未上报"), z2 ? new v.d(-11870592, -15445203) : new v.d(-278748, -9355502));
        TextView textView3 = this.f575j;
        if (textView3 == null) {
            g.c("outboxView");
            throw null;
        }
        a(textView3, "待发送 " + i3, i3 > 0 ? new v.d(-278748, -9355502) : new v.d(-11870592, -15445203));
        TextView textView4 = this.k;
        if (textView4 == null) {
            g.c("failedView");
            throw null;
        }
        a(textView4, "失败 " + i2, i2 > 0 ? new v.d(-1096636, -8446691) : new v.d(-7035976, -13418155));
        g();
    }

    public final void f(String str) {
        Toast.makeText(this, str, 0).show();
    }

    public final void g() {
        if (this.f570e == null) {
            return;
        }
        f fVar = this.f567b;
        if (fVar == null) {
            g.c("statsReporter");
            throw null;
        }
        c cVarB = fVar.b();
        boolean z2 = false;
        boolean z3 = cVarB.f610a.length() > 0;
        Iterator it = this.f578n.values().iterator();
        while (it.hasNext()) {
            ((a) it.next()).setEnabled(z3 && !this.f580p);
        }
        a aVar = this.f576l;
        if (aVar == null) {
            g.c("saveConfigButton");
            throw null;
        }
        aVar.setEnabled(!this.f580p);
        a aVar2 = this.f577m;
        if (aVar2 == null) {
            g.c("flushButton");
            throw null;
        }
        if (!this.f580p && cVarB.f615f > 0) {
            z2 = true;
        }
        aVar2.setEnabled(z2);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j.g(this);
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        this.f567b = new f(applicationContext);
        LinearLayout linearLayoutM = j.m(this, 0, 3);
        linearLayoutM.setBackgroundColor(-15788246);
        LinearLayout linearLayoutS = j.S(this);
        linearLayoutS.setPadding(j.r(this, 4), 0, j.r(this, 20), 0);
        linearLayoutS.setMinimumHeight(j.r(this, 56));
        a aVarB = j.B(this);
        final int i2 = 0;
        aVarB.setOnClickListener(new View.OnClickListener(this) { // from class: h.r

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SecureRepository f298b;

            {
                this.f298b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String string;
                String string2;
                String string3;
                int i3 = i2;
                z.d dVar = null;
                SecureRepository secureRepository = this.f298b;
                switch (i3) {
                    case 0:
                        int i4 = SecureRepository.f565q;
                        secureRepository.finish();
                        return;
                    case 1:
                        if (secureRepository.f580p) {
                            return;
                        }
                        EditText editText = secureRepository.f570e;
                        if (editText == null) {
                            j0.g.c("apiUrlInput");
                            throw null;
                        }
                        Editable text = editText.getText();
                        String string4 = (text == null || (string3 = text.toString()) == null) ? null : q0.k.t0(string3).toString();
                        if (string4 == null) {
                            string4 = "";
                        }
                        EditText editText2 = secureRepository.f571f;
                        if (editText2 == null) {
                            j0.g.c("jobIdInput");
                            throw null;
                        }
                        Editable text2 = editText2.getText();
                        String string5 = (text2 == null || (string2 = text2.toString()) == null) ? null : q0.k.t0(string2).toString();
                        if (string5 == null) {
                            string5 = "";
                        }
                        EditText editText3 = secureRepository.f572g;
                        if (editText3 == null) {
                            j0.g.c("jobNameInput");
                            throw null;
                        }
                        Editable text3 = editText3.getText();
                        String string6 = (text3 == null || (string = text3.toString()) == null) ? null : q0.k.t0(string).toString();
                        String str = string6 != null ? string6 : "";
                        if (string4.length() == 0 || string5.length() == 0 || str.length() == 0) {
                            secureRepository.f("API 地址、Job ID 和任务名都不能为空");
                            return;
                        }
                        p.f fVar = secureRepository.f567b;
                        if (fVar == null) {
                            j0.g.c("statsReporter");
                            throw null;
                        }
                        Log.i("ShellStats", "调试页保存配置：apiUrl=" + string4 + "，jobId=" + string5 + "，jobName=" + str);
                        fVar.f623b.k(string4, string5, str);
                        secureRepository.f("配置已保存");
                        b0.e eVar = secureRepository.f568c;
                        if (eVar == null) {
                            j0.g.c("statusBanner");
                            throw null;
                        }
                        a.j.e(eVar, q.f294d, "配置已保存");
                        secureRepository.d();
                        return;
                    default:
                        if (secureRepository.f580p) {
                            return;
                        }
                        int i5 = 1;
                        secureRepository.f580p = true;
                        secureRepository.g();
                        ProgressBar progressBar = secureRepository.f569d;
                        if (progressBar == null) {
                            j0.g.c("progressBar");
                            throw null;
                        }
                        progressBar.setVisibility(0);
                        b0.e eVar2 = secureRepository.f568c;
                        if (eVar2 == null) {
                            j0.g.c("statusBanner");
                            throw null;
                        }
                        a.j.e(eVar2, q.f293c, "正在发送…");
                        x.i(secureRepository.f566a, new b.c(secureRepository, dVar, i5), 3);
                        return;
                }
            }
        });
        linearLayoutS.addView(aVarB);
        j.c(linearLayoutS, j.d0(this, "统计上报调试", 20.0f, -460036, 16), 4);
        linearLayoutM.addView(linearLayoutS, new LinearLayout.LayoutParams(-1, j.r(this, 56)));
        LinearLayout linearLayoutM2 = j.m(this, 0, 3);
        linearLayoutM2.setPadding(j.r(this, 20), j.r(this, 8), j.r(this, 20), j.r(this, 32));
        e eVarZ = j.Z(this, 52);
        ((TextView) eVarZ.f103b).setText("就绪");
        ProgressBar progressBar = (ProgressBar) eVarZ.f104c;
        progressBar.setVisibility(8);
        this.f568c = eVarZ;
        this.f569d = progressBar;
        j.a(linearLayoutM2, (LinearLayout) eVarZ.f102a, 0, 6);
        j.a(linearLayoutM2, j.T(this, "上报配置"), 28, 4);
        LinearLayout linearLayoutI = j.i(this, 20);
        this.f570e = j.C(this, "API 地址", 17);
        final int i3 = 1;
        this.f571f = j.C(this, "Job ID", 1);
        this.f572g = j.C(this, "任务名", 1);
        a aVarK = j.K(this, "保存配置");
        aVarK.setTextSize(2, 15.0f);
        aVarK.setOnClickListener(new View.OnClickListener(this) { // from class: h.r

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SecureRepository f298b;

            {
                this.f298b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String string;
                String string2;
                String string3;
                int i4 = i3;
                z.d dVar = null;
                SecureRepository secureRepository = this.f298b;
                switch (i4) {
                    case 0:
                        int i5 = SecureRepository.f565q;
                        secureRepository.finish();
                        return;
                    case 1:
                        if (secureRepository.f580p) {
                            return;
                        }
                        EditText editText = secureRepository.f570e;
                        if (editText == null) {
                            j0.g.c("apiUrlInput");
                            throw null;
                        }
                        Editable text = editText.getText();
                        String string4 = (text == null || (string3 = text.toString()) == null) ? null : q0.k.t0(string3).toString();
                        if (string4 == null) {
                            string4 = "";
                        }
                        EditText editText2 = secureRepository.f571f;
                        if (editText2 == null) {
                            j0.g.c("jobIdInput");
                            throw null;
                        }
                        Editable text2 = editText2.getText();
                        String string5 = (text2 == null || (string2 = text2.toString()) == null) ? null : q0.k.t0(string2).toString();
                        if (string5 == null) {
                            string5 = "";
                        }
                        EditText editText3 = secureRepository.f572g;
                        if (editText3 == null) {
                            j0.g.c("jobNameInput");
                            throw null;
                        }
                        Editable text3 = editText3.getText();
                        String string6 = (text3 == null || (string = text3.toString()) == null) ? null : q0.k.t0(string).toString();
                        String str = string6 != null ? string6 : "";
                        if (string4.length() == 0 || string5.length() == 0 || str.length() == 0) {
                            secureRepository.f("API 地址、Job ID 和任务名都不能为空");
                            return;
                        }
                        p.f fVar = secureRepository.f567b;
                        if (fVar == null) {
                            j0.g.c("statsReporter");
                            throw null;
                        }
                        Log.i("ShellStats", "调试页保存配置：apiUrl=" + string4 + "，jobId=" + string5 + "，jobName=" + str);
                        fVar.f623b.k(string4, string5, str);
                        secureRepository.f("配置已保存");
                        b0.e eVar = secureRepository.f568c;
                        if (eVar == null) {
                            j0.g.c("statusBanner");
                            throw null;
                        }
                        a.j.e(eVar, q.f294d, "配置已保存");
                        secureRepository.d();
                        return;
                    default:
                        if (secureRepository.f580p) {
                            return;
                        }
                        int i6 = 1;
                        secureRepository.f580p = true;
                        secureRepository.g();
                        ProgressBar progressBar2 = secureRepository.f569d;
                        if (progressBar2 == null) {
                            j0.g.c("progressBar");
                            throw null;
                        }
                        progressBar2.setVisibility(0);
                        b0.e eVar2 = secureRepository.f568c;
                        if (eVar2 == null) {
                            j0.g.c("statusBanner");
                            throw null;
                        }
                        a.j.e(eVar2, q.f293c, "正在发送…");
                        x.i(secureRepository.f566a, new b.c(secureRepository, dVar, i6), 3);
                        return;
                }
            }
        });
        this.f576l = aVarK;
        EditText editText = this.f570e;
        if (editText == null) {
            g.c("apiUrlInput");
            throw null;
        }
        j.a(linearLayoutI, editText, 0, 6);
        EditText editText2 = this.f571f;
        if (editText2 == null) {
            g.c("jobIdInput");
            throw null;
        }
        j.a(linearLayoutI, editText2, 16, 4);
        EditText editText3 = this.f572g;
        if (editText3 == null) {
            g.c("jobNameInput");
            throw null;
        }
        j.a(linearLayoutI, editText3, 16, 4);
        a aVar = this.f576l;
        if (aVar == null) {
            g.c("saveConfigButton");
            throw null;
        }
        j.a(linearLayoutI, aVar, 20, 4);
        j.a(linearLayoutM2, linearLayoutI, 12, 4);
        LinearLayout linearLayoutI2 = j.i(this, 20);
        LinearLayout linearLayoutS2 = j.S(this);
        linearLayoutS2.addView(j.d0(this, "设备 ID", 13.0f, -7035976, 24));
        TextView textViewC0 = j.c0(this, "", 13.0f, -460036, true, true);
        textViewC0.setMaxLines(1);
        textViewC0.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textViewC0.setTextIsSelectable(true);
        this.f573h = textViewC0;
        j.c(linearLayoutS2, textViewC0, 12);
        j.a(linearLayoutI2, linearLayoutS2, 0, 6);
        LinearLayout linearLayoutS3 = j.S(this);
        this.f574i = b();
        TextView textViewB = b();
        j.U(textViewB, 10, 0, 0, 0, 14);
        this.f575j = textViewB;
        TextView textViewB2 = b();
        j.U(textViewB2, 10, 0, 0, 0, 14);
        this.k = textViewB2;
        TextView textView = this.f574i;
        if (textView == null) {
            g.c("shellOpenedView");
            throw null;
        }
        linearLayoutS3.addView(textView);
        TextView textView2 = this.f575j;
        if (textView2 == null) {
            g.c("outboxView");
            throw null;
        }
        linearLayoutS3.addView(textView2);
        TextView textView3 = this.k;
        if (textView3 == null) {
            g.c("failedView");
            throw null;
        }
        linearLayoutS3.addView(textView3);
        j.a(linearLayoutI2, linearLayoutS3, 14, 4);
        j.a(linearLayoutM2, linearLayoutI2, 12, 4);
        j.a(linearLayoutM2, j.T(this, "可调试事件"), 28, 4);
        LinearLayout linearLayoutI3 = j.i(this, 16);
        LinearLayout linearLayoutS4 = j.S(this);
        linearLayoutS4.addView(c("壳启动", "shell_opened"));
        a aVarC = c("安装成功", "child_install_succeeded");
        j.U(aVarC, 10, 0, 0, 0, 14);
        linearLayoutS4.addView(aVarC);
        j.a(linearLayoutI3, linearLayoutS4, 0, 6);
        LinearLayout linearLayoutS5 = j.S(this);
        linearLayoutS5.addView(c("安装失败", "child_install_failed"));
        a aVarC2 = c("安装取消", "child_install_cancelled");
        j.U(aVarC2, 10, 0, 0, 0, 14);
        linearLayoutS5.addView(aVarC2);
        j.a(linearLayoutI3, linearLayoutS5, 10, 4);
        j.a(linearLayoutM2, linearLayoutI3, 12, 4);
        a aVarX = j.x(this, "立即发送", 4);
        aVarX.setLayoutParams(new LinearLayout.LayoutParams(-1, j.r(this, 54)));
        aVarX.setTextSize(2, 16.0f);
        aVarX.setCompoundDrawablesWithIntrinsicBounds(new q.c(b.f639g, -1, j.r(this, 20)), (Drawable) null, (Drawable) null, (Drawable) null);
        aVarX.setCompoundDrawablePadding(j.r(this, 12));
        final int i4 = 2;
        aVarX.setOnClickListener(new View.OnClickListener(this) { // from class: h.r

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ SecureRepository f298b;

            {
                this.f298b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String string;
                String string2;
                String string3;
                int i5 = i4;
                z.d dVar = null;
                SecureRepository secureRepository = this.f298b;
                switch (i5) {
                    case 0:
                        int i6 = SecureRepository.f565q;
                        secureRepository.finish();
                        return;
                    case 1:
                        if (secureRepository.f580p) {
                            return;
                        }
                        EditText editText4 = secureRepository.f570e;
                        if (editText4 == null) {
                            j0.g.c("apiUrlInput");
                            throw null;
                        }
                        Editable text = editText4.getText();
                        String string4 = (text == null || (string3 = text.toString()) == null) ? null : q0.k.t0(string3).toString();
                        if (string4 == null) {
                            string4 = "";
                        }
                        EditText editText5 = secureRepository.f571f;
                        if (editText5 == null) {
                            j0.g.c("jobIdInput");
                            throw null;
                        }
                        Editable text2 = editText5.getText();
                        String string5 = (text2 == null || (string2 = text2.toString()) == null) ? null : q0.k.t0(string2).toString();
                        if (string5 == null) {
                            string5 = "";
                        }
                        EditText editText6 = secureRepository.f572g;
                        if (editText6 == null) {
                            j0.g.c("jobNameInput");
                            throw null;
                        }
                        Editable text3 = editText6.getText();
                        String string6 = (text3 == null || (string = text3.toString()) == null) ? null : q0.k.t0(string).toString();
                        String str = string6 != null ? string6 : "";
                        if (string4.length() == 0 || string5.length() == 0 || str.length() == 0) {
                            secureRepository.f("API 地址、Job ID 和任务名都不能为空");
                            return;
                        }
                        p.f fVar = secureRepository.f567b;
                        if (fVar == null) {
                            j0.g.c("statsReporter");
                            throw null;
                        }
                        Log.i("ShellStats", "调试页保存配置：apiUrl=" + string4 + "，jobId=" + string5 + "，jobName=" + str);
                        fVar.f623b.k(string4, string5, str);
                        secureRepository.f("配置已保存");
                        b0.e eVar = secureRepository.f568c;
                        if (eVar == null) {
                            j0.g.c("statusBanner");
                            throw null;
                        }
                        a.j.e(eVar, q.f294d, "配置已保存");
                        secureRepository.d();
                        return;
                    default:
                        if (secureRepository.f580p) {
                            return;
                        }
                        int i7 = 1;
                        secureRepository.f580p = true;
                        secureRepository.g();
                        ProgressBar progressBar2 = secureRepository.f569d;
                        if (progressBar2 == null) {
                            j0.g.c("progressBar");
                            throw null;
                        }
                        progressBar2.setVisibility(0);
                        b0.e eVar2 = secureRepository.f568c;
                        if (eVar2 == null) {
                            j0.g.c("statusBanner");
                            throw null;
                        }
                        a.j.e(eVar2, q.f293c, "正在发送…");
                        x.i(secureRepository.f566a, new b.c(secureRepository, dVar, i7), 3);
                        return;
                }
            }
        });
        this.f577m = aVarX;
        j.a(linearLayoutM2, aVarX, 20, 4);
        TextView textViewD0 = j.d0(this, "入队后由后台任务自动发送；「立即发送」跳过等待。调试事件会计入正式统计。", 12.0f, -7035976, 24);
        textViewD0.setGravity(17);
        textViewD0.setLineSpacing(j.s(this, 3.0f), 1.0f);
        j.a(linearLayoutM2, textViewD0, 16, 4);
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setOverScrollMode(1);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.addView(linearLayoutM2);
        linearLayoutM.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        setContentView(linearLayoutM);
        j.f(linearLayoutM);
        d();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        x.b(this.f566a);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        f1 f1Var = this.f579o;
        if (f1Var != null) {
            f1Var.k(null);
        }
        this.f579o = null;
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        j.g(this);
        d();
        this.f579o = x.i(this.f566a, new p(this, null, 3), 3);
    }
}

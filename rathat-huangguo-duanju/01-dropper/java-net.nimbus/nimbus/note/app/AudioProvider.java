package net.nimbus.note.app;

import a.j;
import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import h.d;
import j0.g;
import q0.k;
import t.a;
import t.c;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class AudioProvider extends Activity {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f525f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f526a = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinearLayout f529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f530e;

    public final void a(String str) {
        if (this.f530e) {
            return;
        }
        this.f530e = true;
        Log.i("WebUrlActivity", str + "，距页面创建 " + (SystemClock.elapsedRealtime() - this.f526a) + "ms");
        LinearLayout linearLayout = this.f528c;
        if (linearLayout != null) {
            j.v(linearLayout);
        } else {
            g.c("loadingView");
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        c cVar = this.f527b;
        if (cVar != null) {
            WebView webView = cVar.f786a;
            if (webView.canGoBack()) {
                webView.goBack();
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("net.nimbus.note.app.extra.WEB_URL");
        String string = stringExtra != null ? k.t0(stringExtra).toString() : null;
        if (string == null) {
            string = "";
        }
        if (!a.a(string)) {
            Log.w("WebUrlActivity", "远程页面地址无效：".concat(string));
            finish();
            return;
        }
        long longExtra = getIntent().getLongExtra("net.nimbus.note.app.extra.LAUNCHED_AT", 0L);
        Long lValueOf = Long.valueOf(longExtra);
        if (longExtra <= 0) {
            lValueOf = null;
        }
        long j2 = this.f526a;
        if (lValueOf != null) {
            Log.i("WebUrlActivity", "网页页创建，距路由页创建 " + (j2 - lValueOf.longValue()) + "ms");
        }
        j.g(this);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(-15788246);
        FrameLayout frameLayout2 = new FrameLayout(this);
        this.f528c = j.I(this);
        LinearLayout linearLayoutM = j.m(this, 24, 2);
        linearLayoutM.setGravity(17);
        linearLayoutM.setBackgroundColor(-15788246);
        linearLayoutM.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        j.a(linearLayoutM, j.d0(this, "网页加载失败，请检查网络后重试", 15.0f, -7035976, 24), 0, 6);
        q.a aVarX = j.x(this, "重新加载", 6);
        aVarX.setOnClickListener(new d(2, this));
        j.a(linearLayoutM, aVarX, 20, 4);
        linearLayoutM.setVisibility(8);
        this.f529d = linearLayoutM;
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        View view = this.f528c;
        if (view == null) {
            g.c("loadingView");
            throw null;
        }
        frameLayout.addView(view);
        View view2 = this.f529d;
        if (view2 == null) {
            g.c("errorView");
            throw null;
        }
        frameLayout.addView(view2);
        setContentView(frameLayout);
        j.f(frameLayout);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        c cVar = new c(this);
        Log.i("WebUrlActivity", "WebView 创建耗时 " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
        cVar.f787b = this;
        this.f527b = cVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        WebView webView = cVar.f786a;
        frameLayout2.addView(webView, layoutParams);
        String string2 = k.t0(string).toString();
        if (!a.a(string2)) {
            g0.j.e("远程页面地址必须是 http(s)");
            return;
        }
        webView.loadUrl(string2);
        Log.i("WebUrlActivity", "loadUrl 已发出，距页面创建 " + (SystemClock.elapsedRealtime() - j2) + "ms");
        webView.post(new j.a(this, 0));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        c cVar = this.f527b;
        if (cVar != null) {
            cVar.f787b = null;
            WebView webView = cVar.f786a;
            webView.stopLoading();
            webView.removeAllViews();
            webView.destroy();
        }
        this.f527b = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        j.g(this);
    }
}

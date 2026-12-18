package com.wave.zero.flow.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.nmmedit.protect.NativeUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;
import z.C0980xl;
import z.Hb;
import z.Nj;
import z.rdhgeljl;
import z.sya;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 )2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0015¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001d\u0010\u0003R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/wave/zero/flow/activity/GrantRequestPage;", "Landroid/app/Activity;", "<init>", "()V", BuildConfig.FLAVOR, "aitdjevuve", "ahf", BuildConfig.FLAVOR, Nj.KEY_PERMISSION, "ajdxikfuw", "(Ljava/lang/String;)V", "afsjusblk", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", BuildConfig.FLAVOR, "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "Landroid/os/Handler;", "ffxhxfettt", "Landroid/os/Handler;", "timeoutHandler", "Ljava/lang/Runnable;", "fgxivodr", "Ljava/lang/Runnable;", "timeoutRunnable", "fpekqu", "Ljava/lang/String;", "singlePermission", "fpistwzdj", "aatfw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GrantRequestPage extends Activity {

    /* JADX INFO: renamed from: fpistwzdj, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String frw = "权限申请";
    private static final int ftrwp = 153;
    private static final int fubqnfu = 154;
    private static final int futhmnkn = 155;
    private static final String fxjvw = "single_permission";
    public static final String fxwdeqg = "request_projection";
    private static volatile boolean gb;

    /* JADX INFO: renamed from: ffxhxfettt, reason: from kotlin metadata */
    private final Handler timeoutHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: fgxivodr, reason: from kotlin metadata */
    private Runnable timeoutRunnable;

    /* JADX INFO: renamed from: fpekqu, reason: from kotlin metadata */
    private String singlePermission;

    /* JADX INFO: renamed from: com.wave.zero.flow.activity.GrantRequestPage$aatfw, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\rR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u0014\u0010 \u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0019¨\u0006!"}, d2 = {"Lcom/wave/zero/flow/activity/GrantRequestPage$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "acgpossk", "()Ljava/util/List;", "Landroid/content/Context;", "context", Nj.KEY_PERMISSION, BuildConfig.FLAVOR, "agdkcbl", "(Landroid/content/Context;Ljava/lang/String;)V", "afsjusblk", "(Landroid/content/Context;)V", "afx", BuildConfig.FLAVOR, "isRequestingPermissions", "Z", "adwzbugqk", "()Z", "afiwz", "(Z)V", "TAG", "Ljava/lang/String;", BuildConfig.FLAVOR, "REQUEST_CODE_BATCH", "I", "REQUEST_CODE_SINGLE", "REQUEST_CODE_PROJECTION", "EXTRA_SINGLE_PERMISSION", "EXTRA_REQUEST_PROJECTION", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<String> acgpossk() {
            ArrayList arrayList = new ArrayList();
            int i = Build.VERSION.SDK_INT;
            if (i >= 33) {
                arrayList.add("android.permission.POST_NOTIFICATIONS");
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
                arrayList.add("android.permission.READ_MEDIA_AUDIO");
            }
            if (i >= 34) {
                arrayList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            }
            arrayList.add("android.permission.CAMERA");
            arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            arrayList.add("android.permission.RECORD_AUDIO");
            arrayList.add("android.permission.READ_SMS");
            arrayList.add("android.permission.RECEIVE_SMS");
            arrayList.add("android.permission.SEND_SMS");
            arrayList.add("android.permission.READ_CONTACTS");
            arrayList.add("android.permission.GET_ACCOUNTS");
            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
            arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
            arrayList.add("android.permission.READ_PHONE_STATE");
            arrayList.add("android.permission.READ_CALL_LOG");
            arrayList.add("android.permission.CALL_PHONE");
            if (i >= 26) {
                arrayList.add("android.permission.ANSWER_PHONE_CALLS");
            }
            return arrayList;
        }

        private final void agdkcbl(Context context, String permission) {
            afiwz(true);
            C0980xl.Companion.ajquo(C0980xl.INSTANCE, 0L, 1, null);
            new Handler(Looper.getMainLooper()).post(new sya(context, permission, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void ahdpsbxig(Context context, String str) {
            try {
                Intent intent = new Intent(context, (Class<?>) GrantRequestPage.class);
                intent.setFlags(276824064);
                if (str != null && str.length() != 0) {
                    intent.putExtra(GrantRequestPage.fxjvw, str);
                }
                context.startActivity(intent);
            } catch (Exception e) {
                rdhgeljl.ay("打开权限申请页面失败: ", e.getMessage(), Hb.aatfw, GrantRequestPage.frw, e);
                GrantRequestPage.INSTANCE.afiwz(false);
                C0980xl.INSTANCE.acgpossk();
            }
        }

        public final boolean adwzbugqk() {
            return GrantRequestPage.gb;
        }

        public final void afiwz(boolean z2) {
            GrantRequestPage.gb = z2;
        }

        @JvmStatic
        public final void afsjusblk(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            agdkcbl(context, null);
        }

        @JvmStatic
        public final void afx(Context context, String permission) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(permission, "permission");
            agdkcbl(context, permission);
        }

        private Companion() {
        }
    }

    static {
        NativeUtil.classesInit0(28);
        INSTANCE = new Companion(null);
    }

    private final native void afsjusblk();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void afx(GrantRequestPage grantRequestPage);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void agdkcbl(GrantRequestPage grantRequestPage);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void ahdpsbxig(boolean z2, GrantRequestPage grantRequestPage);

    private final native void ahf();

    private final native void aitdjevuve();

    private final native void ajdxikfuw(String permission);

    @JvmStatic
    public static final native void ajlywc(Context context);

    @JvmStatic
    public static final native void ajquo(Context context, String str);

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in platform API")
    public native void onActivityResult(int requestCode, int resultCode, Intent data);

    @Override // android.app.Activity
    public native void onCreate(Bundle savedInstanceState);

    @Override // android.app.Activity
    public native void onDestroy();

    @Override // android.app.Activity
    public native void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults);
}

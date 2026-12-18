package z;

import android.content.Context;
import com.wave.zero.flow.security.NativeAuth;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lz/G0;", BuildConfig.FLAVOR, "<init>", "()V", "Lz/Bl;", "builder", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "deviceId", "aatfw", "(Lz/Bl;Landroid/content/Context;Ljava/lang/String;)Lz/Bl;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class G0 {
    public static final G0 aatfw = new G0();

    private G0() {
    }

    public final Bl aatfw(Bl builder, Context context, String deviceId) {
        String hmacSignature;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        if (deviceId.length() > 0) {
            builder.abwuff("X-K", deviceId);
        }
        String strAatfw = Xl.INSTANCE.aatfw();
        if (strAatfw.length() > 0) {
            builder.abwuff("X-T", strAatfw);
            return builder;
        }
        if (deviceId.length() > 0) {
            try {
                hmacSignature = NativeAuth.getHmacSignature(deviceId);
            } catch (Exception unused) {
                hmacSignature = BuildConfig.FLAVOR;
            }
            if (hmacSignature.length() > 0) {
                builder.abwuff("X-V", hmacSignature);
            }
        }
        return builder;
    }
}

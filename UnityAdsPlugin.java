package com.android.raceruu;
import android.view.Gravity;
import android.widget.FrameLayout;
import com.getcapacitor.*;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.unity3d.ads.*;
import com.unity3d.services.banners.*;

@CapacitorPlugin(name = "UnityAds")
public class UnityAdsPlugin extends Plugin {
  static final String BAN = "BP_Banner_Android", INT = "BP_Interstitial_Android", REW = "BP_Rewarded_Android";
  BannerView bv;

  String adId(PluginCall call) { return "rewarded".equals(call.getString("type")) ? REW : INT; }

  @PluginMethod public void init(PluginCall call) {
    UnityAds.initialize(getContext().getApplicationContext(), call.getString("gameId"), call.getBoolean("testMode", false),
      new IUnityAdsInitializationListener() {
        public void onInitializationComplete() { call.resolve(); }
        public void onInitializationFailed(UnityAds.UnityAdsInitializationError e, String m) { call.reject(m); }
      });
  }

  void loadOnly(String id, PluginCall call, Runnable onLoaded) {
    UnityAds.load(id, new IUnityAdsLoadListener() {
      public void onUnityAdsAdLoaded(String p) {
        if (onLoaded != null) onLoaded.run(); else call.resolve(new JSObject().put("status", "loaded"));
      }
      public void onUnityAdsFailedToLoad(String p, UnityAds.UnityAdsLoadError e, String m) {
        call.resolve(new JSObject().put("status", "load failed: " + e + " " + m).put("rewarded", false));
      }
    });
  }

  void showOnly(String id, PluginCall call) {
    getActivity().runOnUiThread(() ->
      UnityAds.show(getActivity(), id, new UnityAdsShowOptions(), new IUnityAdsShowListener() {
        public void onUnityAdsShowFailure(String p, UnityAds.UnityAdsShowError e, String m) {
          call.resolve(new JSObject().put("status", "show failed: " + e + " " + m).put("rewarded", false));
        }
        public void onUnityAdsShowStart(String p) {}
        public void onUnityAdsShowClick(String p) {}
        public void onUnityAdsShowComplete(String p, UnityAds.UnityAdsShowCompletionState s) {
          boolean done = s == UnityAds.UnityAdsShowCompletionState.COMPLETED;
          call.resolve(new JSObject().put("status", done ? "completed" : "skipped").put("rewarded", done));
        }
      }));
  }

  @PluginMethod public void loadAd(PluginCall call) { loadOnly(adId(call), call, null); }
  @PluginMethod public void showLoadedAd(PluginCall call) { showOnly(adId(call), call); }

  void loadAndShow(String id, PluginCall call) { loadOnly(id, call, () -> showOnly(id, call)); }
  @PluginMethod public void showInterstitial(PluginCall call) { loadAndShow(INT, call); }
  @PluginMethod public void showRewarded(PluginCall call) { loadAndShow(REW, call); }

  @PluginMethod public void showBanner(PluginCall call) {
    getActivity().runOnUiThread(() -> {
      if (bv != null && bv.getParent() != null) ((android.view.ViewGroup) bv.getParent()).removeView(bv);
      bv = new BannerView(getActivity(), BAN, new UnityBannerSize(320, 50));
      bv.setListener(new BannerView.IListener() {
        public void onBannerLoaded(BannerView b) { call.resolve(new JSObject().put("status", "loaded")); }
        public void onBannerShown(BannerView b) {}
        public void onBannerFailedToLoad(BannerView b, BannerErrorInfo e) { call.resolve(new JSObject().put("status", "failed: " + e.errorCode + " " + e.errorMessage)); }
        public void onBannerClick(BannerView b) {}
        public void onBannerLeftApplication(BannerView b) {}
      });
      getActivity().addContentView(bv, new FrameLayout.LayoutParams(-2, -2, Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL));
      bv.load();
    });
  }
}

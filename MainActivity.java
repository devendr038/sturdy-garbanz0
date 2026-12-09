package com.android.raceruu;
import android.os.Bundle;
import com.getcapacitor.BridgeActivity;
public class MainActivity extends BridgeActivity {
  @Override public void onCreate(Bundle b) { registerPlugin(UnityAdsPlugin.class); super.onCreate(b); }
}

SWEET CRUSH SAGA - APK BANANE KE STEPS
======================================

1. PC par Node.js install karo (nodejs.org se).
2. Is folder mein terminal kholo aur chalao:
   npm install
3. Phir chalao:
   npx cap add android
4. Phir chalao:
   npx cap sync android
5. Phir chalao:
   npx cap open android
   (Android Studio khul jayega - pehle se install hona chahiye)
6. Android Studio mein: Build > Build APK(s)
   APK yahan milega: android/app/build/outputs/apk/debug/app-debug.apk
7. Play Store ke liye AAB: Build > Generate Signed Bundle / APK
   > Android App Bundle chuno, keystore banao, release build karo.

Note: Game ka code www/index.html mein hai. Kuch badalna ho to
wahi file edit karo, phir "npx cap sync android" dobara chalao.

ADS (IMPORTANT)
===============
Game ID 4866139 aur BP_Banner_Android / BP_Interstitial_Android /
BP_Rewarded_Android purane Unity Ads format ki IDs hain - LevelPlay
plugin me ye nahi chalengi.
LevelPlay dashboard (platform.ironsrc.com / Unity LevelPlay) me app
add karke ye 4 cheezein lo aur www/index.html ke SWEET_CRUSH_ADS me
daal do:
  1. App Key (jaise 25b63cf85)
  2. Rewarded Ad Unit ID
  3. Interstitial Ad Unit ID
  4. Banner Ad Unit ID
Phir npx cap sync android dobara chalao. Ads sirf Android app me
dikhenge, browser demo me nahi.

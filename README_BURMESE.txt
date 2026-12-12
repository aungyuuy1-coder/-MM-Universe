MM UNIVERSE — ANDROID STARTER PROJECT
=====================================

ဒီ Project က MM Universe ရဲ့ ပထမဆုံး Android UI Demo ဖြစ်ပါတယ်။

ပါဝင်တာများ
- Dark theme dashboard
- Demo member profile
- Virtual Coin balance (စမ်းသပ်ရန်သာ)
- Missions & Rewards screen
- Developer Control demo screen
- GitHub Actions မှ Debug APK တည်ဆောက်နိုင်ခြင်း

အရေးကြီးသော ကန့်သတ်ချက်
- ဒီဗားရှင်းမှာ တကယ့် Login/Register မပါသေးပါ။
- Online Database / Cloud Sync မပါသေးပါ။
- Team role permission က UI demo သာဖြစ်ပြီး လုံခြုံသော Admin Access မဟုတ်ပါ။
- Coin သည် demo virtual points သာဖြစ်ပြီး ငွေသား၊ လောင်းကြေး၊ ထုတ်ယူမှု မရှိပါ။
- Real users အတွက် မဖြန့်ချိခင် Authentication, backend authorization,
  database rules, audit logs နှင့် privacy policy တည်ဆောက်ရပါမည်။

GitHub မှ APK ထုတ်ရန် (Android ဖုန်းမှ)
1. ZIP ကို Extract လုပ်ပါ။
2. GitHub မှာ Repository အသစ်ဖန်တီးပါ။
3. Extract လုပ်ထားတဲ့ Project ထဲက ဖိုင်/Folder အားလုံးကို Upload လုပ်ပါ။
4. Commit changes လုပ်ပါ။
5. Repository > Actions ကိုဖွင့်ပါ။
6. Build MM Universe APK workflow ကိုရွေးပါ။
7. Run workflow ကိုနှိပ်ပါ။
8. Build ပြီးရင် workflow run ထဲက Artifacts မှ
   MM-Universe-debug-apk ကို Download လုပ်ပါ။
9. ZIP ဖြည်ပြီး app-debug.apk ကို Android ဖုန်းမှာ install လုပ်ပါ။

မှတ်ချက်
- GitHub Actions မှာ build မအောင်မြင်ရင် error screenshot ပို့ပါ။
- APK က debug build ဖြစ်ပြီး Play Store တင်ရန် release signing လိုအပ်ပါတယ်။

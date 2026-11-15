# اسپرینت 9 — بدهی فنی و تحویل نهایی

**هدف اسپرینت:** بدهی‌های فنی پرخطر برطرف شوند، همهٔ تست‌ها پاس شوند و پروژه تحویل داده شود.

## Sprint Backlog

| Story | SP | وضعیت |
|---|---|---|
| US-27 — رفع بدهی‌های فنی | 3 | ✅ Done |
| US-26 — مرور نهایی تست‌ها | 3 | ✅ Done |
| US-28 — مستندات و نسخهٔ نهایی | 2 | ✅ Done |

## تسک‌ها

- [x] TD-02: حذف `!!` روی `CheckOut.success` در `MainViewModel` (جلوگیری از کرش در پاسخ ناقص سرور)
- [x] اجرای کامل تست‌ها و ثبت نتیجه
- [x] به‌روزرسانی README، رودمپ و Velocity
- [ ] TD-03 (جابه‌جایی نام پکیج‌ها) و TD-04 (جایگزینی `cokoin`) ← در بک‌لاگ برای نسخهٔ بعد باقی ماند

## نتیجهٔ تست‌ها

`gradlew testDebugUnitTest` ← **46 تست، همه پاس**

| لایه | فایل‌های تست | تعداد تست |
|---|---|---|
| util | `StylePriceTest`، `MyScreensTest` | 6 |
| Repository | `UserRepositoryImplTest`، `TokenInMemoryTest`، `ProductRepositoryImplTest`، `CommentRepositoryImplTest`، `CartRepositoryImplTest`، `CheckoutTest` | 25 |
| ViewModel | `MainViewModelTest`، `CategoryViewModelTest`، `SignInViewModelTest`، `ProductViewModelTest`، `CartViewModelTest`، `ProfileViewModelTest` | 14 |
| نمونه | `ExampleUnitTest` | 1 |

`gradlew connectedDebugAndroidTest` (روی شبیه‌ساز) ← **6 تست E2E، همه پاس**

| فایل تست E2E | تعداد |
|---|---|
| `SignInE2ETest` | 2 |
| `ProductE2ETest` | 1 |
| `CartE2ETest` | 1 |
| `ProfileE2ETest` | 1 |
| `CheckoutE2ETest` | 1 |

## نتیجهٔ Sprint Review

- برنامه‌ریزی‌شده: **8 SP** — انجام‌شده: **8 SP**
- Increment: نسخهٔ نهایی؛ نقطهٔ عطف **M4 (تحویل)** کامل شد.

## چالش‌ها و راه‌حل

| چالش | راه‌حل |
|---|---|
| بعد از یکسان کردن نسخهٔ Room روی 2.4.2، کامپایل با خطای «Only named arguments are available for Java annotations» در `Product.kt` شکست خورد؛ چون در 2.4 انوتیشن `@Entity` جاوایی است و آرگومان بدون نام نمی‌پذیرد. | `@Entity("product_table")` به `@Entity(tableName = "product_table")` تغییر کرد؛ سپس build و همهٔ تست‌ها دوباره اجرا و پاس شدند. |
| جابه‌جا کردن پکیج‌های `cart` و `category` به فایل‌های زیادی دست می‌زد و ریسک داشت. | با توجه به زمان باقی‌مانده، در بک‌لاگ برای نسخهٔ بعد ماند (تصمیم Product Owner). |

## جمع‌بندی کل پروژه

| شاخص | مقدار |
|---|---|
| تعداد اسپرینت | 10 |
| Story انجام‌شده | 28 از 28 |
| بدهی فنی رفع‌شده | 2 از 5 |
| مجموع SP انجام‌شده | 90 |
| میانگین Velocity | 9 SP در هر اسپرینت |
| تعداد یونیت تست | 46 |
| تعداد تست E2E | 6 |

## رترو کلی پروژه

- **خوب بود:** نوشتن DoD و پایبندی به آن باعث شد هیچ قابلیتی بدون تست Done حساب نشود؛ انتقال US-10 در اسپرینت 3 نمونهٔ آن بود.
- **خوب بود:** ثبت Velocity کمک کرد بعد از اسپرینت 5 حجم کار واقع‌بینانه‌تر برنامه‌ریزی شود.
- **بهتر شود:** زیرساخت تست ViewModel باید از اسپرینت 0 آماده می‌شد.
- **خوب بود:** درخواست مدرس برای تست E2E وسط پروژه، بدون به‌هم‌ریختن برنامه وارد بک‌لاگ و DoD شد؛ نمونهٔ پاسخ به تغییر در اسکرام.
- **بهتر شود:** وابستگی به سرور خارجی ریسک بزرگی بود؛ با اجرای محلی سرور در اسپرینت 3 برطرف شد و باید از ابتدا انجام می‌شد.
- **درس اصلی:** شکستن کار به Storyهای کوچک با معیار پذیرش روشن، هم تخمین و هم تست را ساده‌تر کرد.

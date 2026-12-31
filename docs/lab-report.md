# SE Lab - Experiment 3: Software Testing

## Password Validator - TDD, JUnit and Test Coverage

پروژه **Password Validator** برای آزمایش سوم درس آزمایشگاه مهندسی نرم‌افزار پیاده‌سازی شده است. هدف اصلی این آزمایش آشنایی عملی با مفاهیم آزمون نرم‌افزار، Unit Testing، روش توسعه آزمون‌محور یا Test-Driven Development (TDD)، الگوی Arrange-Act-Assert و بررسی Test Coverage است.

در این پروژه یک برنامه ساده برای اعتبارسنجی رمز عبور با زبان Java پیاده‌سازی شد و توسعه آن به صورت مرحله‌ای و با استفاده از JUnit 5 انجام گرفت.

در روند توسعه ابتدا تست‌های مربوط به نیازمندی‌های جدید نوشته شدند و سپس نتیجه شکست تست مشاهده شد و در ادامه حداقل کد لازم برای موفق شدن تست پیاده‌سازی شد. این فرآیند در چند چرخه مستقل TDD تکرار شده و تاریخچه Commit های پروژه نیز این روند را نشان می‌دهد.


# اعضای تیم

سارا قضاوی - 402106348  
زهرا قصابی - 402106337

تعداد Commit ها به صورت زیر است:

```text
Sara  : 9 commits
Zahra : 4 commits
```

هر دو عضو پروژه تغییرات خود را روی هر دو Remote یعنی GitHub و Hamgit منتشر کرده‌اند.

# لینک‌های پروژه

* **GitHub Repository:**

  [https://github.com/sarahghazavi/SE-Lab-Ex3-Test](https://github.com/sarahghazavi/SE-Lab-Ex3-Test)

* **Hamgit Repository:**

  [https://hamgit.ir/selab-team-ghazavi-ghassabi/selab-ex3-test](https://hamgit.ir/selab-team-ghazavi-ghassabi/selab-ex3-test)

# هدف آزمایش

هدف این آزمایش آشنایی عملی با مفاهیم زیر بود:

* Unit Testing
* Test Case
* JUnit 5
* Test-Driven Development
* چرخه Red-Green-Refactor
* Arrange-Act-Assert Pattern
* Test Coverage
* Class Coverage
* Method Coverage
* Line Coverage
* Branch Coverage
* اجرای تست‌ها با Maven
* اجرای تست‌ها در IntelliJ IDEA
* مدیریت یک پروژه تست‌محور با Git

# ابزارهای مورد استفاده

در این پروژه از ابزارها و فناوری‌های زیر استفاده شد:

```text
Java 17
JUnit 5
Maven
IntelliJ IDEA
Git
GitHub
Hamgit
```

از JUnit برای تعریف و اجرای Unit Test ها استفاده شد. از Maven برای مدیریت Dependency ها، کامپایل پروژه و اجرای خودکار تست‌ها مورد استفاده قرار گرفت. از IntelliJ IDEA نیز برای اجرای تست‌ها و محاسبه Test Coverage استفاده شد.

# معرفی پروژه

پروژه شامل یک کلاس ساده به نام:

```text
PasswordValidator
```

است که وظیفه آن بررسی معتبر بودن یک Password است. برای معتبر بودن رمز عبور قوانین زیر در نظر گرفته شدند:

1. مقدار پسورد نباید `null` باشد.
2. پسورد باید حداقل 8 کاراکتر داشته باشد.
3. پسورد باید حداقل شامل یک رقم باشد.
4. پسورد باید حداقل شامل یک حرف بزرگ انگلیسی باشد.

برای مثال:

```text
Abcdef12
```

یک رمز معتبر است.

اما موارد زیر معتبر نیستند:

```text
Abc123
```

به دلیل طول کمتر از 8 کاراکتر

```text
Abcdefgh
```

به دلیل نداشتن رقم

```text
abcdef12
```

به دلیل نداشتن حرف بزرگ

```text
null
```

نیز به عنوان رمز نامعتبر در نظر گرفته می‌شود.

# ساختار پروژه

ساختار اصلی پروژه به صورت زیر است:

```text
SE-Lab-Ex3-Test
│
├── pom.xml
├── README.md
├── .gitignore
│
└── src
    ├── main
    │   └── java
    │       └── selab
    │           └── PasswordValidator.java
    │
    └── test
        └── java
            └── selab
                └── PasswordValidatorTest.java
```

کد اصلی برنامه در مسیر زیر قرار دارد:

```text
src/main/java/selab/PasswordValidator.java
```

و Test Class پروژه در مسیر زیر قرار گرفته است:

```text
src/test/java/selab/PasswordValidatorTest.java
```

# Maven & JUnit

برای مدیریت پروژه از Maven استفاده شده است. فایل:

```text
pom.xml
```

شامل Dependency مربوط به JUnit Jupiter است. JUnit 5 به عنوان Testing Framework پروژه استفاده شده و Maven Surefire Plugin مسئول اجرای Testها است. نسخه Java پروژه نیز روی Java 17 تنظیم شده است. برای جلوگیری از Warning مربوط به استفاده همزمان از:

```text
-source 17
-target 17
```

تنظیم Maven Compiler به صورت:

```xml
<maven.compiler.release>17</maven.compiler.release>
```

تغییر داده شد. پس از این تغییر پروژه بدون Warning مربوط به Compiler اجرا شد.

# Unit Testing

ابزار Unit Test روشی برای بررسی مستقل بخش‌های کوچک نرم‌افزار است. در این پروژه Unit مورد آزمون، متد:

```java
PasswordValidator.isValid()
```

است. برای هر رفتار مهم این متد یک Test Case مستقل نوشته شده است. در نسخه نهایی پروژه پنج Test Case وجود دارد.

# Test Cases

Test Case های نهایی پروژه عبارت‌اند از:

| Test Case                      | ورودی نمونه | نتیجه مورد انتظار |
| ------------------------------ | ----------- | ----------------- |
| Password کوتاه‌تر از 8 کاراکتر | `Abc123`    | Invalid           |
| Password برابر null            | `null`      | Invalid           |
| Password بدون رقم              | `Abcdefgh`  | Invalid           |
| Password بدون حرف بزرگ         | `abcdef12`  | Invalid           |
| Password معتبر                 | `Abcdef12`  | Valid             |

در اجرای نهایی Maven نتیجه زیر به دست آمد:

```text
Tests run: 5
Failures: 0
Errors: 0
Skipped: 0
```

و Build نیز با موفقیت انجام شد:

```text
BUILD SUCCESS
```

# Test-Driven Development

در این پروژه از روش Test-Driven Development یا TDD استفاده شد. در TDD برخلاف روش سنتی ابتدا Test نوشته می‌شود و سپس Production Code برای Pass کردن آن Test توسعه داده می‌شود.

چرخه اصلی TDD به صورت زیر است:

```text
RED
 ↓
GREEN
 ↓
REFACTOR
```

## مرحله RED

ابتدا یک Test جدید نوشته می‌شود که به دلیل پیاده‌سازی نشدن رفتار مربوطه Fail می‌شود.

## مرحله GREEN

سپس حداقل Production Code موردنیاز نوشته می‌شود تا Test جدید Pass شود.

## مرحله REFACTOR

پس از سبز شدن Test ها در صورت نیاز ساختار Code بهبود داده می‌شود بدون آنکه رفتار برنامه تغییر کند. در این پروژه چند چرخه واقعی Red-Green انجام شد.

# چرخه اول TDD - حداقل طول Password

ابتدا Test مربوط به Password کوتاه‌تر از هشت کاراکتر اضافه شد.

```text
test: add initial password length validation test
```

در این مرحله هنوز Production Code کامل وجود نداشت.
 سپس حداقل Implementation لازم برای بررسی طول Password اضافه شد.

```text
feat: implement minimum password length validation
```

پس از این تغییر Test مربوط به حداقل طول Password موفق شد.

# چرخه دوم TDD - Null Password

در مرحله بعد Test جدیدی برای بررسی `null` بودن Password نوشته شد.

```text
test: add null password validation test
```

پس از اجرای Test خطای زیر مشاهده شد:

```text
java.lang.NullPointerException
```

علت این خطا اجرای:

```java
password.length()
```

روی مقدار `null` بود. این وضعیت مرحله RED چرخه TDD محسوب شد. سپس Production Code به گونه‌ای تغییر داده شد که مقدار null را بررسی کند:

```java
if (password == null) {
    return false;
}
```

```text
feat: handle null passwords
```

پس از اجرای مجدد Test ها:

```text
Tests run: 2
Failures: 0
Errors: 0
```

و مرحله GREEN تکمیل شد.

# چرخه سوم TDD - وجود رقم

در مرحله بعد Requirement جدیدی تعریف شد که Password باید حداقل دارای یک رقم باشد. ابتدا Test زیر نوشته شد:

```text
passwordWithoutDigitShouldBeInvalid
```

ورودی Test:

```text
Abcdefgh
```

بود. این Password دارای طول کافی است اما هیچ رقمی ندارد. در اجرای اولیه Test نتیجه زیر مشاهده شد:

```text
expected: <false> but was: <true>
```

بنابراین Test در مرحله RED قرار گرفت.

```text
test: add digit requirement test
```

سپس Production Code برای بررسی وجود Digit توسعه داده شد.

```text
feat: require a digit in passwords
```

پس از اجرای مجدد:

```text
Tests run: 3
Failures: 0
Errors: 0
```

به دست آمد و چرخه GREEN شد.

# چرخه چهارم TDD - وجود حرف بزرگ

در Requirement بعدی Password باید حداقل یک Uppercase Letter داشته باشد. ابتدا Test جدیدی با ورودی زیر نوشته شد:

```text
abcdef12
```

این Password:

```text
Length >= 8
Digit = Yes
Uppercase = No
```

بود. بنابراین انتظار داشتیم نتیجه Validation برابر `false` باشد.

```text
test: add uppercase requirement test
```

سپس Production Code برای بررسی Uppercase Letter توسعه داده شد.

```text
feat: require an uppercase letter in passwords
```

پس از آن تمام چهار Test موجود موفق شدند.

# Positive Test

تا این مرحله بیشتر Testها Invalid Input را بررسی می‌کردند. برای اطمینان از اینکه برنامه یک Password معتبر را نیز قبول می‌کند، یک Positive Test اضافه شد.

ورودی:

```text
Abcdef12
```

این Password تمام شرایط زیر را دارد:

```text
Length >= 8
Contains Digit
Contains Uppercase
Not Null
```

```text
test: add valid password acceptance test
```

این Test با موفقیت Pass شد.

# Arrange-Act-Assert Pattern

برای افزایش خوانایی Testها از الگوی:

```text
Arrange
Act
Assert
```

استفاده شد.

در مرحله Arrange ورودی و شرایط اولیه Test آماده می‌شود.

در مرحله Act عملیاتی که قصد آزمون آن را داریم اجرا می‌شود.

در مرحله Assert نتیجه واقعی با نتیجه مورد انتظار مقایسه می‌شود.

برای مثال:

```java
@Test
void passwordWithoutDigitShouldBeInvalid() {
    // Arrange
    String password = "Abcdefgh";

    // Act
    boolean result = PasswordValidator.isValid(password);

    // Assert
    assertFalse(result);
}
```

در این Test:

```text
Arrange → ایجاد Password
Act     → اجرای isValid()
Assert  → بررسی false بودن نتیجه
```

است.

# اجرای Test ها با Maven

برای اجرای تمام Test های پروژه از دستور زیر استفاده شد:

```bash
mvn test
```

در مراحل TDD این دستور چندین بار اجرا شد.

برای اجرای Build تمیز و حذف Build Output قبلی نیز از:

```bash
mvn clean test
```

استفاده شد.

نتیجه اجرای نهایی:

```text
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0

[INFO] BUILD SUCCESS
```

# Test Coverage

پس از تکمیل Test Caseها، Test Coverage پروژه در IntelliJ IDEA بررسی شد.

برای این کار روی Test Class:

```text
PasswordValidatorTest
```

کلیک راست انجام شد و گزینه زیر انتخاب شد:

```text
More Run/Debug
        ↓
Run 'PasswordValidatorTest' with Coverage
```

نتیجه اجرای Coverage:

| Coverage Type   | Result |
| --------------- | ------ |
| Class Coverage  | 100%   |
| Method Coverage | 100%   |
| Line Coverage   | 100%   |
| Branch Coverage | 100%   |

بنابراین تمام Classها، Methodها، خطوط قابل اجرا و Branchهای Production Code توسط Test Caseهای موجود پوشش داده شدند.

همچنین IntelliJ نتیجه اجرای Testها را به صورت:

```text
5 tests passed
```

نمایش داد.

# مفهوم Test Coverage

مفهوم Test Coverage معیاری است که مشخص می‌کند Test Case های نوشته‌شده چه میزان از Production Code را اجرا کرده‌اند. Coverage بالا الزاما به معنی نبود Bug نیست، اما نشان می‌دهد بخش بیشتری از Code در هنگام اجرای Test ها مورد بررسی قرار گرفته است. انواع Coverage بررسی‌شده در این پروژه عبارت‌اند از:

## Class Coverage

مشخص می‌کند چه درصدی از Class های پروژه هنگام اجرای Test ها مورد استفاده قرار گرفته‌اند. نتیجه پروژه:

```text
100%
```

## Method Coverage

مشخص می‌کند چه درصدی از Method ها اجرا شده‌اند. نتیجه:

```text
100%
```

## Line Coverage

مشخص می‌کند چه درصدی از خطوط قابل اجرای برنامه توسط Test ها اجرا شده‌اند. نتیجه:

```text
100%
```

## Branch Coverage

بررسی می‌کند شاخه‌های مختلف شرط‌ها مانند نتیجه True و False یک `if`، تا چه اندازه توسط Testها پیمایش شده‌اند. نتیجه:

```text
100%
```

# مدیریت Build Output

در ابتدای توسعه پس از اجرای Maven پوشه زیر ایجاد شد:

```text
target/
```

این پوشه شامل Build Output، فایل‌های Compile شده و Test Report های موقت Maven است و نباید وارد Git Repository شود. به همین دلیل فایل `.gitignore` ایجاد شد:

```gitignore
# Maven build output
target/

# IntelliJ IDEA
.idea/
*.iml

# macOS
.DS_Store
```

فایل‌هایی که قبلا به صورت ناخواسته Track شده بودند نیز با دستور:

```bash
git rm -r --cached target
```

از Git Tracking خارج شدند.

# Git Workflow

پروژه توسط دو عضو تیم توسعه داده شد و هر دو نفر با حساب Git مستقل خودشان Commit ایجاد کردند.

در Local Repository دو Remote مستقل وجود دارد:

```text
github
hamgit
```

پس از هر مرحله مهم تغییرات روی هر دو Repository منتشر شدند:

```bash
git push github main
git push hamgit main
```

بنابراین GitHub و Hamgit در طول فرآیند توسعه همگام باقی ماندند.

# همکاری اعضای تیم

پروژه ابتدا توسط Sara ایجاد شد.

```text
docs: initialize project README
```

سپس Zahra پروژه را دریافت و چند مرحله اولیه راه‌اندازی و TDD را انجام داد. Commit های Zahra شامل:

```text
chore: initialize Maven project with JUnit
test: add initial password length validation test
feat: implement minimum password length validation
test: add null password validation test
```

بودند. پس از آن ادامه توسعه توسط Sara انجام شد.

# Commit History

بخشی از تاریخچه توسعه پروژه:

```text
docs: initialize project README
chore: initialize Maven project with JUnit
test: add initial password length validation test
feat: implement minimum password length validation
test: add null password validation test
chore: ignore generated build and IDE files
feat: handle null passwords
test: add digit requirement test
feat: require a digit in passwords
test: add uppercase requirement test
feat: require an uppercase letter in passwords
test: add valid password acceptance test
chore: configure Maven compiler release for Java 17
```

این Commit History علاوه بر نمایش مشارکت اعضای تیم چرخه‌های TDD پروژه را نیز مشخص می‌کند.

# همگام‌سازی نهایی Repository ها

در انتهای توسعه برای اطمینان از یکسان بودن Local Repository و GitHub و Hamgit از دستورات زیر استفاده شد:

```bash
git fetch github
git fetch hamgit

git rev-parse main
git rev-parse github/main
git rev-parse hamgit/main
```

در بررسی انجام‌شده هر سه مقدار برابر بودند، بنابراین در این مرحله:

```text
Local main = GitHub main = Hamgit main
```

# نتیجه نهایی Test ها

نسخه نهایی پروژه با دستور:

```bash
mvn clean test
```

اجرا شد. نتیجه:

```text
Tests run: 5
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

همچنین در IntelliJ IDEA:

```text
5 tests passed
```

مشاهده شد.

# نتیجه‌گیری

در این آزمایش فرآیند آزمون نرم‌افزار به صورت عملی روی یک پروژه Java اجرا شد.

برخلاف حالتی که Test ها تنها پس از تکمیل Production Code نوشته شوند، بخش مهمی از توسعه پروژه بر اساس Test-Driven Development انجام شد. به این صورت که ابتدا Test مربوط به Requirement جدید نوشته شد، شکست آن مشاهده شد و سپس حداقل Production Code لازم برای Pass شدن Test توسعه داده شد.

در طول آزمایش موارد زیر به صورت عملی انجام شدند:

* طراحی Unit Test
* استفاده از JUnit 5
* اجرای Test ها با Maven
* استفاده از TDD
* مشاهده چرخه‌های Red و Green
* استفاده از Arrange-Act-Assert
* بررسی Positive و Negative Test Cases
* بررسی Boundary Conditions
* اجرای Test Coverage در IntelliJ IDEA
* دستیابی به 100% Class Coverage
* دستیابی به 100% Method Coverage
* دستیابی به 100% Line Coverage
* دستیابی به 100% Branch Coverage
* مدیریت Build Output با `.gitignore`
* توسعه تیمی با Git
* نگهداری همزمان پروژه روی GitHub و Hamgit

نتیجه نهایی نشان داد تمام پنج Test Case پروژه با موفقیت اجرا می‌شوند و Production Code پروژه در هر چهار معیار Coverage به پوشش 100 درصد رسیده است.
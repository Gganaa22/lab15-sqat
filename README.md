# Лаборатори 15 — Git workflow, PR review ба CI


**Овог нэр:** Д.Гантогтох 
**Оюутны код:** B242270139 

**F.CSA313 · Программ хангамжийн чанарын баталгаа ба тест**  
Ганцаарчилсан ажил · [Gganaa22/lab15-sqat](https://github.com/Gganaa22/lab15-sqat) · 2026-12-19

## Ажлын орчин

[Java болон Maven-ийн хувилбарууд](results/versions.txt)

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment (build 17.0.21.1+2-1-26.04.1-Ubuntu)
OpenJDK 64-Bit Server VM (build 17.0.21.1+2-1-26.04.1-Ubuntu, mixed mode, sharing)
Apache Maven 3.9.12 (848fbb4bf2d427b72bdb2471c22fced7ebd9a7a1)
Maven home: /mnt/c/Program Files/apache-maven-3.9.12
Java version: 17.0.21.1, vendor: Ubuntu, runtime: /usr/lib/jvm/java-17-openjdk-amd64
Default locale: en, platform encoding: UTF-8
OS name: "linux", version: "6.18.33.2-microsoft-standard-wsl2", arch: "amd64", family: "unix"
```

## 1. Үндсэн салбарын хамгаалалт

Эхний хувилбарын [дөрвөн тест](results/mvn-verify-start.txt) тэнцэж, GitHub Actions дээр `build` амжилттай ажилласан. Дараа нь `Protect main` дүрмийг дараах тохиргоотой идэвхжүүлсэн.

| Тохиргоо | Утга |
|---|---|
| Хамгаалах салбар | `main` (Default), Active |
| Дүрмээс чөлөөлөх жагсаалт | Хоосон |
| Pull request | Заавал үүсгэнэ. Ганцаарчилсан тул Required approvals = 0 |
| Required status checks | GitHub Actions-ийн `build` тэнцсэн байх |
| Require branches to be up to date | Идэвхтэй |
| Block force pushes, Restrict deletions | Хоёулаа идэвхтэй |

Дүрмийг бүрэн идэвхжүүлэхээс өмнө README-д туршилтын мөр нэмсэн гурван commit үндсэн салбарт орсон. Дүрмийг идэвхжүүлсний дараа README-г анхны хувилбарт сэргээсэн commit-ийг шууд илгээхэд GitHub татгалзсан. Уг засварыг PR #1-ээр нэгтгэсэн.

[Шууд push хийх оролдлогын лог](results/direct-push-rejected.txt)

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
```

## 2. Үржүүлэх болон хуваах үйлдэл

[PR #1 — multiply, divide](https://github.com/Gganaa22/lab15-sqat/pull/1) · `feature/multiply-divide` → `main` · `00417b7`

`multiply` нь хоёр бүхэл тооны үржвэрийг буцаана. `divide` нь бүхлээр хуваадаг тул `divide(-7, 2)` нь −3 гарна. Хуваагчийн −1, 0, 1 утгуудыг шалгаж, 0 үед `IllegalArgumentException` үүсэхийг `assertThrows` ашиглан баталгаажуулсан. Эхний 4 тест дээр 8 тест нэмсэн бөгөөд review-ийн дараа дахин 2 тест нэмж [нийт 14 тестийг](results/mvn-verify-pr1.txt) амжилттай ажиллуулсан.

## 3. Кодын хяналт ба шийдвэр

[Өөрийн хяналтын сэтгэгдлүүд](https://github.com/Gganaa22/lab15-sqat/pull/1#discussion_bucket) · [AI үнэлгээ](review-ai.md) · [Засварын commit](https://github.com/Gganaa22/lab15-sqat/commit/65c0b05)

| Олдвор | Checklist-ийн чиглэл | Миний шийдвэр ба үндэслэл |
|---|---|---|
| Өөрийн хяналт · `divide`-ийн тайлбарт алдаа үүсэх нөхцөл дутуу | Уншигдах байдал | Хуваагч 0 үед ямар алдаа гарахыг дуудагч мэдэхийн тулд `@throws` нэмсэн. |
| Өөрийн хяналт · Хуваагдагч 0 байх тест дутуу | Тестүүд | Хуваагч 0 байх тохиолдлоос ялгаж, `divide(0, 5) == 0` гэдгийг шалгасан. |
| AI-1 · Хуучин TODO болон Javadoc-ийн илүү догол | Уншигдах байдал | Зөвшөөрсөн. Дууссан ажлыг дутуу мэт харагдуулж байсан TODO-г арилгаж, тайлбаруудыг зэрэгцүүлсэн. |
| AI-2 · Хоёр сөрөг тооны үржвэрийг шалгаагүй | Тестүүд | Зөвшөөрсөн. Тэмдгийн алдааг илрүүлэхийн тулд `multiply(-3, -4) == 12` тест нэмсэн. |
| AI-3 · Тестийн файлын төгсгөлд шинэ мөр дутуу | Уншигдах байдал | Зөвшөөрсөн. Git-ийн ялгаанд илүү тэмдэглэл гарахаас сэргийлж шинэ мөр нэмсэн. |

## 4. CI шалгалтуудыг дараалан туршсан нь

[PR #2 — percentOf](https://github.com/Gganaa22/lab15-sqat/pull/2) · `feature/percent` → `main` · `4613535`

| Commit | Өөрчлөлт | Шалгалтын дүн |
|---|---|---|
| `060bfaf` | Нэршил, хаалт, зайны алдаатай метод нэмсэн | [Checkstyle дээр зогссон](results/pr2-1-checkstyle.txt). Нийт 6 зөрчил |
| `80a2b59` | Зөвхөн бичиглэлийг зассан | [JaCoCo дээр зогссон](results/pr2-2-coverage.txt). 14 тест тэнцсэн ч мөрийн хамралт 70% |
| `ce7b24a` | Энгийн хувь, тэг хуваагч, бутархай үр дүнг шалгасан | [Бүх шалгалт тэнцсэн](results/pr2-3-green.txt). 17 тест, 0 алдаа |

### Эхний оролдлого

36-р мөрийн `Percent_Of` нэр, 37-р мөрийн хаалтгүй `if` тус бүр нэг зөрчил үүсгэсэн. 38-р мөрийн `*` болон `/` оператор тус бүрийн хоёр талд зай дутсан нь дахин дөрвөн зөрчил болсон.

```text
[36,19] (naming) MethodName: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'.
[37,9] (blocks) NeedBraces: 'if' construct must use '{}'s.
[38,17] (whitespace) WhitespaceAround: '*' is not followed by whitespace.
[38,17] (whitespace) WhitespaceAround: '*' is not preceded with whitespace.
[38,23] (whitespace) WhitespaceAround: '/' is not followed by whitespace.
[38,23] (whitespace) WhitespaceAround: '/' is not preceded with whitespace.
You have 6 Checkstyle violations.
```

Энэ төслийн Maven тохиргоонд Checkstyle нь `validate` үе шатанд ажилладаг. Энд алдаа гармагц Maven зогссон тул JaCoCo агент бэлтгэх, тест ажиллуулах, хамралт шалгах дараагийн үе шатуудад хүрээгүй. GitHub дээр шаардлагатай `build` унаж, нэгтгэх товч идэвхгүй болсон.

### Хоёр дахь оролдлого

Методын нэрийг `percentOf` болгож, хаалт болон зайг засахад Checkstyle тэнцсэн. Одоогийн 14 тест шинэ методыг дуудаагүй учраас хамралт 80%-ийн босгоос 10 нэгж хувиар дутсан.

```text
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
```

### Гурав дахь оролдлого

`percentOf(25, 50)` нь 50, `percentOf(10, 0)` нь 0, `percentOf(1, 8)` нь 12.5 буцаахыг шалгасан. Өөрийн хяналтаар тэг хуваагчийн салаа болон бутархай хариуны тестийг шалгаж, хоёр хэлэлцүүлгийг хаасан. CI тэнцсэний дараа PR-ыг нэгтгэсэн.

```text
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 17, Failures: 0, Errors: 0, Skipped: 0
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

## Дүгнэлт

Эхний PR дээр CI тэнцсэн ч кодыг уншихад хуваагч тэг байх үеийн алдааг тайлбарлаагүй байсныг анзаарсан. Хуваагдагч тэг байх тохиолдол тусдаа тест шаарддагийг мөн олж харсан. Хоёр дахь PR дээр Checkstyle нэг мөрийн хоёр операторын эргэн тойронд байсан дөрвөн зөрчлийг нэг бүрчлэн заасан. Бүх 14 тест тэнцсэн үед ч JaCoCo шинэ кодын улмаас мөрийн хамралт 70% болсныг хэмжиж харуулсан. Гурван тест нэмсний дараа хамралтын босгыг давж, GitHub нэгтгэхийг зөвшөөрсөн. Өөрчлөлтөө жижиг commit-уудад хуваасан нь аль засвар ямар шалгалтад нөлөөлснийг ялгахад тусалсан тул жижиг PR, түргэн эргэлтийн зарчмын ач холбогдлыг ойлгосон. Цаашид курсын төсөлдөө үндсэн салбарыг хамгаалж, автомат шалгалтын дараа кодын тайлбар болон орхигдсон тохиолдлуудыг review-ээр нягтална.

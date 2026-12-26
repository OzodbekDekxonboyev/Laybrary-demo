# Kutubxona boshqaruv tizimi

Java 17+ va PostgreSQL asosidagi konsol ilovasi. Talabalar katalogni ko'rishi, qidirishi, kitob olishi va qaytarishi mumkin; xodim, administrator hamda hisobot funksiyalari rollar bo'yicha boshqariladi.

## Ishga tushirish

1. PostgreSQL o'rnating va `library_db` nomli bo'sh ma'lumotlar bazasini yarating.
2. PostgreSQL foydalanuvchisi va ulanish sozlamalarini muhit o'zgaruvchilarida belgilang. PowerShell misoli:

```powershell
$env:DB_URL = 'jdbc:postgresql://localhost:5432/library_db'
$env:DB_USERNAME = 'postgres'
$env:DB_PASSWORD = 'parolingiz'
$env:INIT_ADMIN_LOGIN = 'admin'
$env:INIT_ADMIN_PASSWORD = 'xavfsiz-vaqtinchalik-parol'
```

`INIT_ADMIN_LOGIN` va `INIT_ADMIN_PASSWORD` birinchi ishga tushirishэд л анхны admin үүсгэнэ; нууц утгууд source кодод хадгалагдахгүй. `INIT_ADMIN_NAME`, `INIT_ADMIN_SURNAME`, `INIT_ADMIN_PHONE` нь сонголтоор тохируулна.

3. Maven ашиглан тест ажиллуулж, консол аппыг асаана:

```text
mvn test
mvn exec:java -Dexec.mainClass=demo.uz.Main
```

Жадвалууд эхний удаа ажиллахад автоматаар үүснэ. `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` тодорхойгүй бол кодын default нь `library_db`, `postgres`, хоосон password; бодит орчинд өөрийн тохиргоог өгнө.

## Гол өгөгдлийн дүрэм

- Олон хэрэглэгчээр нэг номын ганц хувь л зэрэг идэвхтэй олгогдоно.
- Ном, категори устгах үйлдэл логик нууцлалт бөгөөд зээлийн түүх үлдэнэ.
- Парол PBKDF2-HMAC-SHA256, random salt ашиглана; хуучин MD5 хэш зөв таарвал амжилттай нэвтрэх үед шинэ хэшээр солигдоно.
# FizzBuzzTDD

Bu proje, popüler **FizzBuzz** probleminin, **Test Driven Development (TDD)** prensipleri kullanılarak Java'da nasıl çözüldüğünü gösteren bir örnektir.

Proje, temiz kod (clean code) ilkelerine ve refactoring (kod iyileştirme) tekniklerine odaklanarak, adım adım geliştirilmiştir.

## Proje Hakkında

FizzBuzz, 1'den 100'e kadar olan sayılar için aşağıdaki kuralları uygulayan basit bir programdır:
- Eğer sayı 3'e tam bölünüyorsa "Fizz" yazdır.
- Eğer sayı 5'e tam bölünüyorsa "Buzz" yazdır.
- Eğer sayı hem 3'e hem de 5'e tam bölünüyorsa "FizzBuzz" yazdır.
- Diğer durumlarda sayının kendisini yazdır.

Bu projede, bu problemin çözümünü TDD döngüsünü (Red-Green-Refactor) takip ederek adım adım inşa ettik. Her bir kural için önce bir test yazıldı, testin geçmesi için gereken en az kod eklendi ve sonrasında kod temizliği (refactoring) yapıldı.

## Kullanılan Teknolojiler

- **Java 17+**: Projenin ana programlama dili.
- **Maven**: Bağımlılık yönetimi ve proje oluşturma aracı.
- **JUnit 5**: Test Driven Development için kullanılan popüler bir birim test framework'ü.

## TDD Döngüsü

Proje geliştirme süreci aşağıdaki TDD adımlarını izlemiştir:

1.  **RED (Kırmızı):** İlk olarak, **başarısız olacak** bir test yazıldı. Örneğin, 3'e bölünen bir sayının "Fizz" döndürmesi gerektiği kontrol edildi. Test henüz var olmayan kodu çağırdığı için başarısız oldu.

    ```java
    // Örnek: İlk başarısız olan test
    @Test
    void shouldReturnFizzWhenNumberIsDivisibleByThree() {
        assertEquals("Fizz", new Main().decide(3));
    }
    ```

2.  **GREEN (Yeşil):** Testin geçmesi için **en basit çözüm** uygulandı.

    ```java
    // Testi geçirmek için basit bir if koşulu eklendi.
    public String decide(int number) {
        if (number % 3 == 0) {
            return "Fizz";
        }
        return String.valueOf(number);
    }
    ```

3.  **REFACTOR (Yeniden Düzenleme):** Tüm testler geçtikten sonra, kodun okunabilirliğini ve esnekliğini artırmak için yeniden düzenleme yapıldı. Projenin son halinde, `enum` yapısı ve fonksiyonel programlama prensipleri kullanılarak kod daha temiz hale getirildi.

## Proje Yapısı

Proje, standart bir Maven projesidir.
## Beklemelerin Önemi

Tarayıcı otomasyonunda en büyük risk, Selenium komutlarının çalıştığı anda uygulamanın hedeflediğimiz duruma gelmemiş olmasıdır. Web platformu doğası gereği asenkron olduğu için DOM, JavaScript çalışmaları ve ağ istekleri farklı zamanlarda tamamlanır. Beklemeler (`wait`) bu gecikmeleri yönetip Selenium ile tarayıcıyı aynı ritme sokar; böylece testler tekrarlanabilir ve öngörülebilir hâle gelir.

## Yarış Durumu (Race Condition)

Yarış durumu, aynı kaynağa (örneğin DOM’daki bir elemente) sırayla erişmesi gereken iki asenkron sürecin sonuç üzerinde hangi sırayla tamamlandığına göre davranmasıdır. Selenium/WebDriver mimarisinde test kodu ile tarayıcı farklı süreçlerde çalıştığından, komut tarayıcıdan hızlı koşarsa element henüz oluşmadığı veya görünür olmadığı için `NoSuchElementException` ya da `ElementNotInteractableException` alınır. Test bazen geçip bazen kırılıyorsa bu senkronizasyon eksikliğinin tipik belirtisidir.

## DOM’un Gerçek Zamanlı Durumu

DOM (Document Object Model), sayfanın o anki yapısını temsil eder ve kullanıcı etkileşimleri, AJAX çağrıları veya JavaScript işlemleriyle sürekli değişir. “Real-time state of the DOM” ifadesi, tam o anda DOM’da hangi düğümlerin bulunduğunu, hangilerinin görünür olduğunu anlatır. Selenium komutu hangi saniyede çalışıyorsa o anki “current state”i görür; bir saniye önce veya sonra oluşan değişiklikleri kendiliğinden bilmez.

## WebDriver’ın İzleme Sınırları

WebDriver tarayıcıdan bağımsız (out-of-process) çalışır ve DOM’u sürekli izleyen bir gözlemci değildir. Yalnızca komut gönderildiğinde tarayıcıdan yanıt alır. Örneğin, `findElement()` çağrısı yapıldığında DOM’da buton yoksa WebDriver “bulunamadı” der; iki saniye sonra buton eklendiğinde komutu tekrar çağırmak gerekir. Bu nedenle bekleme koşulları tanımlamak, Selenium ile tarayıcının asenkron davranışını hizalar.

## Dinamik Element Senaryoları

- `Add a box!`: Butona basılmadan DOM’da bulunmayan yeni bir `div` yaratır. Komut dizisi bu elementi aramadan önce onun DOM’a eklenmesini beklemelidir.
- `Reveal a new input`: Gizli (hidden) bir input alanını görünür hâle getirir. Element DOM’da olsa bile görünürlük gerçekleşmeden etkileşim kurulamaz.

Her iki durumda da işlem gecikmeli gerçekleşir; bekleme kullanılmazsa Selenium butonu tetikledikten hemen sonra elementi aradığı için element yokmuş gibi davranır ve test kırılır.

## Doğru Bekleme Stratejisi

1. Sayfanın kritik akışında hangi elementlerin dinamik olarak oluştuğunu veya görünür olduğuna karar verdiğini belirle.
2. Bu elementler için explicit wait kullan; `WebDriverWait` ve uygun `ExpectedConditions` ile varlık, görünürlük veya tıklanabilirlik koşulları sağlanana dek bekle.
3. Geniş kapsamlı, süresiz beklemelerden kaçın; gerektiğinde fluent wait ile bekleme süresi ve sorgulama aralığını kontrol et.
4. Testin verdiği hataları gözlemleyerek bekleme koşullarının yeterli olup olmadığını doğrula ve gerektiğinde koşulu rafine et.

Bu yaklaşım, Selenium komut sırası ile tarayıcıdaki asenkron güncellemeler arasında sağlam bir senkronizasyon sağlayarak yarış durumlarını ortadan kaldırır.

## Örnek Senaryo: Gecikmeli Element Oluşumu

Aşağıdaki demo sayfa, dinamik element davranışlarını gözlemlemek için tipik bir örnektir:

```html
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
  "http://www.w3.org/TR/html4/loose.dtd">
<html>
  <head>
    <script type="text/javascript">
      var next = 0;

      function addMore() {
        var box = document.createElement('DIV');
        box.id = 'box' + next++;
        box.className = 'redbox';
        box.style.width = '150px';
        box.style.height = '150px';
        box.style.backgroundColor = 'red';
        box.style.border = '1px solid black';
        box.style.margin = '5px';

        window.setTimeout(function() {
          document.body.appendChild(box);
        }, 1000);
      }

      function reveal() {
        var elem = document.getElementById('revealed');
        window.setTimeout(function() {
          elem.style.display = '';
        }, 1000);
      }
    </script>
  </head>
  <body>
    <input id="adder" type="button" value="Add a box!" onclick="addMore()"/>
    <input id="reveal" type="button" value="Reveal a new input" onclick="reveal();" />
    <input id="revealed" style="display:none;" />
  </body>
</html>
```

## `addMore()` Fonksiyonunun Etkisi

- Butona tıklandığında JavaScript yeni bir `div` oluşturur, benzersiz bir `id` ve temel stiller atar.
- `setTimeout` ile 1000 ms gecikme uygulanır; element bu süre dolmadan DOM’a eklenmez.
- Selenium butona tıklayıp hemen `findElement()` çağırırsa henüz var olmayan bir elementi arar ve hata alır.
- Çözüm: Element DOM’a eklenene kadar explicit wait ile beklemek (`presenceOfElementLocated`, `visibilityOfElementLocated` gibi).

## `reveal()` Fonksiyonunun Etkisi

- `id="revealed"` olan input başlangıçta DOM’da bulunur ancak `display: none` ile gizlidir.
- `setTimeout` gecikmesi sonunda stil temizlenir ve input görünür hâle gelir.
- Gizli bir element Selenium için etkileşime hazır değildir; görünürlük sağlanmadan `sendKeys` veya `click` çağrıları başarısız olur.
- Çözüm: Elementin görünür olmasını explicit wait ile beklemek (`elementToBeClickable`, `visibilityOf` gibi).

## Öğrenilenlerin Teste Yansıması

- Dinamik olarak eklenen elementler için “varlık” koşulunu, gizlenen elementler için “görünürlük” koşulunu hedefle.
- Butona tıklama sonrası bekleme şartı belirleyip DOM’un güncellenmesini doğrulayacak assertion ekle.
- Gecikmeyi kod üzerinde bildiğimiz için sabit `Thread.sleep` yerine koşula bağlı wait kullanarak testin hızını ve kararlılığını koru.

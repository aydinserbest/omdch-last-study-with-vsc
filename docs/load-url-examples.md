

## BasePage ile Zincirli Navigasyon

- `BasePage.load(String endpoint)` tek bir merkezden `driver.get(BASE_URL + endpoint)` çağırarak temel URL + relatif yol mantığını saklar. Base URL değiştiğinde yalnızca bu metodu güncellemek yeterlidir.
- `HomePage.load()` parametresiz bir sarmalayıcıdır; `BasePage.load("/")` çağrısını yapıp `this` döndürür. Böylece testte `new HomePage(driver).load()` şeklinde başlayıp zinciri sürdürmek mümkün olur:
  1. HomePage açılır.
  2. `navigateToStoreUsingMenu()` → StorePage döndürür.
  3. `searchFor(term)` + `waitForResultsHeading(term)` dinamik aramayı yönetir.
  4. `clickAddToCartFor("Blue Shoes")` sepete ekler ve StorePage üzerinde kalır.
  Aktarımın her adımı niyetini açıkça gösterir; ekstra `driver.get(...)` satırı gerekmez.
- Aynı yaklaşım diğer sayfalar için de uygulanabilir:

```java
public class StorePage extends BasePage {
    public StorePage loadPage() {
        load("/store");
        return this;
    }
}

public class CartPage extends BasePage {
    public CartPage loadPage() {
        load("/cart");
        return this;
    }
}

public class CheckoutPage extends BasePage {
    public CheckoutPage loadPage() {
        load("/checkout");
        return this;
    }
}
```

Her sayfa kendi endpoint’ini tanıdığı için testler `new CartPage(driver).loadPage()` veya `new CheckoutPage(driver).loadPage()` çağrılarıyla doğrudan hedef ekrana gidebilir; menü adımlarını tekrarlamak zorunda kalmazsın.




## Doğrudan URL Yüklemenin Kullanım Alanları

- **Önden konumlandırma:** Bazı senaryolarda testi HomePage’den başlatmak yerine direkt `/store` veya `/checkout` gibi ara sayfalara atlamak isteriz. Örneğin “sepete git ve kupon uygula” smoke testinde `new CartPage(driver).loadPage()` çağrısı menü tıklamalarını atlatır.
- **Kurulum / teardown adımları:** Test öncesi “cart boş olsun” demek için `/cart/?empty-cart` gibi endpoint’lere gitmek gerekebilir. Her sayfanın `loadPage(...)` yardımı kendi URL’sini bildiği için bu hazırlıkları POM içinde saklamak kolaylaşır.
- **Derin link doğrulaması:** Paylaşılan ürün URL’leri (örn. `/product/blue-shoes/`) menüyü dolaşmadan açılır. Bu davranışı ölçmek için `ProductPage.loadPage("blue-shoes")` gibi helper’lar doğrudan kullanılabilir.
- **Akışı bölmek:** Büyük kullanıcı akışlarını parçalara ayırırken bazı testler yalnızca checkout formunu, bazıları sadece login modalını doğrular. Tümü ilgili sayfanın `loadPage()` çağrısıyla kendi başlangıç durumuna hızla gelir.
- **Hata senaryoları:** `/checkout?pay_for_order=true` gibi özel query parametreleri yalnızca URL ile tetiklenebildiğinden Page sınıfı `loadPage` içinde bu parametreleri ekler; testler da bu özel yolu çağırarak mesajları doğrular.

Kısacası Page Object’lerin URL’leri tanıması, hem başlangıç durumlarını hızlı kurmana hem de menü adımlarını tekrarlamadan farklı senaryoları simüle etmene olanak verir.

## LoadExamplesTest Uygulamaları

- **`productPageLoadsFromDeepLink`** (`LoadExamplesTest`): `new ProductPage(driver).loadPage("blue-shoes")` çağrısıyla ürün sayfasını doğrudan slug üzerinden açıyor. Menü adımlarına girmeden başlık, fiyat, “Add to cart” butonu ve galeri görünürlüğünü kontrol ederek deep link’in tam render sağladığını doğruluyor.
- **`storePageLoadsDirectly`** (`LoadExamplesTest`): `StorePage.loadPage()` helper’ı sayesinde ana sayfayı açıp menüden Store’a tıklamak yerine `/store` endpoint’ine bir adımda gidiyor. İlk başlık “Store” olarak geldiğini doğruladıktan sonra arama yapıp sonuç başlığının dinamik olarak `buildResultsHeading(term)` çıktısına döndüğünü test ediyor.

## Deep Link Senaryosu

- **Amaç:** `/product/blue-shoes/` gibi paylaşılabilir URL’ler doğrudan ziyaret edildiğinde ürün sayfasının eksiksiz render edildiğini doğrulamak. Kullanıcı login olmasa bile başlık, fiyat ve “Add to cart” butonu görünmeli.
- **Neden önemli:** SEO, e-posta kampanyaları veya sosyal medya bağlantıları menü adımlarını atlar; Page Object’te URL yükleme yardımcıları olmadan bu deneyimi otomatikleştirmek zorlaşır.
- **Nasıl test edilir:** `LoadExamplesTest#productPageLoadsFromDeepLink` örneğinde olduğu gibi `new ProductPage(driver).loadPage("blue-shoes")` çağır, ardından `getProductTitle()`, `isPriceDisplayed()`, `canAddToCart()` kontrolleriyle kritik bileşenleri doğrula.
- **Varyasyonlar:** WooCommerce varsayılan ürünleri herkese açıktır; bazı ürünler login gerektiriyorsa testin başına `login()` adımı eklemen yeterli, deep link helper’ı değişmez.





## `load` Yardımcılarının Kullanımı

- `BasePage.load(String endpoint)` ortak navigasyon kapısıdır; tam URL’yi (base + endpoint) derleyip `driver.get(...)` çağırır.  
- `HomePage` gibi sınıflar `load()` adıyla parametresiz bir metot tanımladığında imza farklı olduğu için override olmaz; içeride `BasePage.load("/")` çağrısı yapıp `this` döndürerek fluent akışı korur.  
- `ProductPage`’te aynı imzayı (`load(String)`) override etmeye kalktığımızda derleyici “return type void ile uyumlu değil” hatası verir; çünkü üst sınıftaki metot `void`, alt sınıftaki `ProductPage` döndürmeye çalışır.

### Tutarlı İsimlendirme Önerisi

Derleyici uyarısı almamak ve kod okuyuşunu kolaylaştırmak için tüm sayfalarda aşağıdaki desen kullanılabilir:

```java
// BasePage: mevcut yardımcı dokunulmadan kalır
protected void load(String endpoint) {
    driver.get(BASE_URL + endpoint);
}

// HomePage: parametresiz sarmalayıcı
public HomePage loadPage() {
    load("/");
    return this;
}

// ProductPage: slug alan varyasyon
public ProductPage loadPage(String slug) {
    load("/product/" + slug + "/");
    return this;
}
```

Diğer page object’ler de kendi endpoint’leri için `loadPage(...)` overload’ları tanımlayarak aynı kalıbı izleyebilir. Böylece:

- Base URL tek yerde tutulur, testler `new ProductPage(driver).loadPage("blue-shoes")` benzeri okunaklı zincirlerle çalışır.  
- Override çakışması yaşanmaz; her sınıf kendi ihtiyaç duyduğu parametrelerle `loadPage` sunar.  
- Navigasyonu tekrar eden `driver.get(...)` satırları yerine niyet ifade eden Page Object API’leri kullanılır.

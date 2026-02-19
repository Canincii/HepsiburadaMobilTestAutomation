package com.hepsiburada.pages;

import com.hepsiburada.base.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    // Navigation
    private final By navigationBarItems = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"com.pozitron.hepsiburada:id/navigation_bar_item_small_label_view\")");

    // Kategoriler
    private final By populerKategorilerBtn = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Popüler Kategoriler\")");
    private final By erkekGiyimBtn = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Erkek Giyim\")");

    // Filtre
    private final By filtreleBtn = AppiumBy.androidUIAutomator("new UiSelector().text(\"Filtrele\")");
    private final By uygulaBtn = AppiumBy.androidUIAutomator("new UiSelector().text(\"Uygula\")");
    private final By urunleriGorBtn = AppiumBy.androidUIAutomator("new UiSelector().text(\"Ürünleri Gör (15)\")");
    private final By filterNames = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"com.pozitron.hepsiburada:id/tvFilterName\")");
    private final By multiSelectionItems = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"com.pozitron.hepsiburada:id/tvMultiSelection\")");
    private final By checkboxSelectionItems = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"com.pozitron.hepsiburada:id/cbMultiSelection\")");

    // Sıralama
    private final By siralaBtn = AppiumBy.androidUIAutomator("new UiSelector().text(\"Sırala\")");
    private final By radioButtons = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"com.pozitron.hepsiburada:id/radioButton\")");

    // Ürün
    private final By urunItem = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Pierre Cardin Erkek Suni Deri Mont\")");
    private final By popup = AppiumBy.androidUIAutomator("new UiSelector().text(\"100 TL üzeri kargo bedava\")");
    private final By sepeteEkleBtn = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"com.pozitron.hepsiburada:id/product_detail_add_to_cart_text\")");
    private final By alisveriseDevamEtBtn = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Alışverişe devam et\")");

    // Arama
    private final By searchIcon = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"com.pozitron.hepsiburada:id/iv_toolbar_search\")");
    private final By searchBox = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"com.pozitron.hepsiburada:id/etSearchBox\")");
    private final By searchSuggestion = AppiumBy.androidUIAutomator("new UiSelector().text(\"deri eldiven\")");

    // Filtrelenmiş ürünler
    private final By filtrelenenUrunBtn = AppiumBy.androidUIAutomator("new UiSelector().text(\"Ürünleri Gör (262)\")");
    private final By eldivenBedeniBtn = AppiumBy.androidUIAutomator("new UiSelector().text(\"L\")");
    private final By addToCartFromList = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"com.pozitron.hepsiburada:id/atcb_product_list_item_add_to_cart\")");

    // Sepet
    private final By sepetKontrol = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"onboarding_item_list\")");

    public HomePage(AppiumDriver driver) {
        super(driver);
    }

    // --- Navigasyon ---

    public HomePage clickKategoriler() {
        clickByIndex(navigationBarItems, 0);
        return this;
    }

    public HomePage clickPopulerKategoriler() {
        click(populerKategorilerBtn);
        return this;
    }

    public HomePage clickErkekGiyim() {
        click(erkekGiyimBtn);
        return this;
    }

    // --- Filtreleme ---

    public HomePage clickFiltrele() {
        click(filtreleBtn);
        return this;
    }

    public HomePage clickMarkaFiltresi() {
        clickByIndex(filterNames, 1);
        return this;
    }

    public HomePage selectMarkalar() {
        var brands = findAll(multiSelectionItems);
        brands.get(0).click();
        brands.get(4).click();
        brands.get(6).click();
        return this;
    }

    public HomePage clickUygula() {
        click(uygulaBtn);
        return this;
    }

    public HomePage clickBedenFiltresi() {
        clickByIndex(filterNames, 5);
        return this;
    }

    public HomePage selectBeden() {
        clickByIndex(checkboxSelectionItems, 4);
        return this;
    }

    public HomePage clickFiyatAraligiFiltresi() {
        clickByIndex(filterNames, 2);
        return this;
    }

    public HomePage selectFiyatAraligi() {
        clickByIndex(checkboxSelectionItems, 7);
        return this;
    }

    public HomePage clickUrunleriGor() {
        click(urunleriGorBtn);
        return this;
    }

    // --- Sıralama ---

    public HomePage clickSirala() {
        click(siralaBtn);
        return this;
    }

    public HomePage selectSiralama() {
        clickByIndex(radioButtons, 4);
        return this;
    }

    // --- Ürün İşlemleri ---

    public HomePage clickUrun() {
        click(urunItem);
        return this;
    }

    public HomePage clickPopupOnay() {
        click(popup);
        return this;
    }

    public HomePage clickSepeteEkle() {
        click(sepeteEkleBtn);
        return this;
    }

    public HomePage clickAlisveriseDevamEt() {
        click(alisveriseDevamEtBtn);
        return this;
    }

    // --- Arama ---

    public HomePage clickSearch() {
        click(searchIcon);
        return this;
    }

    public HomePage typeSearchText(String text) {
        sendKeys(searchBox, text);
        return this;
    }

    public HomePage clickSearchSuggestion() {
        click(searchSuggestion);
        return this;
    }

    // --- Cinsiyet Filtresi ---

    public HomePage clickCinsiyetFiltresi() {
        clickByIndex(filterNames, 6);
        return this;
    }

    public HomePage selectCinsiyet() {
        clickByIndex(checkboxSelectionItems, 0);
        return this;
    }

    public HomePage clickFiltrelenenUrunler() {
        click(filtrelenenUrunBtn);
        return this;
    }

    // --- Eldiven ---

    public HomePage clickEldivenSepeteEkle() {
        clickByIndex(addToCartFromList, 0);
        return this;
    }

    public HomePage selectEldivenBedeni() {
        click(eldivenBedeniBtn);
        return this;
    }

    // --- Sepet ---

    public HomePage clickSepetim() {
        clickByIndex(navigationBarItems, 1);
        return this;
    }

    public boolean isSepetteUrunVar() {
        return isDisplayed(sepetKontrol);
    }
}

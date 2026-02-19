package com.hepsiburada.stepdefinitions;

import com.hepsiburada.driver.DriverFactory;
import com.hepsiburada.pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class HomeStepDefinitions {

    private final HomePage homePage;

    public HomeStepDefinitions() {
        this.homePage = new HomePage(DriverFactory.getDriver());
    }

    @Given("Kategorilere tiklanir")
    public void kategorilereTiklanir() {
        homePage.clickKategoriler();
    }

    @When("Populer kategorilere tiklanir")
    public void populerKategorilereTiklanir() {
        homePage.clickPopulerKategoriler();
    }

    @When("Erkek giyim secilir")
    public void erkekGiyimSecilir() {
        homePage.clickErkekGiyim();
    }

    @When("Filtrelemeye tiklanir")
    public void filtrelemeyeTiklanir() {
        homePage.clickFiltrele();
    }

    @When("Marka filtrelemesine tiklanir")
    public void markaFiltrelemesineTiklanir() {
        homePage.clickMarkaFiltresi();
    }

    @When("Markalar secilir")
    public void markalarSecilir() {
        homePage.selectMarkalar();
    }

    @When("Uygula butonuna tiklanir")
    public void uygulaButonunaTiklanir() {
        homePage.clickUygula();
    }

    @When("Beden filtrelemesine tiklanir")
    public void bedenFiltrelemesineTiklanir() {
        homePage.clickBedenFiltresi();
    }

    @When("Beden secilir")
    public void bedenSecilir() {
        homePage.selectBeden();
    }

    @When("Fiyat araligi filtrelemesine tiklanir")
    public void fiyatAraligiFiltrelemesineTiklanir() {
        homePage.clickFiyatAraligiFiltresi();
    }

    @When("Fiyat araligi secilir")
    public void fiyatAraligiSecilir() {
        homePage.selectFiyatAraligi();
    }

    @When("Urunleri gor butonuna tiklanir")
    public void urunleriGorButonunaTiklanir() {
        homePage.clickUrunleriGor();
    }

    @When("Sirala butonuna tiklanir")
    public void siralaButonunaTiklanir() {
        homePage.clickSirala();
    }

    @When("Siralama secilir")
    public void siralamaSecilir() {
        homePage.selectSiralama();
    }

    @When("Urune tiklanir")
    public void uruneTiklanir() {
        homePage.clickUrun();
    }

    @When("Popup onaylanir")
    public void popupOnaylanir() {
        homePage.clickPopupOnay();
    }

    @When("Sepete ekle butonuna tiklanir")
    public void sepeteEkleButonunaTiklanir() {
        homePage.clickSepeteEkle();
    }

    @When("Alisverise devam et butonuna tiklanir")
    public void alisveriseDevamEtButonunaTiklanir() {
        homePage.clickAlisveriseDevamEt();
    }

    @When("Arama textine tiklanir")
    public void aramaTextineTiklanir() {
        homePage.clickSearch();
    }

    @When("Deri eldiven yazilir")
    public void deriEldivenYazilir() {
        homePage.typeSearchText("Deri Eldiven");
    }

    @When("Arama aratilir")
    public void aramaAratilir() {
        homePage.clickSearchSuggestion();
    }

    @When("Cinsiyet filtrelemesine tiklanir")
    public void cinsiyetFiltrelemesineTiklanir() {
        homePage.clickCinsiyetFiltresi();
    }

    @When("Cinsiyet secilir")
    public void cinsiyetSecilir() {
        homePage.selectCinsiyet();
    }

    @When("Filtrelenen urunleri gor")
    public void filtrelenenUrunleriGor() {
        homePage.clickFiltrelenenUrunler();
    }

    @When("Eldiven sepete ekle butonuna tiklanir")
    public void eldivenSepeteEkleButonunaTiklanir() {
        homePage.clickEldivenSepeteEkle();
    }

    @When("Beden secimi yapilir")
    public void bedenSecimiYapilir() {
        homePage.selectEldivenBedeni();
    }

    @When("Sepetime tiklanir")
    public void sepetimeTiklanir() {
        homePage.clickSepetim();
    }

    @Then("Sepete urunlerin geldiginin kontrolu yapilir")
    public void sepeteUrunlerinGeldigininKontroluYapilir() {
        Assert.assertTrue(homePage.isSepetteUrunVar(), "Sepette ürün bulunmalı");
    }
}

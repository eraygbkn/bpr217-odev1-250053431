public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 1 | Eray Göğebakan | 250053431");
        System.out.println("--------------------------------------------------");

        Oda tekKisilikOda = new Oda(101, "Tek", 1, 1500.0);
        Oda ciftKisilikOda = new Oda(204, "Çift", 2, 2400.0);
        Oda aileOdasi = new Oda(305, "Aile", 4, 4000.0);

        System.out.println("Otel Odalari:");
        tekKisilikOda.bilgiYazdir();
        ciftKisilikOda.bilgiYazdir();
        aileOdasi.bilgiYazdir();
        System.out.println();

        Misafir birinciMisafir = new Misafir("Ahmet", "Kaya", "05321234567");
        Misafir ikinciMisafir = new Misafir("Zeynep", "Demir", "5419876543");

        // Iki farkli rezervasyon ayni oda nesnesini (ciftKisilikOda) kullaniyor
        Rezervasyon birinciRezervasyon = new Rezervasyon(birinciMisafir, ciftKisilikOda, 2, 3);
        Rezervasyon ikinciRezervasyon = new Rezervasyon(ikinciMisafir, ciftKisilikOda, 2, 8); // 7+ gece indirimli
        Rezervasyon ucuncuRezervasyon = new Rezervasyon(birinciMisafir, aileOdasi, 4, 5);

        System.out.println("Rezervasyon Ozetleri:");
        birinciRezervasyon.ozetYazdir();
        ikinciRezervasyon.ozetYazdir();
        ucuncuRezervasyon.ozetYazdir();
        System.out.println();

        System.out.println("Fiyat Guncellemesi Oncesi (Oda " + ciftKisilikOda.getOdaNumarasi() + "):");
        System.out.println("1. Rezervasyon Toplam Ucreti: " + birinciRezervasyon.toplamUcret() + " TL");
        System.out.println("2. Rezervasyon Toplam Ucreti: " + ikinciRezervasyon.toplamUcret() + " TL");

        ciftKisilikOda.fiyatGuncelle(20); // %20 fiyat artisi

        System.out.println("\nFiyat Guncellemesi Sonrasi (Oda " + ciftKisilikOda.getOdaNumarasi() + " - %20 Zam):");
        System.out.println("1. Rezervasyon Toplam Ucreti: " + birinciRezervasyon.toplamUcret() + " TL");
        System.out.println("2. Rezervasyon Toplam Ucreti: " + ikinciRezervasyon.toplamUcret() + " TL");

        // Rapor ekran goruntuleri icin sirayla acilip tekrar yorum yapilacak hatali denemeler:
        // Misafir hataliTelefonMisafir = new Misafir("Mehmet", "Can", "053212345678");
        // Rezervasyon kapasiteAsimiRezervasyon = new Rezervasyon(birinciMisafir, tekKisilikOda, 3, 2);
    }
}
